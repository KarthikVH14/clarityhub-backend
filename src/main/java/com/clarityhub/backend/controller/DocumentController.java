package com.clarityhub.backend.controller;

import com.clarityhub.backend.entity.Document;
import com.clarityhub.backend.service.DocumentService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    // ✅ Create a new document for the logged-in user
    @PostMapping
    public Document createDocument(@RequestBody Document document, Authentication authentication) {
        String email = authentication.getName();
        return documentService.createDocumentForUser(document, email);
    }
    @GetMapping("/my/search")
    public List<Document> searchMyDocuments(@RequestParam("q") String keyword, Authentication auth) {
        return documentService.searchUserDocuments(keyword, auth.getName());
    }


    // ✅ Get all documents for the logged-in user
    @GetMapping("/my")
    public List<Document> getUserDocuments(Authentication authentication) {
        String email = authentication.getName();
        return documentService.getUserDocumentsByEmail(email);
    }

    // ✅ Get a single private document
    @GetMapping("/my/{id}")
    public Document getMyDocument(@PathVariable Long id, Authentication authentication) {
        String email = authentication.getName();
        return documentService.getDocumentByIdAndEmail(id, email);
    }

    // ✅ Get all public documents
    @GetMapping("/public")
    public List<Document> getPublicDocuments() {
        return documentService.getPublicDocuments();
    }

    // ✅ Update document
    @PutMapping("/{id}")
    public Document updateDocument(@PathVariable Long id,
                                   @RequestBody Document updatedDocument,
                                   Authentication authentication) {
        String email = authentication.getName();
        return documentService.updateDocument(id, updatedDocument, email);
    }

    // ✅ Delete a document
    @DeleteMapping("/{id}")
    public void deleteDocument(@PathVariable Long id, Authentication authentication) {
        String email = authentication.getName();
        documentService.deleteDocumentIfOwner(id, email);
    }
}
