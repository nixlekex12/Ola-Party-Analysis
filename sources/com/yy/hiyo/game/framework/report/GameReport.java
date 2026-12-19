package com.yy.hiyo.game.framework.report;

import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.base.metric.StatReporter;
import com.yy.base.utils.d1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.GamePlayInfo;
import com.yy.hiyo.game.service.bean.j;
import com.yy.yylite.commonbase.hiido.CalActionDefine;
import com.yy.yylite.commonbase.hiido.HiidoGroupReporter;
import com.yy.yylite.commonbase.hiido.HiidoNormalEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameReport {

    @NotNull
    private String a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    @Nullable
    private j e;

    @NotNull
    private String f;

    public GameReport() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.f = "";
    }

    private final long b(GamePlayInfo r4) {
        Integer r0 = r4.e().f();
        if (r0 == null) goto L10;
        if (r0.intValue() != 1) goto L10;
        return r4.h();
    L10:
        if (r0 == null) goto L17;
        if (r0.intValue() != 3) goto L17;
        return r4.i();
    L17:
        if (r0 != null) goto L20;
        return 0;
    L20:
        if (r0.intValue() == 4) goto L22;
        return 0;
    L22:
        return r4.j();
    }

    private final String c(int r2) {
        if (r2 != 1) goto L5;
        return "init";
    L5:
        if (r2 != 3) goto L7;
        return "load";
    L7:
        if (r2 != 4) goto L9;
        return "running";
    L9:
        if (r2 == 5) goto L12;
        return "";
    L12:
        return "exit";
    }

    private final boolean e(j r5) {
        if (r5 == null) goto L12;
        GameInfo r6 = r5.getGameInfo();
        List<GamePlayInfoDBBean> r0 = ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).v();
        Intrinsics.checkNotNullExpressionValue(r0, "getModule(GameInfoModule::class.java).allPlayInfos");
        Iterator<T> r1 = r0.iterator();
    L5:
        if (r1.hasNext() == false) goto L20;
        GamePlayInfoDBBean r2 = (GamePlayInfoDBBean) r1.next();
        if (Intrinsics.c(r2.c(), r6.gid) == false) goto L5;
        if (Intrinsics.c(r2.f(), r6.getModulerVer()) == false) goto L5;
        return false;
    L20:
        return true;
    L12:
        return true;
    }

    public static /* synthetic */ void i(GameReport r0, int r1, long r2, String r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L5;
        r4 = "";
    L5:
        r0.h(r1, r2, r4);
    }

    public static /* synthetic */ void m(GameReport r0, int r1, long r2, String r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L5;
        r4 = "";
    L5:
        r0.l(r1, r2, r4);
    }

    private final void n(final String r3, final int r4) {
        c.a.c(r3, new GameReport$reportWhenStartGameError$1(r4, r3));
    }

    private final void o(final String r3, final int r4) {
        c.a.c(r3, new GameReport$reportWhenStartRuntimeError$1(r4, r3));
    }

    public final void a() {
        HiidoGroupReporter.a.c(this.a);
    }

    public final void d() {
        StringBuilder r0 = new StringBuilder();
        r0.append(com.yy.appbase.account.b.n());
        r0.append('_');
        r0.append(System.currentTimeMillis());
        this.a = r0.toString();
    }

    public final void f(int r5, int r6, long r7, @NotNull GamePlayInfo r9, int r10, long r11) {
        Intrinsics.checkNotNullParameter(r9, "gamePlayInfo");
        HiidoNormalEvent r0 = new HiidoNormalEvent("game_play", "exit", this.a);
        HiidoNormalEvent r8 = r0.e("d1", this.b).e("d2", this.d).h("ud2", this.c).e("d3", String.valueOf(r5)).e("d4", String.valueOf(r6));
        Integer r12 = r9.e().f();
        if (r12 != null) goto L5;
        r12 = -1;
    L5:
        r8.e("d5", String.valueOf(r12.intValue())).e("d6", String.valueOf(r10)).e("d7", String.valueOf(r11)).j("v1", Long.valueOf(r7), CalActionDefine.SUM).h("ud1", this.f);
        HiidoGroupReporter r13 = HiidoGroupReporter.a;
        r13.i(r0);
        r13.d(r0);
    }

    public final void g(@NotNull GamePlayInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "gamePlayInfo");
        Integer r1 = r5.e().f();
        if (r1 != null) goto L5;
        r1 = 1;
    L5:
        HiidoNormalEvent r0 = new HiidoNormalEvent("game_play", c(r1.intValue()), this.a);
        HiidoNormalEvent r2 = r0.e("d1", this.b).e("d2", this.d).h("ud2", this.c);
        if (e(this.e) == false) goto L8;
        String r3 = "1";
    L9:
        r2.e("d5", r3).e("d3", String.valueOf(r5.g().f())).j("v1", Long.valueOf(b(r5)), CalActionDefine.SUM).h("ud1", this.f);
        HiidoGroupReporter r6 = HiidoGroupReporter.a;
        r6.i(r0);
        r6.d(r0);
        return;
    L8:
        r3 = "0";
        goto L9
    }

    public final void h(int r5, long r6, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "errMsg");
        HiidoNormalEvent r0 = new HiidoNormalEvent("game_play_init", "requestToken", this.a);
        r0.e("d1", this.b).e("d2", this.d).h("ud2", this.c).e("d3", String.valueOf(r5)).j("v1", Long.valueOf(r6), CalActionDefine.SUM);
        if (r8.length() <= 0) goto L5;
        boolean r7 = true;
    L6:
        if (r7 == false) goto L8;
        this.f = r8;
    L8:
        HiidoGroupReporter r9 = HiidoGroupReporter.a;
        r9.i(r0);
        r9.d(r0);
        return;
    L5:
        r7 = false;
        goto L6
    }

    public final void j(int r2, boolean r3, @Nullable Integer r4) {
        if (r3 == false) goto L9;
        com.yy.base.metric.a r5 = com.yy.base.metric.a.p.e();
        r5.w("hagoperf");
        r5.B("game_stage_start_game");
        r5.y(Integer.valueOf(r2));
        r5.A(r4);
        r5.E(this.b);
        r5.G(this.d);
        StatReporter.i(r5);
        if (r2 != 0) goto L6;
        return;
    L6:
        if (d1.g("game_report_log_when_startrt_error", false) == false) goto L11;
        n(this.b, r2);
        return;
    L11:
        return;
    }

    public final void k(int r5, long r6, boolean r8, @Nullable Integer r9) {
        HiidoNormalEvent r0 = new HiidoNormalEvent("game_play_init", "startRuntime", this.a);
        r0.e("d1", this.b).e("d2", this.d).h("ud2", this.c).e("d3", String.valueOf(r5)).e("d4", String.valueOf(r9)).j("v1", Long.valueOf(r6), CalActionDefine.SUM);
        HiidoGroupReporter r7 = HiidoGroupReporter.a;
        r7.i(r0);
        r7.d(r0);
        if (r5 != 0) goto L5;
        return;
    L5:
        if (r5 == 1) goto L12;
        if (r8 == true) goto L8;
        return;
    L8:
        if (d1.g("game_report_log_when_startrt_error", false) == false) goto L14;
        o(this.b, r5);
        return;
    L14:
        return;
    }

    public final void l(int r5, long r6, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "errMsg");
        HiidoNormalEvent r0 = new HiidoNormalEvent("game_play_init", "unzip", this.a);
        HiidoNormalEvent r7 = r0.e("d1", this.b).e("d2", this.d).h("ud2", this.c).e("d3", String.valueOf(r5));
        if (e(this.e) == false) goto L5;
        String r1 = "1";
    L6:
        r7.e("d5", r1).j("v1", Long.valueOf(r6), CalActionDefine.SUM);
        if (r8.length() <= 0) goto L9;
        boolean r9 = true;
    L10:
        if (r9 == false) goto L12;
        this.f = r8;
    L12:
        HiidoGroupReporter r10 = HiidoGroupReporter.a;
        r10.i(r0);
        r10.d(r0);
        return;
    L9:
        r9 = false;
        goto L10
    L5:
        r1 = "0";
        goto L6
    }

    public final void p(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void r(@Nullable j r1) {
        this.e = r1;
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }
}
