package com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.i;
import com.yy.hiyo.channel.plugins.voiceroom.b;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends b {

    @Nullable
    private YYFrameLayout l;

    public a(@NotNull AbsChannelWindow r2, @NotNull i r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.b
    public void I() {
        super.I();
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        Context r1 = r().getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView((Activity) r1, o().findViewById(R.id.back_iv));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.b
    public int L() {
        return R.layout.channel_multi_video_page;
    }

    @NotNull
    public final YYFrameLayout M() {
        if (this.l != null) goto L5;
        this.l = new YYFrameLayout(r().getContext());
        YYPlaceHolderView r0 = (YYPlaceHolderView) o().findViewById(R.id.ktvContainerHolder);
        Intrinsics.e(r0);
        YYFrameLayout r1 = this.l;
        Intrinsics.e(r1);
        r0.c(r1);
    L5:
        YYFrameLayout r2 = this.l;
        Intrinsics.e(r2);
        return r2;
    }

    @Nullable
    public final View N() {
        return o().findViewById(R.id.ll_container);
    }

    public final void O(@NotNull View.OnClickListener r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        YYImageView r0 = (YYImageView) o().findViewById(R.id.back_iv);
        if (r0 == null) goto L6;
        r0.setOnClickListener(r3);
        return;
    }
}
