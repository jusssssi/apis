package com.bakery.command;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Stack;

public class OrderInvoker {
    private static final Logger logger = LogManager.getLogger(OrderInvoker.class);
    private Stack<Command> commandHistory = new Stack<>();

    public void executeCommand(Command command) {
        logger.info("Executing command");
        command.execute();
        commandHistory.push(command);
    }

    public void undoLastCommand() {
        if (!commandHistory.isEmpty()) {
            logger.info("Undoing last command");
            Command command = commandHistory.pop();
            command.undo();
        } else {
            logger.warn("No commands to undo");
        }
    }
}