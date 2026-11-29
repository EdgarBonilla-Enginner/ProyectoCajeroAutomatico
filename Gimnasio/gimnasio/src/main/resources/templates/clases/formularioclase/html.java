
<!DOCTYPE html>
<html lang="es" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registrar Clase - UTC Fit</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            margin: 40px;
        }
        .contenedor {
            max-width: 550px;
            margin: auto;
            padding: 25px;
            background: white;
            border-radius: 10px;
        }
        input, select {
            width: 100%;
            padding: 10px;
            margin: 8px 0 18px;
            box-sizing: border-box;
        }
        button, a {
            padding: 10px 15px;
            background: #263b5a;
            color: white;
            border: none;
            text-decoration: none;
            border-radius: 5px;
            cursor: pointer;
        }
        .error {
            color: red;
            font-size: 13px;
        }
    </style>
</head>
<body>

<div class="contenedor">

    <h1>Registrar nueva clase</h1>

    <form th:action="@{/clases/guardar}"
          th:object="${clase}"
          method="post">

        <label>Nombre de la clase</label>
        <input type="text" th:field="*{nombre}" required>
        <div class="error"
             th:if="${#fields.hasErrors('nombre')}"
             th:errors="*{nombre}"></div>

        <label>Tipo de clase</label>
        <select th:field="*{tipo}" required>
            <option value="">Seleccione un tipo</option>
            <option value="YOGA">Yoga</option>
            <option value="SPINNING">Spinning</option>
            <option value="CROSSFIT">Crossfit</option>
        </select>

        <label>Instructor</label>
        <input type="text" th:field="*{instructor}" required>

        <label>Horario</label>
        <input type="text" th:field="*{horario}" required>

        <label>Cupo máximo</label>
        <input type="number" th:field="*{cupoMaximo}"
               min="1" max="30" required>

        <button type="submit">Guardar clase</button>

        <a th:href="@{/clases}">Volver</a>

    </form>

</div>

</body>
</html>
