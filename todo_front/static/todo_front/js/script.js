const user = JSON.parse(localStorage.getItem('user'))
if (!user) {
    window.location.href = '/login'
}
const userInitial = document.getElementById('user-initial')
const userName = document.getElementById('user-name')
userInitial.textContent = user.username.charAt(0).toUpperCase()
userName.textContent = user.username
let edittingTask = null
let edittingProject = null

let currentProject = JSON.parse(localStorage.getItem('currentProject'))


const logoutBtn = document.getElementById('logout-btn')
logoutBtn.addEventListener('click', () => {
    localStorage.removeItem('user')
    localStorage.removeItem('currentProject')
    window.location.href = '/login'
})

const emptyState = document.getElementById('empty-state');
emptyState.style.display = 'none';

const formModal = document.getElementById('task-modal');
formModal.style.display = 'none';

const openModalBtn = document.getElementById('open-modal');
openModalBtn.addEventListener('click', () => {
    formModal.style.display = 'flex';
});

const openTaskBtn = document.getElementById('open-task-btn');
openTaskBtn.addEventListener('click', () => {
    formModal.style.display = 'flex';
});

const projectModal = document.getElementById('project-modal');
projectModal.style.display = 'none';

const openProjectModalBtn = document.getElementById('open-project-modal');
openProjectModalBtn.addEventListener('click', () => {
    projectModal.style.display = 'flex';
});

const cancelProjectModalBtn = document.getElementById('cancel-project-modal');
cancelProjectModalBtn.addEventListener('click', () => {
    projectModal.style.display = 'none';
});

const closeProjectModalBtn = document.getElementById('close-project-modal');
closeProjectModalBtn.addEventListener('click', () => {
    projectModal.style.display = 'none';
});

const cancelModalBtn = document.getElementById('cancel-modal');
cancelModalBtn.addEventListener('click', () => {
    formModal.style.display = 'none';
});
const closeModalBtn = document.getElementById('close-modal');
closeModalBtn.addEventListener('click', () => {
    formModal.style.display = 'none';
});
async function loadTasks() {
    const res = await fetch('/tasks')
    const tasks = await res.json()
    const projectTasks = tasks.filter(t => t.project_id === currentProject.name)

    const todoList = document.getElementById('todo-list')
    todoList.innerHTML = ''

    if (projectTasks.length === 0) {
        emptyState.style.display = 'flex'
        return
    }

    emptyState.style.display = 'none'

    projectTasks.forEach(task => {
        todoList.innerHTML += `
            <li class="task-card">
                <input type="checkbox" onchange="toggleTask(${task.id}, this.checked)" class="task-check" ${task.status === 'completed' ? 'checked' : ''}>
                <div class="task-info">
                    <h3>${task.title}</h3>
                    <p>${task.description}</p>
                </div>
                <span class="badge ${task.status}">${task.status}</span>
                <button onclick="openEditTask(${task.id})" class="btn-icon"><i data-lucide="pencil"></i></button>
                <button onclick="deleteTask(${task.id})" class="btn-icon"><i data-lucide="trash-2"></i></button>
            </li>
        `
    })

    lucide.createIcons()
}

async function loadProjects() {
    const res = await fetch('/projects');
    const projects = await res.json();
    const projectsByUserId = projects.filter(pj => pj.user_id === user.username);

    const currentProjectName = document.getElementById('project-title');
    const projectList = document.getElementById('project-select');

    projectList.innerHTML = '';

    if (!currentProject && projectsByUserId.length > 0) {
        currentProject = projectsByUserId[0];
        localStorage.setItem('currentProject', JSON.stringify(currentProject));
    }

    if (currentProject) {
        currentProjectName.textContent = currentProject.name;
        loadTasks()
    }

    projectsByUserId.forEach(elem => {
        const btn = document.createElement('button')
        btn.className = 'project-item'
        if (currentProject && elem.id === currentProject.id) {
            btn.classList.add('active')
        }
        btn.innerHTML = `
        <span>${elem.name}</span>
            <span style="display: flex; gap: 8px;">
            <span onclick="event.stopPropagation(); openEditProject(${elem.id})"><i data-lucide="pencil"></i></span>
            <span onclick="event.stopPropagation(); deleteProject(${elem.id})"><i data-lucide="trash-2"></i></span>
        </span>`
        btn.addEventListener('click', () => {
            currentProject = elem
            localStorage.setItem('currentProject', JSON.stringify(elem))
            currentProjectName.textContent = elem.name
            loadProjects()
        })
        projectList.appendChild(btn);
        lucide.createIcons();
    });

}
loadProjects()

