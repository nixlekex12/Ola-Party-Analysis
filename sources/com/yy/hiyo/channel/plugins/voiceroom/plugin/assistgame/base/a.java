package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.base;

import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @JvmStatic
    @NotNull
    public static final GameRole a(int r1) {
        if (r1 == 1) goto L9;
        if (r1 == 2) goto L11;
        return GameRole.AUDIENCE;
    L11:
        return GameRole.ASSISTANT;
    L9:
        return GameRole.PLAYER;
    }
}
