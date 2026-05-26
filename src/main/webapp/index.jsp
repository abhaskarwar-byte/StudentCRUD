<!DOCTYPE html>
<html>

<head>

<title>Student Management</title>

<style>

body{
    font-family:Arial;
    background:#0f122d;
    color:white;
}

.container{
    width:400px;
    margin:auto;
    margin-top:50px;
    background:#1b1f4d;
    padding:20px;
    border-radius:10px;
}

input{
    width:100%;
    padding:10px;
    margin:10px 0;
    border:none;
    border-radius:5px;
}

button{
    width:100%;
    padding:10px;
    background:#4CAF50;
    color:white;
    border:none;
    border-radius:5px;
    cursor:pointer;
}

h2{
    text-align:center;
}

</style>

</head>

<body>

<div class="container">

<h2>Add Student</h2>

<form action="addStudent" method="post">

<input type="text" name="name" placeholder="Enter Name">

<input type="email" name="email" placeholder="Enter Email">

<input type="text" name="course" placeholder="Enter Course">

<button type="submit">Add Student</button>

<br>
<br>
<a href="viewStudents">
    <button>View Students</button>
</a>

</form>

</div>

</body>
</html>