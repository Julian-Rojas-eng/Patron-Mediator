/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mediator;

import java.util.*;
import model.Role;
import model.TeamMember;

public class ProjectManager implements Mediator {
    private final Map<Role, List<TeamMember>> byRole = new EnumMap<>(Role.class);
    private final Map<String, TeamMember> byName = new HashMap<>();

    public ProjectManager() {
        for (Role r : Role.values()) byRole.put(r, new ArrayList<>());
    }

    @Override
    public void register(TeamMember member) {
        byRole.get(member.getRole()).add(member);
        byName.put(member.getName().toLowerCase(), member);
    }

    @Override
    public void sendToRole(String message, TeamMember from, Role targetRole) {
        System.out.printf("[PM] receives message from [%s %s] -> decides to send to role %s%n",
                shortRole(from.getRole()), from.getName(), targetRole);

        TeamMember target = pickPreferred(targetRole);
        if (target != null) {
            target.receive(message, from.getName(), from.getRole());
        } else {
            System.out.println("    [PM] There are no registered members with a role    " + targetRole);
        }
    }

    @Override
    public void sendToMemberByName(String message, TeamMember from, String targetName) {
        System.out.printf("[PM] receives message from [%s %s] -> decides to send to %s%n",
                shortRole(from.getRole()), from.getName(), targetName);
        TeamMember target = byName.get(targetName.toLowerCase());
        if (target != null) {
            target.receive(message, from.getName(), from.getRole());
        } else {
            System.out.println("    [PM] There is no named member:  " + targetName);
        }
    }

    @Override
    public void broadcast(String message, TeamMember from) {
        System.out.printf("[PM] receives message from [%s %s] -> sends to ALL%n",
                shortRole(from.getRole()), from.getName());
        for (List<TeamMember> list : byRole.values()) {
            for (TeamMember m : list) {
                if (m != from) {
                    m.receive(message, from.getName(), from.getRole());
                }
            }
        }
    }

    private TeamMember pickPreferred(Role role) {
        List<TeamMember> list = byRole.get(role);
        if (list == null || list.isEmpty()) return null;

        if (role == Role.TESTER) {
            for (TeamMember m : list) {
                if (m.getName().equalsIgnoreCase("Ana")) return m;
            }
        }
        return list.get(0);
    }

    private String shortRole(Role r) {
        return switch (r) {
            case DEVELOPER -> "Dev";
            case TESTER -> "Tester";
            case MANAGER -> "Gerente";
        };
    }
}
