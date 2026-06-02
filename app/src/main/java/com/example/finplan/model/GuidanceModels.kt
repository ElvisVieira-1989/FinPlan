package com.example.finplan.model

data class GuidanceSection(
    val title: String,
    val content: String
)

data class GuidanceChapter(
    val title: String,
    val sections: List<GuidanceSection>
)

object GuidanceContent {
    val introduction = """
        Bem-vindo(a) ao seu guia essencial para desmistificar o mundo das finanças! Se você já se sentiu perdido(a) ao ouvir termos como "inflação", "investimento" ou "crédito", este e-book foi feito para você. Nosso objetivo é simples: fornecer o conhecimento mínimo necessário para que você se sinta mais seguro(a) e confiante ao lidar com seu dinheiro, sem jargões complicados ou teorias maçantes.

        Navegar pelas finanças pessoais pode parecer um bicho de sete cabeças, mas garantimos que, com as informações certas e uma linguagem acessível, você descobrirá que é mais fácil do que imagina. Afinal, entender de dinheiro não é um privilégio de poucos, mas uma habilidade fundamental para todos que desejam ter uma vida mais tranquila e com menos preocupações.

        Ao longo dos próximos capítulos, vamos explorar desde o que é o dinheiro e como ele funciona, até como organizar seu orçamento, economizar, começar a investir e lidar com dívidas. Prepare-se para uma jornada de aprendizado que transformará sua relação com o dinheiro, abrindo portas para um futuro financeiro mais próspero e seguro. Vamos começar?
    """.trimIndent()

    val chapters = listOf(
        GuidanceChapter(
            title = "Capítulo 1: Compreendendo o Dinheiro",
            sections = listOf(
                GuidanceSection(
                    "1.1 O que é dinheiro?",
                    "Você já parou para pensar o que é dinheiro de verdade? Não é só um pedaço de papel ou um número na tela do seu celular. O dinheiro é, antes de tudo, uma ferramenta. Pense nele como um facilitador, algo que a gente usa para trocar por outras coisas que queremos ou precisamos.\n\nAntigamente, as pessoas trocavam produtos diretamente: um agricultor trocava milho por ovos de um criador, por exemplo. Isso se chamava escambo. Mas imagine a dificuldade: e se o criador de ovos não quisesse milho? Ou se o milho estragasse antes da troca? O dinheiro surgiu para resolver esses problemas, tornando as trocas muito mais fáceis e eficientes."
                ),
                GuidanceSection(
                    "1.2 Funções do dinheiro na sociedade",
                    "O dinheiro desempenha três funções principais:\n\n• Meio de Troca: Elimina a necessidade do escambo.\n• Unidade de Conta: Serve como uma régua para medir o valor das coisas.\n• Reserva de Valor: Permite que a gente guarde o poder de compra para o futuro."
                ),
                GuidanceSection(
                    "1.3 A história do dinheiro e suas evoluções",
                    "A evolução do dinheiro mostra uma busca constante por mais praticidade: do escambo às moedas de metal, das cédulas de papel ao dinheiro digital e Pix."
                )
            )
        ),
        GuidanceChapter(
            title = "Capítulo 2: Orçamento Pessoal",
            sections = listOf(
                GuidanceSection(
                    "2.1 Importância de um orçamento",
                    "Pense no orçamento como um mapa financeiro. Ele te ajuda a conhecer sua realidade, identificar vazamentos, alcançar objetivos, evitar dívidas e ter tranquilidade."
                ),
                GuidanceSection(
                    "2.2 Como criar um orçamento eficaz",
                    "1. Registre suas receitas.\n2. Liste suas despesas (Fixas e Variáveis).\n3. Analise seus gastos.\n4. Estabeleça metas (Regra 50-30-20).\n5. Acompanhe e ajuste regularmente."
                ),
                GuidanceSection(
                    "2.3 Ferramentas para controle financeiro",
                    "Use cadernos, planilhas, aplicativos (Mobills, Organizze) ou até o método dos envelopes para dinheiro físico."
                )
            )
        ),
        GuidanceChapter(
            title = "Capítulo 3: Economia e Poupança",
            sections = listOf(
                GuidanceSection(
                    "3.1 Conceitos básicos de economia",
                    "Entenda termos como Oferta e Demanda, Inflação (aumento de preços), Juros (preço do dinheiro) e PIB (saúde da economia)."
                ),
                GuidanceSection(
                    "3.2 A importância da poupança",
                    "Poupar é uma decisão consciente para garantir segurança em imprevistos, realizar sonhos, ter liberdade financeira e construir patrimônio."
                ),
                GuidanceSection(
                    "3.3 Estratégias para economizar dinheiro",
                    "Cozinhe mais em casa, faça listas de compras, pesquise preços e evite compras parceladas com juros."
                )
            )
        ),
        GuidanceChapter(
            title = "Capítulo 4: Investimentos Iniciais",
            sections = listOf(
                GuidanceSection(
                    "4.1 O que são investimentos?",
                    "Investir é fazer o dinheiro trabalhar para você. É aplicar hoje esperando que cresça no futuro, protegendo-se da inflação."
                ),
                GuidanceSection(
                    "4.2 Tipos de investimentos iniciais",
                    "• Poupança: Simples, mas baixo rendimento.\n• Tesouro Direto: Muito seguro (emprestar ao governo).\n• CDB: Emprestar ao banco com garantia do FGC.\n• LCI/LCA: Isentos de Imposto de Renda.\n• Fundos: Gestão profissional."
                ),
                GuidanceSection(
                    "4.3 Riscos e retornos dos investimentos",
                    "Quanto maior o potencial de retorno, maior o risco. A diversificação é a chave para gerenciar riscos."
                )
            )
        ),
        GuidanceChapter(
            title = "Capítulo 5: Crédito e Dívidas",
            sections = listOf(
                GuidanceSection(
                    "5.1 Entendendo o crédito",
                    "Crédito é uma ferramenta: cartão de crédito, empréstimos, financiamentos e o perigoso cheque especial."
                ),
                GuidanceSection(
                    "5.2 Como gerenciar dívidas de forma eficaz",
                    "Liste tudo, priorize as mais caras, negocie com credores e mantenha a disciplina."
                ),
                GuidanceSection(
                    "5.3 Evitando o endividamento",
                    "Tenha uma reserva de emergência, use o cartão com sabedoria e controle seus impulsos de compra."
                )
            )
        ),
        GuidanceChapter(
            title = "Capítulo 6: Planejamento Financeiro para o Futuro",
            sections = listOf(
                GuidanceSection(
                    "6.1 A importância do planejamento financeiro",
                    "É construir uma ponte para o futuro, alinhando recursos com sonhos e reduzindo o estresse."
                ),
                GuidanceSection(
                    "6.2 Metas financeiras e como alcançá-las",
                    "Use o método SMART: Específicas, Mensuráveis, Atingíveis, Relevantes e Temporizáveis."
                ),
                GuidanceSection(
                    "6.3 Preparação para imprevistos financeiros",
                    "Mantenha uma reserva de emergência (6 a 12 meses de despesas) e considere ter seguros."
                )
            )
        )
    )
}
