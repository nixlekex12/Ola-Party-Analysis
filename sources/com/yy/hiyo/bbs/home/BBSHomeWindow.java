package com.yy.hiyo.bbs.home;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import com.yy.appbase.service.home.DiscoverPageType;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class BBSHomeWindow extends DefaultWindow {

    @NotNull
    private final DiscoveryPage discoveryPage;

    @NotNull
    private final BBSHomeContext mvpContext;

    public BBSHomeWindow(@NotNull Context r9, @NotNull g0 r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "callBacks");
        super(r9, r10, "BBSHomeWindow");
        BBSHomeContext r11 = new BBSHomeContext(r9);
        this.mvpContext = r11;
        DiscoveryPage r12 = new DiscoveryPage(r11);
        this.discoveryPage = r12;
        getBaseLayer().addView(r12);
        r12.setPresenter((i) r11.getPresenter(BBSPresenter.class));
        switchPage$default(this, DiscoverPageType.PEOPLE, false, -1, null, 0, 8, null);
    }

    public static /* synthetic */ void switchPage$default(BBSHomeWindow r6, DiscoverPageType r7, boolean r8, int r9, String r10, int r11, int r12, Object r13) {
        if ((r12 & 8) == 0) goto L5;
        r10 = "";
    L5:
        r6.switchPage(r7, r8, r9, r10, r11);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return com.yy.base.memoryrecycle.views.e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        com.yy.base.memoryrecycle.views.e.c(this);
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.mvpContext.E0(Lifecycle.Event.ON_DESTROY);
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.mvpContext.E0(Lifecycle.Event.ON_PAUSE);
        this.discoveryPage.onWindowInvisible();
        this.discoveryPage.setTag(R.id.yy_page_is_unselect_id, Boolean.TRUE);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.mvpContext.E0(Lifecycle.Event.ON_RESUME);
        this.discoveryPage.setTag(R.id.yy_page_is_unselect_id, null);
        this.discoveryPage.onWindowRealVisible();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return com.yy.base.memoryrecycle.views.e.d(this);
    }

    public final void setPageSource(int r2) {
        this.discoveryPage.setTabSource(r2);
    }

    public final void switchPage(@NotNull DiscoverPageType r2, boolean r3, int r4, @NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r5, "updateText");
        this.discoveryPage.setUpdateText(r5);
        this.discoveryPage.ee(r2, r3, r4, r6);
    }
}
