package com.yy.hiyo.channel.component.spaceroomprofile;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    @NotNull
    public static final g a = null;

    static {
        a = new g();
    }

    private g() {
    }

    private final com.yy.yylite.commonbase.hiido.a a(String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(eventId)");
        return r3;
    }

    public final void b(@Nullable String r4, @Nullable String r5, @Nullable String r6, boolean r7) {
        com.yy.yylite.commonbase.hiido.a r8 = a("20028823").p("function_id", "close_mic_click").p("room_id", r4).p("user_role", r6);
        if (r7 == false) goto L5;
        String r9 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("seat_state", r9).p("source", "1").p("gid", r5));
        return;
    L5:
        r9 = "0";
        goto L6
    }

    public final void c(@Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7) {
        com.yy.yylite.commonbase.hiido.i.O(a("20028823").p("function_id", "mute_click").p("room_id", r4).p("user_role", r6).p("gid", r5).p("source", "1").p("mute_state", r7));
    }
}
