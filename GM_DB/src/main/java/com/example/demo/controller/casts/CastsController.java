package com.example.demo.controller.casts;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.entity.casts.Casts;
import com.example.demo.entity.characterscasts.CharactersCasts;
import com.example.demo.repository.casts.CastsRepository;

@Controller
public class CastsController {

	@Autowired
	private CastsRepository castsRepository;

	@GetMapping("/casts")
	public String memberList(Model model) {
		// DBから全キャラクター取得
		List<Casts> castsList = castsRepository.findAll();

		model.addAttribute("castsList", castsList);

		return "casts/casts"; // templates/member.html を返す
	}

	// 詳細表示
	@GetMapping("/casts/{id}")
	public String castDetail(@PathVariable Long id, Model model) {
		Casts cast = castsRepository.findById(id).orElseThrow();
		model.addAttribute("cast", cast);

		// キャストに紐づくCharactersCasts全件取得
		Set<CharactersCasts> charactersCastsSet = cast.getCharactersCasts();

		// null安全：紐づくキャラクターがなければ空リスト
		if (charactersCastsSet == null || charactersCastsSet.isEmpty()) {
			model.addAttribute("charactersCasts", Set.of());
		} else {
			model.addAttribute("charactersCasts", charactersCastsSet);
		}

		return "casts/castdata";
	}

}
