package com.yy.voice.yyvoicemanager.yyvoicesdk;

import android.content.Context;
import com.yy.base.logger.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d {
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private Context c;

    public d(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        this.a = 600000;
        this.b = "FTVoice_YYVoiceHandler";
        this.c = r5;
        m.l("FTVoice_YYVoiceHandler", "init YYVoiceHandler uid:" + com.yy.appbase.account.b.n(), new Object[0]);
    }
}
