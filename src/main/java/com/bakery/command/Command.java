package com.bakery.command;

public interface Command {
    void execute();
    void undo();
}