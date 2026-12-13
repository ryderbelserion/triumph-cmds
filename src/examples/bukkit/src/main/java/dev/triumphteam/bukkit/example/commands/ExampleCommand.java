package dev.triumphteam.bukkit.example.commands;

import dev.triumphteam.cmd.core.annotations.Command;
import dev.triumphteam.cmd.core.annotations.NamedArguments;
import dev.triumphteam.cmd.core.annotations.Suggestion;
import dev.triumphteam.cmd.core.argument.keyed.Arguments;
import dev.triumphteam.cmd.core.extension.command.CommandExecuteResult;
import dev.triumphteam.cmd.core.message.MessageKey;
import dev.triumphteam.cmd.core.message.context.InvalidCommandContext;
import dev.triumphteam.cmd.core.suggestion.SuggestionContext;
import org.bukkit.command.CommandSender;
import org.jspecify.annotations.NonNull;
import java.util.Arrays;
import java.util.List;

@Command(value = "example", alias = "ev")
public class ExampleCommand {

    // Local suggestions, method-based suggestions that are only available for this command.
    @Suggestion("name.suggestion")
    public List<String> nameSuggestions(@NonNull final SuggestionContext<CommandSender> context) {
        return Arrays.asList("John", "Jane", "Josh");
    }

    // Usage is the same as others.
    @Command(value = "foo", alias = "foobar")
    @NamedArguments("query-parameters")
    public void executeFoo(final CommandSender sender, @Suggestion("people") final String name, final Arguments age) {
        sender.sendRichMessage("<red>Name: %s, Age: %s".formatted(name, age.getArgument("r", Integer.class).orElse(-1)));
    }

    // Allowing a return type for commands where you can send messages using the internal registry.
    // Success will act like it was returning void, failure has a factory to send messages and create message contexts.
    @Command
    public CommandExecuteResult<CommandSender> execute(final CommandSender sender) {
        sender.sendRichMessage("<red>Sent!");

        return CommandExecuteResult.failure((messageSender, sender1, meta) -> messageSender.sendMessage(MessageKey.UNKNOWN_COMMAND, sender1, new InvalidCommandContext(meta, "", "example")));
    }

    @Command("bar")
    public void executeBar(final CommandSender sender, @Suggestion("people") final String name, @Suggestion("radius") final int age) {
        sender.sendRichMessage("<red>Name: %s, Age: %s".formatted(name, age));
    }

    @Command(value = "no-args", alias = "no-args-alias")
    public class SubCommand {

        @Command
        public void execute(final CommandSender sender) {
            sender.sendRichMessage("<red>There is no arguments!");
        }

        @Command(value = "foo", alias = "foo-inner-alias")
        public void executeFoo(final CommandSender sender, @Suggestion("people") final String name, @Suggestion("radius") final int age) {
            sender.sendRichMessage("<red>Name: %s, Age: %s".formatted(name, age));
        }

        @Command(value = "inner", alias = "inner-alias")
        public class SubSubCommand {

            @Command
            public void executeFoo(final CommandSender sender, @Suggestion("people") final String name) {
                sender.sendRichMessage("<red>Name: %s".formatted(name));
            }

            @Command(value = "foo", alias = "other-alias")
            public void executeFoo(final CommandSender sender, @Suggestion("people") final String name, @Suggestion("radius") final int age) {
                sender.sendRichMessage("<red>Name: %s, Age: %s".formatted(name, age));
            }
        }
    }
}