package br.com.cotiinfomatica.api_agenda.services;

import br.com.cotiinfomatica.api_agenda.dtos.CategoriaResponse;
import br.com.cotiinfomatica.api_agenda.repositories.CategoriaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ModelMapper modelMapper;
    /*
    Método para retornar uma lista com
    todas as categorias do banco
     */

    public List<CategoriaResponse> obterTodos(){

        var categorias = categoriaRepository.findAll();

        var response = new ArrayList<CategoriaResponse>();

        for(var c : categorias)
            response.add(modelMapper.map (c, CategoriaResponse.class));
        return response;
    }
}

