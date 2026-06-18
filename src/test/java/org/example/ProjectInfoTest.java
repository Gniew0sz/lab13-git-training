package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.example.ProjectInfo;
import static org.junit.jupiter.api.Assertions.*;

class ProjectInfoTest {

    ProjectInfo projectInfo;

    @BeforeEach
    void setUp() {
        projectInfo = new ProjectInfo();
    }

    @Test
    void getProjectNameReturnsProjectName() {
        assertEquals(projectInfo.getProjectName(), "lab-13-git-training");

    }

    @Test
    void getAuthorReturnsAuthorName(){
        assertEquals(projectInfo.getAuthor(),"Marcin Mieszała");
    }

    @Test
    void getCourseTopicReturnsCourseTopicName(){
        assertEquals(projectInfo.getCourseTopic(),"Object-Oriented Programming and Git Version Control");
    }
}