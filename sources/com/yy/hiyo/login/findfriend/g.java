package com.yy.hiyo.login.findfriend;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;

/* JADX INFO: loaded from: classes8.dex */
public class g {

    class a implements h0 {

        /* JADX INFO: renamed from: com.yy.hiyo.login.findfriend.g$a$a, reason: collision with other inner class name */
        class C2045a implements com.yy.appbase.login.a {
            final /* synthetic */ a a;

            C2045a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.login.a
            public void a(int r1, Exception r2) {
            }

            @Override // com.yy.appbase.login.a
            public void onSuccess() {
                ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).WN();
            }
        }

        a() {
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
            v.r().d(com.yy.framework.core.d.MSG_ZALO_BIND_SWITCH_ACCOUNT, -1, -1, new C2045a(this));
        }
    }

    public static /* synthetic */ void a(Context r0) {
        d(r0);
    }

    public static /* synthetic */ void b(int r0, Context r1) {
        e(r0, r1);
    }

    public static void c(final int r0, Exception r1, final Context r2) {
        u.W(new e(r0, r2));
    }

    private static /* synthetic */ void d(Context r2) {
        ToastUtils.q(r2, x0.k(R.string.fb_bind_fail), 1);
    }

    private static /* synthetic */ void e(int r2, final Context r3) {
        if (r2 != 20410) goto L7;
        int r4 = R.string.fb_err_no_phone_login;
    L5:
        ToastUtils.q(r3, x0.k(r4), 1);
        return;
    L7:
        if (r2 != 20413) goto L10;
        r4 = R.string.fb_err_account_has_bind_other_phone;
        goto L5
    L10:
        if (r2 != 20412) goto L13;
        r4 = R.string.fb_err_phone_has_bind_other_account;
        goto L5
    L13:
        if (r2 != 20422) goto L15;
        f(r3);
        return;
    L15:
        u.W(new f(r3));
    }

    private static void f(Context r7) {
        new h(r7).x(new f0(x0.k(R.string.zalo_switch_account), x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), true, new a()));
    }
}
