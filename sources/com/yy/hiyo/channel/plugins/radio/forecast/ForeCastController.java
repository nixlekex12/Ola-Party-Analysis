package com.yy.hiyo.channel.plugins.radio.forecast;

import android.content.Context;
import android.os.Message;
import com.yy.appbase.a;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.f0;
import com.yy.hiyo.channel.pk.b;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ForeCastController extends k {

    @Nullable
    private ForeCastWindow a;
    private long b;

    @NotNull
    private final j c;

    public ForeCastController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.c = kotlin.k.b(new ForeCastController$mTimer$2(this));
    }

    public static final /* synthetic */ void tO(ForeCastController r0) {
        r0.vO();
    }

    public static final /* synthetic */ void uO(ForeCastController r0, long r1) {
        r0.b = r1;
    }

    private final void vO() {
        wO().i();
        this.b = 0;
        ForeCastWindow r0 = this.a;
        if (r0 == null) goto L5;
        r0.hideLoading();
        this.mWindowMgr.p(false, r0);
    L5:
        this.a = null;
    }

    private final b wO() {
        return (b) this.c.getValue();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        if (r5 == null) goto L5;
        Integer r0 = Integer.valueOf(r5.what);
    L6:
        int r1 = a.d.G0;
        if (r0 != null) goto L10;
    L18:
        int r6 = a.d.H0;
        if (r0 != null) goto L22;
        return;
    L22:
        if (r0.intValue() != r6) goto L26;
        vO();
        return;
    L26:
        return;
    L10:
        if (r0.intValue() != r1) goto L18;
        if (this.a == null) goto L14;
        com.yy.base.logger.m.l("ForeCastController", "mWindow is not null, so pop it", new Object[0]);
        this.mWindowMgr.p(false, this.a);
    L14:
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        ForeCastWindow r3 = new ForeCastWindow(r2, this);
        this.a = r3;
        this.mWindowMgr.r(r3, false);
        if ((r5.obj instanceof f0) == false) goto L17;
        ForeCastWindow r4 = this.a;
        Intrinsics.e(r4);
        Object r7 = r5.obj;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.channel.base.SwitchRoomConfig");
        r4.wc((f0) r7);
    L17:
        this.b = 10;
        wO().g(10);
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b
    @NotNull
    public Object handleMessageSync(@Nullable Message r5) {
        boolean r0 = false;
        if (r5 != null) goto L5;
    L7:
        if (r0 == false) goto L13;
        long r1 = this.b;
        long r2 = 0;
        if (r1 <= 0) goto L12;
        r2 = 1000 * (r1 + ((long) 2));
    L12:
        return Long.valueOf(r2);
    L13:
        Object r6 = super.handleMessageSync(r5);
        Intrinsics.checkNotNullExpressionValue(r6, "super.handleMessageSync(msg)");
        return r6;
    L5:
        if (r5.what != a.d.I0) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L9;
        ForeCastWindow r3 = this.a;
        if (r3 == null) goto L7;
        r3.hideLoading();
    L7:
        this.a = null;
        return;
    }
}
