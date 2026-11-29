// Seleccionar la base de datos
db = db.getSiblingDB("gimnasio");

// =====================================
// INSERTAR 4 SOCIOS
// =====================================

db.socios.insertMany([
    {
        carnet: "DB001",
        nombre: "Juan Perez",
        membresia: "BASICA"
    },
    {
        carnet: "DB002",
        nombre: "Maria Lopez",
        membresia: "PREMIUM"
    },
    {
        carnet: "DB003",
        nombre: "Carlos Vargas",
        membresia: "ESTUDIANTE"
    },
    {
        carnet: "DB004",
        nombre: "Ana Rodriguez",
        membresia: "CORPORATIVA"
    }
]);

// =====================================
// INSERTAR 5 CLASES GRUPALES
// =====================================

db.clases.insertMany([
    {
        nombre: "Yoga Matutino",
        tipo: "YOGA",
        instructor: "Carlos Ramirez",
        horario: "Lunes 8:00 AM",
        cupoMaximo: 20,
        duracionMinutos: 60,
        sociosInscritos: ["DB001"]
    },
    {
        nombre: "Spinning Intensivo",
        tipo: "SPINNING",
        instructor: "Pedro Ramirez",
        horario: "Martes 9:00 AM",
        cupoMaximo: 15,
        duracionMinutos: 45,
        sociosInscritos: ["DB002"]
    },
    {
        nombre: "Crossfit Avanzado",
        tipo: "CROSSFIT",
        instructor: "Maria Fernandez",
        horario: "Miercoles 10:00 AM",
        cupoMaximo: 12,
        duracionMinutos: 50,
        sociosInscritos: ["DB003"]
    },
    {
        nombre: "Yoga Nocturno",
        tipo: "YOGA",
        instructor: "Laura Mora",
        horario: "Jueves 6:00 PM",
        cupoMaximo: 10,
        duracionMinutos: 60,
        sociosInscritos: []
    },
    {
        nombre: "Spinning Principiantes",
        tipo: "SPINNING",
        instructor: "Andres Castro",
        horario: "Viernes 5:00 PM",
        cupoMaximo: 25,
        duracionMinutos: 45,
        sociosInscritos: []
    }
]);

print("Base de datos gimnasio preparada correctamente.");
print("Se insertaron 4 socios y 5 clases.");
