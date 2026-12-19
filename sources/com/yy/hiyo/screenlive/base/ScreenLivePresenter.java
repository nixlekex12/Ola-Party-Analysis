package com.yy.hiyo.screenlive.base;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class ScreenLivePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @Nullable
    private f h;

    public ScreenLivePresenter() {
    }

    @NotNull
    public abstract f jf();

    public final void kf() {
        f r0 = this.h;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.h = null;
    }

    @Nullable
    protected final f lf() {
        return this.h;
    }

    public final boolean mf() {
        f r0 = this.h;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        return true;
    L10:
        return false;
    L5:
        if (r0.a() != true) goto L7;
        r1 = true;
        goto L8
    }

    public final void nf() {
        new m((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).f0(bf().r());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        f r0 = this.h;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.h = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        f r0 = this.h;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        f r0 = this.h;
        if (r0 == null) goto L6;
        r0.onStop();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        if (this.h != null) goto L5;
    L9:
        f r0 = jf();
        this.h = r0;
        if (r0 == null) goto L13;
        r0.b(getChannel(), this, r3);
        return;
    L13:
        return;
    L5:
        if (com.yy.base.utils.g.e() == false) goto L9;
        throw new RuntimeException("前一个LiveHandler未被销毁");
    }
}
