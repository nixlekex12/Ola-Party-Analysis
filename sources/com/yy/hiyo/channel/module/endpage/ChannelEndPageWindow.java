package com.yy.hiyo.channel.module.endpage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.module.endpage.viewmodel.EndContext;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.anchorlevel.GetLiveInfoForCloseRes;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class ChannelEndPageWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private b a;

    public ChannelEndPageWindow(@NotNull EndContext r3, @Nullable n r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3.getContext(), r4, "ChannelEndPage");
        if (r5 == false) goto L5;
        ChannelEndFullPage r6 = new ChannelEndFullPage(r3.getContext(), r4);
        r6.setEndContext(r3);
        b r7 = r6;
    L6:
        this.a = r7;
        getBaseLayer().addView(this.a);
        setTransparent(true);
        setSingleTop(false);
        this.a.setOnClickListener(new m());
        return;
    L5:
        r7 = new k(r3.getContext(), r4);
        goto L6
    }

    public static /* synthetic */ void uc(View r0) {
        wc(r0);
    }

    private static final void wc(View r0) {
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        Activity r2 = (Activity) r1;
        b r3 = this.a;
        if (r3 == null) goto L5;
        View r4 = r3.getChildAt(0);
    L6:
        r0.addTopPadding(r2, r4, this);
        return super.getNeedOffsetView();
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return false;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void setAnchorLevel(@Nullable GetLiveInfoForCloseRes r3) {
        if (r3 == null) goto L7;
        b r0 = this.a;
        if ((r0 instanceof ChannelEndFullPage) == false) goto L8;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.module.endpage.ChannelEndFullPage");
        ((ChannelEndFullPage) r0).setAnchorLevel(r3);
        return;
    L8:
        return;
    }

    public final void setAvatar(@Nullable String r2) {
        this.a.setAvatar(r2);
    }

    public final void setCountdown(int r2) {
        this.a.setCountdown(r2);
    }

    public final void setCurrLiveData(@Nullable GetShowAnchorCurrentLiveCharmRes r3) {
        b r0 = this.a;
        if ((r0 instanceof ChannelEndFullPage) == false) goto L6;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.module.endpage.ChannelEndFullPage");
        ((ChannelEndFullPage) r0).setCurrLiveData(r3);
        return;
    }

    public final void setEndPageData(@NotNull com.yy.hiyo.channel.module.endpage.data.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a.setEndPageData(r2);
    }

    public final void setRoomId(@Nullable String r2) {
        this.a.setRoomId(r2);
    }

    public final void xc(long r2, double r4) {
        this.a.qc(r2, r4);
    }
}
