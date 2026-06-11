package com.example.data.model

object GuidelinesData {
    val items: List<Recommendation> = listOf(
        Recommendation(
            id = "human_in_the_loop",
            title = "Centralidade no Ser Humano (Human-in-the-Loop)",
            target = TargetAudience.AMBOS,
            level = EducationLevel.TODOS,
            axis = StudyAxis.ETICA_LEGAL,
            summary = "A IA deve servir como recurso complementar de suporte, salvaguardando a autonomia pedagógica de professores e o desenvolvimento cognitivo de alunos.",
            fullText = "O uso da IA na SEED/PR atende ao princípio da centralidade no ser humano. Sob nenhuma hipótese a tecnologia substituirá a agência, a mediação e o julgamento humano significativo. Recomenda-se o modelo 'Human-in-the-Loop' (supervisão humana obrigatória) para decisões de alto impacto, como avaliações, atividades e indicações de uso, e 'Human-on-the-Loop' para monitoramento contínuo em tarefas cotidianas de menor risco.",
            legalBasis = "Plano Estratégico de Uso de IA da SEED/PR (Resolução nº 2.062/2025), Consenso de Beijing sobre IA e Educação (UNESCO, 2019).",
            actionTips = listOf(
                "Revise criticamente todo conteúdo gerado por IA antes de utilizá-lo.",
                "Não delegue à IA a tomada de decisão final sobre notas ou avaliações de estudantes.",
                "Mantenha o diálogo e a mediação presencial como o pilar da aprendizagem."
            )
        ),
        Recommendation(
            id = "dados_e_privacidade",
            title = "Privacidade e Proteção de Dados (LGPD)",
            target = TargetAudience.AMBOS,
            level = EducationLevel.TODOS,
            axis = StudyAxis.ETICA_LEGAL,
            summary = "Proibição estrita de coletar, registrar ou compartilhar dados pessoais identificáveis de estudantes em ferramentas públicas de IA.",
            fullText = "A proteção de dados pessoais e de dados sensíveis na rede de ensino é um direito fundamental. Toda coleta e armazenamento de dados devem respeitar o princípio do melhor interesse do menor e a autodeterminação informativa. É expressamente vedado inserir fotos, nomes, documentos ou gravações de voz de estudantes em plataformas de IA generativa de uso público e não homologadas pela SEED/PR.",
            legalBasis = "Lei Geral de Proteção de Dados (Lei nº 13.709/2018), Estatuto da Criança e do Adolescente (ECA).",
            actionTips = listOf(
                "NUNCA coloque nomes completos, CPFs ou fotos de alunos nos prompts da IA.",
                "Utilize preferencialmente contas e plataformas institucionais homologadas pela SEED.",
                "Adote o princípio da minimização de dados (compartilhe apenas o estritamente necessário)."
            ),
            isCriticalWarning = true
        ),
        Recommendation(
            id = "eca_digital_profiling",
            title = "ECA Digital e Proibição de Perfilamento",
            target = TargetAudience.AMBOS,
            level = EducationLevel.TODOS,
            axis = StudyAxis.ETICA_LEGAL,
            summary = "Garantia de privacidade por padrão (privacy by default) e proibição de monitoramento escolar para fins comerciais.",
            fullText = "A Lei nº 15.211/2025 estabelece o Marco do ECA Digital no Paraná. Ele exige explicitamente a adoção da privacidade por padrão em todos os ambientes tecnológicos de ensino e proíbe severamente o prefilamento de crianças e adolescentes para fins publicitários e comerciais. Soluções tecnológicas nas escolas devem priorizar o bem-estar e o desenvolvimento seguro do menor.",
            legalBasis = "ECA Digital (Lei nº 15.211/2025), Diretrizes Éticas do MEC (2026b).",
            actionTips = listOf(
                "Verifique se as permissões de privacidade das ferramentas digitais estão no nível mais alto.",
                "Denuncie plataformas que exibem anúncios personalizados ou induzem compras com base em buscas dos alunos.",
                "Evite ferramentas escolares externas que exijam contas de redes sociais pessoais."
            ),
            isCriticalWarning = true
        ),
        Recommendation(
            id = "soberania_digital",
            title = "Soberania Digital e Autonomia do Estado",
            target = TargetAudience.GESTOR,
            level = EducationLevel.TODOS,
            axis = StudyAxis.ETICA_LEGAL,
            summary = "A importância de deter o controle lógico de infraestruturas, fluxos de dados e algoritmos sob jurisdição brasileira.",
            fullText = "Soberania digital é a capacidade do Estado de governar suas próprias infraestruturas de rede e evitar o neocolonialismo digital, no qual dados brutos são fornecidos gratuitamente e devolvidos como serviços proprietários e opacos de IA. A SEED/PR orienta a priorização da Nuvem de Governo e o desenvolvimento de modelos locais auditáveis para proteção do território informacional público.",
            legalBasis = "Marco Civil da Internet (Lei nº 12.965/2014), Portaria MGI nº 3.485/2026 (Governo Federal).",
            actionTips = listOf(
                "Armazene dados públicos de gestão em servidores em território nacional.",
                "Priorize parcerias de IA que deem garantias contratuais de residência de dados no Brasil.",
                "Incentive o uso de softwares e modelos generativos abertos e auditáveis."
            )
        ),
        Recommendation(
            id = "auditoria_mitigacao_vieses",
            title = "Mitigação de Vieses Algorítmicos",
            target = TargetAudience.GESTOR,
            level = EducationLevel.TODOS,
            axis = StudyAxis.ETICA_LEGAL,
            summary = "Acompanhamento rigoroso para prevenir preconceitos de classe, gênero e raça reproduzidos por inteligência artificial.",
            fullText = "Os algoritmos de IA são alimentados por dados históricos da internet, o que frequentemente resulta na reprodução de vieses corporativos, racistas ou geográficos do Norte Global. É necessária avaliação constante de impacto algorítmico (AIA) e auditorias nos sistemas automotivos para assegurar que ferramentas adaptativas não perpetuem exclusões ou discriminações na rede de ensino.",
            legalBasis = "Consenso de Pequim (UNESCO), Referencial de IA na Educação do MEC (Brasil, 2026a).",
            actionTips = listOf(
                "Questione o comportamento e as classificações automáticas das ferramentas escolares.",
                "Incentive análises críticas com professores sobre a falta de diversidade nas respostas geradas.",
                "Exija documentos de explicabilidade e transparência das empresas fornecedoras."
            )
        ),
        Recommendation(
            id = "apoio_planejamento_docente",
            title = "AIA como Apoio ao Planejamento do Professor",
            target = TargetAudience.PROFESSOR,
            level = EducationLevel.TODOS,
            axis = StudyAxis.LETRAMENTO_DIGITAL,
            summary = "Otimize tarefas burocráticas digitais, gere materiais instrucionais e adapte conteúdos curriculares com auxílio da IA.",
            fullText = "O uso de IA Generativa auxilia professores em tarefas de preparação pedagógica altamente demandantes, como formatação de planos de aula, elaboração de questionários temáticos, criação de cenários de role-play e roteirização didática. O professor pode orientar o sistema de IA fornecendo diretrizes da SEED/PR ou a BNCC como contexto prioritário.",
            legalBasis = "Resolução CNE/CEB nº 02/2025 (Educação Midiática e Digital).",
            actionTips = listOf(
                "Use Engenharia de Prompts enviando textos da BNCC para orientar a geração de exercícios.",
                "Crie versões alternativas de textos com linguagens simplificadas para estudantes com necessidades especiais.",
                "Sempre fatie as tarefas: peça para a IA rascunhar pequenas seções, adicionando seu toque humano."
            )
        ),
        Recommendation(
            id = "fluencia_e_redacao_pr",
            title = "Uso de Plataformas Institucionais (Matific, Redação PR)",
            target = TargetAudience.PROFESSOR,
            level = EducationLevel.TODOS,
            axis = StudyAxis.LETRAMENTO_COMPUTACIONAL,
            summary = "Aproveite diagnósticos adaptativos rápidos em larga escala enquanto atua como assistente e curador de feedbacks.",
            fullText = "A SEED/PR disponibiliza plataformas com IA embarcada, tais como Redação Paraná, Inglês Paraná, Fluência Paraná e Matific. Essas ferramentas de Processamento de Linguagem Natural e algoritmos cognitivos proporcionam correções rápidas com gradação de níveis e cálculos de PLCM (Palavras Lidas Corretamente por Minuto). A IA atua na pré-análise, liberando o professor para aplicar intervenções pedagógicas direcionadas aos alunos fragilizados.",
            legalBasis = "Diretrizes e Ações Estratégicas para Inovação Pedagógica da SEED/PR.",
            actionTips = listOf(
                "Acompanhe os dashboards de fluência de leitura para agrupar estudantes em níveis de apoio.",
                "Explore as rubricas do modelo Enem na redação com pré-correção algorítmica.",
                "Combine as devolutivas automatizadas com orientações humanas afetuosas e contextualizadas."
            )
        ),
        Recommendation(
            id = "evitar_esvaziamento_cognitivo_docente",
            title = "Evitar a Descarga Cognitiva do Professor",
            target = TargetAudience.PROFESSOR,
            level = EducationLevel.TODOS,
            axis = StudyAxis.LETRAMENTO_DIGITAL,
            summary = "A IA nunca deve substituir o julgamento moral, afetivo e pedagógico que constitui o cerne do ofício docente.",
            fullText = "O esgotamento ou descarga cognitiva ocorre ao utilizar a IA como um atalho permanente para fugir da reflexão pedagógica e do julgamento profissional técnico. A sensibilidade afetiva das interações e a análise do contexto do aluno são exclusivas do ser humano. Para combater esse risco, recomenda-se usar a IA para fomentar fricção cognitiva (desafiar ideias) em vez de apenas endossar respostas automáticas.",
            legalBasis = "Recomendação sobre a Ética da IA (UNESCO, 2022).",
            actionTips = listOf(
                "Divergência Crítica: Peça para a IA propor 3 contra-argumentos a uma estratégia de aula proposta por você.",
                "Mantenha de forma intencional o balanceamento entre ferramentas digitais dinâmicas e planejamento analógico.",
                "Busque ampliar frequentemente seu repertório cultural e pedagógico autonomamente."
            )
        ),
        Recommendation(
            id = "proibicao_detetores_plagio",
            title = "Inutilidade de Detetores de Plágio de IA",
            target = TargetAudience.PROFESSOR,
            level = EducationLevel.TODOS,
            axis = StudyAxis.LETRAMENTO_DIGITAL,
            summary = "Ferramentas automáticas de detecção de escrita por IA são imprecisas, geram falsos positivos e prejudicam o julgamento justo.",
            fullText = "Investigações técnicas provam que algoritmos projetados para identificar fraudes de autoria textual por IA falham cronicamente, interpretando frequentemente textos legítimos escritos por humanos nobres como gerados por robôs. A SEED proíbe e desencoraja o uso de ferramentas de detecção de plágio robótico para aplicar sanções aos alunos.",
            legalBasis = "Diretrizes sobre Caminhos Curriculares em IA do MEC (2026b).",
            actionTips = listOf(
                "Não dependa de softwares para rotular se trabalhos escolares foram ou não gerados por máquina.",
                "Crie acordos pedagógicos claros e transparentes de cooperação ética com a tecnologia.",
                "Avalie a entrega pedindo que o aluno anexe o histórico dos prompts utilizados na sua pesquisa."
            ),
            isCriticalWarning = true
        ),
        Recommendation(
            id = "regulacao_precoce_infantil",
            title = "Educação Infantil (0-5 anos): Foco Desplugado",
            target = TargetAudience.AMBOS,
            level = EducationLevel.INFANTIL,
            axis = StudyAxis.LETRAMENTO_COMPUTACIONAL,
            summary = "De acordo com diretrizes globais, o uso de IA generativa deve ser estritamente evitado nesta faixa etária.",
            fullText = "Pesquisas de desenvolvimento psicomotor e cognitivo apontam restrições rígidas para telas nos primeiros anos de vida. A Educação Infantil deve focar em experiências lúdicas integradas e analógicas de reconhecimento de padrões, de causa e efeito, e de motricidade. A única exceção de uso é para suporte à acessibilidade ou comunicação assistiva de crianças de inclusão.",
            legalBasis = "Recomendações da UNESCO e Diretriz do MEC (2026a).",
            actionTips = listOf(
                "Dedique o tempo pedagógico a blocos de encaixar, desenho manual livre e artes plásticas.",
                "Use brincadeiras rítmicas com músicas para trabalhar conceitos computacionais prévios analógicos.",
                "Evite projetores ou celulares de forma contínua em salas de berçário ou pré-escola."
            ),
            isCriticalWarning = true
        ),
        Recommendation(
            id = "ensino_fundamental_mediado",
            title = "Ensino Fundamental (6-14 anos): Uso Mediado e Idade de Lançamento",
            target = TargetAudience.AMBOS,
            level = EducationLevel.FUNDAMENTAL_FINAIS,
            axis = StudyAxis.LETRAMENTO_COMPUTACIONAL,
            summary = "Permissão progressiva apenas sob mediação pedagógica estrita. Ferramentas autônomas recomendadas a partir dos 13 anos.",
            fullText = "O Ensino Fundamental requer a integração progressiva do letramento tecnológico, mas salvaguardando a maturação cognitiva básica do aluno. A UNESCO define o patamar de 13 anos como idade mínima sugerida para manuseio autônomo e responsável de plataformas de linguagem (LLMs). Atividades com tecnologias de IA devem ser orientadas e monitoradas integralmente pelos educadores.",
            legalBasis = "Guia para a IA Generativa na Educação (UNESCO, 2024a).",
            actionTips = listOf(
                "Atividades sob supervisão estrita e uso lúdico desplugado para turmas mais jovens.",
                "A partir dos 13 anos, incentive pesquisas mediadas com plataformas aprovadas para responder a dúvidas específicas.",
                "Foque em letramento midiático para ensinar os alunos a diferenciar notícias reais de simulações."
            )
        ),
        Recommendation(
            id = "ensino_medio_autonomo",
            title = "Ensino Médio: Letramento Crítico e Autoria Assistida",
            target = TargetAudience.AMBOS,
            level = EducationLevel.MEDIO,
            axis = StudyAxis.LETRAMENTO_COMPUTACIONAL,
            summary = "Estudantes liberados para uso autônomo, mediado pela criticidade e transparência obrigatória.",
            fullText = "No Ensino Médio, o estudante possui capacidade para investigar dilemas sociais complexos gerados pela tecnologia e aprofundar competências em programação lógica de IA. A agência ativa é incentivada, orientando-os a atuar no desenvolvimento, curadoria e supervisão ética de modelos generativos, preservando a autoria humana.",
            legalBasis = "Marco de Competências em IA para Estudantes (UNESCO, 2025a).",
            actionTips = listOf(
                "Integre discussões éticas e econômicas sobre o futuro do emprego e automação fabril.",
                "Promova oficinas práticas de refinamento de comandos (Engenharia de Prompts).",
                "Torne obrigatória a Declaração de Uso de IA nos projetos escolares autorais."
            )
        ),
        Recommendation(
            id = "declaracao_uso_autor",
            title = "Declaração Obrigatória de Uso de IA",
            target = TargetAudience.AMBOS,
            level = EducationLevel.TODOS,
            axis = StudyAxis.ETICA_LEGAL,
            summary = "A honestidade intelectual e transparência exigem declarar formalmente o suporte de IAs nas produções oficiais e escolares.",
            fullText = "A inteligência artificial não possui agência autoral nem responsabilidade jurídica, atuando apenas como consultora ou copiloto textual. Materiais formativos elaborados por professores ou tarefas escolares submetidas por estudantes que contaram com suporte de ferramentas de IAG devem conter em rodapé a Declaração de Uso de IA detalhando de que maneira e em que plataformas a cooperação foi estabelecida.",
            legalBasis = "Regulamento de Direitos Autorais e Recomendações Técnicas do MEC (Brasil, 2026b).",
            actionTips = listOf(
                "Utilize os modelos pré-definidos de declaração obrigatória de uso de IA generativa.",
                "Descreva objetivamente o papel da tecnologia no trabalho (ex: suporte à síntese e revisão gramatical).",
                "Valide e assuma total responsabilidade intelectual pelos fatos descritos no material final."
            )
        ),
        Recommendation(
            id = "estudante_seguranca_dados",
            title = "Estudante e Segurança de Contas Educacionais",
            target = TargetAudience.ESTUDANTE,
            level = EducationLevel.TODOS,
            axis = StudyAxis.ETICA_LEGAL,
            summary = "Use as credenciais fornecidas pela SEED para interagir com o Gemini e NotebookLM de forma segura e livre de anúncios.",
            fullText = "As ferramentas públicas de inteligência artificial monitoram conversas para criar perfis comportamentais que alimentam publicidades e produtos comerciais incômodos. As plataformas disponibilizadas pela SEED/PR através de licenças institucionais possuem camadas adicionais de isolamento de rede que impossibilitam a monetização ou perfilamento invasivo dos estudantes.",
            legalBasis = "Marco do ECA Digital e LGPD na Escola.",
            actionTips = listOf(
                "Dê preferência absoluta às ferramentas associadas à sua conta de e-mail '@escola.pr.gov.br'.",
                "Selecione as opções de privacidade mais altas ao testar softwares recomendados pela internet.",
                "Não faça login em sites obscuros usando senhas escolares críticas."
            )
        ),
        Recommendation(
            id = "cyberbullying_deepfakes",
            title = "Uso Ético: Omissão de Deepfakes e Cyberbullying",
            target = TargetAudience.ESTUDANTE,
            level = EducationLevel.TODOS,
            axis = StudyAxis.ETICA_LEGAL,
            summary = "Manipular imagens ou clonar vozes de colegas ou docentes gera sanções disciplinares graves e persecuções legais rígidas.",
            fullText = "A manipulação sintética de materiais visuais ou sonoros (Deepfakes), bem como a difamação digital, são ataques diretos à integridade psicológica humana. O uso de geradores de imagem ou voz por IA para difamar, humilhar, expor ou cometer cyberbullying contra membros da comunidade escolar é proibido pelas diretrizes da SEED/PR e configura atos infracionais de alta periculosidade civil.",
            legalBasis = "ECA Digital (Lei nº 15.211/2025) e Regulamentos Disciplinares das Escolas.",
            actionTips = listOf(
                "Proteja suas fotos de perfil e evite divulgá-las publicamente em geradores de avatares duvidosos.",
                "Ajude a coibir grupos de mensagens onde mídias falsas alteradas de alunos ou professores circulam.",
                "Informe imediatamente à equipe pedagógica ou direção escolar se presenciar edições nocivas."
            ),
            isCriticalWarning = true
        ),
        Recommendation(
            id = "esvaziamento_cognitivo_estudante",
            title = "A IA como Parceira de Estudos, Não de Preguiça",
            target = TargetAudience.ESTUDANTE,
            level = EducationLevel.TODOS,
            axis = StudyAxis.LETRAMENTO_DIGITAL,
            summary = "Usar IA para delegar a escrita de textos, trabalhos e pesquisas anula as chances de treinar o raciocínio cognitivo crítico.",
            fullText = "A atividade cognitiva estruturante constitui-se na fricção do raciocínio próprio ao ler, escrever e analisar temas difíceis. Ao copiar e colar resumos produzidos pela IA sem passar pelo esforço intelectual deliberado, os estudantes enfraquecem as faculdades de memória, análise, e escrita criativa duradoura. A IA generativa deve ser encarada sob função de mentora de estudos particular, não substituta de tarefas cognitivas.",
            legalBasis = "Diretrizes sobre Inovação Pedagógica na Era Digital.",
            actionTips = listOf(
                "Leia de forma integral os livros e matérias recomendados antes de iniciar perguntas no chat robótico.",
                "Use a IA para explicar trechos específicos, traduzir vocábulos ou criar desafios de memorização.",
                "Sempre redija as conclusões de seus trabalhos com suas próprias redações e palavras reflexivas."
            )
        ),
        Recommendation(
            id = "equilibrio_analogico",
            title = "Importância do Repertório Analógico e Desplugado",
            target = TargetAudience.ESTUDANTE,
            level = EducationLevel.TODOS,
            axis = StudyAxis.LETRAMENTO_DIGITAL,
            summary = "Crie vivências físicas estimulantes. Quanto maior for o seu vocabulário real de leitura física, mais rica será sua escrita e comandos na IA.",
            fullText = "Contraintuitivamente, o maior diferencial no profissional da era das máquinas é a amplitude e requinte de seu repertório cultural analógico acumulado. Praticar escrita cursiva manual, tocar instrumentos com dedilhamento, praticar jogos esportivos e ler livros clássicos constituem caminhos ricos de neuroplasticidade. Comandos e prompts de alto nível demandam ricas habilidades linguísticas que se consolidam longe das telas de celulares.",
            legalBasis = "CNE/CEB nº 02 - Diretrizes de Atividades Saudáveis em Educação Midiática.",
            actionTips = listOf(
                "Defina limites rigorosos de tempo útil diante das redes para poupar a saúde de seus olhos.",
                "Estude mesclando anotações manuais em cadernos físicos, o que estimula a retenção de conceitos.",
                "Participe de discussões face a face, ensaios de teatro organizados na escola e práticas culturais esportivas."
            )
        ),
        Recommendation(
            id = "pegada_ecologica_ia",
            title = "Sustentabilidade: A Pegada Ecológica Oculta da IA",
            target = TargetAudience.ESTUDANTE,
            level = EducationLevel.TODOS,
            axis = StudyAxis.IMPACTOS_SOCIAIS,
            summary = "Cada prompt processado por modelos de linguagem exige o aquecimento de servidores que bebem água e geram carbono.",
            fullText = "A IA depende de imensos parques computacionais (datacenter) de processamento ininterrupto de alta intensidade. Suas máquinas consomem megawatt/horas colossais de eletricidade e necessitam de milhões de litros de água doce purificada para o arrefecimento térmico dos sistemas operacionais. Usar a IA de modo excessivamente trivial ou redundante gera poluição real no meio ambiente.",
            legalBasis = "Desenvolvimento Sustentável / ODS 12 (Consumo e Produção Responsáveis).",
            actionTips = listOf(
                "Seja econômico e estratégico nos comandos enviados para evitar repetições desnecessárias.",
                "Guarde os melhores chats em PDF para consultas posteriores sem precisar reprocessar as respostas no chat.",
                "Desligue os computadores escolares e carregadores de celular após encerrar as tarefas."
            )
        ),
        Recommendation(
            id = "futuro_trabalho_automacao",
            title = "Impacto no Futuro do Trabalho e do Emprego",
            target = TargetAudience.ESTUDANTE,
            level = EducationLevel.TODOS,
            axis = StudyAxis.IMPACTOS_SOCIAIS,
            summary = "Desenvolva inteligência emocional e liderança para atuar nas chamadas equipes mistas de trabalho compostas de homens e robôs.",
            fullText = "A automatização algorítmica redefine o perfil profissional contemporâneo, assumindo tarefas burocráticas básicas de contabilidade, advocacia ou digitação técnica simples. O profissional sob excelência requer excelência em frentes onde a máquina é incompetente: escuta empática, negociação de conflitos sociais, liderança, design conceitual criativo e curadoria crítica humana.",
            legalBasis = "Competências para o Século XXI (OCDE, 2025).",
            actionTips = listOf(
                "Prepare-se para o modelo híbrido de trabalho, dominando a curadoria crítica sobre resultados robóticos.",
                "Priorize o desenvolvimento de habilidades socioemocionais (comunicação, inteligência relacional).",
                "Trabalhe em tarefas desafiadoras inovadoras em grupo, coordenando as ações e organizando os papéis."
            )
        ),
        Recommendation(
            id = "propriedade_intelectual_treino",
            title = "Propriedade Intelectual e Treinamento de Modelos",
            target = TargetAudience.ESTUDANTE,
            level = EducationLevel.TODOS,
            axis = StudyAxis.IMPACTOS_SOCIAIS,
            summary = "A reflexão sobre robôs que se apropriam gratuitamente de obras de artistas e programadores para fins lucrativos.",
            fullText = "Sistemas generativos de imagens ou de código são comumente montados à custa de varreduras na internet que indexam produções autorais de pintores, poetas, artesãos e desenvolvedores sem compensação pecuniária ou creditação ética. Discutir os direitos de proteção intelectual das profissões artísticas e a importância do consentimento autoral é fundamental para a cidadania na engenharia educacional.",
            legalBasis = "Proposta de Regulação de IA (PL 2.338/2023 - Senado Federal).",
            actionTips = listOf(
                "Declare transparência ética completa de onde a IA geradora de imagens baseou-se.",
                "Apoie produções manuais de criadores locais, reconhecendo o valor da agência inteiramente humana.",
                "Participe de reflexões em salas de história e artes sobre os limites comerciais impostos aos artistas pelas corporações."
            )
        ),
        Recommendation(
            id = "engenharia_prompts_cognitiva",
            title = "Engenharia de Prompts como Comunicação Técnica",
            target = TargetAudience.ESTUDANTE,
            level = EducationLevel.TODOS,
            axis = StudyAxis.LETRAMENTO_DIGITAL,
            summary = "Aprenda a moldar instruções de forma estruturada, guiando a IA por meio de clareza, contexto e lógica.",
            fullText = "Formulações vagas geram respostas vazias e inconsistentes. A engenharia de prompts consiste na habilidade cognitiva de expressar intenções técnicas sob alto grau de precisão. Ela treina no estudante a aptidão de decompor um dilema central de problemas em diretrizes curtas, aplicando noções complexas de lógica matemática, linguística, gramática e análise de contextos.",
            legalBasis = "Letramento e Alfabetização na Era da IA (UNESCO).",
            actionTips = listOf(
                "Use estruturas lógicas nos comandos: Persona + Contexto + Regras de Restrição + Formato de Saída.",
                "Submeta pequenos blocos de texto por vez e guie a IA gradualmente no refinamento das instruções.",
                "Aprenda comandos especiais aplicados para debugar e auditar equívocos computacionais no chat."
            )
        ),
        Recommendation(
            id = "direito_explicabilidade",
            title = "Direito à Explicabilidade: Contra a Caixa-Preta",
            target = TargetAudience.ESTUDANTE,
            level = EducationLevel.TODOS,
            axis = StudyAxis.LETRAMENTO_COMPUTACIONAL,
            summary = "Todo estudante tem o direito jurídico de compreender as razões pelas quais uma decisão automática foi adotada.",
            fullText = "Os sistemas que funcionam sob redes neurais profundas ocultam o seu raciocínio, operando como caixas-pretas inacessíveis cujo veredicto automatizado costuma ser abraçado cegamente como verdade imutável. Letramento ético exige formar cidadãos que saibam questionar e exigir provas de como uma máquina traçou certa avaliação ou classificação.",
            legalBasis = "Artigo 20 da LGPD (Revisão de Decisões Automatizadas), União Europeia (AI Act).",
            actionTips = listOf(
                "Sempre pergunte à IA em quais argumentos ou bases textuais ela apoiou-se para responder.",
                "Não aceite resultados de correção automáticos injustos em plataformas de estudo sem contestar com os professores.",
                "Use a reflexão de probabilidade interna para desmistificar a falsa inteligência mágica das máquinas."
            )
        )
    )
}
