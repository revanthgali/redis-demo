package org.codex.spring.redis.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.stereotype.Service;

import org.codex.spring.redis.model.Tutorial;
import org.codex.spring.redis.repository.TutorialRepository;

@Service
@EnableCaching
public class TutorialService {

  @Autowired
  TutorialRepository tutorialRepository;

  @Cacheable("tutorials")
  public List<Tutorial> findAll() {
    return tutorialRepository.findAll();
  }

  @Cacheable("tutorials")
  public List<Tutorial> findByTitleContaining(String title) {
    return tutorialRepository.findByTitleContaining(title);
  }

  @Cacheable("tutorial")
  public Optional<Tutorial> findById(long id) {
    return tutorialRepository.findById(id);
  }

  @CachePut(value = "tutorial", key = "#tutorial.id")
  public Tutorial save(Tutorial tutorial) {
    return tutorialRepository.save(tutorial);
  }

  @CachePut(value = "tutorial", key = "#tutorial.id")
  public Tutorial update(Tutorial tutorial) {
    return tutorialRepository.save(tutorial);
  }

  @CacheEvict(value = "tutorial", key = "#id")
  public void deleteById(long id) {
    tutorialRepository.deleteById(id);
  }

  @CacheEvict(value = { "tutorial", "tutorials", "published_tutorials" }, allEntries = true)
  public void deleteAll() {
    tutorialRepository.deleteAll();
  }

  @Cacheable("published_tutorials")
  public List<Tutorial> findByPublished(boolean isPublished) {
    return tutorialRepository.findByPublished(isPublished);
  }
}
