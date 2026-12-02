import json
#from django.shortcuts import render
from django.http import JsonResponse
from django.views.decorators.csrf import csrf_exempt
from django.views.decorators.http import (require_GET, require_POST, require_http_methods)
from todo_api.entities.user import User
from todo_api.entities.project import Project
from todo_api.entities.task import Task

# ---- // User views // ----
@csrf_exempt
@require_POST
def save_user(request):

    data = json.loads(request.body)

    user = User.get_by_username(data["username"])
    if user:
        return JsonResponse({
            "message": "Usuario ya existe",
            "id": user.id
        }, status=200)

    user_id = User.create(
        data["username"]
    )

    return JsonResponse({
        "message": "Usuario creado",
        "id": user_id
    }, status=201)

@require_GET
def get_all_users(request):

    users = User.get_all()

    return JsonResponse([
            {
                "id": user.id,
                "username": user.username
            }
            for user in users
        ],
        safe=False
    )

@require_GET
def get_user_by_id(request, id):

    user = User.get_by_id(id)

    return JsonResponse({
        "id": user.id,
        "username": user.username
    })

@csrf_exempt
@require_http_methods(["PUT"])
def update_user(request):

    data = json.loads(request.body)

    User.update(
        data["id"],
        data["username"]
    )
    return JsonResponse({"message": "Usuario actualizado"})

@csrf_exempt
@require_http_methods(["DELETE"])
def delete_user(request):
    data = json.loads(request.body)
    User.delete(data["id"])
    return JsonResponse({"message":"Usuario eliminado"})



# ---- // Project views // ----
@csrf_exempt
@require_POST
def save_project(request):

    data = json.loads(request.body)

    project_id = Project.create(
        data["name"],
        data["user_id"]
    )

    return JsonResponse({
        "message": "Proyecto creado",
        "id": project_id
    }, status=201)

@require_GET
def get_all_projects(request):

    projects = Project.get_all()

    return JsonResponse([
            {
                "id": project.id,
                "name": project.name,
                "user_id": project.user_id
            }
            for project in projects
        ],
        safe=False
    )

@require_GET
def get_project_by_id(request, id):

    project = Project.get_by_id(id)

    return JsonResponse({
        "id": project.id,
        "name": project.name,
        "user_id": project.user_id
    })

@csrf_exempt
@require_http_methods(["PUT"])
def update_project(request):

    data = json.loads(request.body)

    Project.update(
        data["id"],
        data["name"],
        data["user_id"]
    )
    return JsonResponse({"message": "Proyecto actualizado"})

@csrf_exempt
@require_http_methods(["DELETE"])
def delete_project(request):
    data = json.loads(request.body)
    Project.delete(data["id"])
    return JsonResponse({"message":"Proyecto eliminado"})



# ---- // Task views // ----
@csrf_exempt
@require_POST
def save_task(request):

    data = json.loads(request.body)

    task_id = Task.create(
        data["title"],
        data["description"],
        data["project_id"]
    )

    return JsonResponse({
        "message": "Tarea creada",
        "id": task_id
    }, status=201)

@require_GET
def get_all_tasks(request):

    tasks = Task.get_all()

    return JsonResponse([
            {
                "id": task.id,
                "title": task.title,
                "description": task.description,
                "status": task.status,
                "project_id": task.project_id
            }
            for task in tasks
        ],
        safe=False
    )

@require_GET
def get_task_by_id(request, id):

    task = Task.get_by_id(id)

    return JsonResponse({
        "id": task.id,
        "title": task.title,
        "description": task.description,
        "status": task.status,
        "project_id": task.project_id
    })

@csrf_exempt
@require_http_methods(["PUT"])
def update_task(request):

    data = json.loads(request.body)

    Task.update(
        data["id"],
        data["title"],
        data["description"],
        data["status"],
        data["project_id"]
    )
    return JsonResponse({"message": "Tarea actualizada"})

@csrf_exempt
@require_http_methods(["DELETE"])
def delete_task(request):
    data = json.loads(request.body)
    Task.delete(data["id"])
    return JsonResponse({"message":"Tarea eliminada"})
