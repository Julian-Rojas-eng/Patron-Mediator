/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import mediator.Mediator;

public class Developer extends TeamMember {
    public Developer(String name, Mediator mediator) {
        super(name, Role.DEVELOPER, mediator);
    }
}
