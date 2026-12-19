package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare;

import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class q implements h0 {
    private final List<String> a;
    private final List<String> b;

    public q() {
        List<String> r0 = Arrays.asList(new String[]{"GAME_PREPARE", "GAMING", "GAME_FAIL", "GAME_LOADING", "GAME_NOT_SUPPORT"});
        this.a = r0;
        ArrayList r1 = new ArrayList(r0);
        this.b = r1;
        r1.add("NORMAL");
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.h0
    public boolean a(String r2) {
        return !r2.equals("GAMING");
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.h0
    public boolean b(String r2) {
        return this.b.contains(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.h0
    public boolean c(String r2) {
        return this.a.contains(r2);
    }
}
