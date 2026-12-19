package com.yy.game.main.model;

import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final List<String> b = null;

    static {
        a = new c();
        b = new ArrayList();
    }

    private c() {
    }

    public static /* synthetic */ void a() {
        d();
    }

    public static /* synthetic */ void b(List r0) {
        g(r0);
    }

    private static final void d() {
        List r0 = com.yy.base.utils.json.a.i(com.yy.base.utils.filestorage.b.l().t(true, "file_pk_game_count"), String.class);     // Catch: Exception -> L5
        List<String> r1 = b;     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "list");     // Catch: Exception -> L5
        r1.addAll(r0);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    private final void f(final List<String> r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("saveToFile data= ");
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.size());
    L6:
        r0.append(r1);
        com.yy.base.logger.m.l("GameAppFlyerFirebaseHelper", r0.toString(), new Object[0]);
        u.q(new a(r4));
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void g(List r3) {
        String r4 = com.yy.base.utils.json.a.o(r3);
        com.yy.base.utils.filestorage.b.l().D(true, r4, "file_pk_game_count");
    }

    public final void c() {
        com.yy.base.logger.m.l("GameAppFlyerFirebaseHelper", "loadFromLocal", new Object[0]);
        u.q(new b());
    }

    public final void e(@Nullable com.yy.hiyo.game.service.bean.j r6) {
        boolean r0 = true;
        if (r6 == null) goto L9;
        GameInfo r2 = r6.getGameInfo();
        if (r2 == null) goto L9;
        if (r2.getGameMode() != 1) goto L9;
    L10:
        if (r0 == false) goto L37;
        List<String> r1 = b;
        GameInfo r3 = r6.getGameInfo();
        String r4 = null;
        if (r3 == null) goto L14;
        String r5 = r3.gid;
    L16:
        if (r.Y(r1, r5) == false) goto L19;
        com.yy.base.logger.m.l("GameAppFlyerFirebaseHelper", "reportGameStart return", new Object[0]);
        return;
    L19:
        GameInfo r7 = r6.getGameInfo();
        if (r7 == null) goto L22;
        r4 = r7.gid;
    L22:
        if (r4 != null) goto L24;
        r4 = "";
    L24:
        r1.add(r4);
        f(r1);
        int r8 = r1.size();
        com.yy.base.logger.m.l("GameAppFlyerFirebaseHelper", "pk gameStartCounts" + r8, new Object[0]);
        if ((r8 % 3) != 0) goto L28;
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("pk_game_total_kuanshu_3"));
    L28:
        if ((r8 % 6) != 0) goto L31;
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("pk_game_total_kuanshu_6"));
    L31:
        if ((r8 % 4) != 0) goto L34;
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("pk_game_total_kuanshu_4"));
    L34:
        if ((r8 % 5) != 0) goto L38;
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("pk_game_total_kuanshu_5"));
        return;
    L38:
        return;
    L14:
        r5 = null;
        goto L16
    L37:
        return;
    L9:
        r0 = false;
        goto L10
    }
}
