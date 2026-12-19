package com.yy.hiyo.gamelist.home.topchart.page.otherpage;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends YYConstraintLayout implements com.yy.hiyo.gamelist.home.topchart.page.a {

    @NotNull
    public static final C1929a g = null;

    @NotNull
    private static final String h = null;

    @NotNull
    private final Context d;

    @NotNull
    private g f;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.topchart.page.otherpage.a$a, reason: collision with other inner class name */
    public static final class C1929a {
        private C1929a() {
        }

        public /* synthetic */ C1929a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new C1929a(null);
        h = "LatestPage";
    }

    public a(@NotNull Context r2, @NotNull g r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "gameRank");
        super(r2);
        this.d = r2;
        this.f = r3;
        r3();
    }

    private final void r3() {
        m.l(h, "createView", new Object[0]);
        View.inflate(this.d, R.layout.layout_home_page_top_charts_trending_list, this);
        ((CommonStatusLayout) findViewById(R.id.csl_status)).showNoData();
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    public void clear() {
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    public int getType() {
        return this.f.d();
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    public void j3(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        this.f = r2;
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    public void t0(boolean r1) {
        com.yy.hiyo.gamelist.home.topchart.page.a.C1925a.a(this, r1);
    }
}
