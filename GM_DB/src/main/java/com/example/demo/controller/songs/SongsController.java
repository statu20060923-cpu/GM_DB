package com.example.demo.controller.songs;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.entity.songs.Songs;
import com.example.demo.entity.songscreators.SongsCreators;
import com.example.demo.entity.songsunits.SongsUnits;
import com.example.demo.repository.songs.SongsRepository;
import com.example.demo.repository.songscreators.SongsCreatorsRepository;
import com.example.demo.repository.songsunits.SongsUnitsRepository;

@Controller
public class SongsController {

	@Autowired
	private SongsRepository songsRepository;
	@Autowired
	private SongsUnitsRepository songsUnitsRepository;

	@Autowired
	private SongsCreatorsRepository songsCreatorsRepository;

	@GetMapping("/songs")
	public String memberList(Model model) {
		// DBから全キャラクター取得
		List<Songs> songsList = songsRepository.findAll();
		model.addAttribute("songsList", songsList);
		return "songs/songs"; // templates/characters/list.html
	}

	// 詳細表示
	@GetMapping("/songs/{id}")
	public String memberDetail(@PathVariable Long id, Model model) {
		Songs song = songsRepository.findById(id).orElseThrow();

		model.addAttribute("song", song);

		SongsUnits songUnit = songsUnitsRepository.findById(song.getSong_id()).orElseThrow();

		model.addAttribute("songUnit", songUnit);

		List<SongsCreators> creators = songsCreatorsRepository.findBySongId(song.getSong_id());

		for (SongsCreators sc : creators) {
			System.out.println("Creator: " + sc.getCreator().getFull_name()
					+ ", Role: " + sc.getRole().getRole_name());

		}

		model.addAttribute("creators", creators);
		
	    // YouTube URL から動画IDを抽出
	    String youtubeUrl = song.getYoutube_url();
	    String thumbnailUrl = null;
	    
	    if (youtubeUrl != null && youtubeUrl.contains("v=")) {
	        String videoId = youtubeUrl.split("v=")[1];
	        // パラメータがある場合の切り取り
	        if (videoId.contains("&")) {
	            videoId = videoId.substring(0, videoId.indexOf("&"));
	        }
	        thumbnailUrl = "https://img.youtube.com/vi/" + videoId + "/hqdefault.jpg";
	    }
	    
	    model.addAttribute("thumbnailUrl", thumbnailUrl);

		return "songs/songdata";

	}

}
