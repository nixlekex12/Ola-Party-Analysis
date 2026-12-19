package com.yy.hiyo.login.basicprofile;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.DatePicker;
import biz.UserInfo;
import com.hiyo.grace.v1;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetOriginRespStringCallback;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.callback.v;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.ui.dialog.j0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.ui.dialog.q;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s;
import com.yy.base.utils.t1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.pk.video.business.nation.PkNationPresenter;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.framework.core.l implements com.yy.hiyo.login.basicprofile.d {
    private com.yy.hiyo.login.basicprofile.b a;
    private com.yy.hiyo.login.basicprofile.c b;
    private com.yy.framework.core.ui.dialog.frame.h c;
    private String d;
    private String f;
    private long g;
    private UserInfo.Builder h;

    /* JADX INFO: renamed from: com.yy.hiyo.login.basicprofile.a$a, reason: collision with other inner class name */
    class RunnableC2026a implements Runnable {
        final /* synthetic */ File a;

        /* JADX INFO: renamed from: com.yy.hiyo.login.basicprofile.a$a$a, reason: collision with other inner class name */
        class RunnableC2027a implements Runnable {
            final /* synthetic */ RunnableC2026a a;

            RunnableC2027a(RunnableC2026a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                w1.B(this.a.a);
            }
        }

        RunnableC2026a(File r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.r(new RunnableC2027a(this), 5000);
        }
    }

    class b implements v {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.login.basicprofile.a$b$a, reason: collision with other inner class name */
        class RunnableC2028a implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ String b;
            final /* synthetic */ b c;

            RunnableC2028a(b r1, long r2, String r4) {
                this.c = r1;
                this.a = r2;
                this.b = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                long r0 = this.a;
                if (r0 != (-1)) goto L6;
                a r1 = this.c.a;
                String r2 = x0.k(R.string.login_save_profile_error);
                String r3 = "111";
            L5:
                a.xO(r1, r3, r2);
                return;
            L6:
                r1 = this.c.a;
                if (r0 != 361) goto L9;
                r2 = this.b;
                r3 = "30000";
                goto L5
            L9:
                r2 = x0.k(R.string.login_save_profile_error);
                r3 = "112";
                goto L5
            }
        }

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r3, long r4) {
            if (a.FO(this.a) != null) goto L5;
        L7:
            u.W(new RunnableC2028a(this, r4, r3));
            return;
        L5:
            if (a.FO(this.a).a() == null) goto L7;
            a.FO(this.a).a().C(false);
            goto L7
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(UserInfoKS r6) {
            com.yy.base.logger.m.l("BasicProfileController", "onSaveBtnClicked onUISuccess", new Object[0]);
            com.yy.appbase.useractionstat.b.v();
            if (a.FO(this.a) != null) goto L5;
        L7:
            a.GO(this.a);
            if (r6 != null) goto L10;
            return;
        L10:
            if (a.FO(this.a) == null) goto L12;
            a.FO(this.a).b(a.HO(this.a));
        L12:
            this.a.MO();
            a.vO(this.a);
            a r1 = this.a;
            r1.bP(a.HO(r1));
            d1.u("key_is_register_window_show", false);
            z.i().l(y.b(a0.A, Long.valueOf(r6.uid)));
            if (r6.sex != 0) goto L15;
            String r0 = "F";
        L17:
            if (com.yy.hiyo.login.account.m.q().n() == null) goto L23;
            if (com.yy.hiyo.login.account.m.q().n().loginType != 1) goto L23;
            a r2 = this.a;
            int r3 = r6.sex;
            int r4 = 4;
        L21:
            a.wO(r2, r3, r4);
        L27:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025801").p("data_source_id", "1").p("nick_name", r6.nick).p("birthday", r6.birthday).p("gender", r0));
            return;
        L23:
            if (com.yy.hiyo.login.account.m.q().n() == null) goto L27;
            if (com.yy.hiyo.login.account.m.q().n().loginType != 3) goto L27;
            r2 = this.a;
            r3 = r6.sex;
            r4 = 2;
            goto L21
        L15:
            r0 = "M";
            goto L17
        L5:
            if (a.FO(this.a).a() == null) goto L7;
            a.FO(this.a).a().C(true);
            goto L7
        }
    }

    class c implements INetOriginRespStringCallback {
        final /* synthetic */ a a;

        c(a r1) {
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
            com.yy.base.logger.m.o();
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<String> r2, int r3) {
            if (com.yy.base.g.f == false) goto L6;
            com.yy.base.logger.m.l("BasicProfileController", "sendRegisterPushMsg =" + r1, new Object[0]);
            return;
        }
    }

    class d implements DialogInterface.OnClickListener {
        final /* synthetic */ q.a a;
        final /* synthetic */ a b;

        d(a r1, q.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r3, int r4) {
            if (com.yy.base.utils.m.a(this.a.f()) == false) goto L5;
            ToastUtils.q(a.yO(this.b), x0.k(R.string.toast_after_now), 0);
        L6:
            r3.dismiss();
            return;
        L5:
            a.BO(this.b).h8(this.a.f());
            goto L6
        }
    }

    class e implements j0.a {
        final /* synthetic */ a a;

        e(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.j0.a
        public void onCancel() {
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(DatePicker r1, int r2, int r3, int r4) {
            if (a.BO(this.a) == null) goto L6;
            String r5 = com.yy.appbase.util.a.b(r2, r3, r4);
            a.BO(this.a).h8(r5);
            return;
        }
    }

    class f implements t {
        final /* synthetic */ String a;
        final /* synthetic */ c0 b;
        final /* synthetic */ String c;
        final /* synthetic */ Runnable d;

        /* JADX INFO: renamed from: com.yy.hiyo.login.basicprofile.a$f$a, reason: collision with other inner class name */
        class C2029a implements com.yy.appbase.service.callback.c0 {
            final /* synthetic */ String a;
            final /* synthetic */ f b;

            C2029a(f r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.appbase.service.callback.c0
            public void c(String r2, int r3) {
                com.yy.base.logger.m.l("BasicProfileController", "adjustIcon new icon:%s old icon:%s", new Object[]{r2, this.a});
                this.b.d.run();
            }

            @Override // com.yy.appbase.service.callback.b0
            public void k(int r1, String r2, String r3) {
                this.b.d.run();
            }

            @Override // com.yy.appbase.service.callback.b0
            public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
                this.b.d.run();
            }
        }

        f(String r1, c0 r2, String r3, Runnable r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
            this.d.run();
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r4) {
            if (r4 != null) goto L4;
        L6:
            UserInfoKS r5 = null;
        L7:
            if (r5 == null) goto L9;
            String r6 = r5.avatar;
        L11:
            if (p1.k(this.a, r6) == false) goto L13;
            ((g0) this.b.U(g0.class)).updateAvatar(this.c, new C2029a(this, r6));
            return;
        L13:
            this.d.run();
            return;
        L9:
            r6 = "";
            goto L11
        L4:
            if (r4.size() <= 0) goto L6;
            r5 = r4.get(0);
            goto L7
        }
    }

    class g implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        g(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            s.f(new File(com.yy.base.utils.filestorage.b.l().d(true, "avatar"), this.a));
        }
    }

    class h implements Runnable {
        final /* synthetic */ c0 a;
        final /* synthetic */ long b;

        /* JADX INFO: renamed from: com.yy.hiyo.login.basicprofile.a$h$a, reason: collision with other inner class name */
        class C2030a implements t {
            final /* synthetic */ h a;

            /* JADX INFO: renamed from: com.yy.hiyo.login.basicprofile.a$h$a$a, reason: collision with other inner class name */
            class RunnableC2031a implements Runnable {
                final /* synthetic */ String a;
                final /* synthetic */ C2030a b;

                RunnableC2031a(C2030a r1, String r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    h r0 = this.b.a;
                    a.tO(r0.a, this.a, r0.b);
                }
            }

            C2030a(h r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(String r1, long r2) {
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(List<UserInfoKS> r2) {
                if (r2 != null) goto L4;
            L6:
                UserInfoKS r3 = null;
            L7:
                if (r3 == null) goto L9;
                String r4 = r3.avatar;
            L11:
                if (t1.i(r4) == false) goto L13;
                return;
            L13:
                u.q(new RunnableC2031a(this, r4));
                return;
            L9:
                r4 = "";
                goto L11
            L4:
                if (r2.size() <= 0) goto L6;
                r3 = r2.get(0);
                goto L7
            }
        }

        h(c0 r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2030a r0 = new C2030a(this);
            ((g0) this.a.U(g0.class)).EB(this.b, r0);
        }
    }

    class i implements t {
        final /* synthetic */ long a;
        final /* synthetic */ n b;
        final /* synthetic */ Object[] c;
        final /* synthetic */ a d;

        i(a r1, long r2, n r4, Object[] r5) {
            this.d = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r14, long r15) {
            if (r15 != (-1)) goto L5;
            a.uO(this.d, this.c, "111", r14 + "", this.a, this.b);
            return;
        L5:
            a.uO(this.d, this.c, "112", r14, this.a, this.b);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r10) {
            boolean r1 = false;
            boolean r0 = d1.g("profile_" + this.a, false);
            if (r10 != null) goto L5;
        L20:
            boolean r11 = true;
        L21:
            com.yy.base.logger.m.l("BasicProfileController", " query success empty:%s", new Object[]{Boolean.valueOf(r11)});
            if (this.b == null) goto L33;
            if (r11 == false) goto L25;
        L27:
            n r2 = this.b;
            long r5 = this.a;
            if (r11 == false) goto L30;
            if (r0 == true) goto L30;
        L31:
            r2.a(r5, r1);
            return;
        L30:
            r1 = true;
            goto L31
        L25:
            if (com.yy.appbase.account.b.n() <= 0) goto L27;
            this.d.bP(com.yy.appbase.account.b.n());
            goto L27
        L33:
            return;
        L5:
            if (r10.size() < 1) goto L20;
            UserInfoKS r12 = r10.get(0);
            if (r12 == null) goto L20;
            if (r12.ver <= 0) goto L20;
            if (p1.E(r12.nick) == true) goto L20;
            if (r12.sex < 0) goto L20;
            if (r12.updateType == 1) goto L20;
            r11 = false;
            goto L21
        }
    }

    class j implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.hiyo.login.basicprofile.a$j$a, reason: collision with other inner class name */
        class C2032a implements com.yy.base.imageloader.g.e {
            final /* synthetic */ File a;
            final /* synthetic */ j b;

            C2032a(j r1, File r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.base.imageloader.g.e
            public void onFailed(Exception r5) {
                com.yy.base.logger.m.c("BasicProfileController", "convertAvatar error", r5, new Object[0]);
                j r1 = this.b;
                r1.c.cP(r1.b, false, r5);
            }

            @Override // com.yy.base.imageloader.g.e
            public void onSuccess() {
                j r0 = this.b;
                r0.c.cP(r0.b, true, null);
                String r1 = this.a.getAbsolutePath();
                if (p1.E(a.zO(this.b.c)) == true) goto L5;
                return;
            L5:
                if (w1.j0(r1) == false) goto L11;
                a.AO(this.b.c, r1);
                if (a.BO(this.b.c) == null) goto L12;
                a.BO(this.b.c).T6(a.zO(this.b.c), Integer.valueOf(R.drawable.register_icon_avatar_nor));
                return;
            L12:
                return;
            }
        }

        j(a r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            File r1 = new File(com.yy.base.utils.filestorage.b.l().d(true, "avatar"), this.a);
            com.yy.base.imageloader.g.o0(this.b, r1, new C2032a(this, r1));
        }
    }

    class k implements com.yy.appbase.service.oos.b {
        final /* synthetic */ UserInfo.Builder a;
        final /* synthetic */ UserInfo.Builder b;
        final /* synthetic */ c0 c;
        final /* synthetic */ v d;

        k(UserInfo.Builder r1, UserInfo.Builder r2, c0 r3, v r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(UploadObjectRequest r3, int r4, Exception r5) {
            com.yy.base.logger.m.l("BasicProfileController", "updateUserInfo2 onFailure!", new Object[0]);
            v r6 = this.d;
            if (r6 == null) goto L6;
            r6.a("upload image fail code " + r4, -1);
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public boolean c() {
            return false;
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(UploadObjectRequest r4) {
            com.yy.base.logger.m.l("BasicProfileController", "updateUserInfo2 onSuccess!", new Object[0]);
            UserInfo.Builder r0 = this.a;
            r0.avatar = r4.mUrl;
            this.b.avatar("1");
            ((g0) this.c.U(g0.class)).ar(this.b.build(), this.a.build(), a.CO(this.d));
        }
    }

    class l implements v {
        final /* synthetic */ v a;

        l(v r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r4, long r5) {
            com.yy.base.logger.m.l("BasicProfileController", "updateUserInfo2  updateUser onResponseError!", new Object[0]);
            v r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r4, r5);
            return;
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(UserInfoKS r4) {
            com.yy.base.logger.m.l("BasicProfileController", "updateUserInfo2  updateUser onSuccess!", new Object[0]);
            v r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r4);
            return;
        }
    }

    class m implements com.yy.appbase.service.callback.m {
        final /* synthetic */ a a;

        m(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(String r3) {
            if (a.BO(this.a) == null) goto L9;
            if (r3 == null) goto L10;
            a.BO(this.a).T6(r3, Integer.valueOf(R.drawable.register_icon_avatar_nor));
            a.AO(this.a, r3);
            if (a.BO(this.a).Wa() == false) goto L11;
            ToastUtils.q(a.DO(this.a), a.EO(this.a).getString(R.string.toast_select_avatar), 1);
            return;
        L11:
            return;
        L10:
            return;
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void j8() {
            com.yy.appbase.service.callback.l.b(this);
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void onBackPress() {
            com.yy.appbase.service.callback.l.a(this);
        }
    }

    public interface n {
        void a(long r1, boolean r3);

        void onError(long r1, String r3, String r4);
    }

    public a(com.yy.framework.core.m r1, com.yy.hiyo.login.basicprofile.b r2) {
        super(r1);
        this.a = r2;
    }

    static /* synthetic */ String AO(a r0, String r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.login.basicprofile.c BO(a r0) {
        return r0.b;
    }

    static /* synthetic */ v CO(v r0) {
        return LO(r0);
    }

    static /* synthetic */ Context DO(a r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context EO(a r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.hiyo.login.basicprofile.b FO(a r0) {
        return r0.a;
    }

    static /* synthetic */ void GO(a r0) {
        r0.NO();
    }

    static /* synthetic */ long HO(a r2) {
        return r2.g;
    }

    private static void IO(c0 r5, String r6, long r7) {
        String r0 = QO(r7);
        File r2 = new File(com.yy.base.utils.filestorage.b.l().d(true, "avatar"), r0);
        com.yy.base.imageloader.g.n0(r6, r2);     // Catch: Exception -> L5
    L7:
        String r1 = r2.getAbsolutePath();
        if (p1.E(r1) == false) goto L10;
        return;
    L10:
        if (w1.j0(r1) == false) goto L20;
        RunnableC2026a r3 = new RunnableC2026a(r2);
        if (com.yy.appbase.account.b.n() != r7) goto L19;
        ((g0) r5.U(g0.class)).EB(r7, new f(r6, r5, r1, r3));
        return;
    L19:
        return;
    L20:
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("BasicProfileController", e);
        goto L7
    }

    public static void JO(c0 r5) {
        long r0 = com.yy.appbase.account.b.n();
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.U(g0.class) != null) goto L7;
        return;
    L7:
        if (r0 <= 0) goto L12;
        u.r(new h(r5, r0), PkNationPresenter.MAX_OVER_TIME);
        return;
    }

    private static v LO(v r1) {
        return new l(r1);
    }

    private void NO() {
        if (this.c == null) goto L6;
        com.yy.base.logger.m.l("BasicProfileController", "dismissDialog!", new Object[0]);
        this.c.a();
        return;
    }

    private String OO() {
        return UriProvider.s0() + UriProvider.o0;
    }

    private com.yy.framework.core.ui.dialog.frame.h PO() {
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(this.mContext);
        this.c = r0;
        return r0;
    }

    private static String QO(long r1) {
        return r1 + "_" + System.currentTimeMillis() + "_icon.jpg";
    }

    private void RO(Object[] r4, String r5, String r6, long r7, n r9) {
        if (r4 != null) goto L5;
    L11:
        boolean r8 = false;
    L12:
        com.yy.base.logger.m.d("BasicProfileController", " query error:%s %s", new Object[]{r5, r6});
        if (r8 == true) goto L17;
        if (r9 == null) goto L18;
        r9.onError(r7, r5, r6);
        return;
    L18:
        return;
    L17:
        return;
    L5:
        if (r4.length <= 0) goto L11;
        Object r10 = r4[0];
        if ((r10 instanceof Integer) == false) goto L11;
        int r11 = ((Integer) r10).intValue();
        if (r11 <= 0) goto L11;
        XO(r11 - 1, r7, r9);
        r8 = true;
        goto L12
    }

    private void SO(String r4, String r5) {
        com.yy.base.logger.m.l("BasicProfileController", "handleUpdateUserInfoError errorCode=%s, message=%s", new Object[]{r4, r5});
        NO();
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L7;
        j1.e(this.mContext, x0.k(R.string.check_network_and_retry));
        return;
    L7:
        if (p1.E(r5) == false) goto L9;
        r5 = x0.k(R.string.login_save_profile_error);
    L9:
        j1.e(this.mContext, r5);
        if (com.yy.base.g.f == false) goto L13;
        com.yy.base.logger.m.d("BasicProfileController", x0.k(R.string.login_save_profile_error) + r5, new Object[0]);
        return;
    }

    private androidx.core.util.d<UserInfo.Builder, UserInfo.Builder> WO(String r5) {
        UserInfo.Builder r0 = new UserInfo.Builder().sex(1L).avatar("1").flag_bit(1L).nick("1").birthday("1");
        UserInfo.Builder r6 = new UserInfo.Builder().sex(Long.valueOf(this.b.getGender())).avatar(r5).uid(Long.valueOf(com.yy.appbase.account.b.n())).flag_bit(0L).nick(this.b.getNickName()).birthday(this.b.getBirthday());
        if (p1.G(this.b.getHometown()) == false) goto L6;
        r6.hometown = this.b.getHometown();
    L6:
        return new androidx.core.util.d(r0, r6);
    }

    private void XO(int r10, long r11, n r13) {
        if (d1.g("profile_" + r11, false) == false) goto L7;
        if (r13 == null) goto L9;
        r13.a(r11, true);
        return;
    L9:
        return;
    L7:
        ((g0) getServiceManager().U(g0.class)).EB(r11, new i(this, r11, r13, new Object[]{Integer.valueOf(r10)}));
    }

    private void ZO(int r3, int r4) {
        if (r3 != UserInfoKS.FEMALE) goto L6;
        int r5 = 2;
    L9:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("page_id", String.valueOf(r4)).p("out_gender", String.valueOf(r5)));
        return;
    L6:
        if (r3 != UserInfoKS.MALE) goto L8;
        r5 = 1;
        goto L9
    L8:
        r5 = 0;
        goto L9
    }

    private void aP() {
        HttpUtil.httpReq(OO(), null, 2, new c(this));
    }

    public static void dP(c0 r3, String r4, UserInfo.Builder r5, UserInfo.Builder r6, v r7) {
        if (TextUtils.isEmpty(r4) == true) goto L5;
        com.yy.base.logger.m.l("BasicProfileController", "updateUserInfo2 imagePath %s", new Object[]{r4});
        ((com.yy.appbase.service.y) r3.U(com.yy.appbase.service.y.class)).bf("uurl/" + s.h(r4), r4, new k(r6, r5, r3, r7));
        return;
    L5:
        com.yy.base.logger.m.l("BasicProfileController", "updateUserInfo2!", new Object[0]);
        ((g0) r3.U(g0.class)).ar(r5.build(), r6.build(), LO(r7));
    }

    private void showDialog(com.yy.framework.core.ui.dialog.frame.f r5) {
        if (com.yy.base.g.f == false) goto L9;
        Object[] r0 = new Object[1];
        if (r5 == null) goto L7;
        String r3 = r5.toString();
    L8:
        r0[0] = r3;
        com.yy.base.logger.m.l("BasicProfileController", "show dialog %s", r0);
    L10:
        PO().x(r5);
        return;
    L7:
        r3 = "";
        goto L8
    L9:
        com.yy.base.logger.m.l("BasicProfileController", "show dialog!", new Object[0]);
        goto L10
    }

    static /* synthetic */ void tO(c0 r0, String r1, long r2) {
        IO(r0, r1, r2);
    }

    static /* synthetic */ void uO(a r0, Object[] r1, String r2, String r3, long r4, n r6) {
        r0.RO(r1, r2, r3, r4, r6);
    }

    static /* synthetic */ void vO(a r0) {
        r0.aP();
    }

    static /* synthetic */ void wO(a r0, int r1, int r2) {
        r0.ZO(r1, r2);
    }

    static /* synthetic */ void xO(a r0, String r1, String r2) {
        r0.SO(r1, r2);
    }

    static /* synthetic */ Context yO(a r0) {
        return r0.mContext;
    }

    static /* synthetic */ String zO(a r0) {
        return r0.d;
    }

    @Override // com.yy.hiyo.login.basicprofile.d
    public String AM(String r2) {
        return p1.c(this.mContext, r2);
    }

    public void KO(String r3) {
        AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        if (TextUtils.isEmpty(r3) == true) goto L7;
        if (r0 == null) goto L8;
        String r1 = QO(r0.uuid);
        this.f = r3;
        u.q(new j(this, r1, r3));
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.login.basicprofile.d
    public void MI() {
        ((com.yy.hiyo.camera.base.a) getServiceManager().U(com.yy.hiyo.camera.base.a.class)).vu("FTEditAvatarProfile", new m(this), 1);
    }

    public void MO() {
        AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        if (r0 == null) goto L6;
        u.q(new g(this, QO(r0.uuid)));
        return;
    }

    public boolean TO() {
        AbstractWindow r0 = getCurrentWindow();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0 != this.b) goto L7;
        return true;
    }

    public void UO() {
        if (this.b != null) goto L6;
        this.b = new RegisterWindow(this.mContext, this, null);
    L6:
        if (this.a.a() == null) goto L8;
        this.a.a().t();
    L8:
        this.g = com.yy.hiyo.login.account.m.q().n().uuid;
        int r2 = 1;
        this.mWindowMgr.r((AbstractWindow) this.b, true);
        if (com.yy.hiyo.login.account.m.q().n() == null) goto L14;
        if (com.yy.hiyo.login.account.m.q().n().loginType != 3) goto L14;
        r2 = 2;
    L28:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "phone_info_show").p("page_id", String.valueOf(r2)));
        com.yy.appbase.useractionstat.b.w();
        return;
    L14:
        if (com.yy.hiyo.login.account.m.q().n() == null) goto L19;
        if (com.yy.hiyo.login.account.m.q().n().loginType != 4) goto L19;
        r2 = 3;
    L19:
        if (com.yy.hiyo.login.account.m.q().n() == null) goto L24;
        if (com.yy.hiyo.login.account.m.q().n().loginType != 1) goto L24;
        r2 = 4;
    L24:
        if (com.yy.hiyo.login.account.m.q().n() == null) goto L28;
        if (com.yy.hiyo.login.account.m.q().n().loginType != 7) goto L28;
        r2 = 5;
        goto L28
    }

    public void VO(UserInfo.Builder r5) {
        this.h = r5;
        if (this.b != null) goto L6;
        this.b = new RegisterWindow(this.mContext, this, r5);
    L6:
        if (this.a.a() == null) goto L8;
        this.a.a().t();
    L8:
        this.g = com.yy.hiyo.login.account.m.q().n().uuid;
        String r0 = "";
        this.d = "";
        if (r5 == null) goto L11;
        r0 = r5.avatar;
    L11:
        this.h.avatar = null;
        int r1 = 1;
        if (TextUtils.isEmpty(r0) == true) goto L14;
        com.yy.base.logger.m.l("BasicProfileController", "covert url:%s", new Object[]{r0});
        KO(r0);
    L14:
        this.mWindowMgr.r((AbstractWindow) this.b, true);
        if (com.yy.hiyo.login.account.m.q().n() == null) goto L20;
        if (com.yy.hiyo.login.account.m.q().n().loginType != 3) goto L20;
        r1 = 2;
    L34:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "phone_info_show").p("page_id", String.valueOf(r1)));
        com.yy.appbase.useractionstat.b.w();
        return;
    L20:
        if (com.yy.hiyo.login.account.m.q().n() == null) goto L25;
        if (com.yy.hiyo.login.account.m.q().n().loginType != 4) goto L25;
        r1 = 3;
    L25:
        if (com.yy.hiyo.login.account.m.q().n() == null) goto L30;
        if (com.yy.hiyo.login.account.m.q().n().loginType != 1) goto L30;
        r1 = 4;
    L30:
        if (com.yy.hiyo.login.account.m.q().n() == null) goto L34;
        if (com.yy.hiyo.login.account.m.q().n().loginType != 7) goto L34;
        r1 = 5;
        goto L34
    }

    public boolean YO(long r3, n r5) {
        if (d1.g("profile_" + r3, false) == false) goto L7;
        if (r5 == null) goto L6;
        r5.a(r3, true);
    L6:
        return true;
    L7:
        if (r5 != null) goto L9;
        return true;
    L9:
        XO(1, r3, r5);
        return true;
    }

    @Override // com.yy.hiyo.login.basicprofile.d
    public void Zh() {
        if (com.yy.appbase.util.g.a().b() == false) goto L12;
        q.a r0 = new q.a(this.mContext);
        r0.k(new d(this, r0));
        r0.j(false);
        com.yy.hiyo.login.basicprofile.c r1 = this.b;
        if (r1 != null) goto L7;
    L11:
        r0.d().show();
        return;
    L7:
        if (TextUtils.isEmpty(r1.getBirthday()) == false) goto L9;
        String r2 = com.yy.appbase.data.c.a();
    L10:
        r0.h(r2);
        goto L11
    L9:
        r2 = this.b.getBirthday();
        goto L10
    L12:
        j0 r3 = new j0(this.mContext, 3, new e(this));
        com.yy.hiyo.login.basicprofile.c r4 = this.b;
        if (r4 != null) goto L15;
    L19:
        r3.e().setMaxDate(System.currentTimeMillis());
        r3.h(false);
        r3.show();
        return;
    L15:
        if (TextUtils.isEmpty(r4.getBirthday()) == false) goto L17;
        String r5 = com.yy.appbase.data.c.a();
    L18:
        r3.j(r5);
        goto L19
    L17:
        r5 = this.b.getBirthday();
        goto L18
    }

    public void bP(long r3) {
        d1.u("profile_" + r3, true);
    }

    protected void cP(String r1, boolean r2, Exception r3) {
        com.yy.hiyo.login.a.MO(r1, r2, r3);
    }

    public void closeWindow(boolean r3) {
        this.mWindowMgr.p(r3, (AbstractWindow) this.b);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        this.b = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r3, KeyEvent r4) {
        if (r3 == 4) goto L5;
    L7:
        return false;
    L5:
        if (r4.getAction() != 1) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.login.basicprofile.d
    public void za() {
        if (this.b != null) goto L6;
        com.yy.base.logger.m.d("BasicProfileController", "onSaveBtnClicked why mBasicProfileWindow is null???", new Object[0]);
        return;
    L6:
        com.yy.hiyo.login.basicprofile.b r0 = this.a;
        if (r0 != null) goto L9;
    L11:
        NO();
        String r1 = p1.c(this.mContext, this.b.getNickName());
        this.b.x1(r1);
        if (TextUtils.isEmpty(r1) == true) goto L19;
        showDialog(new m0(x0.k(R.string.login_save_profile), false, false, null));
        String r2 = this.f;
        if (r2 != null) goto L17;
        r2 = "";
    L17:
        androidx.core.util.d<UserInfo.Builder, UserInfo.Builder> r3 = WO(r2);
        dP(getServiceManager(), this.d, r3.a, r3.b, new b(this));
        return;
    L19:
        return;
    L9:
        if (r0.a() == null) goto L11;
        this.a.a().B();
        goto L11
    }
}
