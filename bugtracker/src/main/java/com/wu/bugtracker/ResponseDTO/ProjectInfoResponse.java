package com.wu.bugtracker.ResponseDTO;



import java.util.List;

import com.wu.bugtracker.entity.User;

public class ProjectInfoResponse {

    private Long id;
    private String name;
    private String description;
    
    private List<User> memberUsernames;

    public ProjectInfoResponse() {
    }

    public ProjectInfoResponse(Long id, String name, String description, List<User> memberUsernames) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.memberUsernames = memberUsernames;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

  

    public List<User> getMemberUsernames() {
        return memberUsernames;
    }

    public void setMemberUsernames(List<User> memberUsernames) {
        this.memberUsernames = memberUsernames;
    }

    @Override
    public String toString() {
        return "ProjectInfoResponse{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", memberUsernames=" + memberUsernames +
                '}';
    }
}

