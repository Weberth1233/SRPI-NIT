package com.nitssrpi.NIT_SRPI.model;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Type;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "projects", schema = "public")
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public class MyProjects {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private StatusProjects status;
    private boolean isFeatured;
    @CreatedDate
    private LocalDateTime registrationDate;
    @Type(JsonType.class)
    @Column(columnDefinition = "jsonb")
    private FormStructure formData;
    //teste

    //MUITOS PROJETOS PERTENCEM A UM UNICO TIPO DE PI
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ip_type_id", nullable = false)
    private IpTypes ipType;

    // Relacionamento Muitos-para-Muitos com Autores (Users)
    // O Spring criará a tabela intermediária 'project_authors'
//    @ManyToMany
//    @JoinTable(
//            name = "project_authors",
//            joinColumns = @JoinColumn(name = "project_id"),
//            inverseJoinColumns = @JoinColumn(name = "user_id")
//    )
////    private List<User> authors;
//
//    // Um projeto pode ter vários anexos
//    // CascadeType.ALL garante que ao deletar o projeto, os registros de anexos sumam
//    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
////    private List<Attachment> attachments;
}
