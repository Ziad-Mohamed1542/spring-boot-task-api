package com.ziad.rest_learn.task.repository;

import com.ziad.rest_learn.task.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Integer> {
    @Query("""
    SELECT t FROM Task t
    WHERE t.completed = :completed
""")
    List<Task> findByCompletionStatus(@Param("completed") boolean completed);

}
