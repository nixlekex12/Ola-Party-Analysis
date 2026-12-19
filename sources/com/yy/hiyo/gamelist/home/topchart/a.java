package com.yy.hiyo.gamelist.home.topchart;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.e;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.g;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.h;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends k implements d {

    @NotNull
    public static final C1924a f = null;

    @Nullable
    private HomeTopChartWindow a;

    @NotNull
    private String b;
    private boolean c;

    @NotNull
    private List<g> d;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.topchart.a$a, reason: collision with other inner class name */
    public static final class C1924a {
        private C1924a() {
        }

        public /* synthetic */ C1924a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h.a {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.item.topchart.h.a
        public void a(@NotNull List<g> r3) {
            Intrinsics.checkNotNullParameter(r3, "list");
            a.uO(this.a, r.X0(r3));
            a.tO(this.a, r3);
        }
    }

    static {
        f = new C1924a(null);
    }

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = "";
        this.d = new ArrayList();
        r2.getContext();
    }

    public static final /* synthetic */ void tO(a r0, List r1) {
        r0.xO(r1);
    }

    public static final /* synthetic */ void uO(a r0, List r1) {
        r0.d = r1;
    }

    private final void wO() {
        h.a.c(new b(this));
    }

    private final void xO(List<g> r2) {
        HomeTopChartWindow r0 = this.a;
        if (r0 == null) goto L10;
        r0.setData(r2);
        if (this.c == true) goto L11;
        this.c = true;
        vO(0);
        HomeTopChartWindow r3 = this.a;
        if (r3 == null) goto L12;
        r3.wc();
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.d
    public void Ha(int r1) {
        vO(r1);
        HomeTopChartWindow r2 = this.a;
        if (r2 == null) goto L6;
        r2.uc();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.d
    public void Ni(int r4) {
        if (this.d.size() <= r4) goto L6;
        com.yy.base.logger.m.l("HomeTopChartController", "exposurePage position:" + r4, new Object[0]);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "rankpage_tab_click").p("topentrance_gid", this.b).p("topchart_tab_id", String.valueOf(this.d.get(r4).d())));
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.d
    public void f() {
        HomeTopChartWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L17;
        this.c = false;
        this.d = new ArrayList();
        Object r6 = r5.obj;
        if ((r6 instanceof String) == false) goto L12;
        String r7 = (String) r6;
    L13:
        if (r7 != null) goto L15;
        r7 = "";
    L15:
        this.b = r7;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        HomeTopChartWindow r8 = new HomeTopChartWindow(r1, this.b, this);
        this.a = r8;
        this.mWindowMgr.r(r8, true);
        wO();
        return;
    L12:
        r7 = null;
        goto L13
    L17:
        return;
    L5:
        if (r5.what != com.yy.framework.core.d.SHOW_HOME_TOP_CHART) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        super.notify(r3);
        Object r0 = r3.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (e.e != r3.a) goto L19;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r0).booleanValue() == false) goto L20;
        com.yy.base.logger.m.l("HomeTopChartController", "notify: N_FOREGROUND_CHANGE", new Object[0]);
        HomeTopChartWindow r4 = this.a;
        if (r4 == null) goto L21;
        Integer r5 = r4.getCurrentPagePosition();
        if (r5 == null) goto L22;
        int r6 = r5.intValue();
        if (r6 < 0) goto L23;
        vO(r6);
        HomeTopChartWindow r7 = this.a;
        if (r7 == null) goto L24;
        r7.uc();
        return;
    L24:
        return;
    L23:
        return;
    L22:
        return;
    L21:
        return;
    L20:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@NotNull AbstractWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "abstractWindow");
        super.onWindowAttach(r2);
        z.i().p(e.e, this);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@NotNull AbstractWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "abstractWindow");
        super.onWindowDetach(r3);
        z.i().t(e.e, this);
        if (Intrinsics.c(this.a, r3) == false) goto L6;
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r3) {
        super.onWindowHidden(r3);
        com.yy.base.logger.m.l("HomeTopChartController", "onWindowHidden", new Object[0]);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r3) {
        super.onWindowShown(r3);
        com.yy.base.logger.m.l("HomeTopChartController", "onWindowShown", new Object[0]);
        HomeTopChartWindow r4 = this.a;
        if (r4 == null) goto L12;
        Integer r5 = r4.getCurrentPagePosition();
        if (r5 == null) goto L13;
        int r6 = r5.intValue();
        if (r6 < 0) goto L14;
        vO(r6);
        HomeTopChartWindow r7 = this.a;
        if (r7 == null) goto L15;
        r7.uc();
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    public final void vO(int r4) {
        if (this.d.size() <= r4) goto L6;
        com.yy.base.logger.m.l("HomeTopChartController", "exposurePage position:" + r4, new Object[0]);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "second_pg_show").p("topentrance_gid", this.b).p("topchart_tab_id", String.valueOf(this.d.get(r4).d())));
        return;
    }
}
