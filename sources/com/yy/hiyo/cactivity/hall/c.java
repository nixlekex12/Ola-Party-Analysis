package com.yy.hiyo.cactivity.hall;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import com.yy.hiyo.cactivity.mine.CommonActListView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.RecommendFlag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends CommonActListView {

    @NotNull
    private final String h;

    public c(@NotNull String r2, int r3, @NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r2, "tabId");
        Intrinsics.checkNotNullParameter(r4, "context");
        super(new HallListService(r2, r3), r4, r5);
        this.h = r2;
    }

    public /* synthetic */ c(String r1, int r2, Context r3, AttributeSet r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = RecommendFlag.RF_NONE.getValue();
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = null;
    L8:
        this(r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.cactivity.mine.CommonActListView
    protected void Fc() {
        super.Fc();
        com.yy.hiyo.cactivity.base.report.a r0 = com.yy.hiyo.cactivity.base.report.a.a;
        if (r0.a() == 0) goto L6;
        double r1 = (SystemClock.elapsedRealtime() - r0.a()) / 1000;
        r0.q(0);
        r0.i(String.valueOf(r1));
        return;
    }

    @Override // com.yy.hiyo.cactivity.mine.CommonActListView
    @NotNull
    public ActItemSource getSource() {
        return ActItemSource.Discover;
    }

    @Override // com.yy.hiyo.cactivity.mine.CommonActListView, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.cactivity.mine.CommonActListView, com.yy.hiyo.cactivity.mine.base.b
    public void onShow() {
        super.onShow();
        com.yy.hiyo.cactivity.base.report.a.a.m(this.h);
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout
    public void showError() {
        super.showError();
        com.yy.hiyo.cactivity.base.report.a.a.q(0);
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout
    public void showNoData() {
        super.showNoData();
        com.yy.hiyo.cactivity.base.report.a.a.q(0);
    }
}
