package com.yy.hiyo.user.profile.userlevel;

import android.content.Context;
import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.user.profile.k2;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class d extends k implements com.yy.hiyo.user.profile.userlevel.a {

    @NotNull
    public static final a d = null;

    @NotNull
    private final m a;

    @Nullable
    private UserLevelWindow b;

    @Nullable
    private f.b c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements f.b {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.user.profile.userlevel.f.b
        public void a(@Nullable c r2) {
            UserLevelWindow r0 = d.tO(this.a);
            if (r0 == null) goto L8;
            j r1 = r0.getPage();
            if (r1 == null) goto L9;
            r1.N(r2);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.user.profile.userlevel.f.b
        public void onError(int r1, @Nullable String r2) {
            UserLevelWindow r3 = d.tO(this.a);
            if (r3 == null) goto L8;
            j r4 = r3.getPage();
            if (r4 == null) goto L9;
            r4.showError();
            return;
        L9:
            return;
        }
    }

    static {
        d = new a(null);
    }

    public d(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = r2;
    }

    private final void t() {
        UserLevelWindow r0 = this.b;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    public static final /* synthetic */ UserLevelWindow tO(d r0) {
        return r0.b;
    }

    private final void uO() {
        UserLevelWindow r0 = this.b;
        if (r0 == null) goto L8;
        j r1 = r0.getPage();
        if (r1 == null) goto L8;
        r1.showLoading();
    L8:
        if (this.c != null) goto L11;
        this.c = new b(this);
    L11:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L13;
        f.a.b(this.c);
        return;
    L13:
        UserLevelWindow r2 = this.b;
        if (r2 == null) goto L20;
        j r3 = r2.getPage();
        if (r3 == null) goto L21;
        r3.showError();
        return;
    L21:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        if (r5 == null) goto L5;
        Integer r6 = Integer.valueOf(r5.what);
    L6:
        int r1 = com.yy.framework.core.d.OPEN_WINDOW_USER_LEVEL;
        if (r6 != null) goto L10;
        return;
    L10:
        if (r6.intValue() != r1) goto L16;
        UserLevelWindow r7 = this.b;
        if (r7 == null) goto L14;
        this.mWindowMgr.p(false, r7);
    L14:
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        UserLevelWindow r8 = new UserLevelWindow(r2, this);
        this.b = r8;
        this.mWindowMgr.r(r8, true);
        uO();
        k2.e(null);
        com.yy.base.logger.m.l("UserLevelController", "OPEN_WINDOW_USER_LEVEL", new Object[0]);
        return;
    L16:
        return;
    L5:
        r6 = null;
        goto L6
    }

    @Override // com.yy.hiyo.user.profile.userlevel.a
    public void i() {
        uO();
    }

    @Override // com.yy.hiyo.user.profile.userlevel.a
    public void onBack() {
        UserLevelWindow r0 = this.b;
        boolean r1 = true;
        if (r0 == null) goto L9;
        j r2 = r0.getPage();
        if (r2 == null) goto L9;
        if (r2.H() != true) goto L9;
    L10:
        if (r1 == false) goto L12;
        return;
    L12:
        t();
        k2.d();
        return;
    L9:
        r1 = false;
        goto L10
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        UserLevelWindow r0 = this.b;
        boolean r1 = false;
        if (r0 == null) goto L9;
        j r2 = r0.getPage();
        if (r2 == null) goto L9;
        if (r2.H() != true) goto L9;
        r1 = true;
    L9:
        if (r1 == false) goto L12;
        return true;
    L12:
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
        this.c = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowExitEvent(boolean r1) {
        super.onWindowExitEvent(r1);
        k2.d();
    }
}
