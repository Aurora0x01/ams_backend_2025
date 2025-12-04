package com.sip.ams.services;

import com.sip.ams.entities.Contact;
import com.sip.ams.repositories.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactServiceImpl implements ContactService {

    @Autowired
    private ContactRepository contactRepository;

    // Get all contacts
    public List<Contact> getAllContacts() {
        return (List<Contact>) contactRepository.findAll();
    }

    // Get contact by ID
    public Optional<Contact> getContactById(int id) {
        return contactRepository.findById(id);
    }

    // Save new contact
    public Contact saveContact(Contact contact) {
        return contactRepository.save(contact);
    }

    // Update contact
    public Contact updateContact(Contact contact) {
        return contactRepository.save(contact);
    }

    // Delete contact by ID
    public void deleteContactById(int id) {
        contactRepository.deleteById(id);
    }

    // Check if email exists
    public boolean emailExists(String email) {
        return contactRepository.existsByEmail(email);
    }
}
