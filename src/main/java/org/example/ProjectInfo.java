package org.example;

/**
 * Provides basic metadata and descriptions about the training project.
 * Used for demonstrating Git workflow and JUnit testing capabilities.
 */
public class ProjectInfo {

    /**
     * Returns the official name of the current project.
     *
     * @return a {@code String} representing the project name
     */
    public String getProjectName() {
        return "lab-13-git-training";
    }

    /**
     * Returns the author of the project.
     *
     * @return a {@code String} containing the author's full name
     */
    public String getAuthor() {
        return "Marcin Mieszała";
    }

    /**
     * Returns the main topic of the academic course related to this project.
     *
     * @return a {@code String} describing the course topic
     */
    public String getCourseTopic() {
        return "Object-Oriented Programming and Git Version Control";
    }
}