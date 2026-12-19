package com.yy.hiyo.relation.addfriend;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import androidx.annotation.NonNull;
import com.hiyo.grace.v1;
import com.live.party.R;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.CheckStatus;
import com.yy.appbase.kvo.moduledata.PlatformPermissionModuleData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.model.NetCheckUpload;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.mvp.base.BasePresenter;
import javax.annotation.Nonnull;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
class NewAddFriendsPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements com.yy.hiyo.relation.addfriend.d, com.yy.hiyo.relation.base.addfriend.d {
    private Activity a;
    private com.yy.hiyo.relation.addfriend.e b;
    private com.yy.framework.core.ui.dialog.frame.h c;
    private m0 d;
    private CheckStatus f;
    private CheckStatus g;
    private CheckStatus h;
    private boolean i;
    private boolean j;
    private int k;
    private com.yy.hiyo.login.base.b l;
    private com.yy.hiyo.login.base.j m;
    private Runnable n;

    class a implements com.yy.appbase.service.callback.a {
        final /* synthetic */ NewAddFriendsPresenter a;

        a(NewAddFriendsPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a
        public void a(NetCheckUpload r1) {
            NewAddFriendsPresenter.Ye(this.a);
        }

        @Override // com.yy.appbase.service.callback.a
        public void onError(int r3, String r4) {
            m.l("NewAddFriendsPresenter", "checkUploadContact err " + r3 + " msg" + r4, new Object[0]);
        }
    }

    class b implements INetRespCallback<NetCheckUpload> {
        final /* synthetic */ NewAddFriendsPresenter a;

        b(NewAddFriendsPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r2, Exception r3, int r4) {
            m.l("NewAddFriendsPresenter", "checkUploadFacebook %s, id=%s", new Object[]{r3, Integer.valueOf(r4)});
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<NetCheckUpload> r2, int r3) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (r2.isSuccess() == false) goto L8;
            NewAddFriendsPresenter.Ze(this.a);
            return;
        }
    }

    class c implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ NewAddFriendsPresenter a;

