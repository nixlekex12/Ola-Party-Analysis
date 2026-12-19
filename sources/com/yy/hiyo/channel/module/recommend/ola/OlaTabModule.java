package com.yy.hiyo.channel.module.recommend.ola;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.Keep;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@SourceDebugExtension
public final class OlaTabModule implements IHomeTabModule {

    @Nullable
    private OlaChannelMainPage page;

    @NotNull
    private final IHomeTabModule.TabStatus tabStatus;

    public OlaTabModule() {
        this.tabStatus = new IHomeTabModule.TabStatus(HomeNaviType.CHANNEL, null, 2, null);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public String currentSubTabId() {
        return IHomeTabModule.a.a(this);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public IHomeTabModule.TabStatus getTabStatus() {
        return this.tabStatus;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public View getView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        if (this.page != null) goto L5;
        this.page = new OlaChannelMainPage(r4, null, 2, null);
    L5:
        OlaChannelMainPage r5 = this.page;
        Intrinsics.e(r5);
        return r5;
    }

    public void markTabInvisible(@Nullable View r1) {
        IHomeTabModule.a.b(this, r1);
    }

    public void markTabVisible(@Nullable View r1) {
        IHomeTabModule.a.c(this, r1);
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
    public void onTabHide(boolean r1) {
        OlaChannelMainPage r2 = this.page;
        if (r2 == null) goto L6;
        r2.Fc();
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabShow(boolean r1) {
        OlaChannelMainPage r2 = this.page;
        if (r2 == null) goto L6;
        r2.z();
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTrimMemory() {
        OlaChannelMainPage r0 = this.page;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getParent() != null) goto L7;
        return;
    L7:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L21;
        throw e;
    L21:
        return;
    }
}
