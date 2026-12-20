package com.example.lap5_1;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {


    ArrayList<Project> projects = new ArrayList<>();

    @PostMapping("/add")
    public String addProject(@RequestBody Project project) {

        for (Project p : projects) {
            if (p.getID().equals(project.getID())) {
                return "Project already exists";
            }
        }

        projects.add(project);
        return "Project added successfully";
    }

    @GetMapping("/get")
    public ArrayList<Project> getProjects() {
        return projects;
    }

    @PutMapping("/update/{ID}")
    public String updateProject(@PathVariable("ID") String ID, @RequestBody Project project) {

        for (Project p : projects) {

            if (p.getID().equals(ID)) {

                p.setTitle(project.getTitle());
                p.setDescription(project.getDescription());
                p.setStatus(project.isStatus());
                p.setCompanyName(project.getCompanyName());

                return "Project updated successfully";
            }
        }

        return "Project not found";
    }

    @DeleteMapping("/delete/{ID}")
    public String deleteProject(@PathVariable("ID") String ID) {

        for (int i = 0; i < projects.size(); i++) {

            if (projects.get(i).getID().equals(ID)) {

                projects.remove(i);
                return "Project deleted successfully";
            }
        }

        return "Project not found";
    }

    @PutMapping("/status/{ID}")
    public String changeStatus(@PathVariable("ID") String ID) {

        for (Project p : projects) {

            if (p.getID().equals(ID)) {

                if (p.isStatus()) {
                    p.setStatus(false);
                } else {
                    p.setStatus(true);
                }

                return "Project status updated successfully";
            }
        }

        return "Project not found";
    }

    @GetMapping("/search/{title}")
    public ArrayList<Project> searchProject(
            @PathVariable("title") String title) {

        ArrayList<Project> result = new ArrayList<>();

        for (Project p : projects) {

            if (p.getTitle().equalsIgnoreCase(title)) {
                result.add(p);
            }
        }

        return result;
    }

    @GetMapping("/company/{companyName}")
    public ArrayList<Project> getCompanyProjects(
            @PathVariable("companyName") String companyName) {

        ArrayList<Project> result = new ArrayList<>();

        for (Project p : projects) {

            if (p.getCompanyName().equalsIgnoreCase(companyName)) {
                result.add(p);
            }
        }

        return result;
    }

}
