package com.atividade.spring_boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@GetMapping("/hello")
	public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
		return String.format("Hello %s!", name);
	}

	@GetMapping("/area-quadrado")
	public String areaQuadrada(
			@RequestParam(name = "alt", defaultValue = "0") float altura,
			@RequestParam(name = "lar", defaultValue = "0") float largura
	){
		float resultado = altura * largura;
		return String.format("A área quadrada é: %s", resultado);
	}

	@GetMapping("/num-primo/{num}")
	public String numPrimo(@PathVariable(name = "num") int num) {
		if (isPrimo(num) || num == 1) {
			return "É PRIMO";
		}

		return "NÃO É PRIMO";
	}

	@GetMapping("/fibonacci/{posicao}")
	public String posicaoFibonacci(@PathVariable(name = "posicao") int posicao) {
		return  String.format("O número na posição %s na ordem de Fibonacci é: %s", posicao, pegaNumeroPelaPosicaoFibonacci(posicao));
	}

	private boolean isPrimo(int num) {
		int count = 0;
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				count++;
			}
		}

        return count == 2;
    }

	private int pegaNumeroPelaPosicaoFibonacci(int posica) {
		if (posica > 0 && posica < 3) return 1;

		int prevNum = 1;
		int nextNum = 1;
		int result = 0;
		int indexAtual = 0;

		posica = posica - 2;

		while (indexAtual < posica) {
			result = nextNum + prevNum;
			prevNum = nextNum;
			nextNum = result;

			indexAtual++;
		}

		return result;
	}
}
