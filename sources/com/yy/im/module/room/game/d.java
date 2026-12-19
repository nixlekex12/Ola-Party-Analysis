package com.yy.im.module.room.game;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    public final void a(@NotNull String r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        int r1 = (r7 / 4) + 1;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "game_content_click").p("gid", r6).p("row_id", String.valueOf(r1)).p("line_id", String.valueOf((r7 % 4) + 1)).p("if_download", "1"));
    }

    public final void b(int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gids");
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "game_content_show").p("gid", r5);
        if (r4 != 2) goto L5;
        String r7 = "playwithfriends";
    L7:
        if ((!h.C(r7)) == false) goto L9;
        r6.p("referer", r7);
    L9:
        i.O(r6);
        return;
    L5:
        r7 = "";
        goto L7
    }
}
