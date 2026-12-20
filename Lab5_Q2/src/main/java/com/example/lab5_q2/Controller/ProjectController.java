package com.example.lab5_q2.Controller;

import com.example.lab5_q2.Api.ApiResponse;
import com.example.lab5_q2.Model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v2/project")
public class ProjectController {

    //Create array
    ArrayList<Project> projects = new ArrayList<>();

    //point 1:Display all projects
    @GetMapping("/get-projects")
    public ArrayList<Project> getProjects() {
        return projects;
    }

    //point 2:Create new projects
    @PostMapping("/add-projects")
    public ApiResponse addProjects(@RequestBody Project project) {
        projects.add(project);
        return new ApiResponse("Add projects successfully");
    }

    //point 3:Update a projects
    @PutMapping("/update-projects/{index}")
    public ApiResponse updateProject(@PathVariable int index, @RequestBody Project project) {
        projects.set(index, project);
        return new ApiResponse("Update project successfully");
    }

    //point 4:Delete a projects
    @DeleteMapping("/delete-project/{index}")
    public ApiResponse deleteProject(@PathVariable int index) {
        projects.remove(index);
        return new ApiResponse("Delete project successfully");
    }

    //point 5:Change status of project as done or not done.
    @PutMapping("change-status/{index}")
    public ApiResponse changeStatus(@PathVariable int index) {
        Project project = projects.get(index);
        project.setStatus(!project.isStatus());
        return new ApiResponse("Change status successfully");
    }

    //point 6:Search for project by given title
    @GetMapping("/search-title/{title}")
    public Project searchTitle(@PathVariable String title) {
        for (Project project1 : projects) {
            if (project1.getTitle().equalsIgnoreCase(title)) {
                return project1;
            }
        }
        return null;
    }

    //point 7:Display one project by company name
    @GetMapping("/company-name/{companyName}")
    public ArrayList<Project> companyName(@PathVariable String companyName) {
        ArrayList<Project> result = new ArrayList<>();
        for (Project project : projects) {
            if (project.getCompanyName().equalsIgnoreCase(companyName)) {
                result.add(project);
            }
        }
        return result;
    }
}
