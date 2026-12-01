
package ats.repository;

import ats.model.Job;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JobRepository {

    private final Map<Integer, Job> jobs = new HashMap<>();

    public void save(Job job) {

        if (job == null) {
            throw new IllegalArgumentException(
                    "Job cannot be null.");
        }

        if (jobs.containsKey(job.getJobId())) {
            throw new IllegalArgumentException(
                    "Job ID already exists.");
        }

        jobs.put(job.getJobId(), job);
    }

    public Job findById(int jobId) {
        return jobs.get(jobId);
    }

    public List<Job> findAll() {
        return new ArrayList<>(jobs.values());
    }

    public List<Job> findOpenJobs() {

        List<Job> openJobs = new ArrayList<>();

        for (Job job : jobs.values()) {
            if (job.isOpen()) {
                openJobs.add(job);
            }
        }

        return openJobs;
    }
}
