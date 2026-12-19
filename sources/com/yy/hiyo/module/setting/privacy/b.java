package com.yy.hiyo.module.setting.privacy;

import android.os.Message;
import androidx.annotation.NonNull;
import biz.UserInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.v;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.privacy.PrivacyModuleData;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.location.inner.LocationHandler;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class b extends com.yy.framework.core.k implements com.yy.hiyo.module.setting.privacy.a {
    private PrivacyWindow a;
    private UserInfoKS b;
    private final com.yy.base.event.kvo.helper.a c;
    private long d;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ b b;

        a(b r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.q(com.yy.base.g.b, this.a, 0);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.setting.privacy.b$b, reason: collision with other inner class name */
    class RunnableC2155b implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ b b;

        RunnableC2155b(b r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.zO(this.b) == null) goto L9;
            PrivacyWindow r0 = b.zO(this.b);
            long r3 = 1;
            if (this.a != 1) goto L7;
            r3 = 0;
        L7:
            r0.wd(r3);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ b b;

        c(b r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.zO(this.b) == null) goto L9;
            PrivacyWindow r0 = b.zO(this.b);
            long r3 = 1;
            if (this.a != 1) goto L7;
            r3 = 0;
        L7:
            r0.zd(r3);
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ b b;

        d(b r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.zO(this.b) == null) goto L9;
            PrivacyWindow r0 = b.zO(this.b);
            long r3 = 1;
            if (this.a != 1) goto L7;
            r3 = 0;
        L7:
            r0.yd(r3);
            return;
        }
    }

    class e implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ b b;

        e(b r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.zO(this.b) == null) goto L9;
            PrivacyWindow r0 = b.zO(this.b);
            long r3 = 1;
            if (this.a != 1) goto L7;
            r3 = 0;
        L7:
            r0.Cd(r3);
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("PrivacyController", "onWindowDetach mLocationStatus: " + b.tO(this.a), new Object[0]);
            if (b.tO(this.a) != (-1)) goto L5;
            return;
        L5:
            if (b.tO(this.a) == 0) goto L7;
            return;
        L7:
            if (com.yy.appbase.permission.helper.g.d(this.a.getActivity(), com.yy.appbase.permission.e.f) == false) goto L11;
            com.yy.base.logger.m.l("PrivacyController", "onWindowDetach has locatoin Permission", new Object[0]);
            LocationHandler r0 = com.yy.location.d.e();
            if (r0 == null) goto L15;
            r0.C();
            return;
        L15:
            return;
        L11:
            com.yy.base.logger.m.l("PrivacyController", "onWindowDetach has no locatoin Permission", new Object[0]);
        }
    }

    class g implements v {
        final /* synthetic */ long a;
        final /* synthetic */ b b;

        g(b r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r1, long r2) {
            b.uO(this.b, r1);
            b.vO(this.b, this.a);
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NonNull @NotNull UserInfoKS r1) {
        }
    }

    class h implements v {
        final /* synthetic */ long a;
        final /* synthetic */ b b;

        h(b r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r1, long r2) {
            b.uO(this.b, r1);
            b.wO(this.b, this.a);
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NonNull @NotNull UserInfoKS r1) {
        }
    }

    class i implements v {
        final /* synthetic */ long a;
        final /* synthetic */ b b;

        i(b r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r3, long r4) {
            com.yy.base.logger.m.l("PrivacyController", "更新陌生人开关失败，异常: " + r3 + ", code: " + r4, new Object[0]);
            b.uO(this.b, r3);
            b.xO(this.b, this.a);
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NonNull @NotNull UserInfoKS r5) {
            com.yy.base.logger.m.l("PrivacyController", "更新陌生人开关成功:%s", new Object[]{r5.hn + ""});
        }
    }

    class j implements v {
        final /* synthetic */ long a;
        final /* synthetic */ b b;

        j(b r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r3, long r4) {
            com.yy.base.logger.m.l("PrivacyController", "更新不通知我关注的人开关失败，异常: " + r3 + ", code: " + r4, new Object[0]);
            b.uO(this.b, r3);
            b.yO(this.b, this.a);
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NonNull @NotNull UserInfoKS r5) {
            com.yy.base.logger.m.l("PrivacyController", "更新不通知我关注的人开关成功:%s", new Object[]{r5.om + ""});
        }
    }

    class k implements v {
        final /* synthetic */ b a;

        k(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r2, long r3) {
            com.yy.base.logger.m.d("PrivacyController", "update sex flag onError code : %s , reason: %s", new Object[]{Long.valueOf(r3), r2});
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NonNull UserInfoKS r4) {
            com.yy.base.logger.m.l("PrivacyController", "update sex flag onSuccess flag bit: %s", new Object[]{Long.valueOf(r4.flatBit)});
        }
    }

    class l implements v {
        final /* synthetic */ b a;

        l(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r2, long r3) {
            com.yy.base.logger.m.d("PrivacyController", "update birthday flag onError code : %s , reason: %s", new Object[]{Long.valueOf(r3), r2});
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NonNull UserInfoKS r4) {
            com.yy.base.logger.m.l("PrivacyController", "update sex birthday onSuccess flag bit: %s", new Object[]{Long.valueOf(r4.flatBit)});
        }
    }

    class m implements v {
        final /* synthetic */ b a;

        m(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r2, long r3) {
            com.yy.base.logger.m.d("PrivacyController", "requestUpdateForbidDownloadPic onError code : %s , reason: %s", new Object[]{Long.valueOf(r3), r2});
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NonNull UserInfoKS r4) {
            com.yy.base.logger.m.l("PrivacyController", "requestUpdateForbidDownloadPic onSuccess flag bit: %s", new Object[]{Long.valueOf(r4.flatBit)});
        }
    }

    public b(com.yy.framework.core.m r3) {
        super(r3);
        this.d = -1;
        this.c = new com.yy.base.event.kvo.helper.a(this);
    }

    private void AO(UserInfoKS r3) {
        this.c.a();
        PrivacyModuleData r0 = ((com.yy.appbase.service.privacy.a) getServiceManager().U(com.yy.appbase.service.privacy.a.class)).M();
        this.c.d(r0);
        this.c.d(r3);
    }

    private void BO(String r2) {
        u.W(new a(this, r2));
    }

    private void CO() {
        PrivacyWindow r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        PrivacyWindow r2 = new PrivacyWindow(this.mContext, this);
        this.a = r2;
        this.mWindowMgr.r(r2, true);
        if (EO() == true) goto L8;
        PrivacyWindow r3 = this.a;
        r1 = 8;
    L11:
        r3.setRedPointVisible(r1);
        return;
    L8:
        if (DO() == false) goto L13;
        r3 = this.a;
        goto L11
    }

    private boolean DO() {
        if (com.yy.hiyo.login.account.m.q().n() != null) goto L5;
    L11:
        return false;
    L5:
        if ("in".equals(com.yy.hiyo.login.account.m.q().n().registerCountry) == false) goto L11;
        if (com.yy.base.g.f == false) goto L12;
        com.yy.base.logger.m.l("PrivacyController", "用户的注册国家是印度", new Object[0]);
        return true;
    L12:
        return true;
    }

    private boolean EO() {
        if (com.yy.base.env.l.G() == false) goto L7;
        return false;
    L7:
        return d1.g("privacy_recommend_discover", true);
    }

    private void FO(long r2) {
        u.W(new RunnableC2155b(this, r2));
    }

    private void G() {
        UserInfoKS r0 = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
        this.b = r0;
        PrivacyWindow r1 = this.a;
        if (r1 == null) goto L5;
        r1.Bd(r0);
    L5:
        AO(this.b);
        ((com.yy.appbase.service.privacy.a) getServiceManager().U(com.yy.appbase.service.privacy.a.class)).b5();
    }

    private void GO(long r2) {
        u.W(new e(this, r2));
    }

    private void HO(long r2) {
        u.W(new d(this, r2));
    }

    private void IO(long r2) {
        u.W(new c(this, r2));
    }

    private void JO() {
        if (com.yy.base.env.l.G() == true) goto L6;
        d1.u("privacy_recommend_discover", false);
        com.yy.base.logger.m.l("PrivacyController", "离开隐私页面设置红点可见为false", new Object[0]);
        return;
    }

    static /* synthetic */ long tO(b r2) {
        return r2.d;
    }

    static /* synthetic */ void uO(b r0, String r1) {
        r0.BO(r1);
    }

    static /* synthetic */ void vO(b r0, long r1) {
        r0.IO(r1);
    }

    static /* synthetic */ void wO(b r0, long r1) {
        r0.FO(r1);
    }

    static /* synthetic */ void xO(b r0, long r1) {
        r0.HO(r1);
    }

    static /* synthetic */ void yO(b r0, long r1) {
        r0.GO(r1);
    }

    static /* synthetic */ PrivacyWindow zO(b r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.module.setting.privacy.a
    public void Es(long r9) {
        long r3 = 0;
        if (r9 == 0) goto L7;
        r3 = 1;
    L7:
        if (this.b != null) goto L9;
        this.b = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
    L9:
        long r10 = (this.b.flatBit & (-65)) | (r3 << 6);
        UserInfo r1 = new UserInfo.Builder().flag_bit(1L).build();
        UserInfo r2 = new UserInfo.Builder().flag_bit(Long.valueOf(r10)).build();
        com.yy.base.logger.m.l("PrivacyController", "req update sex flag: %s , before: %s , after: %s", new Object[]{Long.valueOf(r3), Long.valueOf(this.b.flatBit), Long.valueOf(r10)});
        ((g0) getServiceManager().U(g0.class)).ar(r1, r2, new k(this));
    }

    @Override // com.yy.hiyo.module.setting.privacy.a
    public void IK(long r4) {
        if (r4 != 0) goto L5;
        boolean r5 = true;
    L6:
        ((com.yy.appbase.service.privacy.a) getServiceManager().U(com.yy.appbase.service.privacy.a.class)).go(r5);
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.yy.hiyo.module.setting.privacy.a
    public void Iz(long r9) {
        long r3 = 0;
        if (r9 == 0) goto L7;
        r3 = 1;
    L7:
        if (this.b != null) goto L9;
        this.b = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
    L9:
        long r10 = (this.b.flatBit & (-129)) | (r3 << 7);
        UserInfo r1 = new UserInfo.Builder().flag_bit(1L).build();
        UserInfo r2 = new UserInfo.Builder().flag_bit(Long.valueOf(r10)).build();
        com.yy.base.logger.m.l("PrivacyController", "req update birthday flag: %s , before: %s , after: %s", new Object[]{Long.valueOf(r3), Long.valueOf(this.b.flatBit), Long.valueOf(r10)});
        ((g0) getServiceManager().U(g0.class)).ar(r1, r2, new l(this));
    }

    @Override // com.yy.hiyo.module.setting.privacy.a
    public void VL(long r5) {
        ((g0) getServiceManager().U(g0.class)).ar(new UserInfo.Builder().hide_recomm(1L).build(), new UserInfo.Builder().hide_recomm(Long.valueOf(r5)).build(), new g(this, r5));
    }

    @Override // com.yy.hiyo.module.setting.privacy.a
    public void YB(long r6) {
        if (this.b != null) goto L5;
        this.b = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
    L5:
        g0 r0 = (g0) getServiceManager().U(g0.class);
        UserInfoKS r1 = this.b;
        if (r6 != 1) goto L8;
        boolean r7 = true;
    L9:
        r0.ss(r1, r7, new m(this));
        return;
    L8:
        r7 = false;
        goto L9
    }

    @Override // com.yy.hiyo.module.setting.privacy.a
    public void ZN(long r5) {
        if (this.b != null) goto L5;
        this.b = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
    L5:
        ((g0) getServiceManager().U(g0.class)).ar(new UserInfo.Builder().on_micro(1L).build(), new UserInfo.Builder().on_micro(Long.valueOf(r5)).build(), new j(this, r5));
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r2) {
        super.handleMessage(r2);
        if (r2.what != com.yy.appbase.a.E) goto L6;
        CO();
        G();
        return;
    }

    @Override // com.yy.hiyo.module.setting.privacy.a
    public void onFinish() {
        PrivacyWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(true, r0);
        this.a = null;
    L5:
        JO();
    }

    @KvoMethodAnnotation(name = "recommend_status", sourceClass = PrivacyModuleData.class, thread = 1)
    public void onPersonalizedRecommendStatusChanged(com.yy.base.event.kvo.b r4) {
        boolean r5 = ((Boolean) r4.n(Boolean.TRUE)).booleanValue();
        PrivacyWindow r0 = this.a;
        if (r0 == null) goto L9;
        if (r5 == false) goto L6;
        long r1 = 0;
    L7:
        r0.xd(r1);
        return;
    L6:
        r1 = 1;
        goto L7
    }

    @KvoMethodAnnotation(name = "show_recommend_switch", sourceClass = PrivacyModuleData.class, thread = 1)
    public void onPersonalizedRecommendVisibilityChanged(com.yy.base.event.kvo.b r2) {
        boolean r3 = ((Boolean) r2.n(Boolean.FALSE)).booleanValue();
        PrivacyWindow r0 = this.a;
        if (r0 == null) goto L6;
        r0.setPersonalizedRecommendVisibility(r3);
        return;
    }

    @KvoMethodAnnotation(name = "flatBit", sourceClass = UserInfoKS.class, thread = 1)
    public void onUserInfoFlagBitChanged(com.yy.base.event.kvo.b r10) {
        UserInfoKS r11 = (UserInfoKS) r10.t();
        long r0 = r11.flatBit;
        boolean r3 = com.yy.appbase.extensions.f.m(r11, true);
        boolean r4 = com.yy.appbase.extensions.f.k(r11, true);
        boolean r12 = com.yy.appbase.extensions.f.c(r11);
        com.yy.base.logger.m.l("PrivacyController", "receive flagBit : %s , hide sex: %s , hide birthday: %s forbidDownload: %s", new Object[]{Long.valueOf(r0), Boolean.valueOf(r3), Boolean.valueOf(r4), Boolean.valueOf(r12)});
        PrivacyWindow r1 = this.a;
        if (r1 == null) goto L18;
        long r2 = 1;
        if (r3 == false) goto L7;
        long r7 = 1;
    L8:
        r1.vd(r7);
        PrivacyWindow r5 = this.a;
        if (r4 == false) goto L11;
        long r6 = 1;
    L12:
        r5.sd(r6);
        PrivacyWindow r8 = this.a;
        if (r12 == true) goto L16;
        r2 = 0;
    L16:
        r8.rd(r2);
        return;
    L11:
        r6 = 0;
        goto L12
    L7:
        r7 = 0;
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        super.onWindowDetach(r3);
        this.c.a();
        if (r3 != this.a) goto L5;
        this.a = null;
    L5:
        JO();
        if (this.b == null) goto L8;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("out_stranger_state", String.valueOf(this.b.hn)));
    L8:
        u.W(new f(this));
    }

    @Override // com.yy.hiyo.module.setting.privacy.a
    public void sf(long r5) {
        ((g0) getServiceManager().U(g0.class)).ar(new UserInfo.Builder().hn(1L).build(), new UserInfo.Builder().hn(Long.valueOf(r5)).build(), new i(this, r5));
    }

    @Override // com.yy.hiyo.module.setting.privacy.a
    public void v2() {
        com.yy.appbase.permission.helper.e.c(getActivity());
    }

    @Override // com.yy.hiyo.module.setting.privacy.a
    public void wt(long r5) {
        this.d = r5;
        ((g0) getServiceManager().U(g0.class)).ar(new UserInfo.Builder().hide_location(1L).build(), new UserInfo.Builder().hide_location(Long.valueOf(r5)).build(), new h(this, r5));
    }
}