        c(NewAddFriendsPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r3) {
            if (NewAddFriendsPresenter.af(this.a) == null) goto L6;
            NewAddFriendsPresenter.af(this.a).setValue("permissionState", Integer.valueOf(CheckStatus.UNAUTH));
            return;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r3) {
            m.l("NewAddFriendsPresenter", "contactAction granted", new Object[0]);
            if (NewAddFriendsPresenter.af(this.a) == null) goto L5;
            NewAddFriendsPresenter.af(this.a).setValue("permissionState", Integer.valueOf(CheckStatus.AUTH));
        L5:
            NewAddFriendsPresenter.bf(this.a, true);
            NewAddFriendsPresenter.cf(this.a);
        }
    }

    class d implements com.yy.hiyo.login.base.b {
        final /* synthetic */ NewAddFriendsPresenter a;

        d(NewAddFriendsPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.base.b
        public void a(int r1, Exception r2) {
        }

        @Override // com.yy.hiyo.login.base.b
        public void onCancel() {
        }

        @Override // com.yy.hiyo.login.base.b
        public void onSuccess() {
        }
    }

    class e implements com.yy.hiyo.login.base.b {
        final /* synthetic */ NewAddFriendsPresenter a;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                m.l("NewAddFriendsPresenter", "BindThirdParty success", new Object[0]);
            }
        }

        class b implements Runnable {
            final /* synthetic */ e a;

            b(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.k(NewAddFriendsPresenter.df(this.a.a), R.string.fb_bind_cancel, 1);
            }
        }

        class c implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ e b;

            c(e r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                int r0 = this.a;
                if (r0 != 20410) goto L7;
                Activity r1 = NewAddFriendsPresenter.df(this.b.a);
                int r2 = R.string.fb_err_no_phone_login;
            L5:
                ToastUtils.q(r1, x0.k(r2), 1);
                return;
            L7:
                if (r0 != 20413) goto L10;
                r1 = NewAddFriendsPresenter.df(this.b.a);
                r2 = R.string.fb_err_account_has_bind_other_phone;
                goto L5
            L10:
                if (r0 != 20412) goto L13;
                r1 = NewAddFriendsPresenter.df(this.b.a);
                r2 = R.string.fb_err_phone_has_bind_other_account;
                goto L5
            L13:
                if (r0 != 20422) goto L15;
                NewAddFriendsPresenter.ef(this.b.a);
                return;
            L15:
                r1 = NewAddFriendsPresenter.df(this.b.a);
                r2 = R.string.fb_connect_fail;
                goto L5
            }
        }

        e(NewAddFriendsPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.base.b
        public void a(int r1, Exception r2) {
            u.W(new c(this, r1));
        }

        @Override // com.yy.hiyo.login.base.b
        public void onCancel() {
            u.W(new b(this));
        }

        @Override // com.yy.hiyo.login.base.b
        public void onSuccess() {
            u.W(new a(this));
        }
    }

    class f extends com.yy.hiyo.login.base.j {
        final /* synthetic */ NewAddFriendsPresenter d;

        class a implements Runnable {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.k(NewAddFriendsPresenter.df(this.a.d), R.string.bind_fb_success, 1);
                m.l("NewAddFriendsPresenter", "ThirdPartyAuthorization success", new Object[0]);
                NewAddFriendsPresenter.ff(this.a.d, true);
            }
        }

        class b implements Runnable {
            final /* synthetic */ f a;

            b(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.k(NewAddFriendsPresenter.df(this.a.d), R.string.fb_bind_cancel, 1);
            }
        }

        class c implements Runnable {
            final /* synthetic */ f a;

            c(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.q(NewAddFriendsPresenter.df(this.a.d), x0.k(R.string.fb_bind_fail), 1);
            }
        }

        f(NewAddFriendsPresenter r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.login.base.j
        public void a() {
            u.W(new b(this));
        }

        @Override // com.yy.hiyo.login.base.j
        public void b(int r1, Exception r2) {
            if (r1 != this.c) goto L6;
            ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).W(NewAddFriendsPresenter.gf(this.d));
            return;
        L6:
            u.W(new c(this));
        }

        @Override // com.yy.hiyo.login.base.j
        public void c(com.yy.socialplatformbase.data.c r1) {
            u.W(new a(this));
        }
    }

    class g implements h0 {
        final /* synthetic */ NewAddFriendsPresenter a;

        class a implements com.yy.hiyo.login.base.c {
            final /* synthetic */ g a;

            /* JADX INFO: renamed from: com.yy.hiyo.relation.addfriend.NewAddFriendsPresenter$g$a$a, reason: collision with other inner class name */
            class RunnableC2274a implements Runnable {
                final /* synthetic */ a a;

                RunnableC2274a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).WN();
                }
            }

            a(g r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.login.base.c
            public void onError(String r1, String r2) {
            }

            @Override // com.yy.hiyo.login.base.c
            public void onSuccess() {
                u.W(new RunnableC2274a(this));
            }
        }

        g(NewAddFriendsPresenter r1) {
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
            v.r().d(com.yy.framework.core.d.MSG_FACEBOOK_SWITCH_BIND, -1, -1, new a(this));
        }
    }

    class h implements DialogInterface.OnDismissListener {
        final /* synthetic */ NewAddFriendsPresenter a;

        h(NewAddFriendsPresenter r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r2) {
            NewAddFriendsPresenter.hf(this.a, null);
        }
    }

    NewAddFriendsPresenter() {
        this.l = new e(this);
        this.m = new f(this);
        this.n = new k(this);
    }

    private void Af() {
        if (com.yy.appbase.account.b.n() <= 0) goto L8;
        if (com.yy.appbase.account.b.o() != 7) goto L8;
        return;
    L8:
        if (com.yy.appbase.account.b.r() == false) goto L10;
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_GUEST_LOGIN_WITH_TYPE;
        Bundle r1 = new Bundle();
        r1.putInt("key_login_type", 7);
        r1.putInt("key_login_source", 6);
        r0.setData(r1);
        v.r().v(r0);
        return;
    L10:
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).i(new d(this));
    }

    public static /* synthetic */ void Xe(NewAddFriendsPresenter r0) {
        r0.uf();
    }

    static /* synthetic */ void Ye(NewAddFriendsPresenter r0) {
        r0.yf();
    }

    static /* synthetic */ void Ze(NewAddFriendsPresenter r0) {
        r0.zf();
    }

    static /* synthetic */ CheckStatus af(NewAddFriendsPresenter r0) {
        return r0.g;
    }

    static /* synthetic */ boolean bf(NewAddFriendsPresenter r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ void cf(NewAddFriendsPresenter r0) {
        r0.wf();
    }

    static /* synthetic */ Activity df(NewAddFriendsPresenter r0) {
        return r0.a;
    }

    static /* synthetic */ void ef(NewAddFriendsPresenter r0) {
        r0.xf();
    }

    static /* synthetic */ boolean ff(NewAddFriendsPresenter r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.login.base.b gf(NewAddFriendsPresenter r0) {
        return r0.l;
    }

    static /* synthetic */ m0 hf(NewAddFriendsPresenter r0, m0 r1) {
        r0.d = r1;
        return r1;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private void m802if() {
        if (this.g != null) goto L8;
        com.yy.base.event.kvo.e r0 = com.yy.appbase.kvomodule.e.k(com.yy.appbase.kvomodule.module.b.class);
        if ((r0 instanceof PlatformPermissionModuleData) == true) goto L7;
        return;
    L7:
        CheckStatus r1 = ((PlatformPermissionModuleData) r0).contactState;
        this.g = r1;
        com.yy.base.event.kvo.a.h(r1, this, "onContactPermissionChange");
        com.yy.base.event.kvo.a.a(this.g, this, "onContactPermissionChange");
    L8:
        com.yy.base.event.kvo.a.h(this.g, this, "onUploadContactEvent");
        com.yy.base.event.kvo.a.a(this.g, this, "onUploadContactEvent");
        jf();
        mf();
    }

    private void jf() {
        if (this.g == null) goto L6;
        m.l("NewAddFriendsPresenter", "check contact permission", new Object[0]);
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).o0(this.a, this.g.permissionState);
        return;
    }

    private void kf() {
        if (com.yy.appbase.account.b.n() > 0) goto L7;
        m.l("NewAddFriendsPresenter", "unsupport login type,do not check fb bind status. ", new Object[0]);
        return;
    L7:
        if (this.f != null) goto L12;
        com.yy.base.event.kvo.e r0 = com.yy.appbase.kvomodule.e.k(com.yy.appbase.kvomodule.module.b.class);
        if ((r0 instanceof PlatformPermissionModuleData) == true) goto L11;
        return;
    L11:
        CheckStatus r1 = ((PlatformPermissionModuleData) r0).facebookState;
        this.f = r1;
        com.yy.base.event.kvo.a.h(r1, this, "onFacebookPermissionChange");
        com.yy.base.event.kvo.a.a(this.f, this, "onFacebookPermissionChange");
    L12:
        com.yy.base.event.kvo.a.h(this.f, this, "onUploadFBEvent");
        com.yy.base.event.kvo.a.a(this.f, this, "onUploadFBEvent");
        lf();
        nf();
    }

    private void lf() {
        CheckStatus r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        m.l("NewAddFriendsPresenter", "checkUploadFacebook do not need: " + this.f, new Object[0]);
        return;
    L5:
        if (r0.permissionState == CheckStatus.EXPIRE) goto L7;
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).Y(this.f.permissionState);
    }

    private void mf() {
        CheckStatus r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.hasUpload == true) goto L9;
        m.l("NewAddFriendsPresenter", "checkUploadContacts", new Object[0]);
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).e(new a(this));
        return;
    }

    private void nf() {
        CheckStatus r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.hasUpload == true) goto L9;
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).n0(new b(this));
        return;
    }

    private void pf() {
        if (com.yy.appbase.account.b.n() > 0) goto L7;
        m.l("NewAddFriendsPresenter", "unsupport login type,do not check fb bind status. ", new Object[0]);
        return;
    L7:
        if (this.h != null) goto L12;
        com.yy.base.event.kvo.e r0 = com.yy.appbase.kvomodule.e.k(com.yy.appbase.kvomodule.module.b.class);
        if ((r0 instanceof PlatformPermissionModuleData) == true) goto L11;
        return;
    L11:
        CheckStatus r1 = ((PlatformPermissionModuleData) r0).zaloState;
        this.h = r1;
        com.yy.base.event.kvo.a.h(r1, this, "onZaloPermissionChange");
        com.yy.base.event.kvo.a.a(this.h, this, "onZaloPermissionChange");
    L12:
        qf();
    }

    private void qf() {
        CheckStatus r0 = this.h;
        if (r0 != null) goto L5;
    L7:
        m.l("NewAddFriendsPresenter", "checkUploadZalo do not need: " + this.h, new Object[0]);
        return;
    L5:
        if (r0.permissionState == CheckStatus.EXPIRE) goto L7;
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).s0(this.h.permissionState);
    }

    private void rf() {
        com.yy.appbase.permission.helper.e.E(this.a, new c(this));
    }

    private void sf() {
        if (this.f != null) goto L6;
        return;
    L6:
        if (com.yy.appbase.account.b.r() == false) goto L8;
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_GUEST_LOGIN_WITH_TYPE;
        Bundle r1 = new Bundle();
        r1.putInt("key_login_type", 1);
        r1.putInt("key_login_source", 5);
        r0.setData(r1);
        v.r().v(r0);
        return;
    L8:
        int r2 = this.f.permissionState;
        if (r2 != CheckStatus.UNAUTH) goto L12;
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).W(this.l);
        return;
    L12:
        if (r2 != CheckStatus.EXPIRE) goto L17;
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).D(this.m);
        return;
    }

    private void tf() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.d == null) goto L10;
        r0.a();
        return;
    }

    private /* synthetic */ void uf() {
        CheckStatus r0 = this.g;
        boolean r2 = false;
        if (r0 == null) goto L26;
        CheckStatus r3 = this.f;
        if (r3 == null) goto L26;
        CheckStatus r4 = this.h;
        if (r4 == null) goto L26;
        int r5 = this.k;
        if (r5 != 0) goto L13;
        m.l("NewAddFriendsPresenter", "report fail cause source unknown", new Object[0]);
        return;
    L13:
        com.yy.hiyo.relation.addfriend.hiido.a r1 = com.yy.hiyo.relation.addfriend.hiido.a.a;
        int r6 = r0.permissionState;
        int r7 = CheckStatus.AUTH;
        if (r6 != r7) goto L16;
        boolean r8 = true;
    L18:
        if (r3.permissionState != r7) goto L20;
        boolean r9 = true;
    L22:
        if (r4.permissionState != r7) goto L24;
        r2 = true;
    L24:
        r1.b(r8, r9, r2, r5);
        return;
    L20:
        r9 = false;
        goto L22
    L16:
        r8 = false;
    L26:
        m.l("NewAddFriendsPresenter", "report fail state is null, Contact=" + this.g + ",Facebook=" + this.j + ",Zalo=" + this.h, new Object[0]);
    }

    private void vf() {
        u.X(this.n, 500);
    }

    private void wf() {
        if (this.c != null) goto L6;
        return;
    L6:
        if (this.d != null) goto L8;
        this.d = new m0("", true, false, new h(this));
    L8:
        this.c.x(this.d);
    }

    private void xf() {
        new com.yy.framework.core.ui.dialog.frame.h(this.a).x(new f0(x0.k(R.string.facebook_switch_account), x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), true, new g(this)));
    }

    private void yf() {
        CheckStatus r0 = this.g;
        if (r0.permissionState != CheckStatus.AUTH) goto L15;
        NetCheckUpload r1 = r0.checkNeedUpload;
        if (r1 != null) goto L7;
    L11:
        m.l("NewAddFriendsPresenter", "on contact permission auth ,but " + this.g, new Object[0]);
        if (this.i == false) goto L17;
        tf();
        this.i = false;
        return;
    L17:
        return;
    L7:
        if (r1.need == false) goto L11;
        if (r0.hasUpload == true) goto L11;
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).k0();
        return;
    }

    private void zf() {
        CheckStatus r0 = this.f;
        if (r0.permissionState != CheckStatus.AUTH) goto L13;
        NetCheckUpload r1 = r0.checkNeedUpload;
        if (r1 != null) goto L7;
    L11:
        m.l("NewAddFriendsPresenter", "onFacebookPermissionChange ,permission is auth,but checkupload = " + this.f.checkNeedUpload, new Object[0]);
        return;
    L7:
        if (r1.need == false) goto L11;
        if (r0.hasUpload == true) goto L11;
        m.l("NewAddFriendsPresenter", "start to request upload facebook", new Object[0]);
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).r();
        return;
    }

    @Override // com.yy.hiyo.relation.addfriend.d
    public void P7(int r4) {
        if (r4 != 1) goto L16;
        CheckStatus r5 = this.g;
        if (r5 != null) goto L7;
    L13:
        rf();
    L14:
        com.yy.hiyo.relation.addfriend.hiido.a.a.h();
        return;
    L7:
        if (r5.permissionState != CheckStatus.AUTH) goto L13;
        if (r5.checkNeedUpload.need == true) goto L11;
    L12:
        v.r().b(com.yy.hiyo.relation.base.addfriend.a.c, 1);
        goto L14
    L11:
        if (r5.hasUpload == false) goto L13;
    L16:
        if (r4 != 2) goto L25;
        CheckStatus r6 = this.f;
        if (r6 != null) goto L20;
    L22:
        sf();
    L23:
        com.yy.hiyo.relation.addfriend.hiido.a.a.d();
        return;
    L20:
        if (r6.permissionState != CheckStatus.AUTH) goto L22;
        v.r().b(com.yy.hiyo.relation.base.addfriend.a.c, 2);
        goto L23
    L25:
        if (r4 != 3) goto L40;
        CheckStatus r7 = this.h;
        if (r7 != null) goto L29;
    L35:
        Af();
    L36:
        com.yy.hiyo.relation.addfriend.hiido.a.a.k();
        return;
    L29:
        if (r7.permissionState != CheckStatus.AUTH) goto L35;
        if (r7.checkNeedUpload.need == true) goto L33;
    L34:
        v.r().b(com.yy.hiyo.relation.base.addfriend.a.c, 3);
        goto L36
    L33:
        if (r7.hasUpload == false) goto L35;
    }

    @Override // com.yy.hiyo.relation.addfriend.d
    public void Q6(@NotNull com.yy.framework.core.ui.dialog.frame.h r1) {
        this.c = r1;
    }

    @Override // com.yy.hiyo.relation.base.addfriend.d
    public void b6(@NotNull com.yy.hiyo.relation.base.addfriend.b r2) {
        com.yy.hiyo.relation.addfriend.e r0 = this.b;
        if (r0 == null) goto L6;
        r0.setFriendRedPoint(r2);
        return;
    }

    @Override // com.yy.hiyo.relation.addfriend.d
    public void g2() {
        ((com.yy.hiyo.relation.base.addfriend.c) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.addfriend.c.class)).g2();
    }

    @Override // com.yy.hiyo.relation.addfriend.d
    public void i4(@NotNull com.yy.hiyo.relation.addfriend.e r1) {
        this.b = r1;
    }

    @KvoMethodAnnotation(name = "permissionState", sourceClass = CheckStatus.class, thread = 1)
    public void onContactPermissionChange(com.yy.base.event.kvo.b r3) {
        CheckStatus r4 = this.g;
        if (r4 == null) goto L18;
        if (r4.permissionState == CheckStatus.UNCHECK) goto L18;
        m.l("NewAddFriendsPresenter", "onContactPermissionChange:" + this.g.permissionState, new Object[0]);
        CheckStatus r5 = this.g;
        if (r5.permissionState != CheckStatus.AUTH) goto L15;
        NetCheckUpload r6 = r5.checkNeedUpload;
        if (r6 == null) goto L15;
        if (r6.need == true) goto L15;
        mf();
        return;
    L15:
        yf();
        return;
    L18:
        if (this.i == false) goto L21;
        tf();
        this.i = false;
        return;
    }

    @Override // com.yy.hiyo.relation.addfriend.d
    public void onDetach() {
        com.yy.base.event.kvo.a.h(this.g, this, "onUploadContactEvent");
        com.yy.base.event.kvo.a.h(this.f, this, "onUploadFBEvent");
        CheckStatus r0 = this.g;
        if (r0 == null) goto L5;
        r0.setValue("hasUpload", Boolean.FALSE);
    L5:
        CheckStatus r1 = this.f;
        if (r1 == null) goto L8;
        r1.setValue("hasUpload", Boolean.FALSE);
    L8:
        ((com.yy.hiyo.relation.base.addfriend.c) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.addfriend.c.class)).x7(this);
        u.Z(this.n);
    }

    @KvoMethodAnnotation(name = "permissionState", sourceClass = CheckStatus.class, thread = 1)
    public void onFacebookPermissionChange(com.yy.base.event.kvo.b r3) {
        CheckStatus r4 = this.f;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.permissionState == CheckStatus.UNCHECK) goto L18;
        m.l("NewAddFriendsPresenter", "onFacebookPermissionChange ,p:" + this.f.permissionState, new Object[0]);
        CheckStatus r5 = this.f;
        if (r5.permissionState != CheckStatus.AUTH) goto L15;
        NetCheckUpload r6 = r5.checkNeedUpload;
        if (r6 == null) goto L15;
        if (r6.need == true) goto L15;
        nf();
        return;
    L15:
        zf();
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@Nonnull com.yy.hiyo.mvp.base.h r2) {
        super.onInit(r2);
        this.a = (Activity) r2.getContext();
        ((com.yy.hiyo.relation.base.addfriend.c) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.addfriend.c.class)).er(this);
        m802if();
        kf();
        pf();
        vf();
    }

    @KvoMethodAnnotation(name = "hasUpload", sourceClass = CheckStatus.class, thread = 1)
    public void onUploadContactEvent(com.yy.base.event.kvo.b r5) {
        CheckStatus r6 = this.g;
        if (r6 == null) goto L5;
        boolean r7 = r6.hasUpload;
        m.l("NewAddFriendsPresenter", "onUploadContactEvent hasUpload:" + r7 + " hasFastCheck:" + this.g.hasFastCheck, new Object[0]);
        if (r7 == false) goto L14;
        CheckStatus r8 = this.g;
        if (r8.hasFastCheck == true) goto L14;
        r8.hasFastCheck = true;
    L14:
        if (this.i == false) goto L24;
        tf();
        this.i = false;
        CheckStatus r9 = this.g;
        if (r9 != null) goto L18;
        return;
    L18:
        if (r9.permissionState == CheckStatus.AUTH) goto L20;
        return;
    L20:
        if (r9.hasUpload == false) goto L27;
        v.r().b(com.yy.hiyo.relation.base.addfriend.a.c, 1);
        return;
    L27:
        return;
    L24:
        return;
    L5:
        if (this.i == false) goto L23;
        tf();
        this.i = false;
        return;
    }

    @KvoMethodAnnotation(name = "hasUpload", sourceClass = CheckStatus.class)
    public void onUploadFBEvent(com.yy.base.event.kvo.b r4) {
        CheckStatus r5 = this.f;
        if (r5 != null) goto L5;
        return;
    L5:
        boolean r6 = r5.hasUpload;
        m.l("NewAddFriendsPresenter", "onUploadFBEvent hasUpload:" + r6 + " hasFastCheck:" + this.f.hasFastCheck, new Object[0]);
        if (r6 == false) goto L9;
        this.f.hasFastCheck = true;
        return;
    }

    @KvoMethodAnnotation(name = "permissionState", sourceClass = CheckStatus.class, thread = 1)
    public void onZaloPermissionChange(com.yy.base.event.kvo.b r3) {
        CheckStatus r4 = this.h;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.permissionState == CheckStatus.UNCHECK) goto L13;
        m.l("NewAddFriendsPresenter", "onZaloPermissionChange:" + this.h.permissionState, new Object[0]);
        CheckStatus r5 = this.h;
        if (r5.permissionState != CheckStatus.AUTH) goto L12;
        r5.setValue("hasUpload", Boolean.TRUE);
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.relation.addfriend.d
    public void setSource(int r1) {
        this.k = r1;
    }
}