const projectForm = document.getElementById('project-form');
projectForm.addEventListener('submit', async (e) => {
    e.preventDefault();
    const projectName = document.getElementById('project-name').value;
    if (edittingProject) {
        await fetch('/project/update', {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ id: edittingProject, name: projectName, user_id: user.id })
        });
        if (currentProject && currentProject.id === edittingProject) {
            currentProject.name = projectName;
            localStorage.setItem('currentProject', JSON.stringify(currentProject));
        }
        edittingProject = null;
    } else {
        await fetch('/project/save', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ name: projectName, user_id: user.id })
        });
    }
    projectForm.reset();
    projectModal.style.display = 'none';
    loadProjects();
});

const taskForm = document.getElementById('task-form');
taskForm.addEventListener('submit', async (e) => {
    e.preventDefault();
    const taskTitle = document.getElementById('task-title').value;
    const taskDescription = document.getElementById('task-desc').value;
    const taskStatus = document.getElementById('task-status').value;
    if (edittingTask) {
        await fetch('/task/update', {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ id: edittingTask, title: taskTitle, description: taskDescription, status: taskStatus, project_id: currentProject.id })
        });
        edittingTask = null
    } else {
        await fetch('/task/save', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ title: taskTitle, description: taskDescription, project_id: currentProject.id })
        });
    }
    taskForm.reset();
    formModal.style.display = 'none';
    loadTasks();
})

async function deleteTask(taskId) {
    await fetch('/task/delete', {
        method: 'DELETE',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ id: taskId })
    })
    loadTasks()
}

async function openEditTask(taskId) {
    const res = await fetch(`/task/${taskId}`);
    const task = await res.json();
    edittingTask = taskId;
    document.getElementById('task-title').value = task.title;
    document.getElementById('task-desc').value = task.description;
    document.getElementById('task-status').value = task.status;
    formModal.style.display = 'flex';
}

async function toggleTask(taskId, isChecked) {
    const res = await fetch(`/task/${taskId}`);
    const task = await res.json();
    await fetch('/task/update', {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
            id: taskId,
            title: task.title,
            description: task.description,
            status: isChecked ? 'completed' : 'pending',
            project_id: currentProject.id
        })
    });
    loadTasks();
}

async function deleteProject(projectId) {
    await fetch('/project/delete', {
        method: 'DELETE',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ id: projectId })
    });
    if (currentProject && currentProject.id === projectId) {
        currentProject = null
        localStorage.removeItem('currentProject')
        document.getElementById('project-title').textContent = 'Sin proyectos'
        document.getElementById('todo-list').innerHTML = ''
    }
    loadProjects();
}

async function openEditProject(projectId) {
    const res = await fetch(`/project/${projectId}`);
    const project = await res.json();
    edittingProject = projectId;
    document.getElementById('project-name').value = project.name;
    projectModal.style.display = 'flex';
}

userName.addEventListener('dblclick', () => {
    userName.contentEditable = true;
    userName.focus();
});

userName.addEventListener('blur', async () => {
    userName.contentEditable = false;
    const newName = userName.textContent.trim();
    if (!newName || newName === user.username) {
        userName.textContent = user.username;
        return;
    }
    await fetch('/user/update', {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ id: user.id, username: newName })
    });
    user.username = newName;
    localStorage.setItem('user', JSON.stringify(user));
    userInitial.textContent = newName.charAt(0).toUpperCase();
});

const deleteUserBtn = document.getElementById('delete-user-btn');
deleteUserBtn.addEventListener('click', async () => {
    if (!confirm('¿Seguro que quieres eliminar tu cuenta?')) return;
    await fetch('/user/delete', {
        method: 'DELETE',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ id: user.id })
    });
    localStorage.removeItem('user');
    localStorage.removeItem('currentProject');
    window.location.href = '/login';
});
