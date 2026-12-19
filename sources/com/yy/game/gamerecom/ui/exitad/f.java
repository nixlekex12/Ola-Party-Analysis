package com.yy.game.gamerecom.ui.exitad;

import android.text.SpannableStringBuilder;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.a1;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    public final void a(@NotNull String r6, @NotNull String r7, @NotNull String r8, int r9) {
        Intrinsics.checkNotNullParameter(r6, "sourceGid");
        Intrinsics.checkNotNullParameter(r7, "gid");
        Intrinsics.checkNotNullParameter(r8, "ruleId");
        if (a1.h() != 2) goto L5;
        String r1 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131037").p("function_id", "game_exit_page_content_click").p("rule_id", r8).p("gid", r7).p("lattice_id", String.valueOf(r9)).p("source_gid", r6).p("form", r1));
        return;
    L5:
        r1 = "1";
        goto L6
    }

    public final void b(@NotNull String r10, @NotNull List<? extends com.yy.game.gamerecom.bean.a> r11) {
        Intrinsics.checkNotNullParameter(r10, "sourceGid");
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        if (a1.h() != 2) goto L5;
        String r0 = "2";
    L6:
        SpannableStringBuilder r1 = new SpannableStringBuilder();
        int r2 = r11.size();
        int r3 = 0;
        Iterator<T> r12 = r11.iterator();
    L8:
        if (r12.hasNext() == false) goto L20;
        Object r4 = r12.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L12;
        r.v();
    L12:
        com.yy.game.gamerecom.bean.a r6 = (com.yy.game.gamerecom.bean.a) r4;
        if ((r6 instanceof com.yy.game.gamerecom.bean.c) == false) goto L19;
        if (r3 >= (r2 - 1)) goto L17;
        String r7 = "#";
    L18:
        StringBuilder r8 = new StringBuilder();
        r8.append(r3);
        r8.append('$');
        com.yy.game.gamerecom.bean.c r9 = (com.yy.game.gamerecom.bean.c) r6;
        r8.append(r9.b());
        r8.append('$');
        r8.append(r9.d());
        r8.append(r7);
        r1.append(r8.toString());
        goto L19
    L17:
        r7 = "";
    L19:
        r3 = r5;
        goto L8
    L20:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131037").p("function_id", "game_exit_page_content_show").p("content_show", r1.toString()).p("source_gid", r10).p("form", r0));
        return;
    L5:
        r0 = "1";
        goto L6
    }

    public final void c(@NotNull String r5, @NotNull Map<String, String> r6) {
        Intrinsics.checkNotNullParameter(r5, "sourceGid");
        Intrinsics.checkNotNullParameter(r6, "extra");
        if (a1.h() != 2) goto L5;
        String r0 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131037").p("function_id", "game_exit_page_quit_click").p("source_gid", r5).p("form", r0).q(r6));
        return;
    L5:
        r0 = "1";
        goto L6
    }

    public final void d(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "sourceGid");
        if (a1.h() != 2) goto L5;
        String r0 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131037").p("function_id", "game_exit_page_refresh_click").p("source_gid", r5).p("form", r0));
        return;
    L5:
        r0 = "1";
        goto L6
    }
}
