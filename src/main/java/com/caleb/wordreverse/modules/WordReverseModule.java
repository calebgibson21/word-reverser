package com.caleb.wordreverse.modules;

import com.caleb.wordreverse.WordReverseAddon;
import meteordevelopment.meteorclient.events.game.SendMessageEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringListSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

import java.util.List;
import java.util.regex.Pattern;

public class WordReverseModule extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<List<String>> whitelistWords = sgGeneral.add(new StringListSetting.Builder()
        .name("whitelist-words")
        .description("Words to reverse when sending chat messages.")
        .defaultValue(List.of())
        .build()
    );

    private final Setting<Boolean> caseSensitive = sgGeneral.add(new BoolSetting.Builder()
        .name("case-sensitive")
        .description("Whether word matching should be case-sensitive.")
        .defaultValue(false)
        .build()
    );

    public WordReverseModule() {
        super(WordReverseAddon.CATEGORY, "word-reverser", "Reverses whitelisted words in outgoing chat messages.");
    }

    @EventHandler
    private void onSendMessage(SendMessageEvent event) {
        String msg = event.message;

        for (String word : whitelistWords.get()) {
            if (word.isEmpty()) continue;

            String flags = caseSensitive.get() ? "" : "(?i)";
            String pattern = flags + "\\b" + Pattern.quote(word) + "\\b";

            msg = Pattern.compile(pattern).matcher(msg).replaceAll(match -> {
                String matched = match.group();
                return new StringBuilder(matched).reverse().toString();
            });
        }

        event.message = msg;
    }
}
