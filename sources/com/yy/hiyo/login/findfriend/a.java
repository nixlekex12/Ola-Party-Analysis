package com.yy.hiyo.login.findfriend;

import android.app.Activity;
import android.text.TextUtils;
import com.hiyo.grace.v1;
import com.live.party.R;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.CheckStatus;
import com.yy.appbase.kvo.moduledata.PlatformPermissionModuleData;
import com.yy.appbase.kvomodule.BaseModuleData;
import com.yy.appbase.service.model.NetCheckUpload;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.LoginTypeConfigData;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.login.account.AccountInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.appbase.kvomodule.c<PlatformPermissionModuleData> implements com.yy.appbase.kvomodule.module.b {

    /* JADX INFO: renamed from: com.yy.hiyo.login.findfriend.a$a, reason: collision with other inner class name */
    class C2041a implements com.yy.appbase.service.callback.a {
        final /* synthetic */ com.yy.appbase.service.callback.a a;
        final /* synthetic */ a b;

        C2041a(a r1, com.yy.appbase.service.callback.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.a
        public void a(NetCheckUpload r4) {
            ((PlatformPermissionModuleData) a.Z0(this.b)).contactState.checkNeedUpload.dataStatus.success();
            ((PlatformPermissionModuleData) a.a1(this.b)).contactState.checkNeedUpload.setValue("version", Long.valueOf(r4.version));
            ((PlatformPermissionModuleData) a.b1(this.b)).contactState.checkNeedUpload.setValue("need", Boolean.valueOf(r4.need));
            ((PlatformPermissionModuleData) a.c1(this.b)).contactState.checkNeedUpload.setValue("finishCheck", new Object());
            com.yy.appbase.service.callback.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r4);
            return;
        }

        @Override // com.yy.appbase.service.callback.a
        public void onError(int r4, String r5) {
            m.l("PlatformPermissionModul", "checkUploadContact err " + r4 + " msg" + r5, new Object[0]);
            ((PlatformPermissionModuleData) a.d1(this.b)).contactState.checkNeedUpload.dataStatus.fail();
            ((PlatformPermissionModuleData) a.e1(this.b)).contactState.checkNeedUpload.setValue("finishCheck", new Object());
            com.yy.appbase.service.callback.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r4, r5);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(b r0, Boolean r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(Boolean r3) {
            ((PlatformPermissionModuleData) a.g1(this.a)).contactState.setValue("hasUpload", r3);
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("PlatformPermissionModul", "uploadContacts", new Object[0]);
            com.yy.hiyo.im.session.base.service.e.g(com.yy.hiyo.im.session.base.utils.b.c(com.yy.base.g.b), new com.yy.hiyo.login.findfriend.b(this));     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            e.printStackTrace();
            ((PlatformPermissionModuleData) a.f1(this.a)).contactState.setValue("hasUpload", Boolean.FALSE);
        }
    }

    class c implements com.yy.hiyo.login.base.b {
        final /* synthetic */ Object a;
        final /* synthetic */ a b;

        c(a r1, Object r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void b(c r0) {
            r0.d();
        }

        public static /* synthetic */ void c(c r0) {
            r0.e();
        }

        private /* synthetic */ void d() {
            ToastUtils.m(this.b.y0().getContext(), R.string.fb_bind_cancel, 1);
        }

        private /* synthetic */ void e() {
            ToastUtils.m(this.b.y0().getContext(), R.string.bind_fb_success, 1);
        }

        @Override // com.yy.hiyo.login.base.b
        public void a(int r4, Exception r5) {
            m.l("PlatformPermissionModul", "bind zalo error", new Object[0]);
            ((PlatformPermissionModuleData) a.k1(this.b)).zaloState.setValue("permissionState", Integer.valueOf(CheckStatus.UNAUTH));
            Object r0 = this.a;
            if ((r0 instanceof com.yy.hiyo.login.base.b) == false) goto L5;
            ((com.yy.hiyo.login.base.b) r0).a(r4, r5);
        L5:
            com.yy.hiyo.login.findfriend.g.c(r4, r5, this.b.y0().getContext());
        }

        @Override // com.yy.hiyo.login.base.b
        public void onCancel() {
            m.l("PlatformPermissionModul", "bind zalo cancel", new Object[0]);
            u.W(new com.yy.hiyo.login.findfriend.d(this));
            ((PlatformPermissionModuleData) a.i1(this.b)).zaloState.setValue("permissionState", Integer.valueOf(CheckStatus.UNAUTH));
            Object r0 = this.a;
            if ((r0 instanceof com.yy.hiyo.login.base.b) == false) goto L6;
            ((com.yy.hiyo.login.base.b) r0).onCancel();
            return;
        }

        @Override // com.yy.hiyo.login.base.b
        public void onSuccess() {
            u.W(new com.yy.hiyo.login.findfriend.c(this));
            m.l("PlatformPermissionModul", "bind zalo success", new Object[0]);
            ((PlatformPermissionModuleData) a.h1(this.b)).zaloState.setValue("permissionState", Integer.valueOf(CheckStatus.AUTH));
            Object r0 = this.a;
            if ((r0 instanceof com.yy.hiyo.login.base.b) == false) goto L6;
            ((com.yy.hiyo.login.base.b) r0).onSuccess();
            return;
        }
    }

    class d implements com.yy.socialplatformbase.callback.g {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.login.findfriend.a$d$a, reason: collision with other inner class name */
        class C2042a implements INetRespCallback {
            final /* synthetic */ d a;

            C2042a(d r1) {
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
            public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
                m.l("PlatformPermissionModul", "getFacebookFriendList err:" + r2.getMessage(), new Object[0]);
                ((PlatformPermissionModuleData) a.l1(this.a.a)).facebookState.setValue("hasUpload", Boolean.FALSE);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onResponse(String r3, BaseResponseBean r4, int r5) {
                if (r4 != null) goto L5;
            L7:
                ((PlatformPermissionModuleData) a.n1(this.a.a)).facebookState.setValue("hasUpload", Boolean.FALSE);
                m.l("PlatformPermissionModul", "upload facebook friends fail", new Object[0]);
                return;
            L5:
                if (r4.isSuccess() == false) goto L7;
                m.l("PlatformPermissionModul", "upload facebook friends success", new Object[0]);
                ((PlatformPermissionModuleData) a.m1(this.a.a)).facebookState.setValue("hasUpload", Boolean.TRUE);
            }
        }

        d(a r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.g
        public void a(int r2, Exception r3) {
            m.l("PlatformPermissionModul", "upload facebook friends fail", new Object[0]);
            ((PlatformPermissionModuleData) a.o1(this.a)).facebookState.setValue("hasUpload", Boolean.FALSE);
        }

        @Override // com.yy.socialplatformbase.callback.g
        public void b(ArrayList<com.yy.socialplatformbase.data.f> r9) {
            boolean r2 = true;
            if (com.yy.appbase.account.b.o() != 1) goto L5;
            m.l("PlatformPermissionModul", "login type fb,can upload", new Object[0]);
        L13:
            if (r2 == true) goto L16;
            m.l("PlatformPermissionModul", "can not upload fb!!", new Object[0]);
            return;
        L16:
            com.yy.hiyo.login.i.e().j(r9, new C2042a(this));
            return;
        L5:
            Object r0 = v.r().i(com.yy.framework.core.d.MSG_GET_FACEBOOK_USER_ID);
            String r4 = com.yy.socialplatformbase.c.c().d(5).h();
            m.l("FacebookUpload", "facebook upload,saveId:%s, currentId:%s", new Object[]{r0, r4});
            if ((r0 instanceof String) == true) goto L8;
        L12:
            r2 = false;
            goto L13
        L8:
            if (p1.G(r4) == false) goto L12;
            if (r0.equals(r4) == false) goto L12;
            goto L12
        }
    }

    class e implements com.yy.hiyo.login.base.i {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.appbase.common.e b;
        final /* synthetic */ a c;

        e(a r1, int r2, com.yy.appbase.common.e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.login.base.i
        public void a(int r1, Throwable r2) {
            com.yy.appbase.common.e r3 = this.b;
            if (r3 == null) goto L6;
            r3.onResult(Boolean.FALSE);
            return;
        }

        @Override // com.yy.hiyo.login.base.i
        public void b(boolean r3, String r4) {
            int r5 = this.a;
            if (r3 == false) goto L5;
            int r0 = CheckStatus.AUTH;
        L6:
            if (r5 == r0) goto L12;
            CheckStatus r6 = ((PlatformPermissionModuleData) a.E0(this.c)).facebookState;
            if (r3 == false) goto L10;
            int r1 = CheckStatus.AUTH;
        L11:
            r6.setValue("permissionState", Integer.valueOf(r1));
            goto L12
        L10:
            r1 = CheckStatus.UNAUTH;
        L12:
            com.yy.appbase.common.e r7 = this.b;
            if (r7 == null) goto L16;
            r7.onResult(Boolean.valueOf(r3));
            return;
        L16:
            return;
        L5:
            r0 = CheckStatus.UNAUTH;
            goto L6
        }
    }

    class f implements com.yy.hiyo.login.base.i {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.appbase.common.e b;
        final /* synthetic */ a c;

        f(a r1, int r2, com.yy.appbase.common.e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.login.base.i
        public void a(int r1, Throwable r2) {
            com.yy.appbase.common.e r3 = this.b;
            if (r3 == null) goto L6;
            r3.onResult(Boolean.FALSE);
            return;
        }

        @Override // com.yy.hiyo.login.base.i
        public void b(boolean r2, String r3) {
            a.F0(this.c, r2, this.a);
            com.yy.appbase.common.e r4 = this.b;
            if (r4 == null) goto L6;
            r4.onResult(Boolean.valueOf(r2));
            return;
        }
    }

    class g implements com.yy.hiyo.login.base.b {
        final /* synthetic */ Object a;
        final /* synthetic */ a b;

        g(a r1, Object r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.login.base.b
        public void a(int r4, Exception r5) {
            m.l("PlatformPermissionModul", "bind facebook error", new Object[0]);
            ((PlatformPermissionModuleData) a.Y0(this.b)).facebookState.setValue("permissionState", Integer.valueOf(CheckStatus.UNAUTH));
            Object r0 = this.a;
            if ((r0 instanceof com.yy.hiyo.login.base.b) == false) goto L6;
            ((com.yy.hiyo.login.base.b) r0).a(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.login.base.b
        public void onCancel() {
            m.l("PlatformPermissionModul", "bind facebook cancel", new Object[0]);
            ((PlatformPermissionModuleData) a.V0(this.b)).facebookState.setValue("permissionState", Integer.valueOf(CheckStatus.UNAUTH));
            Object r0 = this.a;
            if ((r0 instanceof com.yy.hiyo.login.base.b) == false) goto L6;
            ((com.yy.hiyo.login.base.b) r0).onCancel();
            return;
        }

        @Override // com.yy.hiyo.login.base.b
        public void onSuccess() {
            ((PlatformPermissionModuleData) a.O0(this.b)).facebookState.setValue("permissionState", Integer.valueOf(CheckStatus.AUTH));
            m.l("PlatformPermissionModul", "bind facebook success", new Object[0]);
            Object r0 = this.a;
            if ((r0 instanceof com.yy.hiyo.login.base.b) == false) goto L5;
            ((com.yy.hiyo.login.base.b) r0).onSuccess();
        L5:
            com.yy.hiyo.login.i.e().g();
        }
    }

    class h extends com.yy.hiyo.login.base.j {
        final /* synthetic */ Object d;
        final /* synthetic */ a e;

        h(a r1, Object r2) {
            this.e = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.login.base.j
        public void a() {
            m.l("PlatformPermissionModul", "auth facebook cancel", new Object[0]);
            Object r0 = this.d;
            if ((r0 instanceof com.yy.hiyo.login.base.j) == false) goto L6;
            ((com.yy.hiyo.login.base.j) r0).a();
            return;
        }

        @Override // com.yy.hiyo.login.base.j
        public void b(int r4, Exception r5) {
            m.l("PlatformPermissionModul", "auth facebook error", new Object[0]);
            if (r4 != 101) goto L5;
            ((PlatformPermissionModuleData) a.s1(this.e)).facebookState.setValue("permissionState", Integer.valueOf(CheckStatus.EXPIRE));
        L5:
            Object r0 = this.d;
            if ((r0 instanceof com.yy.hiyo.login.base.j) == false) goto L9;
            ((com.yy.hiyo.login.base.j) r0).b(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.login.base.j
        public void c(com.yy.socialplatformbase.data.c r6) {
            boolean r0 = false;
            m.l("PlatformPermissionModul", "auth facebook success", new Object[0]);
            String r1 = this.e.t1();
            if (TextUtils.isEmpty(r1) == false) goto L9;
            ((PlatformPermissionModuleData) a.j1(this.e)).facebookState.setValue("permissionState", Integer.valueOf(CheckStatus.AUTH));
            Object r2 = this.d;
            if ((r2 instanceof com.yy.hiyo.login.base.j) == false) goto L23;
            ((com.yy.hiyo.login.base.j) r2).c(r6);
            return;
        L23:
            return;
        L9:
            if (r1.equals(r6.a.a) == false) goto L12;
            m.l("PlatformPermissionModul", "insertIfNewUserNotExist facebook success", new Object[0]);
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.facebook_update_account_success), 1);
            CheckStatus r7 = ((PlatformPermissionModuleData) a.p1(this.e)).facebookState;
            int r3 = CheckStatus.AUTH;
        L11:
            r7.setValue("permissionState", Integer.valueOf(r3));
            return;
        L12:
            m.l("PlatformPermissionModul", "insertIfNewUserNotExist facebook error for different accounts", new Object[0]);
            com.yy.appbase.unifyconfig.config.a r8 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOGIN_TYPE_CONFIG);
            if ((r8 instanceof LoginTypeConfigData) == true) goto L15;
        L17:
            if (r0 == true) goto L19;
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.facebook_update_account_fail), 1);
            v.r().a(com.yy.framework.core.d.MSG_FACEBOOK_LOGOUT);
            r7 = ((PlatformPermissionModuleData) a.q1(this.e)).facebookState;
            r3 = CheckStatus.EXPIRE;
            goto L11
        L19:
            ((PlatformPermissionModuleData) a.r1(this.e)).facebookState.setValue("permissionState", Integer.valueOf(CheckStatus.UNAUTH));
            Object r9 = this.d;
            if ((r9 instanceof com.yy.hiyo.login.base.j) == false) goto L25;
            ((com.yy.hiyo.login.base.j) r9).b(this.c, null);
            return;
        L25:
            return;
        L15:
            if (((LoginTypeConfigData) r8).facebookBindOpt != 1) goto L17;
            r0 = true;
            goto L17
        }
    }

    class i implements com.yy.socialplatformbase.callback.g {
        final /* synthetic */ com.yy.socialplatformbase.callback.g a;
        final /* synthetic */ a b;

        i(a r1, com.yy.socialplatformbase.callback.g r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.socialplatformbase.callback.g
        public void a(int r5, Exception r6) {
            m.l("PlatformPermissionModul", "get facebook friend list error,code: " + r5 + "err:" + r6, new Object[0]);
            if (r5 != 101) goto L5;
            m.l("PlatformPermissionModul", "token error", new Object[0]);
            ((PlatformPermissionModuleData) a.H0(this.b)).facebookState.setValue("permissionState", Integer.valueOf(CheckStatus.EXPIRE));
        L5:
            com.yy.socialplatformbase.callback.g r0 = this.a;
            if (r0 == null) goto L9;
            r0.a(r5, r6);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.g
        public void b(ArrayList<com.yy.socialplatformbase.data.f> r4) {
            m.l("PlatformPermissionModul", "get facebook friend list success, size:" + r4, new Object[0]);
            ((PlatformPermissionModuleData) a.G0(this.b)).setValue("facebookFriendList", r4);
            com.yy.socialplatformbase.callback.g r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r4);
            return;
        }
    }

    class j implements com.yy.hiyo.im.session.base.utils.b.d {
        final /* synthetic */ int a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.hiyo.login.findfriend.a$j$a, reason: collision with other inner class name */
        class RunnableC2043a implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ j b;

            RunnableC2043a(j r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.I0(this.b.b) != null) goto L5;
                return;
            L5:
                if (((PlatformPermissionModuleData) a.J0(this.b.b)).contactState != null) goto L8;
                return;
            L8:
                if (this.a == false) goto L10;
                int r0 = CheckStatus.AUTH;
            L11:
                j r1 = this.b;
                if (r1.a == r0) goto L16;
                ((PlatformPermissionModuleData) a.K0(r1.b)).contactState.setValue("permissionState", Integer.valueOf(r0));
                return;
            L16:
                return;
            L10:
                r0 = CheckStatus.UNAUTH;
                goto L11
            }
        }

        j(a r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.im.session.base.utils.b.d
        public void a(boolean r2) {
            u.W(new RunnableC2043a(this, r2));
        }
    }

    class k implements com.yy.hiyo.im.session.base.utils.b.d {
        final /* synthetic */ com.yy.appbase.common.e a;
        final /* synthetic */ int b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.hiyo.login.findfriend.a$k$a, reason: collision with other inner class name */
        class RunnableC2044a implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ k b;

            RunnableC2044a(k r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.a.onResult(Boolean.valueOf(this.a));
                if (a.L0(this.b.c) != null) goto L5;
                return;
            L5:
                if (((PlatformPermissionModuleData) a.M0(this.b.c)).contactState != null) goto L8;
                return;
            L8:
                if (this.a == false) goto L10;
                int r0 = CheckStatus.AUTH;
            L11:
                k r1 = this.b;
                if (r1.b == r0) goto L16;
                ((PlatformPermissionModuleData) a.N0(r1.c)).contactState.setValue("permissionState", Integer.valueOf(r0));
                return;
            L16:
                return;
            L10:
                r0 = CheckStatus.UNAUTH;
                goto L11
            }
        }

        k(a r1, com.yy.appbase.common.e r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.im.session.base.utils.b.d
        public void a(boolean r2) {
            u.W(new RunnableC2044a(this, r2));
        }
    }

    class l implements INetRespCallback<NetCheckUpload> {
        final /* synthetic */ INetRespCallback a;
        final /* synthetic */ a b;

        l(a r1, INetRespCallback r2) {
            this.b = r1;
            this.a = r2;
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
        public void onError(com.hiyo.grace.g r4, Exception r5, int r6) {
            ((PlatformPermissionModuleData) a.P0(this.b)).facebookState.checkNeedUpload.dataStatus.fail();
            ((PlatformPermissionModuleData) a.Q0(this.b)).facebookState.checkNeedUpload.setValue("finishCheck", new Object());
            INetRespCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r4, r5, r6);
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r6, BaseResponseBean<NetCheckUpload> r7, int r8) {
            if (r7 != null) goto L5;
        L7:
            ((PlatformPermissionModuleData) a.W0(this.b)).facebookState.checkNeedUpload.dataStatus.fail();
            NetCheckUpload r1 = ((PlatformPermissionModuleData) a.X0(this.b)).facebookState.checkNeedUpload;
            Object r2 = new Object();
        L8:
            r1.setValue("finishCheck", r2);
            INetRespCallback r0 = this.a;
            if (r0 == null) goto L12;
            r0.onResponse(r6, r7, r8);
            return;
        L12:
            return;
        L5:
            if (r7.isSuccess() == false) goto L7;
            NetCheckUpload r3 = r7.data;
            ((PlatformPermissionModuleData) a.R0(this.b)).facebookState.checkNeedUpload.dataStatus.success();
            ((PlatformPermissionModuleData) a.S0(this.b)).facebookState.checkNeedUpload.setValue("version", Long.valueOf(r3.version));
            ((PlatformPermissionModuleData) a.T0(this.b)).facebookState.checkNeedUpload.setValue("need", Boolean.valueOf(r3.need));
            r1 = ((PlatformPermissionModuleData) a.U0(this.b)).facebookState.checkNeedUpload;
            r2 = new Object();
            goto L8
        }
    }

    public a(PlatformPermissionModuleData r1) {
        super(r1);
    }

    static /* synthetic */ BaseModuleData E0(a r0) {
        return r0.d;
    }

    static /* synthetic */ void F0(a r0, boolean r1, int r2) {
        r0.u1(r1, r2);
    }

    static /* synthetic */ BaseModuleData G0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData H0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData I0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData J0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData K0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData L0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData M0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData N0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData O0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData P0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData Q0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData R0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData S0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData T0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData U0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData V0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData W0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData X0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData Y0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData Z0(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData a1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData b1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData c1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData d1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData e1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData f1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData g1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData h1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData i1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData j1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData k1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData l1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData m1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData n1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData o1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData p1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData q1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData r1(a r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData s1(a r0) {
        return r0.d;
    }

    private void u1(boolean r2, int r3) {
        if (r2 == false) goto L4;
        int r4 = CheckStatus.AUTH;
    L5:
        if (r3 == r4) goto L8;
        ((PlatformPermissionModuleData) this.d).zaloState.setValue("permissionState", Integer.valueOf(r4));
        return;
    L8:
        return;
    L4:
        r4 = CheckStatus.UNAUTH;
        goto L5
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public void D(Object r4) {
        m.l("PlatformPermissionModul", "begin auth fb", new Object[0]);
        v.r().d(com.yy.framework.core.d.MSG_FACEBOOK_AUTHORIZATION, -1, -1, new h(this, r4));
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public void I(int r5, com.yy.appbase.common.e<Boolean> r6) {
        AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        if (r0 != null) goto L5;
    L11:
        Object r7 = v.r().m(com.yy.framework.core.d.MSG_GET_FACEBOOK_BIND_STATU, new e(this, r5, r6));
        m.l("PlatformPermissionModul", "has bind fb " + r7, new Object[0]);
        if ((r7 instanceof Boolean) == false) goto L26;
        Boolean r8 = (Boolean) r7;
        if (r8.booleanValue() == false) goto L16;
        int r1 = CheckStatus.AUTH;
    L17:
        if (r5 == r1) goto L27;
        CheckStatus r9 = ((PlatformPermissionModuleData) this.d).facebookState;
        if (r8.booleanValue() == false) goto L21;
        int r10 = CheckStatus.AUTH;
    L22:
        r9.setValue("permissionState", Integer.valueOf(r10));
        return;
    L21:
        r10 = CheckStatus.UNAUTH;
        goto L22
    L27:
        return;
    L16:
        r1 = CheckStatus.UNAUTH;
        goto L17
    L26:
        return;
    L5:
        if (r0.loginType != 1) goto L11;
        int r2 = CheckStatus.AUTH;
        if (r5 == r2) goto L9;
        ((PlatformPermissionModuleData) this.d).facebookState.setValue("permissionState", Integer.valueOf(r2));
    L9:
        if (r6 == null) goto L24;
        r6.onResult(Boolean.TRUE);
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public List<com.yy.socialplatformbase.data.f> U(com.yy.socialplatformbase.callback.g r3) {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(5);
        if (r0 == null) goto L6;
        r0.d(new i(this, r3));
    L6:
        return ((PlatformPermissionModuleData) this.d).facebookFriendList;
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public void W(Object r4) {
        m.l("PlatformPermissionModul", "begin bind fb", new Object[0]);
        v.r().d(com.yy.framework.core.d.MSG_FACEBOOK_BIND_ACCOUNT, -1, -1, new g(this, r4));
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public int Y(int r2) {
        I(r2, null);
        return ((PlatformPermissionModuleData) this.d).facebookState.permissionState;
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public void c0() {
        ((PlatformPermissionModuleData) this.d).zaloState.setValue("permissionState", Integer.valueOf(CheckStatus.AUTH));
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public void e(com.yy.appbase.service.callback.a r4) {
        m.l("PlatformPermissionModul", "checkUploadContact err ", new Object[0]);
        com.yy.hiyo.im.session.base.service.e.b(new C2041a(this, r4));
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public void g0(int r3, com.yy.appbase.common.e<Boolean> r4) {
        if (com.yy.hiyo.login.zalo.b.f() == false) goto L8;
        ((PlatformPermissionModuleData) this.d).zaloState.setValue("permissionState", Integer.valueOf(CheckStatus.AUTH));
        if (r4 == null) goto L11;
        r4.onResult(Boolean.TRUE);
        return;
    L11:
        return;
    L8:
        if (com.yy.hiyo.login.zalo.b.d(new f(this, r3, r4)) == false) goto L13;
        u1(true, r3);
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public void i(Object r4) {
        v.r().d(com.yy.framework.core.d.MSG_ZALO_BIND_ACCOUNT, -1, -1, new c(this, r4));
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public void k0() {
        u.q(new b(this));
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public void n0(INetRespCallback<NetCheckUpload> r3) {
        com.yy.hiyo.login.i.e().c(new l(this, r3));
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public void o0(Activity r2, int r3) {
        com.yy.hiyo.im.session.base.utils.b.e(r2, new j(this, r3));
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public int q(Activity r3) {
        CheckStatus r0 = ((PlatformPermissionModuleData) this.d).locationState;
        if (com.yy.appbase.permission.helper.e.v(r3) == false) goto L5;
        int r4 = CheckStatus.AUTH;
    L6:
        r0.setValue("permissionState", Integer.valueOf(r4));
        return ((PlatformPermissionModuleData) this.d).locationState.permissionState;
    L5:
        r4 = CheckStatus.UNAUTH;
        goto L6
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public void r() {
        U(new d(this));
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public int s0(int r2) {
        g0(r2, null);
        return ((PlatformPermissionModuleData) this.d).zaloState.permissionState;
    }

    public String t1() {
        Object r0 = v.r().i(com.yy.framework.core.d.MSG_GET_FACEBOOK_USER_ID);
        if ((r0 instanceof String) == true) goto L5;
        return "";
    L5:
        return (String) r0;
    }

    @Override // com.yy.appbase.kvomodule.module.b
    public void v0(Activity r2, int r3, com.yy.appbase.common.e<Boolean> r4) {
        com.yy.hiyo.im.session.base.utils.b.e(r2, new k(this, r4, r3));
    }
}
