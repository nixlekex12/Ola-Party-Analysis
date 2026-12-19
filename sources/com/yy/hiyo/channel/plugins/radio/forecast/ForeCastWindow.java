package com.yy.hiyo.channel.plugins.radio.forecast;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.base.f0;
import com.yy.hiyo.channel.module.main.enter.p;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ForeCastWindow extends DefaultWindow {

    @NotNull
    private final ForeCastPage a;

    public ForeCastWindow(@NotNull Context r8, @NotNull g0 r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "callback");
        super(r8, r9, "ChangeRoomLoadingWindow");
        ForeCastPage r10 = new ForeCastPage(r8, null, 0, 6, null);
        this.a = r10;
        getBaseLayer().addView(r10);
    }

    private final void uc(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        Drawable r3 = p.b(r2);
    L6:
        if (r3 != null) goto L8;
        r3 = x0.e(p.c());
    L8:
        if (r3 == null) goto L11;
        this.a.hc(r3);
        return;
    L11:
        return;
    L5:
        r3 = null;
        goto L6
    }

    public final void hideLoading() {
        this.a.lc();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public boolean isTransparent() {
        return true;
    }

    public final void wc(@NotNull f0 r4) {
        Intrinsics.checkNotNullParameter(r4, "config");
        this.a.gc(r4.a(), r4.b());
        if (r4.d() == true) goto L5;
    L7:
        uc(r4.a());
        return;
    L5:
        if (r4.c() == null) goto L7;
        this.a.jc(r4.c());
    }
}
