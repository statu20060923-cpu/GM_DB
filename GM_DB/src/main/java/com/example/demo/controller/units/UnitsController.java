package com.example.demo.controller.units;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.entity.songsunits.SongsUnits;
import com.example.demo.repository.songsunits.SongsUnitsRepository;

@Controller
public class UnitsController {
	
	@Autowired
	SongsUnitsRepository songsUnitsRepository;
	
	@GetMapping("/units")
	public String memberList(Model model) {
		// DBから全キャラクター取得
		List<SongsUnits> unitsList = songsUnitsRepository.findAll();
		model.addAttribute("unitsList", unitsList);
		return "units/units"; 
	}

}
