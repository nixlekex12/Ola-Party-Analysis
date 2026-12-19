package com.yy.hiyo.gamelist.home.topchart;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends YYConstraintLayout {

    @NotNull
    public static final a l = null;

    @NotNull
    private static final String m = null;
    private static final long n = 0;

    @NotNull
    private final Context d;

    @Nullable
    private final d f;

    @NotNull
    private final com.yy.hiyo.gamelist.home.topchart.tabview.b g;

    @Nullable
    private CommonStatusLayout h;

    @Nullable
    private SimpleTitleBar i;
    private YYPlaceHolderView j;

    @NotNull
    private final Runnable k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements View.OnClickListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r1) {
            d r2 = c.s3(this.a);
            if (r2 == null) goto L6;
            r2.f();
            return;
        }
    }

    static {
        l = new a(null);
        m = "HomeCoinGamePage";
        n = 10000;
    }

    public c(@NotNull Context r2, @NotNull String r3, @NotNull d r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "topEntranceGid");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2);
        this.d = r2;
        this.f = r4;
        this.g = new com.yy.hiyo.gamelist.home.topchart.tabview.b(r2, r3, r4);
        u3();
        this.k = new com.yy.hiyo.gamelist.home.topchart.b(this);
    }

    public static /* synthetic */ void r3(c r0) {
        w3(r0);
    }

    public static final /* synthetic */ d s3(c r0) {
        return r0.f;
    }

    private final void u3() {
        m.l(m, "createView", new Object[0]);
        View.inflate(this.d, R.layout.layout_home_page_top_chart_game, this);
        View r0 = findViewById(R.id.topChartViewHolder);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.topChartViewHolder)");
        this.j = (YYPlaceHolderView) r0;
        this.h = (CommonStatusLayout) findViewById(R.id.csl_status);
        this.i = (SimpleTitleBar) findViewById(R.id.stbHomeTopChartTitleBar);
        if (g.N(com.yy.base.g.b) == true) goto L7;
        CommonStatusLayout r1 = this.h;
        if (r1 == null) goto L8;
        r1.showNetworkError();
    L8:
        SimpleTitleBar r2 = this.i;
        if (r2 == null) goto L11;
        r2.setLeftTitle(x0.k(R.string.home_top_chart_title));
    L11:
        SimpleTitleBar r3 = this.i;
        YYPlaceHolderView r4 = null;
        if (r3 == null) goto L14;
        TextView r5 = r3.getLeftTextView();
    L15:
        if (r5 == null) goto L18;
        r5.setTypeface(Typeface.DEFAULT_BOLD);
    L18:
        SimpleTitleBar r6 = this.i;
        if (r6 == null) goto L21;
        r6.C3(R.drawable.icon_nav_back, new b(this));
    L21:
        YYPlaceHolderView r7 = this.j;
        if (r7 != null) goto L24;
        Intrinsics.x("topChartViewHolder");
    L25:
        r4.c(this.g);
        return;
    L24:
        r4 = r7;
        goto L25
    L14:
        r5 = null;
        goto L15
    L7:
        showLoading();
        goto L8
    }

    private static final void w3(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        CommonStatusLayout r2 = r1.h;
        if (r2 == null) goto L6;
        r2.showError();
        return;
    }

    public final int getCurrentPagePosition() {
        return this.g.getCurrentPagePosition();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull List<com.yy.hiyo.gamelist.home.adapter.item.topchart.g> r3) {
        Intrinsics.checkNotNullParameter(r3, "list");
        u.Z(this.k);
        CommonStatusLayout r0 = this.h;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        this.g.setData(r3);
    }

    public final void showLoading() {
        CommonStatusLayout r0 = this.h;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        u.Z(this.k);
        u.X(this.k, n);
    }

    public final void t3() {
        this.g.jc();
    }

    public final void v3() {
        this.g.lc();
    }
}
