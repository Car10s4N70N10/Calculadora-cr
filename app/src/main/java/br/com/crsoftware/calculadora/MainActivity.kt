package br.com.crsoftware.calculadora

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

/**
 * Calculadora C.R Software — tela única com visor, teclado e rodapé Sobre.
 * Toda a conta fica no [Calculator]; aqui só ligamos os botões ao visor.
 */
class MainActivity : Activity() {

    private val calc = Calculator()

    private lateinit var txtExpressao: TextView
    private lateinit var txtVisor: TextView
    private lateinit var txtErro: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtExpressao = findViewById(R.id.txtExpressao)
        txtVisor = findViewById(R.id.txtVisor)
        txtErro = findViewById(R.id.txtErro)

        val botoesDigito = mapOf(
            R.id.btn0 to '0', R.id.btn1 to '1', R.id.btn2 to '2',
            R.id.btn3 to '3', R.id.btn4 to '4', R.id.btn5 to '5',
            R.id.btn6 to '6', R.id.btn7 to '7', R.id.btn8 to '8',
            R.id.btn9 to '9'
        )
        for ((id, digito) in botoesDigito) {
            findViewById<Button>(id).setOnClickListener { calc.digito(digito); atualizar() }
        }

        ligar(R.id.btnPonto) { calc.ponto() }
        ligar(R.id.btnSoma) { calc.operador(Calculator.Op.SOMA) }
        ligar(R.id.btnSubtrai) { calc.operador(Calculator.Op.SUBTRACAO) }
        ligar(R.id.btnMultiplica) { calc.operador(Calculator.Op.MULTIPLICACAO) }
        ligar(R.id.btnDivide) { calc.operador(Calculator.Op.DIVISAO) }
        ligar(R.id.btnPorcentagem) { calc.porcentagem() }
        ligar(R.id.btnTrocaSinal) { calc.trocarSinal() }
        ligar(R.id.btnApagar) { calc.apagarUltimo() }
        ligar(R.id.btnLimpar) { calc.limparTudo() }
        ligar(R.id.btnIgual) { calc.igual() }

        atualizar()

        // CR Ads oficial: banner de publicidade da C.R Software embaixo
        // do teclado, em faixa própria. Busca os anúncios ativos do
        // painel do site (sincronizacao.json); sem internet ou sem
        // anúncio, o banner some e a calculadora funciona normal.
        CrAds.iniciar(this)
    }

    private fun ligar(id: Int, acao: () -> Unit) {
        findViewById<Button>(id).setOnClickListener { acao(); atualizar() }
    }

    private fun atualizar() {
        txtExpressao.text = calc.expressao
        txtVisor.text = calc.visor
        val erro = calc.erro
        txtErro.text = erro ?: ""
        txtErro.visibility = if (erro != null) TextView.VISIBLE else TextView.GONE
    }
}
