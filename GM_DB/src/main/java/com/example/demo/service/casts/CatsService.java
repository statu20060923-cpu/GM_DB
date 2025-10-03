package com.example.demo.service.casts;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.casts.Casts;
import com.example.demo.repository.casts.CastsRepository;

@Service
public class CatsService {

	private final CastsRepository castsRepository;

	// コンストラクタインジェクション
	public CatsService(CastsRepository castsRepository) {
		this.castsRepository = castsRepository;
	}

	// 全件取得
	public List<Casts> findAll() {
		return castsRepository.findAll();
	}

	// IDで検索
	public Casts findById(Long id) {
		return castsRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("キャラクターが見つかりません: id=" + id));
	}

}
