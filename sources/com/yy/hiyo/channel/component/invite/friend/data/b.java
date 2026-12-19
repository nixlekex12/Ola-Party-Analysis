package com.yy.hiyo.channel.component.invite.friend.data;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import com.hiyo.grace.v1;
import com.live.party.R;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.CheckStatus;
import com.yy.appbase.kvo.moduledata.PlatformPermissionModuleData;
import com.yy.appbase.service.model.NetCheckUpload;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends d0 {

    @NotNull
    private final String a;

    @NotNull
    private final t<Integer> b;

    @NotNull
    private final t<Integer> c;

    @Nullable
    private CheckStatus d;

    @Nullable
    private CheckStatus f;

    @Nullable
    private WeakReference<Activity> g;

    @NotNull
    private final com.yy.hiyo.login.base.j h;

    @NotNull
    private final com.yy.hiyo.login.base.b i;

    public static final class a implements com.yy.appbase.service.callback.a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a
        public void a(@NotNull NetCheckUpload r2) {
            Intrinsics.checkNotNullParameter(r2, "responseBean");
            b.cf(this.a);
        }

        @Override // com.yy.appbase.service.callback.a
        public void onError(int r4, @Nullable String r5) {
            com.yy.base.logger.m.l(b.af(this.a), "checkUploadContact err " + r4 + " msg" + r5, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.friend.data.b$b, reason: collision with other inner class name */
    public static final class C1297b implements INetRespCallback<NetCheckUpload> {
        final /* synthetic */ b a;

        C1297b(b r1) {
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
        public void onError(@NotNull com.hiyo.grace.g<?> r1, @NotNull Exception r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "call");
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(@NotNull String r1, @NotNull BaseResponseBean<NetCheckUpload> r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "response");
            Intrinsics.checkNotNullParameter(r2, "res");
            if (r2.isSuccess() == false) goto L6;
            b.df(this.a);
            return;
        }
    }

    public static final class c implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ b a;
        final /* synthetic */ Activity b;

        c(b r1, Activity r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            CheckStatus r4 = b.Ze(this.a);
            if (r4 == null) goto L6;
            r4.setValue("permissionState", Integer.valueOf(CheckStatus.UNAUTH));
            return;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r6) {
            Intrinsics.checkNotNullParameter(r6, "permission");
            String r7 = b.af(this.a);
            StringBuilder r0 = new StringBuilder();
            r0.append("invite list onContactPermissionChange:");
            CheckStatus r1 = b.Ze(this.a);
            Intrinsics.e(r1);
            r0.append(r1.permissionState);
            com.yy.base.logger.m.l(r7, r0.toString(), new Object[0]);
            this.a.mf().n(1);
            CheckStatus r8 = b.Ze(this.a);
            if (r8 == null) goto L12;
            Activity r2 = this.b;
            b r3 = this.a;
            r8.setValue("permissionState", Integer.valueOf(CheckStatus.AUTH));
            ToastUtils.q(r2, x0.k(R.string.tips_connect_success), 1);
            NetCheckUpload r9 = r8.checkNeedUpload;
            if (r9 != null) goto L7;
        L10:
            b.cf(r3);
            return;
        L7:
            if (r9.need == true) goto L10;
            b.Xe(r3);
            return;
        }
    }

    public static final class d implements com.yy.socialplatformbase.callback.g {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.g
        public void a(int r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l(b.af(this.a), "get fb fri faile " + r3, new Object[0]);
        }

        @Override // com.yy.socialplatformbase.callback.g
        public void b(@Nullable ArrayList<com.yy.socialplatformbase.data.f> r3) {
            com.yy.base.logger.m.l(b.af(this.a), "get fb fri success", new Object[0]);
        }
    }

    public static final class e implements com.yy.hiyo.login.base.b {
        final /* synthetic */ b a;

        e(b r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(int r0, b r1) {
            f(r0, r1);
        }

        public static /* synthetic */ void c() {
            e();
        }

        public static /* synthetic */ void d() {
            g();
        }

        private static final void e() {
            ToastUtils.m(com.yy.base.g.b, R.string.fb_bind_cancel, 1);
        }

        private static final void f(int r2, b r3) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            if (r2 != 20410) goto L5;
            Context r4 = com.yy.base.g.b;
            int r5 = R.string.fb_err_no_phone_login;
        L15:
            ToastUtils.q(r4, x0.k(r5), 1);
            return;
        L5:
            if (r2 != 20422) goto L7;
            b.bf(r3);
            return;
        L7:
            if (r2 != 20412) goto L9;
            r4 = com.yy.base.g.b;
            r5 = R.string.fb_err_phone_has_bind_other_account;
            goto L15
        L9:
            if (r2 == 20413) goto L11;
            r4 = com.yy.base.g.b;
            r5 = R.string.fb_connect_fail;
            goto L15
        L11:
            r4 = com.yy.base.g.b;
            r5 = R.string.fb_err_account_has_bind_other_phone;
            goto L15
        }

        private static final void g() {
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_connect_success), 1);
        }

        @Override // com.yy.hiyo.login.base.b
        public void a(final int r2, @NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            final b r4 = this.a;
            u.W(new com.yy.hiyo.channel.component.invite.friend.data.e(r2, r4));
        }

        @Override // com.yy.hiyo.login.base.b
        public void onCancel() {
            u.W(new com.yy.hiyo.channel.component.invite.friend.data.c());
        }

        @Override // com.yy.hiyo.login.base.b
        public void onSuccess() {
            u.W(new com.yy.hiyo.channel.component.invite.friend.data.d());
        }
    }

    public static final class f extends com.yy.hiyo.login.base.j {
        final /* synthetic */ b d;

        f(b r1) {
            this.d = r1;
        }

        public static /* synthetic */ void d() {
            g();
        }

        public static /* synthetic */ void e() {
            i();
        }

        public static /* synthetic */ void f() {
            h();
        }

        private static final void g() {
            ToastUtils.m(com.yy.base.g.b, R.string.fb_bind_cancel, 1);
        }

        private static final void h() {
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.fb_bind_fail), 1);
        }

        private static final void i() {
            ToastUtils.m(com.yy.base.g.b, R.string.bind_fb_success, 1);
        }

        @Override // com.yy.hiyo.login.base.j
        public void a() {
            u.W(new com.yy.hiyo.channel.component.invite.friend.data.f());
        }

        @Override // com.yy.hiyo.login.base.j
        public void b(int r2, @NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            if (r2 != this.c) goto L6;
            ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).W(b.Ye(this.d));
            return;
        L6:
            u.W(new h());
        }

        @Override // com.yy.hiyo.login.base.j
        public void c(@NotNull com.yy.socialplatformbase.data.c r2) {
            Intrinsics.checkNotNullParameter(r2, "result");
            u.W(new com.yy.hiyo.channel.component.invite.friend.data.g());
        }
    }

    public static final class g implements h0 {

        public static final class a implements com.yy.hiyo.login.base.c {
            a() {
            }

            @Override // com.yy.hiyo.login.base.c
            public void onError(@NotNull String r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, "errorCode");
                Intrinsics.checkNotNullParameter(r3, "des");
            }

            @Override // com.yy.hiyo.login.base.c
            public void onSuccess() {
                ToastUtils.q(com.yy.base.g.b, "换绑成功", 1);
            }
        }

        g() {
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
            v.r().d(com.yy.framework.core.d.MSG_FACEBOOK_SWITCH_BIND, -1, -1, new a());
        }
    }

    public b() {
        this.a = "BindFriendsModel";
        this.b = new t();
        this.c = new t();
        this.h = new f(this);
        this.i = new e(this);
    }

    public static final /* synthetic */ void Xe(b r0) {
        r0.m756if();
    }

    public static final /* synthetic */ com.yy.hiyo.login.base.b Ye(b r0) {
        return r0.i;
    }

    public static final /* synthetic */ CheckStatus Ze(b r0) {
        return r0.f;
    }

    public static final /* synthetic */ String af(b r0) {
        return r0.a;
    }

    public static final /* synthetic */ void bf(b r0) {
        r0.sf();
    }

    public static final /* synthetic */ void cf(b r0) {
        r0.tf();
    }

    public static final /* synthetic */ void df(b r0) {
        r0.uf();
    }

    private final void ff() {
        if (this.f == null) goto L10;
        com.yy.base.logger.m.l(this.a, "check contact permission", new Object[0]);
        WeakReference<Activity> r0 = this.g;
        if (r0 == null) goto L11;
        Activity r1 = r0.get();
        if (r1 == null) goto L12;
        com.yy.appbase.kvomodule.module.b r2 = (com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class);
        CheckStatus r3 = this.f;
        Intrinsics.e(r3);
        r2.o0(r1, r3.permissionState);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void hf() {
        CheckStatus r0 = this.d;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (r0.permissionState == CheckStatus.EXPIRE) goto L7;
        com.yy.appbase.kvomodule.module.b r1 = (com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class);
        CheckStatus r2 = this.d;
        Intrinsics.e(r2);
        r1.Y(r2.permissionState);
        return;
    L7:
        com.yy.base.logger.m.l(this.a, "checkUploadFacebook do not need: " + this.d, new Object[0]);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m756if() {
        CheckStatus r0 = this.f;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        if (r0.hasUpload == true) goto L9;
        com.yy.base.logger.m.l(this.a, "checkUploadContact err ", new Object[0]);
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).e(new a(this));
        return;
    L9:
        return;
    }

    private final void jf() {
        CheckStatus r0 = this.d;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        if (r0.hasUpload == true) goto L9;
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).n0(new C1297b(this));
        return;
    L9:
        return;
    }

    private final void sf() {
        WeakReference<Activity> r0 = this.g;
        if (r0 == null) goto L8;
        Activity r1 = r0.get();
        if (r1 == null) goto L9;
        new com.yy.framework.core.ui.dialog.frame.h(r1).x(new f0(x0.k(R.string.facebook_switch_account), x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), true, new g()));
        return;
    L9:
        return;
    }

    private final void tf() {
        CheckStatus r0 = this.f;
        Intrinsics.e(r0);
        if (r0.permissionState != CheckStatus.AUTH) goto L17;
        CheckStatus r1 = this.f;
        Intrinsics.e(r1);
        if (r1.checkNeedUpload == null) goto L15;
        CheckStatus r2 = this.f;
        Intrinsics.e(r2);
        if (r2.checkNeedUpload.need == false) goto L15;
        CheckStatus r3 = this.f;
        Intrinsics.e(r3);
        if (r3.hasUpload == true) goto L15;
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).k0();
        String r4 = this.a;
        StringBuilder r5 = new StringBuilder();
        r5.append("上传通讯录完成: ");
        CheckStatus r6 = this.f;
        if (r6 == null) goto L13;
        Boolean r7 = Boolean.valueOf(r6.hasUpload);
    L14:
        r5.append(r7);
        com.yy.base.logger.m.l(r4, r5.toString(), new Object[0]);
        return;
    L13:
        r7 = null;
    L15:
        com.yy.base.logger.m.l(this.a, "on contact permission auth ,but " + this.f, new Object[0]);
        return;
    }

    private final void uf() {
        CheckStatus r0 = this.d;
        Intrinsics.e(r0);
        if (r0.permissionState != CheckStatus.AUTH) goto L13;
        CheckStatus r1 = this.d;
        Intrinsics.e(r1);
        if (r1.checkNeedUpload == null) goto L11;
        CheckStatus r2 = this.d;
        Intrinsics.e(r2);
        if (r2.checkNeedUpload.need == false) goto L11;
        CheckStatus r3 = this.d;
        Intrinsics.e(r3);
        if (r3.hasUpload == true) goto L11;
        com.yy.base.logger.m.l(this.a, "start to request upload facebook", new Object[0]);
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).r();
        return;
    L11:
        String r4 = this.a;
        StringBuilder r5 = new StringBuilder();
        r5.append("onFacebookPermissionChange ,permission is auth,but checkupload = ");
        CheckStatus r6 = this.d;
        Intrinsics.e(r6);
        r5.append(r6.checkNeedUpload);
        com.yy.base.logger.m.l(r4, r5.toString(), new Object[0]);
        return;
    }

    public final void ef() {
        if (this.f != null) goto L13;
        com.yy.base.event.kvo.e r0 = com.yy.appbase.kvomodule.e.k(com.yy.appbase.kvomodule.module.b.class);
        if ((r0 instanceof PlatformPermissionModuleData) == false) goto L7;
        PlatformPermissionModuleData r1 = (PlatformPermissionModuleData) r0;
    L8:
        if (r1 != null) goto L10;
        return;
    L10:
        CheckStatus r2 = r1.contactState;
        this.f = r2;
        if (r2 == null) goto L13;
        com.yy.base.event.kvo.a.h(r2, this, "onUploadContactEvent");
        com.yy.base.event.kvo.a.a(r2, this, "onUploadContactEvent");
        goto L13
    L7:
        r1 = null;
    L13:
        ff();
        m756if();
    }

    public final void gf() {
        if (com.yy.appbase.account.b.n() > 0) goto L7;
        com.yy.base.logger.m.l(this.a, "unsupport login type,do not check fb bind status. ", new Object[0]);
        return;
    L7:
        if (this.d != null) goto L17;
        com.yy.base.event.kvo.e r0 = com.yy.appbase.kvomodule.e.k(com.yy.appbase.kvomodule.module.b.class);
        if ((r0 instanceof PlatformPermissionModuleData) == false) goto L11;
        PlatformPermissionModuleData r1 = (PlatformPermissionModuleData) r0;
    L12:
        if (r1 != null) goto L14;
        return;
    L14:
        CheckStatus r2 = r1.facebookState;
        this.d = r2;
        if (r2 == null) goto L17;
        com.yy.base.event.kvo.a.h(r2, this, "onFacebookPermissionChange");
        com.yy.base.event.kvo.a.a(r2, this, "onFacebookPermissionChange");
        com.yy.base.event.kvo.a.h(r2, this, "onUploadFBEvent");
        com.yy.base.event.kvo.a.a(r2, this, "onUploadFBEvent");
        goto L17
    L11:
        r1 = null;
    L17:
        hf();
        jf();
    }

    public final void kf(@Nullable Activity r2) {
        com.yy.appbase.permission.helper.e.E(r2, new c(this, r2));
    }

    public final void lf() {
        if (this.d != null) goto L6;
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
        CheckStatus r2 = this.d;
        Intrinsics.e(r2);
        if (r2.permissionState != CheckStatus.UNAUTH) goto L11;
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).W(this.i);
        return;
    L11:
        CheckStatus r3 = this.d;
        Intrinsics.e(r3);
        int r4 = r3.permissionState;
        int r5 = CheckStatus.EXPIRE;
        com.yy.appbase.kvomodule.module.b r6 = (com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class);
        if (r4 != r5) goto L14;
        r6.D(this.h);
        return;
    L14:
        r6.U(new d(this));
    }

    @NotNull
    public final t<Integer> mf() {
        return this.b;
    }

    @NotNull
    public final t<Integer> nf() {
        return this.c;
    }

    @Override // androidx.lifecycle.d0
    protected void onCleared() {
        super.onCleared();
        CheckStatus r0 = this.f;
        if (r0 == null) goto L5;
        com.yy.base.event.kvo.a.h(r0, this, "onUploadContactEvent");
        r0.setValue("hasUpload", Boolean.FALSE);
    L5:
        CheckStatus r1 = this.d;
        if (r1 == null) goto L9;
        com.yy.base.event.kvo.a.h(r1, this, "onFacebookPermissionChange");
        com.yy.base.event.kvo.a.h(r1, this, "onUploadFBEvent");
        r1.setValue("hasUpload", Boolean.FALSE);
        return;
    }

    @KvoMethodAnnotation(name = "permissionState", sourceClass = CheckStatus.class, thread = 1)
    public final void onFacebookPermissionChange(@Nullable com.yy.base.event.kvo.b r4) {
        String r5 = this.a;
        StringBuilder r0 = new StringBuilder();
        r0.append("onFacebookPermissionChange: ");
        CheckStatus r1 = this.d;
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.permissionState);
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l(r5, r0.toString(), new Object[0]);
        CheckStatus r6 = this.d;
        if (r6 == null) goto L24;
        Intrinsics.e(r6);
        if (r6.permissionState == CheckStatus.UNCHECK) goto L25;
        CheckStatus r7 = this.d;
        Intrinsics.e(r7);
        if (r7.permissionState != CheckStatus.AUTH) goto L14;
        this.c.n(0);
    L14:
        String r8 = this.a;
        StringBuilder r3 = new StringBuilder();
        r3.append("onFacebookPermissionChange ,获取fb好友:");
        CheckStatus r9 = this.d;
        Intrinsics.e(r9);
        r3.append(r9.permissionState);
        com.yy.base.logger.m.l(r8, r3.toString(), new Object[0]);
        CheckStatus r10 = this.d;
        Intrinsics.e(r10);
        if (r10.permissionState != CheckStatus.AUTH) goto L22;
        CheckStatus r11 = this.d;
        Intrinsics.e(r11);
        if (r11.checkNeedUpload == null) goto L22;
        CheckStatus r12 = this.d;
        Intrinsics.e(r12);
        if (r12.checkNeedUpload.need == true) goto L22;
        jf();
        return;
    L22:
        uf();
        return;
    L25:
        return;
    L24:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "hasUpload", sourceClass = CheckStatus.class)
    public final void onUploadContactEvent(@Nullable com.yy.base.event.kvo.b r5) {
        String r6 = this.a;
        StringBuilder r0 = new StringBuilder();
        r0.append("onUploadContactEvent: ");
        CheckStatus r1 = this.f;
        if (r1 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r1.hasUpload);
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l(r6, r0.toString(), new Object[0]);
        CheckStatus r7 = this.f;
        if (r7 != null) goto L9;
        return;
    L9:
        Intrinsics.e(r7);
        boolean r8 = r7.hasUpload;
        t<Integer> r3 = this.b;
        if (r8 == false) goto L12;
        int r4 = 2;
    L13:
        r3.n(Integer.valueOf(r4));
        String r9 = this.a;
        StringBuilder r10 = new StringBuilder();
        r10.append("onUploadContactEvent hasUpload:");
        r10.append(r8);
        r10.append(" hasFastCheck:");
        CheckStatus r11 = this.f;
        Intrinsics.e(r11);
        r10.append(r11.hasFastCheck);
        com.yy.base.logger.m.l(r9, r10.toString(), new Object[0]);
        if (r8 == false) goto L19;
        CheckStatus r12 = this.f;
        Intrinsics.e(r12);
        if (r12.hasFastCheck == true) goto L20;
        CheckStatus r13 = this.f;
        Intrinsics.e(r13);
        r13.hasFastCheck = true;
        return;
    L20:
        return;
    L19:
        return;
    L12:
        r4 = 3;
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "hasUpload", sourceClass = CheckStatus.class)
    public final void onUploadFBEvent(@Nullable com.yy.base.event.kvo.b r5) {
        String r6 = this.a;
        StringBuilder r0 = new StringBuilder();
        r0.append("onUploadFBEvent: ");
        CheckStatus r1 = this.d;
        if (r1 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r1.hasUpload);
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l(r6, r0.toString(), new Object[0]);
        CheckStatus r7 = this.d;
        if (r7 != null) goto L9;
        return;
    L9:
        Intrinsics.e(r7);
        boolean r8 = r7.hasUpload;
        t<Integer> r3 = this.c;
        if (r8 == false) goto L12;
        int r4 = 4;
    L13:
        r3.n(Integer.valueOf(r4));
        String r9 = this.a;
        StringBuilder r10 = new StringBuilder();
        r10.append("onUploadFBEvent hasUpload:");
        r10.append(r8);
        r10.append(" hasFastCheck:");
        CheckStatus r11 = this.d;
        Intrinsics.e(r11);
        r10.append(r11.hasFastCheck);
        com.yy.base.logger.m.l(r9, r10.toString(), new Object[0]);
        if (r8 == false) goto L17;
        CheckStatus r12 = this.d;
        Intrinsics.e(r12);
        r12.hasFastCheck = true;
        return;
    L17:
        return;
    L12:
        r4 = 5;
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    public final boolean pf() {
        CheckStatus r0 = this.f;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.permissionState != CheckStatus.UNAUTH) goto L9;
        return true;
    L9:
        return false;
    }

    public final boolean qf() {
        CheckStatus r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == true) goto L18;
        if (r0 != null) goto L11;
    L13:
        boolean r1 = false;
    L14:
        if (r1 == true) goto L19;
        return false;
    L19:
        return true;
    L11:
        if (r0.permissionState != CheckStatus.EXPIRE) goto L13;
        r1 = true;
        goto L14
    L18:
        return true;
    L5:
        if (r0.permissionState != CheckStatus.UNAUTH) goto L7;
        r3 = true;
        goto L8
    }

    public final void rf(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.g = new WeakReference(r2);
    }
}
