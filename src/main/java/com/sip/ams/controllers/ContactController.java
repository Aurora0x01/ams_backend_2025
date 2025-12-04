package com.sip.ams.controllers;

import com.sip.ams.entities.Contact;
import com.sip.ams.services.ContactService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/contacts")

public class ContactController {

    @Autowired
    private ContactService contactService;

    // GET all contacts - No auth required
    @GetMapping("/")
    @Operation(summary = "Get all contacts")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved contacts"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<Contact>> getAllContacts() {
        try {
            List<Contact> contacts = contactService.getAllContacts();
            return new ResponseEntity<>(contacts, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // GET contact by ID - No auth required
    @GetMapping("/{id}")
    @Operation(summary = "Get contact by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Contact found"),
            @ApiResponse(responseCode = "404", description = "Contact not found")
    })
    public ResponseEntity<Contact> getContactById(@PathVariable int id) {
        Optional<Contact> contact = contactService.getContactById(id);
        return contact.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // POST create new contact - No auth required
    @PostMapping("/")
    @Operation(summary = "Create a new contact")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Contact created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input or email already exists")
    })
    public ResponseEntity<?> createContact(@Valid @RequestBody Contact contact) {
        try {
            // Check if email already exists
            if (contactService.emailExists(contact.getEmail())) {
                return ResponseEntity.badRequest()
                        .body("Error: Email is already in use!");
            }

            Contact savedContact = contactService.saveContact(contact);
            return new ResponseEntity<>(savedContact, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    // PUT update contact - No auth required
    @PutMapping("/{id}")
    @Operation(summary = "Update an existing contact")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Contact updated successfully"),
            @ApiResponse(responseCode = "404", description = "Contact not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<?> updateContact(@PathVariable int id, @Valid @RequestBody Contact contact) {
        try {
            Optional<Contact> existingContact = contactService.getContactById(id);

            if (existingContact.isEmpty()) {
                return new ResponseEntity<>("Contact not found with id: " + id, HttpStatus.NOT_FOUND);
            }

            // Check if email is being changed and if new email already exists
            Contact currentContact = existingContact.get();
            if (!currentContact.getEmail().equals(contact.getEmail()) &&
                    contactService.emailExists(contact.getEmail())) {
                return ResponseEntity.badRequest()
                        .body("Error: Email is already in use!");
            }

            contact.setId(id);
            Contact updatedContact = contactService.updateContact(contact);
            return new ResponseEntity<>(updatedContact, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    // DELETE contact - No auth required
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a contact")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Contact deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Contact not found")
    })
    public ResponseEntity<HttpStatus> deleteContact(@PathVariable int id) {
        try {
            if (contactService.getContactById(id).isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            contactService.deleteContactById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}