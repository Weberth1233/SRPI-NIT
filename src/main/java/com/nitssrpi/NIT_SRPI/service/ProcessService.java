package com.nitssrpi.NIT_SRPI.service;

import com.nitssrpi.NIT_SRPI.model.*;
import com.nitssrpi.NIT_SRPI.model.Process;
import com.nitssrpi.NIT_SRPI.repository.IpTypesRepository;
import com.nitssrpi.NIT_SRPI.repository.ProcessRepository;
import com.nitssrpi.NIT_SRPI.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProcessService {

    private final ProcessRepository repository;
    private final IpTypesRepository ipTypesRepository;
    private final UserRepository userRepository;

    @Transactional
    public Process salvar(Process process) {
//        //Vai procurar pelo tipo de propriedade intelectual e adicionar ao processo esses documentos necessários
//        IpTypes type = ipTypesRepository.findById(process.getIpType().getId()).orElseThrow(() -> new RuntimeException("Tipo de PI não encontrado!"));
//        process.setIpType(type);

        if (process.getIpType().getRequiredDocuments() != null) {
            for (IpTypeDocument docModelo : process.getIpType().getRequiredDocuments()) {
                Attachment novoAnexo = new Attachment();
                novoAnexo.setDisplayName(docModelo.getDisplayName()); // Nome amigável (ex: Termo de Cessão)
                novoAnexo.setTemplateFilePath(docModelo.getTemplateFilePath()); // O PDF em branco
                novoAnexo.setStatus("PENDING");
                novoAnexo.setProcess(process); // Vincula ao processo que está sendo criado
                process.getAttachments().add(novoAnexo);
            }
        }
        process.setStatus(StatusProcess.EM_ANDAMENTO);
        return repository.save(process);
        }
    public List<Process> getAllProcess() {
        return repository.findAll();
    }
}
