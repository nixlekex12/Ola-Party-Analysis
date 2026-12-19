package com.yy.hiyo.channel.component.updatetip;

import com.yy.yylite.commonbase.hiido.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a a(String r2) {
        return com.yy.yylite.commonbase.hiido.a.o().d(r2);
    }

    public final void b(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "room_channel_FAQ_ent_click");
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r6 = r1.p("room_id", r4);
        if (r6 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("gid", r5);
    L10:
        i.O(r7);
        return;
    L9:
        r7 = null;
        goto L10
    }
}
