
package ats.repository;

import ats.model.Application;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ApplicationRepository {

    private final List<Application> applications = new ArrayList<>();

    private final Map<Integer, Application> applicationMap =
            new HashMap<>();

    private final Set<String> applicationKeys = new HashSet<>();

    public void save(Application application) {

        if (application == null) {
            throw new IllegalArgumentException(
                    "Application cannot be null.");
        }

        int candidateId = application.getCandidate().getId();
        int jobId = application.getJob().getJobId();

        String key = candidateId + "-" + jobId;

        if (applicationKeys.contains(key)) {
            throw new IllegalArgumentException(
                    "Candidate has already applied for this job.");
        }

        if (applicationMap.containsKey(
                application.getApplicationId())) {
            throw new IllegalArgumentException(
                    "Application ID already exists.");
        }

        applications.add(application);
        applicationMap.put(application.getApplicationId(), application);
        applicationKeys.add(key);
    }

    public Application findById(int applicationId) {
        return applicationMap.get(applicationId);
    }

    public List<Application> findAll() {
        return new ArrayList<>(applications);
    }

    public List<Application> findByCandidateId(int candidateId) {

        List<Application> result = new ArrayList<>();

        for (Application application : applications) {
            if (application.getCandidate().getId() == candidateId) {
                result.add(application);
            }
        }

        return result;
    }
}
