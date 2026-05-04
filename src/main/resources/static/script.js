fetch("http://localhost:8081/pacientes", {
  method: "POST",
  headers: {
    "Content-Type": "application/json"
  },
  body: JSON.stringify(paciente)
})
.then(res => {
  if (!res.ok) {
    return res.text().then(text => {
      throw new Error(text);
    });
  }
  return res.json();
})
function entrarPaciente() {
  document.getElementById("area-consulta").innerHTML = `
    <h3>Paciente</h3>
    <input placeholder="ID">
    <input placeholder="Email">
    <button>Entrar</button>
    <button>Marcar Consulta</button>
  `;
}

function entrarPsicologo() {
  document.getElementById("area-consulta").innerHTML = `
    <h3>Psicólogo</h3>
    <button>Criar Consulta</button>
    <button>Editar Consulta</button>
  `;
};