

const user = JSON.parse(localStorage.getItem('user'))
if (!user) {
    window.location.href = '/login'
}
const userInitial = document.getElementById('user-initial')
const userName = document.getElementById('user-name')
userInitial.textContent = user.username.charAt(0).toUpperCase()
userName.textContent = user.username

const logoutBtn = document.getElementById('logout-btn')
logoutBtn.addEventListener('click', () => {
    localStorage.removeItem('user')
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
    const todoList = document.querySelector('.todo-list')
    todoList.innerHTML = '';
    console.log('Tareas creadas ', tasks)
    if (tasks.length === 0) {
        emptyState.style.display = 'flex';
    }
}
loadTasks()