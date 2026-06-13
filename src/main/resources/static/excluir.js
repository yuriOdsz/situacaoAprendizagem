
// Adicione um ouvinte de eventos aos botões de exclusão
document.querySelectorAll('.excluir').forEach(function(button) {
    button.addEventListener('click', function() {
        if (confirm('Confirma a exclusão?')) {

            const row = this.closest('tr'); // Obtém a linha atual da tabela

            const filmeId = this.dataset.filmeId;
            
            // Realize a chamada AJAX para excluir o recurso
            fetch(`/listarfilme/${filmeId}`, {
                method: 'DELETE',
                headers: {
                    'Content-Type': 'application/json'
                },
            })
            .then(response => {
                if (response.ok) {
                    // A exclusão foi bem-sucedida
                    console.log('Filme excluído com sucesso.');

                    row.remove();
                } else {
                    console.error('Erro ao excluir filme.');
                    window.alert('Erro ao excluir filme. Por favor, verifique se existem registros na tela Filmes&Atores.');
                }
            })
            .catch(error => {
                // Lidar com erros de rede ou outros erros
                console.error('Erro de rede:', error);
            });
        }
    });
});

