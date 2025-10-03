package com.example.demo.controller.creators;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.entity.creators.Creators;
import com.example.demo.entity.songscreators.SongsCreators;
import com.example.demo.repository.Creators.CreatorsRepository;
import com.example.demo.repository.songscreators.SongsCreatorsRepository;

@Controller
public class CreatorsController {

	@Autowired
	private CreatorsRepository creatorsRepository;

	@Autowired
	private SongsCreatorsRepository songsCreatorsRepository;

	@GetMapping("/creators")
	public String memberList(Model model) {
		// DBから全キャラクター取得
		List<Creators> creatorsList = creatorsRepository.findAll();
		model.addAttribute("creatorsList", creatorsList);
		return "creators/creators"; // templates/characters/list.html
	}

	// 詳細表示
	@GetMapping("/creators/{id}")
	public String memberDetail(@PathVariable Long id, Model model) {
		Creators creator = creatorsRepository.findById(id).orElseThrow();

		List<SongsCreators> songs = songsCreatorsRepository.findByCreatorId(id);

		model.addAttribute("creator", creator);

		model.addAttribute("songs", songs);
		return "creators/creatordata";

	}

}
