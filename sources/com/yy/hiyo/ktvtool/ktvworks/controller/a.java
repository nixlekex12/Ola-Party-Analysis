package com.yy.hiyo.ktvtool.ktvworks.controller;

import android.os.Message;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.ktvtool.ktvworks.window.KtvWorksWindow;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends r {

    @NotNull
    public static final C1986a c = null;

    @Nullable
    private KtvWorksWindow b;

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.ktvworks.controller.a$a, reason: collision with other inner class name */
    public static final class C1986a {
        private C1986a() {
        }

        public /* synthetic */ C1986a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new C1986a(null);
    }

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void xO() {
        this.mWindowMgr.p(true, this.b);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        if (r4 == null) goto L5;
        Integer r5 = Integer.valueOf(r4.what);
    L6:
        int r0 = com.yy.appbase.a.d.s0;
        if (r5 != null) goto L10;
    L15:
        int r1 = com.yy.appbase.a.d.t0;
        if (r5 != null) goto L19;
        return;
    L19:
        if (r5.intValue() != r1) goto L23;
        this.mWindowMgr.p(true, this.b);
        return;
    L23:
        return;
    L10:
        if (r5.intValue() != r0) goto L15;
        KtvWorksWindow r6 = this.b;
        if (r6 == null) goto L14;
        this.mWindowMgr.p(false, r6);
    L14:
        h r2 = vO();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext");
        KtvWorksWindow r7 = new KtvWorksWindow(r2, this);
        this.b = r7;
        this.mWindowMgr.r(r7, true);
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        xO();
        return true;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
    }
}
