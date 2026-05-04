const API = "http://localhost:8080";

// ESCOLHER TIPO
function mostrarLogin(tipo) {
const area = document.getElementById("area");

if (tipo === "paciente") {
area.innerHTML = `       <div class="form">         <h2>Entrar como Paciente</h2>         <input id="idPaciente" placeholder="ID do paciente">         <button onclick="verConsultas()">Entrar</button>       </div>
    `;
}

if (tipo === "psicologo") {
area.innerHTML = `       <div class="form">         <h2>Criar Consulta</h2>         <input id="pacienteId" placeholder="ID do paciente">         <input id="psicologoId" placeholder="ID do psicólogo">         <input id="data" type="datetime-local">         <button onclick="criarConsulta()">Criar</button>       </div>
    `;
}
}

// PACIENTE → VER CONSULTAS
async function verConsultas() {
const id = document.getElementById("idPaciente").value;

const res = await fetch(`${API}/consultas`);
const consultas = await res.json();

const filtradas = consultas.filter(c => c.paciente.id == id);

const area = document.getElementById("area");

area.innerHTML = "<h2>Suas Consultas</h2>";

filtradas.forEach(c => {
area.innerHTML += `       <div class="card-consulta">         <p>Psicólogo: ${c.psicologo.nome}</p>         <p>Data: ${c.data}</p>       </div>
    `;
});
}

// PSICÓLOGO → CRIAR CONSULTA
async function criarConsulta() {
const pacienteId = document.getElementById("pacienteId").value;
const psicologoId = document.getElementById("psicologoId").value;
const data = document.getElementById("data").value;

const res = await fetch(`${API}/consultas`, {
method: "POST",
headers: {
"Content-Type": "application/json"
},
body: JSON.stringify({
pacienteId,
psicologoId,
data
})
});

if (res.ok) {
alert("Consulta criada!");
} else {
alert("Erro ao criar consulta");
}
}
