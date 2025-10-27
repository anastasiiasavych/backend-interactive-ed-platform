package com.ed.your_safety_24.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "question_interactive_element")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionInteractiveElement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long questionId;
    private String type;
    private String description;

    @ElementCollection
    @CollectionTable(name = "qi_targets", joinColumns = @JoinColumn(name = "element_id"))
    @Column(name = "target")
    private List<String> targets = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "qi_sources", joinColumns = @JoinColumn(name = "element_id"))
    @Column(name = "source")
    private List<String> sources = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "qi_correct_pairs", joinColumns = @JoinColumn(name = "element_id"))
    @Column(name = "pair")
    private List<String> correctPairs = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "qi_hot_spots", joinColumns = @JoinColumn(name = "element_id"))
    @Column(name = "hot_spot")
    private List<String> hotSpots = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "qi_sequence", joinColumns = @JoinColumn(name = "element_id"))
    @Column(name = "sequence_item")
    private List<String> sequence = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "qi_feedback", joinColumns = @JoinColumn(name = "element_id"))
    @MapKeyColumn(name = "key")
    @Column(name = "message")
    private Map<String, String> feedback;

    private int pointsPerCorrect;
    private int pointsPerIncorrect;
    private boolean caseSensitive;
    private boolean partialCredit;
    private String validationRegex;
    private String validationMessage;
}
