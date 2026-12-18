package com.portofolio.portofolio_web;

import com.portofolio.portofolio_web.repository.ProfileRepository;
import com.portofolio.portofolio_web.repository.ProjectRepository;
import com.portofolio.portofolio_web.repository.SkillRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
class PortofolioWebApplicationTests {
	@Autowired
	private ProfileRepository profileRepository;

	@Autowired
	private SkillRepository skillRepository;

	@Autowired
	private ProjectRepository projectRepository;

	@Test
	void createsPortfolioTablesAndInitialRows() {
		assertEquals(1, profileRepository.count());
		assertEquals(5, skillRepository.count());
		assertEquals(3, projectRepository.count());
	}
}
