package com.yy.hiyo.im.session.ui.window.chattab.tab;

import android.content.Context;
import android.view.View;
import com.yy.hiyo.channel.module.recommend.base.widget.c;
import com.yy.hiyo.im.session.base.interfaces.g;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class DiscoverTabPageProxy implements g {

    @NotNull
    private final j a;

    public DiscoverTabPageProxy(@NotNull final Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = k.b(new DiscoverTabPageProxy$page$2(r2));
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    public void H8(int r1) {
        g.a.a(this, r1);
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    public void Q5(boolean r1) {
        c r2 = a();
        if (r2 == null) goto L6;
        r2.onHide();
        return;
    }

    @Nullable
    public final c a() {
        return (c) this.a.getValue();
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    @NotNull
    public View getView() {
        c r0 = a();
        Intrinsics.e(r0);
        return r0.getView();
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    public void onDestroy() {
        c r0 = a();
        if (r0 == null) goto L6;
        r0.onDestroy();
        return;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    public void y1(boolean r1) {
        c r2 = a();
        if (r2 == null) goto L6;
        r2.onShow();
        return;
    }
}
