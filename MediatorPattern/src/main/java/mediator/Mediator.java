/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mediator;

import model.Role;
import model.TeamMember;

public interface Mediator {
    void register(TeamMember member);
    void sendToRole(String message, TeamMember from, Role targetRole);
    void broadcast(String message, TeamMember from);
    void sendToMemberByName(String message, TeamMember from, String targetName);
}
