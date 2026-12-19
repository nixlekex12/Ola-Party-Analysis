package com.yy.hiyo.user.profile.profilecard;

import android.content.Context;
import android.text.TextUtils;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.k;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class f {
    private e a;
    private c0 b;
    private List<String> c;
    private com.yy.base.event.kvo.helper.a d;
    private com.yy.appbase.service.callback.f e;

    class a implements k {
        final /* synthetic */ long a;
        final /* synthetic */ f b;

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.profilecard.f$a$a, reason: collision with other inner class name */
        class RunnableC2420a implements Runnable {
            final /* synthetic */ a a;

            RunnableC2420a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.a;
                f.b(r0.b, r0.a);
            }
        }

        a(f r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.k
        public void o(List<String> r4, long r5) {
            if (this.a != r5) goto L9;
            m.l("ProfileCardManager", "onUISuccess", new Object[0]);
            if (r4 == null) goto L7;
            f.a(this.b).addAll(r4);
        L7:
            f.b(this.b, this.a);
            return;
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            m.l("ProfileCardManager", "onError:%s", new Object[]{r2});
            u.W(new RunnableC2420a(this));
        }
    }

    class b implements a0 {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r2, List<UserInfoKS> r3) {
            if (r.f(r3) == true) goto L10;
            UserInfoKS r4 = r3.get(0);
            if (r4 != null) goto L7;
            return;
        L7:
            if (f.c(this.a) == null) goto L12;
            f.a(this.a).add(r4.avatar);
            f.c(this.a).x(r4, f.a(this.a));
            return;
        L12:
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    class c implements com.yy.appbase.service.callback.f {
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.f
        public void onDismiss() {
            if (f.d(this.a) == null) goto L6;
            f.d(this.a).a();
            return;
        }
    }

    public f() {
        this.c = new ArrayList();
        this.e = new c(this);
        this.d = new com.yy.base.event.kvo.helper.a(this);
    }

    static /* synthetic */ List a(f r0) {
        return r0.c;
    }

    static /* synthetic */ void b(f r0, long r1) {
        r0.i(r1);
    }

    static /* synthetic */ e c(f r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.base.event.kvo.helper.a d(f r0) {
        return r0.d;
    }

    private boolean e(UserInfoKS r2) {
        if (TextUtils.isEmpty(r2.birthday) == false) goto L5;
    L7:
        return false;
    L5:
        if (TextUtils.isEmpty(r2.nick) == true) goto L7;
        return true;
    }

    public static f h() {
        return new f();
    }

    private void i(long r4) {
        UserInfoKS r1 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r4, null);
        if (e(r1) == true) goto L6;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r4, new b(this));
        return;
    L6:
        if (this.a == null) goto L10;
        this.c.add(r1.avatar);
        this.a.x(r1, this.c);
        return;
    }

    public e f(Context r10, com.yy.appbase.service.callback.g r11, int r12, boolean r13, int r14) {
        this.a = new e(r10, r11, this.e, r12, r13, r13, r14);
        this.b = ServiceManagerProxy.d();
        return this.a;
    }

    public void g(long r3) {
        c0 r0 = this.b;
        if (r0 == null) goto L6;
        ((g0) r0.U(g0.class)).requestAlbum(r3, new a(this, r3));
        return;
    }

    @KvoMethodAnnotation(name = "birthday", sourceClass = UserInfoKS.class)
    public void onBirthdayUpdate(com.yy.base.event.kvo.b r2) {
        UserInfoKS r3 = (UserInfoKS) r2.t();
        if (r3 == null) goto L8;
        e r0 = this.a;
        if (r0 == null) goto L9;
        r0.p(r3.birthday);
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "hideLocation", sourceClass = UserInfoKS.class)
    public void onHideLocationUpdate(com.yy.base.event.kvo.b r4) {
        UserInfoKS r5 = (UserInfoKS) r4.t();
        if (r5 == null) goto L8;
        e r0 = this.a;
        if (r0 == null) goto L9;
        r0.r(r5.hideLocation, r5.lastLoginLocation);
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class)
    public void onNickUpdate(com.yy.base.event.kvo.b r2) {
        UserInfoKS r3 = (UserInfoKS) r2.t();
        if (r3 == null) goto L8;
        e r0 = this.a;
        if (r0 == null) goto L9;
        r0.t(r3.nick);
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "sex", sourceClass = UserInfoKS.class)
    public void onSexUpdate(com.yy.base.event.kvo.b r2) {
        UserInfoKS r3 = (UserInfoKS) r2.t();
        if (r3 == null) goto L8;
        e r0 = this.a;
        if (r0 == null) goto L9;
        r0.v(r3.sex);
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "sign", sourceClass = UserInfoKS.class)
    public void onSignUpdate(com.yy.base.event.kvo.b r2) {
        UserInfoKS r3 = (UserInfoKS) r2.t();
        if (r3 == null) goto L8;
        e r0 = this.a;
        if (r0 == null) goto L9;
        r0.w(r3.sign);
        return;
    L9:
        return;
    }
}
