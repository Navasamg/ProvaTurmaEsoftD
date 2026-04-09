package com.jp.demo.controllers;

import com.jp.demo.models.ProdutoModel;
import com.jp.demo.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

	@RestController
	@RequestMapping(path = "/api/produtos")
	public class ProdutoController {

		@Autowired
		private ProdutoService produtoService;

		@GetMapping
		public List<ProdutoModel> findAll() {
            return produtoService.findAll();
		}

		@PostMapping
		public ProdutoModel criarProduto(@RequestBody ProdutoModel produtoModel) {
            return produtoService.criarProduto(produtoModel);
		}

		@GetMapping("/{id}")
		public Optional<ProdutoModel> buscarId(@PathVariable Long id) {
			return produtoService.buscarId(id);
		}

		@PutMapping("/{id}")
		public ProdutoModel atualizar(@PathVariable Long id, @RequestBody ProdutoModel produtoModel) {
			return produtoService.atualizar(id, produtoModel);
		}

		@DeleteMapping("/{id}")
		public void deletar(@PathVariable Long id) {
            produtoService.deletar(id);
		}

	}