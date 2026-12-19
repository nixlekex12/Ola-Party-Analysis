package com.yy.hiyo.channel.plugins.cloudgame;

import android.annotation.SuppressLint;
import android.view.View;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class CloudGameOperationPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a i = null;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private g h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public CloudGameOperationPresenter() {
    }

    public final void jf(boolean r2) {
        g r0 = this.h;
        if (r0 == null) goto L6;
        r0.setVolumeSelected(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        com.yy.base.logger.m.l("CloudGameOperationPresenter", "setContainer", new Object[0]);
        if ((r5 instanceof YYPlaceHolderView) == true) goto L6;
        com.yy.base.logger.m.d("CloudGameOperationPresenter", "setContainer container type error", new Object[0]);
        return;
    L6:
        g r0 = new g(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), this);
        this.h = r0;
        ((YYPlaceHolderView) r5).c(r0);
    }
}
