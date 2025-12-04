package com.sip.ams.services;

import com.sip.ams.entities.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactService {
    public List<Contact> getAllContacts();
    public Optional<Contact> getContactById(int id);
    public Contact saveContact(Contact contact);
    public Contact updateContact(Contact contact);
    public void deleteContactById(int id);
    public boolean emailExists(String email);

}
