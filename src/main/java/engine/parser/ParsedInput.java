package engine.parser;

import engine.command.Command; // Χρειαζόμαστε αυτό για να αναγνωρίζει το Command

public record ParsedInput(Command command, String[] args) {}