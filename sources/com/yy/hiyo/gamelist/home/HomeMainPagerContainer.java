package com.yy.hiyo.gamelist.home;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes8.dex */
public class HomeMainPagerContainer extends YYFrameLayout implements s {
    private u a;
    private com.yy.hiyo.gamelist.home.guide.e b;
    private com.yy.hiyo.gamelist.home.ui.m c;

    public HomeMainPagerContainer(Context r1) {
        super(r1);
        gc(null);
    }

    public HomeMainPagerContainer(Context r1, AttributeSet r2) {
        super(r1, r2);
        gc(r2);
    }

    public HomeMainPagerContainer(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        gc(r2);
    }

    private void gc(@Nullable AttributeSet r2) {
        X2CUtils.mergeInflate(getContext(), getLayoutId(), this);
        this.b = (com.yy.hiyo.gamelist.home.guide.e) findViewById(R.id.top_guide_view);
        com.yy.hiyo.gamelist.home.ui.m r3 = new com.yy.hiyo.gamelist.home.ui.m();
        this.c = r3;
        r3.b(this);
    }

    @Override // com.yy.hiyo.gamelist.home.s
    public void C7(boolean r1, boolean r2) {
        this.a.onHomeMainShow();
        this.b.onHomeMainShow();
    }

    @Override // com.yy.hiyo.gamelist.home.s
    public void K() {
        this.a.K();
    }

    @Override // com.yy.hiyo.gamelist.home.s
    public void R4(String r2) {
        this.c.c(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.s
    public ViewGroup getContainer() {
        return this;
    }

    @Override // com.yy.hiyo.gamelist.home.s
    public com.yy.hiyo.gamelist.home.guide.e getGuideView() {
        return this.b;
    }

    protected int getLayoutId() {
        return R.layout.home_main_page_container_new;
    }

    @Override // com.yy.hiyo.gamelist.home.s
    public u getMainPage() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected boolean hc() {
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        com.yy.base.logger.m.l("FTHomePage.List HomeMainPagerContainer", "onWindowInvisible()", new Object[0]);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        com.yy.base.logger.m.l("FTHomePage.List HomeMainPagerContainer", "onWindowRealVisible()", new Object[0]);
    }

    public <T extends u> void setMainPage(T r4) {
        com.yy.base.logger.m.l("FTHomePage.List HomeMainPagerContainer", "setMainPage from %s, to %s", new Object[]{this.a, r4});
        this.a = r4;
        if (hc() == false) goto L8;
        View r0 = findViewById(R.id.main_list_holder);
        if ((r0 instanceof YYPlaceHolderView) == false) goto L9;
        ((YYPlaceHolderView) r0).c((View) r4);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.s
    public void y3(int r2) {
        this.a.d0(r2);
    }
}
