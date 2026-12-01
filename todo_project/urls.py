"""
URL configuration for todo_project project.

The `urlpatterns` list routes URLs to views. For more information please see:
    https://docs.djangoproject.com/en/6.1/topics/http/urls/
Examples:
Function views
    1. Add an import:  from my_app import views
    2. Add a URL to urlpatterns:  path('', views.home, name='home')
Class-based views
    1. Add an import:  from other_app.views import Home
    2. Add a URL to urlpatterns:  path('', Home.as_view(), name='home')
Including another URLconf
    1. Import the include() function: from django.urls import include, path
    2. Add a URL to urlpatterns:  path('blog/', include('blog.urls'))
"""
from django.contrib import admin
from django.urls import path
from todo_api import views
from todo_front import views as front_views

urlpatterns = [
    path('', front_views.index, name='index'),
    path('login', front_views.login, name='login'),
    path('admin/', admin.site.urls),
    path('users', views.get_all_users),
    path('user/save', views.save_user),
    path('user/<int:id>', views.get_user_by_id),
    path('user/update', views.update_user),
    path('user/delete', views.delete_user),
    path('projects', views.get_all_projects),
    path('project/save', views.save_project),
    path('project/<int:id>', views.get_project_by_id),
    path('project/update', views.update_project),
    path('project/delete', views.delete_project),
    path('tasks', views.get_all_tasks),
    path('task/save', views.save_task),
    path('task/<int:id>', views.get_task_by_id),
    path('task/update', views.update_task),
    path('task/delete', views.delete_task)
]
