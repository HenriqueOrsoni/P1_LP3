const form = document.getElementById('funcionarioForm');
const lista = document.getElementById('listaFuncionarios');
const cepInput = document.getElementById('cep');

// --- EVENTOS ---

// Busca de CEP automática ao sair do campo
cepInput.addEventListener('blur', async () => {
    const cep = cepInput.value.replace(/\D/g, '');
    if (cep.length !== 8) return;

    try {
        const response = await fetch(`https://viacep.com.br/ws/${cep}/json/`);
        const data = await response.json();
        
        if (data.erro) {
            alert('CEP não encontrado');
            return;
        }

        document.getElementById('logradouro').value = data.logradouro;
        document.getElementById('bairro').value = data.bairro;
        document.getElementById('cidade').value = data.localidade;
        document.getElementById('estado').value = data.uf;
    } catch (e) {
        console.error('Erro ao buscar CEP', e);
    }
});

// Envio do formulário
form.addEventListener('submit', async (e) => {
    e.preventDefault();

    const cpf = document.getElementById('cpf').value;
    
    // Validação de CPF via API Java
    const cpfCheck = await fetch(`/api/cpf/validar?cpf=${cpf}`);
    const { valido } = await cpfCheck.json();

    if (!valido) {
        alert('❌ CPF Inválido! Verifique os números.');
        return;
    }

    const funcionario = {
        nome: document.getElementById('nome').value,
        cpf: cpf,
        cep: document.getElementById('cep').value,
        logradouro: document.getElementById('logradouro').value,
        bairro: document.getElementById('bairro').value,
        cidade: document.getElementById('cidade').value,
        estado: document.getElementById('estado').value
    };

    try {
        const response = await fetch('/api/funcionarios', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(funcionario)
        });

        if (response.ok) {
            form.reset();
            carregarFuncionarios();
        }
    } catch (e) {
        console.error('Erro ao salvar', e);
    }
});

// --- FUNÇÕES ---

async function carregarFuncionarios() {
    try {
        const response = await fetch('/api/funcionarios');
        const funcionarios = await response.json();

        lista.innerHTML = funcionarios.map(f => `
            <div class="funcionario-card">
                <img src="${f.avatarUrl}" alt="Avatar" class="avatar">
                <div class="info">
                    <h3>${f.nome}</h3>
                    <p><strong>CPF:</strong> ${f.cpf}</p>
                    <p>📍 ${f.logradouro}, ${f.bairro}</p>
                    <p>${f.cidade} - ${f.estado}</p>
                </div>
                <button onclick="deletarFuncionario(${f.id})" class="btn-delete">🗑️</button>
            </div>
        `).join('');
    } catch (e) {
        console.error('Erro ao carregar', e);
    }
}

async function deletarFuncionario(id) {
    if (!confirm('Deseja excluir este colaborador?')) return;
    
    await fetch(`/api/funcionarios?id=${id}`, { method: 'DELETE' });
    carregarFuncionarios();
}

// Inicialização
carregarFuncionarios();
