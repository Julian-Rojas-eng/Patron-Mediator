/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import mediator.Mediator;

public abstract class TeamMember {
    protected final String name;
    protected final Role role;
    protected final Mediator mediator;

    protected TeamMember(String name, Role role, Mediator mediator) {
        this.name = name;
        this.role = role;
        this.mediator = mediator;
        mediator.register(this);
    }

    public String getName() { return name; }
    public Role getRole() { return role; }

    public void sendToRole(String message, Role targetRole) {
        System.out.printf("[%s %s] -> \"%s\"%n", shortRole(role), name, message);
        mediator.sendToRole(message, this, targetRole);
    }

    public void sendToMember(String message, String targetName) {
        System.out.printf("[%s %s] -> \"%s\"%n", shortRole(role), name, message);
        mediator.sendToMemberByName(message, this, targetName);
    }

    public void sendToAll(String message) {
        System.out.printf("[%s %s] -> \"%s\"%n", shortRole(role), name, message);
        mediator.broadcast(message, this);
    }

    public void receive(String message, String fromName, Role fromRole) {
        System.out.printf("    [%s %s] received from [%s %s]: \"%s\"%n",
                shortRole(role), name, shortRole(fromRole), fromName, message);
    }

    protected String shortRole(Role r) {
        return switch (r) {
            case DEVELOPER -> "Dev";
            case TESTER -> "Tester";
            case MANAGER -> "Manager";
        };
    }
}

