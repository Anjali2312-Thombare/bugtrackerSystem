package com.wu.bugtracker.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wu.bugtracker.entity.Bug;
import com.wu.bugtracker.utils.Priority;
import com.wu.bugtracker.utils.Severity;
import com.wu.bugtracker.utils.Status;

@Repository
public interface BugRepository extends JpaRepository<Bug, Long> {
    List<Bug> findByProject_Id(Long projectId);
    List<Bug> findByAssignedTo_Id(Long userId);
    List<Bug> findByReportedBy_Id(Long userId);

    List<Bug> findByStatus(Status status);
    List<Bug> findByPriority(Priority priority);
    List<Bug> findBySeverity(Severity severity);
}

