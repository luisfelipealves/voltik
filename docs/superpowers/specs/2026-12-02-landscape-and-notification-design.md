# Voltik: paisagem e retorno pela notificação

## Intenção
Permitir usar todo o Voltík com o telefone na horizontal, preservando a estética minimalista e a música em andamento. Um toque no cartão de mídia deve trazer o app ao primeiro plano na tela "Tocando agora".

## Escopo
- A rotação do aparelho alterna automaticamente entre retrato e paisagem. Nenhuma tela fica bloqueada em uma orientação.
- Biblioteca: cabeçalho, busca e abas continuam acessíveis; a grade aproveita a largura, com mais colunas. As listas de artistas e resultados mantêm leitura confortável.
- Artista: álbuns em grade ou lista adequada à largura. Álbum: capa e informações de um lado, faixas do outro. Configurações: pastas e opções em áreas legíveis, com rolagem quando faltar altura.
- Player em paisagem: visualização ampla à esquerda e título, progresso e controles à direita; o seletor de visualização e a navegação ficam acessíveis. Após cinco segundos tocando, os controles saem da tela; um toque na visualização os restaura imediatamente. Em pausa ou com acessibilidade por exploração de toque, ficam visíveis.
- Tocar na notificação de mídia abre a instância existente do Voltík quando possível e mostra "Tocando agora" para a faixa atual. Num início a frio sem faixa, abre a biblioteca. Não reinicia a música nem refaz o scan.
- Ao girar, preservar aba, busca, álbum ou artista selecionado, posição da faixa e preset ativo. O serviço de mídia continua responsável pela reprodução.

## Limites e critérios
Usar Compose e Media3 existentes. Não mudar o agrupamento, a biblioteca cacheada, o visual da órbita ou o formato de importação .milk. Evitar elementos cortados em telefones com altura reduzida, barras do sistema e fontes ampliadas; permitir rolagem em painéis com conteúdo maior que a tela. Testar retrato e paisagem, rotação durante playback, toque na notificação com app em segundo plano e após processo recriado.

## Abordagens
1. **Adaptável (escolhida):** componentes Compose reordenam conteúdo conforme largura e altura; melhora o uso da tela mantendo uma navegação comum.
2. **Ampliada:** conservar as colunas verticais e só aumentar grades e espaços; é mais simples, mas deixa o player e detalhes de álbum desproporcionais.

## Decisões de implementação a cargo do desenvolvimento
Escolher breakpoints por espaço disponível, não só pela orientação; preservar estado de navegação via estado salvo e receber o intent da sessão de mídia pela Activity. Quando não houver faixa, retornar à biblioteca sem iniciar reprodução.
