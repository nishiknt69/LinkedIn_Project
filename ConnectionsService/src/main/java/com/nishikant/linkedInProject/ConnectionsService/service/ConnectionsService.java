package com.nishikant.linkedInProject.ConnectionsService.service;

import com.nishikant.linkedInProject.ConnectionsService.entity.Person;
import com.nishikant.linkedInProject.ConnectionsService.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ConnectionsService {

    private final PersonRepository personRepository;

    public List<Person> getFirstDegreeConnectionsOfUser(Long userId){
        log.info("Getting first degree connections of user with Id: {}", userId);

        return personRepository.getFirstDegreeConnections(userId);
    }
}
