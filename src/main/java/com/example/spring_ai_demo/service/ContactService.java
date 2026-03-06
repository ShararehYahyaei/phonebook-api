package com.example.spring_ai_demo.service;

import com.example.spring_ai_demo.model.Contact;
import com.example.spring_ai_demo.repository.ContactRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactService {

    private final ContactRepository repository;

    public ContactService(ContactRepository repository) {
        this.repository = repository;
    }

    public List<Contact> getAllContacts() {
        return repository.findAll();
    }

    public Optional<Contact> getContactById(Long id) {
        return repository.findById(id);
    }

    public Contact createContact(Contact contact) {
        return repository.save(contact);
    }

    public Optional<Contact> updateContact(Long id, Contact updatedContact) {
        return repository.findById(id)
                .map(contact -> {
                    contact.setName(updatedContact.getName());
                    contact.setPhoneNumber(updatedContact.getPhoneNumber());
                    contact.setEmail(updatedContact.getEmail());
                    return repository.save(contact);
                });
    }

    public boolean deleteContact(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
