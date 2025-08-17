 package com.clarityhub.backend.repository;

import com.clarityhub.backend.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByOwnerId(Long ownerId);
    List<Document> findByIsPublicTrue();
    List<Document> findByOwnerIdAndIsPublicFalse(Long ownerId);
    List<Document> findByOwnerIdAndTitleContainingIgnoreCaseOrContentContainingIgnoreCase(
    	    Long ownerId, String title, String content);

}
