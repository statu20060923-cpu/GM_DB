package com.example.demo.controller.characters;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.entity.characters.Characters;
import com.example.demo.entity.characterscasts.CharactersCasts;
import com.example.demo.entity.unitscharacters.UnitsCharacters;
import com.example.demo.repository.characters.CharactersRepository;

@Controller
public class CharactersController {

	@Autowired
	private CharactersRepository charactersRepository;

	// 一覧表示
	@GetMapping("/characters")
	public String memberList(Model model) {
		// DBから全キャラクター取得
		List<Characters> charactersList = charactersRepository.findAll();
		model.addAttribute("charactersList", charactersList);
		return "characters/characters"; // templates/characters/list.html
	}

	// 詳細表示
	@GetMapping("/characters/{id}")
	public String memberDetail(@PathVariable Long id, Model model) {
		Characters character = charactersRepository.findById(id).orElseThrow();
		model.addAttribute("character", character);

		// キャストに紐づくCharactersCasts全件取得
		Set<CharactersCasts> charactersCastsSet = character.getCharactersCasts();

		// null安全：紐づくキャラクターがなければ空リスト
		if (charactersCastsSet == null || charactersCastsSet.isEmpty()) {
			model.addAttribute("charactersCasts", Set.of());
		} else {
			model.addAttribute("charactersCasts", charactersCastsSet);
		}

		Set<UnitsCharacters> uinitsCharacter = character.getUinitsCharacters();
		
	    System.out.println("UnitsCharacters size: " + (uinitsCharacter != null ? uinitsCharacter.size() : "null"));
	    if(uinitsCharacter != null) {
	        for (UnitsCharacters uc : uinitsCharacter) {
	            System.out.println("Unit ID: " + uc.getUnit().getUnit_id());
	            System.out.println("Unit Name: " + uc.getUnit().getUnit_id());
	        }
	    }

		if (uinitsCharacter == null || uinitsCharacter.isEmpty()) {
			model.addAttribute("uinitsCharacter", Set.of());
		} else {
			model.addAttribute("uinitsCharacter", uinitsCharacter);
		}
		
		return "characters/characterdata"; // templates/characters/detail.html
	}
}
