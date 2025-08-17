 package com.clarityhub.backend.service;

import com.clarityhub.backend.entity.Document;
import com.clarityhub.backend.entity.User;
import com.clarityhub.backend.repository.DocumentRepository;
import com.clarityhub.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final UserRepository userRepository;

    public DocumentService(DocumentRepository documentRepository, UserRepository userRepository) {
        this.documentRepository = documentRepository;
        this.userRepository = userRepository;
    }

    public Document createDocumentForUser(Document document, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        document.setOwnerId(user.getId());
        return documentRepository.save(document);
    }

    public List<Document> getUserDocumentsByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return documentRepository.findByOwnerId(user.getId());
    }
    public List<Document> searchUserDocuments(String keyword, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return documentRepository.findByOwnerIdAndTitleContainingIgnoreCaseOrContentContainingIgnoreCase(
                user.getId(), keyword, keyword);
    }

    public Document getDocumentByIdAndEmail(Long id, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return documentRepository.findById(id)
                .filter(doc -> doc.getOwnerId().equals(user.getId()))
                .orElseThrow(() -> new RuntimeException("Document not found or access denied"));
    }

    public List<Document> getPublicDocuments() {
        return documentRepository.findByIsPublicTrue();
    }

    public Document updateDocument(Long id, Document updatedDocument, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Document existing = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        if (!existing.getOwnerId().equals(user.getId())) {
            throw new RuntimeException("You do not have permission to update this document");
        }

        existing.setTitle(updatedDocument.getTitle());
        existing.setContent(updatedDocument.getContent());
        existing.setPublic(updatedDocument.isPublic());

        return documentRepository.save(existing);
    }

    public void deleteDocumentIfOwner(Long id, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        if (!document.getOwnerId().equals(user.getId())) {
            throw new RuntimeException("You do not have permission to delete this document");
        }

        documentRepository.deleteById(id);
    }
}
