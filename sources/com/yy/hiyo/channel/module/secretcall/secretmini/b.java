package com.yy.hiyo.channel.module.secretcall.secretmini;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.g;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.module.mini.m;
import com.yy.hiyo.channel.module.mini.u;
import com.yy.hiyo.channel.module.secretcall.d;
import com.yy.hiyo.channel.module.secretcall.o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b implements m {

    @NotNull
    public static final a g = null;

    @NotNull
    private final o a;
    private final int b;
    private final int c;

    @NotNull
    private u d;

    @Nullable
    private c f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.secretcall.secretmini.b$b, reason: collision with other inner class name */
    public static final class C1535b implements h0 {
        final /* synthetic */ b a;

        C1535b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            h r0 = this.a.c().hI();
            if (r0 == null) goto L6;
            r0.a();
            return;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            h r0 = this.a.c().hI();
            if (r0 == null) goto L5;
            r0.a();
        L5:
            com.yy.base.logger.m.l("SecretCallMiniPresenter", "exitRoom", new Object[0]);
            this.a.Q3();
            this.a.c().xt();
        }
    }

    static {
        g = new a(null);
    }

    public b(@NotNull o r5) {
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        this.a = r5;
        int r6 = w0.j(g.b) - w0.d(98.0f);
        this.b = r6;
        int r0 = (w0.g(g.b) - w0.d(220.0f)) - SystemUtils.m(g.b);
        this.c = r0;
        this.d = new u(r6, r0, x0.d(R.dimen.channel_mini_video_width), x0.d(R.dimen.channel_mini_video_height));
    }

    public static /* synthetic */ void a(b r0) {
        d(r0);
    }

    private final void b() {
        d.a.g();
    }

    private static final void d(b r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        c r2 = r1.f;
        if (r2 == null) goto L6;
        Intrinsics.e(r2);
        r2.u0();
        return;
    }

    private final void e() {
        com.yy.base.logger.m.l("SecretCallMiniPresenter", "showSecretConfirmDialog", new Object[0]);
        f0 r0 = new f0(x0.k(R.string.tips_in_secret_call_close), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, new C1535b(this));
        h r1 = this.a.hI();
        if (r1 == null) goto L6;
        r1.x(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public void P() {
        e();
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public void Q3() {
        com.yy.base.logger.m.l("SecretCallMiniPresenter", "hideMiniUi", new Object[0]);
        c r0 = this.f;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        r0.v0();
        this.a.k2().t(this.f);
        this.f = null;
        return;
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public void ah() {
        com.yy.base.logger.m.l("SecretCallMiniPresenter", "showMiniUi", new Object[0]);
        if (this.f != null) goto L8;
        Context r2 = g.b;
        Intrinsics.checkNotNullExpressionValue(r2, "sApplicationContext");
        c r1 = new c(r2);
        this.f = r1;
        r1.setPresenter(this);
        c r3 = this.f;
        if (r3 == null) goto L7;
        r3.setMiniViewType(0);
    L7:
        c r0 = this.f;
        Intrinsics.e(r0);
        r0.post(new com.yy.hiyo.channel.module.secretcall.secretmini.a(this));
        this.a.k2().a(this.f);
    L8:
        View r4 = this.a.getWebView();
        if (r4 != null) goto L11;
    L22:
        f();
        return;
    L11:
        if (r4.getParent() != null) goto L13;
    L21:
        c r5 = this.f;
        Intrinsics.e(r5);
        r5.addView(r4, 1, 1);
        goto L22
    L13:
        if ((r4.getParent() instanceof ViewGroup) == false) goto L21;
        ViewParent r6 = r4.getParent();     // Catch: Exception -> L16
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L16
        ((ViewGroup) r6).removeView(r4);     // Catch: Exception -> L16
    L16:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (g.f == false) goto L21;
        throw e;
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public void b1(int r4, int r5) {
        u r1 = this.d;
        this.d = new u(r4, r5, r1.c, r1.d);
    }

    @NotNull
    public final o c() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public boolean d9(@Nullable String r1) {
        return false;
    }

    public final void f() {
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        c r1 = this.f;
        if (r1 == null) goto L6;
        r1.n0(r0.avatar, com.yy.appbase.account.b.n());
        return;
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    @NotNull
    public u getLocation() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public void pB() {
        com.yy.base.logger.m.l("SecretCallMiniPresenter", "enterRoom", new Object[0]);
        View r0 = this.a.getWebView();
        if (r0 != null) goto L5;
    L15:
        this.a.wc();
        b();
        return;
    L5:
        if (r0.getParent() == null) goto L15;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (g.f == false) goto L15;
        throw e;
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public void rt(int r2, int r3, int r4, int r5) {
        this.d = new u(r2, r3, r4, r5);
    }
}
