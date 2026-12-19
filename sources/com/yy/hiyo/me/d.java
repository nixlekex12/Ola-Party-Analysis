package com.yy.hiyo.me;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.pagechange.PageStateReportService;
import com.yy.base.memoryrecycle.views.g;
import com.yy.base.sword.SwordHelper;
import com.yy.framework.core.m;
import com.yy.hiyo.me.drawer.l;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements IHomeTabModule {

    @NotNull
    private final m a;

    @NotNull
    private final com.yy.hiyo.me.mine.a b;

    @NotNull
    private final IHomeTabModule.TabStatus c;

    public d(@NotNull m r4) {
        Intrinsics.checkNotNullParameter(r4, "env");
        this.a = r4;
        this.b = new com.yy.hiyo.me.mine.a(r4);
        this.c = new IHomeTabModule.TabStatus(HomeNaviType.ME, null, 2, null);
    }

    private final com.yy.hiyo.me.mine.b a() {
        l r0 = this.b.xO();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.me.mine.MinePage");
        return (com.yy.hiyo.me.mine.b) r0;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public String currentSubTabId() {
        return IHomeTabModule.a.a(this);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public IHomeTabModule.TabStatus getTabStatus() {
        return this.c;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public View getView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        l r3 = this.b.xO();
        Intrinsics.checkNotNullExpressionValue(r3, "meController.homeDrawerPage");
        return r3;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public boolean onBackPress() {
        return IHomeTabModule.a.d(this);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabClick(boolean r1) {
        IHomeTabModule.a.e(this, r1);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabHide(boolean r3) {
        this.b.Xc();
        this.b.xO().Uc();
        this.b.xO().Cc();
        if (com.yy.appbase.unifyconfig.config.opt.crash.a.h() == true) goto L5;
        return;
    L5:
        if ((this.b.xO() instanceof g) == false) goto L11;
        l r4 = this.b.xO();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.IRecycleView");
        r4.onWindowInvisible();
        l r5 = this.b.xO();
        if (r5 == null) goto L12;
        r5.setTag(R.id.yy_page_is_unselect_id, Boolean.TRUE);
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabShow(boolean r3) {
        i.C("HomePersonDrawer");
        PageStateReportService.a.j("HomePersonDrawer");
        SwordHelper.updateVisibleWindow("HomeMine");
        a().vd(true);
        this.b.xO().Vc();
        if (com.yy.appbase.unifyconfig.config.opt.crash.a.h() == true) goto L5;
        return;
    L5:
        if ((this.b.xO() instanceof g) == false) goto L12;
        l r4 = this.b.xO();
        if (r4 == null) goto L9;
        r4.setTag(R.id.yy_page_is_unselect_id, null);
    L9:
        l r5 = this.b.xO();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.IRecycleView");
        r5.onWindowRealVisible();
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTrimMemory() {
    }
}
