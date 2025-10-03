// src/main/java/com/example/demo/service/CharactersService.java
package com.example.demo.service.character;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.characters.Characters;
import com.example.demo.repository.characters.CharactersRepository;

@Service
public class CharactersService {

	private final CharactersRepository charactersRepository;

	// コンストラクタインジェクション
	public CharactersService(CharactersRepository charactersRepository) {
		this.charactersRepository = charactersRepository;
	}

	// 全件取得
	public List<Characters> findAll() {
		return charactersRepository.findAll();
	}

	// IDで検索
	public Characters findById(Long id) {
		return charactersRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("キャラクターが見つかりません: id=" + id));
	}
}
