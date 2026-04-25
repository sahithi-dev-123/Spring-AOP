package com.work.workHuntREST_AOP.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.work.workHuntREST_AOP.model.JobPost;


@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {
	
	List<JobPost> findByPostProfileContainingOrPostDescContaining(String key,String key1);
}

