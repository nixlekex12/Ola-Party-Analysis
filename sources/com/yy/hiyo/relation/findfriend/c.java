package com.yy.hiyo.relation.findfriend;

import android.app.Activity;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.d;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.hiyo.im.m;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @NotNull
    private final Activity a;

    @NotNull
    private final com.yy.hiyo.login.base.b b;

    @NotNull
    private final b c;

    @SourceDebugExtension
    public static final class a implements com.yy.hiyo.login.base.b {
        final /* synthetic */ c a;

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.c$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC2281a implements Runnable {
            final /* synthetic */ c a;

            public RunnableC2281a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ToastUtils.k(this.a.d(), R.string.fb_bind_cancel, 1);
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ c b;

            public b(int r1, c r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int r0 = this.a;
                if (r0 != 20410) goto L5;
                Activity r1 = this.b.d();
                int r2 = R.string.fb_err_no_phone_login;
            L15:
                ToastUtils.k(r1, r2, 1);
                return;
            L5:
                if (r0 != 20422) goto L7;
                c.b(this.b);
                return;
            L7:
                if (r0 != 20412) goto L9;
                r1 = this.b.d();
                r2 = R.string.fb_err_phone_has_bind_other_account;
                goto L15
            L9:
                if (r0 == 20413) goto L11;
                r1 = this.b.d();
                r2 = R.string.fb_connect_fail;
                goto L15
            L11:
                r1 = this.b.d();
                r2 = R.string.fb_err_account_has_bind_other_phone;
                goto L15
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.c$a$c, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC2282c implements Runnable {
            final /* synthetic */ c a;

            public RunnableC2282c(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ToastUtils.k(this.a.d(), R.string.tips_connect_success, 1);
            }
        }

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.base.b
        public void a(int r3, @Nullable Exception r4) {
            c r5 = this.a;
            if (u.O() == true) goto L5;
            u.W(new b(r3, r5));
            return;
        L5:
            if (r3 != 20410) goto L7;
            Activity r6 = r5.d();
            int r7 = R.string.fb_err_no_phone_login;
        L17:
            ToastUtils.k(r6, r7, 1);
            return;
        L7:
            if (r3 != 20422) goto L9;
            c.b(r5);
            return;
        L9:
            if (r3 != 20412) goto L11;
            r6 = r5.d();
            r7 = R.string.fb_err_phone_has_bind_other_account;
            goto L17
        L11:
            if (r3 == 20413) goto L13;
            r6 = r5.d();
            r7 = R.string.fb_connect_fail;
            goto L17
        L13:
            r6 = r5.d();
            r7 = R.string.fb_err_account_has_bind_other_phone;
            goto L17
        }

        @Override // com.yy.hiyo.login.base.b
        public void onCancel() {
            c r0 = this.a;
            if (u.O() == false) goto L5;
            ToastUtils.k(r0.d(), R.string.fb_bind_cancel, 1);
            return;
        L5:
            u.W(new RunnableC2281a(r0));
        }

        @Override // com.yy.hiyo.login.base.b
        public void onSuccess() {
            c r0 = this.a;
            if (u.O() == false) goto L5;
            ToastUtils.k(r0.d(), R.string.tips_connect_success, 1);
            return;
        L5:
            u.W(new RunnableC2282c(r0));
        }
    }

    public static final class b implements com.yy.hiyo.login.base.c {
        b() {
        }

        @Override // com.yy.hiyo.login.base.c
        public void onError(@Nullable String r1, @Nullable String r2) {
        }

        @Override // com.yy.hiyo.login.base.c
        public void onSuccess() {
            v.r().a(m.B);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.c$c, reason: collision with other inner class name */
    public static final class C2283c implements h0 {
        final /* synthetic */ c a;

        C2283c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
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
            v.r().d(d.MSG_FACEBOOK_SWITCH_BIND, -1, -1, c.a(this.a));
        }
    }

    public c(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = new a(this);
        this.c = new b();
    }

    public static final /* synthetic */ b a(c r0) {
        return r0.c;
    }

    public static final /* synthetic */ void b(c r0) {
        r0.e();
    }

    private final void e() {
        new h(this.a).x(new f0(x0.k(R.string.facebook_switch_account), x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), true, new C2283c(this)));
    }

    @NotNull
    public final com.yy.hiyo.login.base.b c() {
        return this.b;
    }

    @NotNull
    public final Activity d() {
        return this.a;
    }
}
