
<!DOCTYPE html>
<html lang="es" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Clases - UTC Fit</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
            background: #f4f6f9;
        }
        h1 {
            color: #263b5a;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
        }
        th, td {
            padding: 12px;
            border: 1px solid #ddd;
            text-align: left;
        }
        th {
            background: #263b5a;
            color: white;
        }
        a {
            display: inline-block;
            margin: 15px 0;
            padding: 10px 15px;
            background: #263b5a;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
    </style>
</head>
<body>

    <h1>UTC Fit - Clases Grupales</h1>

    <a th:href="@{/clases/nueva}">Registrar nueva clase</a>

    <table>
        <thead>
            <tr>
                <th>Nombre</th>
                <th>Tipo</th>
                <th>Instructor</th>
                <th>Horario</th>
                <th>Duración</th>
                <th>Cupo máximo</th>
                <th>Inscritos</th>
            </tr>
        </thead>

        <tbody>
            <tr th:each="clase : ${clases}">
                <td th:text="${clase.nombre}"></td>
                <td th:text="${clase.tipo}"></td>
                <td th:text="${clase.instructor}"></td>
                <td th:text="${clase.horario}"></td>
                <td th:text="${clase.duracionMinutos} + ' minutos'"></td>
                <td th:text="${clase.cupoMaximo}"></td>
                <td th:text="${clase.sociosInscritos.size()}"></td>
            </tr>
        </tbody>
    </table>

</body>
</html>
