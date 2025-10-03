package com.example.demo.repository.songscreators;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.songscreators.SongsCreators;

@Repository
public interface SongsCreatorsRepository extends JpaRepository<SongsCreators, Long> {

	// JPQL で creator_id に紐づく曲情報を取得
	@Query("SELECT sc FROM SongsCreators sc WHERE sc.creator.creator_id = :creatorId")
	List<SongsCreators> findByCreatorId(@Param("creatorId") Long creatorId);

	// JPQL で song_id に紐づく全ての SongsCreators 情報を取得
	@Query("SELECT sc FROM SongsCreators sc WHERE sc.song.song_id = :songId")
	List<SongsCreators> findBySongId(@Param("songId") Long songId);

}
