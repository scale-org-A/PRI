package wmi.amu.edu.pl.pri.models;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Getter
@Setter
@Table(name = "thm_checklist_question")
public class ChecklistQuestionModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(name = "question")
    private String question;

    @Column(name = "passed")
    private boolean isPassed;
}
