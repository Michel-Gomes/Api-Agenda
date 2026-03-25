package br.com.cotiinfomatica.api_agenda.services;

import br.com.cotiinfomatica.api_agenda.repositories.CompromissoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CompromissoService {

    @Autowired
    private CompromissoRepository compromissoRepository;
}
