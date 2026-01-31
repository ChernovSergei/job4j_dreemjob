package ru.job4j.dreamjob.repository;

import org.springframework.stereotype.Repository;
import ru.job4j.dreamjob.model.Candidate;
import java.util.Map;
import java.util.HashMap;
import java.util.Date;
import java.util.Optional;
import java.util.Collection;

@Repository
public class MemoryCandidateRepository implements CandidateRepository{
    //private static final MemoryCandidateRepository INSTANCE = new MemoryCandidateRepository();

    private int nextId = 1;

    private final Map<Integer, Candidate> candidates = new HashMap<>();

    private MemoryCandidateRepository() {
        save(new Candidate(0, "Mike", "Engineer", new Date(1986, 12,7)));
        save(new Candidate(0, "Georgy", "Librarian", new Date(1990, 12,20)));
        save(new Candidate(0, "Alina", "Driller", new Date(1975, 2,2)));
        save(new Candidate(0, "Vlad", "Forest officer", new Date(1989, 9,13)));
        save(new Candidate(0, "Milena", "Chimney sweep", new Date(1993, 12,17)));
        save(new Candidate(0, "Ekaterina", "Anesthesiologist", new Date(2000, 11,7)));
    }

    /*public static MemoryCandidateRepository getInstance() {
        return INSTANCE;
    }*/

    @Override
    public Candidate save(Candidate candidate) {
        candidate.setId(nextId++);
        candidates.put(candidate.getId(), candidate);
        return candidate;
    }

    @Override
    public boolean deleteById(int id) {
        return candidates.remove(id) != null;
    }

    @Override
    public boolean update(Candidate candidate) {
        return candidates.computeIfPresent(candidate.getId(), (id, oldVacancy) -> new Candidate(oldVacancy.getId(), candidate.getName(), candidate.getDescription(), candidate.getCreationDate())) != null;
    }

    @Override
    public Optional<Candidate> findById(int id) {
        return Optional.ofNullable(candidates.get(id));
    }

    @Override
    public Collection<Candidate> findAll() {
        return candidates.values();
    }
}
