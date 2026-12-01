from django.shortcuts import render

# Create your views here.
def index(request):
    return render(request, 'todo_front/index.html')
def login(request):
    return render(request, 'todo_front/login.html')