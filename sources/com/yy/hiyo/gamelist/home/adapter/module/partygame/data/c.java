package com.yy.hiyo.gamelist.home.adapter.module.partygame.data;

import com.yy.base.logger.m;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    public static /* synthetic */ void b(c r1, String r2, String r3, String r4, String r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = "";
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = "";
    L9:
        if ((r6 & 8) == 0) goto L11;
        r5 = "";
    L11:
        r1.a(r2, r3, r4, r5);
    }

    public final void a(@NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r6, "function");
        Intrinsics.checkNotNullParameter(r7, "roomId");
        Intrinsics.checkNotNullParameter(r8, "gid");
        Intrinsics.checkNotNullParameter(r9, "roomState");
        boolean r2 = false;
        m.l("PartyGameTrack", "function=" + r6 + ", roomId=" + r7, new Object[0]);
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", r6);
        if (r7.length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L9;
        r10.p("room_id", r7);
    L9:
        if (r8.length() <= 0) goto L11;
        boolean r11 = true;
    L12:
        if (r11 == false) goto L15;
        r10.p("gid", r8);
    L15:
        if (r9.length() <= 0) goto L17;
        r2 = true;
    L17:
        if (r2 == false) goto L19;
        r10.p("room_state", r9);
    L19:
        i.O(r10);
        return;
    L11:
        r11 = false;
        goto L12
    L5:
        r1 = false;
        goto L6
    }
}
