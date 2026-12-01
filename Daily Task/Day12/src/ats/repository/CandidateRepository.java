
package ats.repository;

import ats.model.Candidate;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class CandidateRepository {

    private final Map<Integer, Candidate> candidates = new HashMap<>();

    public void save(Candidate candidate) {

        if (candidate == null) {
            throw new IllegalArgumentException(
                    "Candidate cannot be null.");
        }

        if (candidates.containsKey(candidate.getId())) {
            throw new IllegalArgumentException(
                    "Candidate ID already exists.");
        }

        candidates.put(candidate.getId(), candidate);
    }

    public Candidate findById(int candidateId) {
        return candidates.get(candidateId);
    }

    public List<Candidate> findAll() {
        return new ArrayList<>(candidates.values());
    }
}
