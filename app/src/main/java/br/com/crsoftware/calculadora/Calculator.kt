package br.com.crsoftware.calculadora

import java.math.BigDecimal
import java.math.MathContext

/**
 * Motor da calculadora — lógica pura, sem nada de Android.
 * Funciona por sequência digitada (como a calculadora simples do celular):
 * ao apertar um operador, a conta anterior já é resolvida na hora.
 * Ex.: 2 + 3 × 4 = 20 (resolve 2+3=5 e depois 5×4=20).
 * Divisão por zero não trava: devolve erro legível.
 */
class Calculator {

    enum class Op(val simbolo: String) {
        SOMA("+"), SUBTRACAO("−"), MULTIPLICACAO("×"), DIVISAO("÷")
    }

    var visor: String = "0"
        private set

    /** Conta digitada até agora, para mostrar em cima do resultado. */
    var expressao: String = ""
        private set

    var erro: String? = null
        private set

    private var acumulado: BigDecimal? = null
    private var operadorPendente: Op? = null
    private var digitandoNumero = false
    private var temPonto = false

    fun digito(d: Char) {
        if (erro != null) limparTudo()
        if (!digitandoNumero) {
            visor = ""
            temPonto = false
            digitandoNumero = true
        }
        if (visor.replace("-", "").length >= 12) return
        if (visor == "0") visor = ""
        visor += d
        atualizarExpressao()
    }

    fun ponto() {
        if (erro != null) limparTudo()
        if (!digitandoNumero) {
            visor = "0"
            digitandoNumero = true
        }
        if (!temPonto) {
            visor += "."
            temPonto = true
        }
        atualizarExpressao()
    }

    fun operador(op: Op) {
        if (erro != null) return
        val atual = numeroAtual()
        if (operadorPendente != null && digitandoNumero) {
            val resultado = calcular(acumulado!!, atual, operadorPendente!!)
            if (resultado == null) {
                erroDivisaoZero()
                return
            }
            acumulado = resultado
            visor = formatar(resultado)
        } else if (acumulado == null) {
            acumulado = atual
        }
        operadorPendente = op
        digitandoNumero = false
        temPonto = false
        expressao = "${formatar(acumulado!!)} ${op.simbolo} "
    }

    fun igual() {
        if (erro != null) return
        val op = operadorPendente ?: return
        val atual = numeroAtual()
        val resultado = calcular(acumulado ?: BigDecimal.ZERO, atual, op)
        if (resultado == null) {
            erroDivisaoZero()
            return
        }
        expressao = "${formatar(acumulado!!)} ${op.simbolo} ${formatar(atual)} ="
        acumulado = resultado
        visor = formatar(resultado)
        operadorPendente = null
        digitandoNumero = false
        temPonto = false
    }

    fun porcentagem() {
        if (erro != null) return
        val atual = numeroAtual()
        val resultado = if (operadorPendente != null && acumulado != null) {
            // Ex.: 200 + 10% = 220 (10% de 200)
            acumulado!!.multiply(atual).divide(BigDecimal(100), MathContext.DECIMAL64)
        } else {
            atual.divide(BigDecimal(100), MathContext.DECIMAL64)
        }
        visor = formatar(resultado)
        atualizarExpressao()
    }

    fun trocarSinal() {
        if (erro != null) return
        visor = if (visor.startsWith("-")) visor.substring(1) else "-$visor"
        if (visor == "-0") visor = "0"
        atualizarExpressao()
    }

    fun apagarUltimo() {
        if (erro != null) {
            limparTudo()
            return
        }
        if (!digitandoNumero) return
        if (visor.length > 1) {
            if (visor.endsWith(".")) temPonto = false
            visor = visor.dropLast(1)
            if (visor == "-" || visor.isEmpty()) visor = "0"
        } else {
            visor = "0"
        }
        atualizarExpressao()
    }

    fun limparTudo() {
        visor = "0"
        expressao = ""
        erro = null
        acumulado = null
        operadorPendente = null
        digitandoNumero = false
        temPonto = false
    }

    private fun numeroAtual(): BigDecimal {
        return try {
            BigDecimal(visor)
        } catch (e: NumberFormatException) {
            BigDecimal.ZERO
        }
    }

    /** Devolve null só quando é divisão por zero. */
    private fun calcular(a: BigDecimal, b: BigDecimal, op: Op): BigDecimal? {
        return when (op) {
            Op.SOMA -> a.add(b)
            Op.SUBTRACAO -> a.subtract(b)
            Op.MULTIPLICACAO -> a.multiply(b)
            Op.DIVISAO -> {
                if (b.compareTo(BigDecimal.ZERO) == 0) null
                else a.divide(b, MathContext.DECIMAL64)
            }
        }
    }

    private fun erroDivisaoZero() {
        erro = "Não dá para dividir por zero"
        visor = "0"
        expressao = ""
        acumulado = null
        operadorPendente = null
        digitandoNumero = false
        temPonto = false
    }

    private fun atualizarExpressao() {
        expressao = if (operadorPendente != null && acumulado != null) {
            "${formatar(acumulado!!)} ${operadorPendente!!.simbolo} $visor"
        } else {
            ""
        }
    }

    companion object {
        fun formatar(v: BigDecimal): String {
            val semZeros = v.stripTrailingZeros()
            var texto = semZeros.toPlainString()
            if (texto.length > 14) {
                texto = String.format("%.8f", v.toDouble())
                    .trimEnd('0').trimEnd('.')
            }
            return texto
        }
    }
}
