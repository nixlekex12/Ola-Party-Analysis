package com.yy.hiyo.gamelist.main;

import android.content.Context;
import android.view.View;
import com.yy.base.logger.m;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements IHomeTabModule {

    @NotNull
    private final IHomeTabModule.TabStatus a;

    @Nullable
    private GameListMainPage b;

    public f() {
        this.a = new IHomeTabModule.TabStatus(HomeNaviType.GAME, null, 2, null);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public String currentSubTabId() {
        GameListMainPage r0 = this.b;
        if (r0 == null) goto L6;
        String r1 = r0.D3();
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public IHomeTabModule.TabStatus getTabStatus() {
        return this.a;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public View getView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        if (this.b != null) goto L5;
        this.b = new GameListMainPage(r4, null, 2, null);
    L5:
        GameListMainPage r5 = this.b;
        Intrinsics.e(r5);
        return r5;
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
    public void onTabHide(boolean r2) {
        GameListMainPage r0 = this.b;
        if (r0 == null) goto L6;
        r0.H3(r2);
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabShow(boolean r2) {
        GameListMainPage r0 = this.b;
        if (r0 == null) goto L6;
        r0.J3(r2);
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTrimMemory() {
        m.l("MainTabModule", "onTrimMemory page " + this.b, new Object[0]);
        GameListMainPage r0 = this.b;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.b = null;
    }
}
