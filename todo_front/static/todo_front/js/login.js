const userExists = JSON.parse(localStorage.getItem('user'))
if (userExists) {
    window.location.href = '/'
}

async function loadUsers() {
    const res = await fetch('/users')
    const users = await res.json()
    const usersList = document.getElementById('users-list')
    users.forEach(u => {
        usersList.innerHTML += `<option value="${u.username}"></option>`
    })
}
loadUsers()
const loginForm = document.getElementById('login-form')
loginForm.addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('username').value;
    if (!username) {
        alert('Ingrese un nombre de usuario');
        return;
    }
    const res = await fetch('/user/save',{
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({username})
    })
    const data = await res.json()
    if(data.id){
        const user = await fetch(`/user/${data.id}`)
        const userData = await user.json()
        localStorage.setItem('user', JSON.stringify(userData))
        window.location.href = '/'
    }
    
})