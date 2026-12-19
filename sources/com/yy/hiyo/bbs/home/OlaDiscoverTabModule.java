package com.yy.hiyo.bbs.home;

import android.content.Context;
import android.view.View;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class OlaDiscoverTabModule implements IHomeTabModule {

    @Nullable
    private z a;

    @NotNull
    private final IHomeTabModule.TabStatus b;

    @NotNull
    private final kotlin.j c;

    public OlaDiscoverTabModule() {
        this.b = new IHomeTabModule.TabStatus(HomeNaviType.DISCOVER, null, 2, null);
        this.c = kotlin.k.b(OlaDiscoverTabModule$canReleasePage$2.INSTANCE);
    }

    private final boolean a() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    public void b(@Nullable View r1) {
        IHomeTabModule.a.b(this, r1);
    }

    public void c(@Nullable View r1) {
        IHomeTabModule.a.c(this, r1);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public String currentSubTabId() {
        return IHomeTabModule.a.a(this);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public IHomeTabModule.TabStatus getTabStatus() {
        return this.b;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public View getView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (this.a != null) goto L5;
        this.a = new z(r2);
    L5:
        z r3 = this.a;
        Intrinsics.e(r3);
        return r3.b();
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public boolean onBackPress() {
        return IHomeTabModule.a.d(this);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabClick(boolean r1) {
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabHide(boolean r5) {
        z r6 = this.a;
        if (r6 == null) goto L5;
        r6.c();
    L5:
        z r7 = this.a;
        if (r7 == null) goto L8;
        View r8 = r7.b();
    L9:
        b(r8);
        if (this.a != null) goto L12;
        return;
    L12:
        if (com.yy.base.utils.g.e() == false) goto L16;
        com.yy.appbase.util.u r2 = com.yy.appbase.util.u.a;
        z r3 = this.a;
        Intrinsics.e(r3);
        com.yy.base.logger.m.l("DiscoveryPage", "onTabHide views:%d", new Object[]{Integer.valueOf(r2.C(r3.b(), true))});
        return;
    L16:
        return;
    L8:
        r8 = null;
        goto L9
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabShow(boolean r1) {
        z r2 = this.a;
        if (r2 == null) goto L5;
        r2.d();
    L5:
        z r3 = this.a;
        if (r3 == null) goto L8;
        View r4 = r3.b();
    L9:
        c(r4);
        return;
    L8:
        r4 = null;
        goto L9
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTrimMemory() {
        if (a() == false) goto L9;
        z r0 = this.a;
        if (r0 == null) goto L7;
        r0.e();
    L7:
        this.a = null;
        return;
    }
}
