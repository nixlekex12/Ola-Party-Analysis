package com.yy.hiyo.login.request;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.gson.annotations.SerializedName;
import com.hiyo.grace.Request;
import com.hiyo.grace.RequestMethod;
import com.hiyo.grace.r1;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.data.LoginUpdateInfoBean;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.e0;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.z0;
import com.yy.hiyo.login.account.AccountInfo;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class LoginRequestManager extends com.yy.hiyo.loginrequest.d implements com.yy.hiyo.login.request.a {
    private static int c = 1;
    private final SparseArray<Map<String, String>> b;

    @DontProguardClass
    private static class Location {

        @SerializedName("location")
        public String location;

        @SerializedName("location_tude")
        public String mLocationTude;

        Location(String r2, String r3, String r4) {
            this.location = r2;
            String r5 = "";
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            if (r4 != null) goto L8;
            r4 = "";
        L8:
            if (TextUtils.isEmpty(r3) == true) goto L10;
        L12:
            r5 = r3 + "_" + r4;
        L13:
            this.mLocationTude = r5;
            return;
        L10:
            if (TextUtils.isEmpty(r4) == false) goto L12;
            goto L12
        }
    }

    class a implements com.yy.hiyo.login.request.c {
        final /* synthetic */ com.yy.hiyo.login.request.c a;
        final /* synthetic */ LoginRequestManager b;

        /* JADX INFO: renamed from: com.yy.hiyo.login.request.LoginRequestManager$a$a, reason: collision with other inner class name */
        class RunnableC2064a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ a b;

            RunnableC2064a(a r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.a.onSuccess(this.a);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ Throwable b;
            final /* synthetic */ a c;

            b(a r1, String r2, Throwable r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.a.a(this.a, this.b);
            }
        }

        a(LoginRequestManager r1, com.yy.hiyo.login.request.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.login.request.c
        public void a(@NotNull String r2, @Nullable Throwable r3) {
            com.yy.base.taskexecutor.u.W(new b(this, r2, r3));
        }

        @Override // com.yy.hiyo.login.request.c
        public void onSuccess(@NotNull String r2) {
            com.yy.base.taskexecutor.u.W(new RunnableC2064a(this, r2));
        }
    }

    class b implements com.hiyo.grace.h<String> {
        final /* synthetic */ t a;
        final /* synthetic */ String b;
        final /* synthetic */ LoginRequestManager c;

        b(LoginRequestManager r1, t r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void c(b r0, r1 r1, t r2, String r3) {
            r0.f(r1, r2, r3);
        }

        public static /* synthetic */ void d(Throwable r0, t r1, String r2) {
            e(r0, r1, r2);
        }

        private static /* synthetic */ void e(Throwable r11, t r12, String r13) {
            com.yy.base.logger.m.c("LoginRequestManager", "handleLoginPasswordUpdate error =", r11, new Object[0]);
            com.yy.hiyo.loginrequest.i r0 = r12.d;
            if (r0 == null) goto L9;
            StringBuilder r1 = new StringBuilder();
            String r2 = "";
            r1.append("");
            r1.append(r11);
            r0.b("111", "", r1.toString());
            int r6 = r12.b;
            if (r11 == null) goto L7;
            r2 = r11.toString();
        L7:
            com.yy.appbase.constant.a.b(3, false, r6, r2, -1, r13, String.valueOf(com.yy.base.utils.network.g.s(r11)));
            return;
        }

        private /* synthetic */ void f(r1 r13, t r14, String r15) {
            String r16 = LoginRequestManager.F(this.c, (String) r13.c(), r14.i, r14.d);
            com.yy.base.logger.m.l("LoginRequestManager", "handleLoginPasswordUpdate onResponse url: %s result: %s", new Object[]{r14.c, r16});
            boolean r1 = "0000".equals(r16);
            int r7 = r14.b;
            if (r1 == false) goto L5;
            String r5 = "";
        L6:
            com.yy.appbase.constant.a.b(3, r1, r7, r5, -1, r15, String.valueOf(r16));
            if (r1 == false) goto L9;
            return;
        L9:
            if (com.yy.base.g.f == false) goto L13;
            com.yy.base.logger.m.d("LoginRequestManager", "handleLoginPasswordUpdate sessionKey: %s, password: %s, sms: %s", new Object[]{r14.i, r14.g, r14.e});
            return;
        L13:
            return;
        L5:
            r5 = "parse data error:" + r16;
            goto L6
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<String> r3, final Throwable r4) {
            final t r5 = this.a;
            final String r0 = this.b;
            com.yy.base.taskexecutor.u.q(new com.yy.hiyo.login.request.g(r4, r5, r0));
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<String> r3, final r1<String> r4) {
            if (com.yy.base.g.f == false) goto L5;
            com.yy.base.logger.m.l("LoginRequestManager", "handleLoginPasswordUpdate response =" + r4.c(), new Object[0]);
        L5:
            final t r5 = this.a;
            final String r0 = this.b;
            com.yy.base.taskexecutor.u.q(new com.yy.hiyo.login.request.f(this, r4, r5, r0));
        }
    }

    class c implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ com.yy.hiyo.loginrequest.i a;
        final /* synthetic */ LoginRequestManager b;

        class a implements Runnable {
            final /* synthetic */ com.yy.hiyo.login.account.n a;
            final /* synthetic */ c b;

            a(c r1, com.yy.hiyo.login.account.n r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.a.a(this.a);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ c d;

            b(c r1, String r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.d.a.b(this.a, this.b, this.c);
            }
        }

        c(LoginRequestManager r1, com.yy.hiyo.loginrequest.i r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(com.yy.hiyo.login.account.n r2) {
            com.yy.base.taskexecutor.u.W(new a(this, r2));
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r2, String r3, String r4) {
            com.yy.base.taskexecutor.u.W(new b(this, r2, r3, r4));
        }
    }

    class d implements com.hiyo.grace.h<String> {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.loginrequest.i b;
        final /* synthetic */ LoginRequestManager c;

        d(LoginRequestManager r1, String r2, com.yy.hiyo.loginrequest.i r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void c(d r0, r1 r1, String r2, com.yy.hiyo.loginrequest.i r3) {
            r0.d(r1, r2, r3);
        }

        private /* synthetic */ void d(r1 r4, String r5, com.yy.hiyo.loginrequest.i r6) {
            if (com.yy.base.g.f == false) goto L5;
            com.yy.base.logger.m.l("LoginRequestManager", "login thirdpartyresponse =" + r4, new Object[0]);
        L5:
            LoginRequestManager.x(this.c, (String) r4.c(), r5, r6);
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<String> r4, Throwable r5) {
            com.yy.base.logger.m.l("LoginRequestManager", "login thirdparty error =" + r5, new Object[0]);
            com.yy.hiyo.loginrequest.i r6 = this.b;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r5 == null) goto L7;
            String r1 = r5.toString();
        L8:
            r6.b("111", r1, "" + r5);
            return;
        L7:
            r1 = "";
            goto L8
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<String> r3, final r1<String> r4) {
            final String r5 = this.a;
            final com.yy.hiyo.loginrequest.i r0 = this.b;
            com.yy.base.taskexecutor.u.q(new com.yy.hiyo.login.request.h(this, r4, r5, r0));
        }
    }

    class e implements com.yy.hiyo.login.request.b {
        final /* synthetic */ com.yy.hiyo.login.request.b a;
        final /* synthetic */ LoginRequestManager b;

        class a implements Runnable {
            final /* synthetic */ SparseArray a;
            final /* synthetic */ e b;

            a(e r1, SparseArray r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.a.b(this.a);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ Throwable b;
            final /* synthetic */ e c;

            b(e r1, String r2, Throwable r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.a.a(this.a, this.b);
            }
        }

        e(LoginRequestManager r1, com.yy.hiyo.login.request.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.login.request.b
        public void a(String r2, Throwable r3) {
            com.yy.base.taskexecutor.u.W(new b(this, r2, r3));
        }

        @Override // com.yy.hiyo.login.request.b
        public void b(SparseArray<String> r2) {
            com.yy.base.taskexecutor.u.W(new a(this, r2));
        }
    }

    class f implements com.hiyo.grace.h<String> {
        final /* synthetic */ com.yy.hiyo.login.request.b a;
        final /* synthetic */ LoginRequestManager b;

        f(LoginRequestManager r1, com.yy.hiyo.login.request.b r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void c(f r0, r1 r1, com.yy.hiyo.login.request.b r2) {
            r0.d(r1, r2);
        }

        private /* synthetic */ void d(r1 r4, com.yy.hiyo.login.request.b r5) {
            if (com.yy.base.g.f == false) goto L5;
            com.yy.base.logger.m.l("LoginRequestManager", "query thirdpartyresponse =" + r4, new Object[0]);
        L5:
            LoginRequestManager.y(this.b, (String) r4.c(), r5);
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<String> r3, Throwable r4) {
            com.yy.base.logger.m.l("LoginRequestManager", "bind thirdparty error =" + r4, new Object[0]);
            com.yy.hiyo.login.request.b r5 = this.a;
            if (r5 == null) goto L6;
            r5.a("111", r4);
            return;
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<String> r2, final r1<String> r3) {
            final com.yy.hiyo.login.request.b r4 = this.a;
            com.yy.base.taskexecutor.u.q(new com.yy.hiyo.login.request.i(this, r3, r4));
        }
    }

    class g implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ com.yy.hiyo.loginrequest.i a;
        final /* synthetic */ LoginRequestManager b;

        class a implements Runnable {
            final /* synthetic */ com.yy.hiyo.login.account.n a;
            final /* synthetic */ g b;

            a(g r1, com.yy.hiyo.login.account.n r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.a.a(this.a);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ g d;

            b(g r1, String r2, String r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.d.a.b(this.a, this.b, this.c);
            }
        }

        g(LoginRequestManager r1, com.yy.hiyo.loginrequest.i r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(com.yy.hiyo.login.account.n r2) {
            com.yy.base.taskexecutor.u.W(new a(this, r2));
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r2, String r3, String r4) {
            com.yy.base.taskexecutor.u.W(new b(this, r2, r3, r4));
        }
    }

    class h implements com.hiyo.grace.h<String> {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.loginrequest.i b;
        final /* synthetic */ long c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;
        final /* synthetic */ LoginRequestManager f;

        h(LoginRequestManager r1, String r2, com.yy.hiyo.loginrequest.i r3, long r4, String r6, int r7) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
            this.e = r7;
        }

        public static /* synthetic */ void c(h r0, r1 r1, String r2, com.yy.hiyo.loginrequest.i r3, long r4, String r6) {
            r0.f(r1, r2, r3, r4, r6);
        }

        public static /* synthetic */ void d(Throwable r0, com.yy.hiyo.loginrequest.i r1, int r2, long r3, String r5) {
            e(r0, r1, r2, r3, r5);
        }

        private static /* synthetic */ void e(Throwable r9, com.yy.hiyo.loginrequest.i r10, int r11, long r12, String r14) {
            com.yy.base.logger.m.c("LoginRequestManager", "login guest error =", r9, new Object[0]);
            String r1 = "";
            if (r10 == null) goto L5;
            r10.b("111", "", "" + r9);
        L5:
            if (r9 == null) goto L8;
            r1 = r9.toString();
        L8:
            if (p1.G(r1) == true) goto L10;
        L12:
            com.yy.appbase.constant.a.b(2, false, r11, r1, (int) (SystemClock.elapsedRealtime() - r12), r14, String.valueOf(com.yy.base.utils.network.g.s(r9)));
            return;
        L10:
            if (r1.length() <= 200) goto L12;
            r1 = r1.substring(0, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
            goto L12
        }

        private /* synthetic */ void f(r1 r10, String r11, com.yy.hiyo.loginrequest.i r12, long r13, String r15) {
            String r0 = (String) r10.c();
            String r8 = LoginRequestManager.z(this.f, r0, r11, r12);
            boolean r3 = "0000".equals(r8);
            int r6 = (int) (SystemClock.elapsedRealtime() - r13);
            if (r3 == false) goto L5;
            String r14 = "";
        L6:
            if (r3 == false) goto L8;
        L10:
            String r5 = r14;
        L11:
            com.yy.appbase.constant.a.b(2, r3, 0, r5, r6, r15, r8);
            return;
        L8:
            if (p1.G(r0) == false) goto L10;
            r5 = r14 + r10;
            goto L11
        L5:
            r14 = "has response but parse error!";
            goto L6
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<String> r8, final Throwable r9) {
            final com.yy.hiyo.loginrequest.i r2 = this.b;
            final int r3 = this.e;
            final long r4 = this.c;
            final String r6 = this.d;
            com.yy.base.taskexecutor.u.q(new com.yy.hiyo.login.request.j(r9, r2, r3, r4, r6));
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<String> r11, final r1<String> r12) {
            if (com.yy.base.g.f == false) goto L5;
            com.yy.base.logger.m.l("LoginRequestManager", "login guest =" + r12, new Object[0]);
        L5:
            final String r5 = this.a;
            final com.yy.hiyo.loginrequest.i r6 = this.b;
            final long r7 = this.c;
            final String r9 = this.d;
            com.yy.base.taskexecutor.u.q(new com.yy.hiyo.login.request.k(this, r12, r5, r6, r7, r9));
        }
    }

    class i implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ com.yy.hiyo.loginrequest.i a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ LoginRequestManager f;

        i(LoginRequestManager r1, com.yy.hiyo.loginrequest.i r2, String r3, String r4, String r5, String r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        private com.yy.hiyo.login.account.o c(com.yy.hiyo.login.account.n r3) {
            com.yy.hiyo.login.account.o r0 = new com.yy.hiyo.login.account.o(r3);
            String r4 = this.b;
            r0.u = r4;
            r0.t = this.c;
            r0.s = this.d;
            r0.r = this.e;
            if (p1.G(r4) == false) goto L5;
            r0.q = true;
        L5:
            return r0;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(com.yy.hiyo.login.account.n r2) {
            com.yy.hiyo.loginrequest.i r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(c(r2));
            return;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r2, String r3, String r4) {
            com.yy.hiyo.loginrequest.i r0 = this.a;
            if (r0 == null) goto L5;
            r0.b(r2, r3, r4);
        L5:
            com.yy.base.logger.m.d("LoginRequestManager", "errorCode:%s des:%s", new Object[]{r2, r3});
        }
    }

    class j implements com.hiyo.grace.h<String> {
        final /* synthetic */ LoginRequestManager a;

        j(LoginRequestManager r1) {
            this.a = r1;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<String> r2, Throwable r3) {
            com.yy.base.logger.m.d("LoginRequestManager", "reportLoginAuth error : " + r3.toString(), new Object[0]);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<String> r2, r1<String> r3) {
            com.yy.base.logger.m.l("LoginRequestManager", "reportLoginAuth success", new Object[0]);
        }
    }

    class k implements com.hiyo.grace.h<String> {
        final /* synthetic */ Function1 a;
        final /* synthetic */ LoginRequestManager b;

        k(LoginRequestManager r1, Function1 r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<String> r3, Throwable r4) {
            com.yy.base.logger.m.c("LoginRequestManager", "revokeDeleteAccount onFailure error = %s", r4, new Object[0]);
            Function1 r5 = this.a;
            if (r5 == null) goto L6;
            r5.invoke(Boolean.FALSE);
            return;
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<String> r6, r1<String> r7) {
            com.yy.base.logger.m.l("LoginRequestManager", "revokeDeleteAccount response =" + r7.c(), new Object[0]);
            JSONObject r8 = com.yy.base.utils.json.a.f(r7.c());     // Catch: Exception -> L22
            String r3 = null;
            if (r8.has("result_code") == false) goto L6;
            String r0 = r8.getString("result_code");     // Catch: Exception -> L22
        L8:
            if (r8.has("result_desc") == false) goto L10;
            r3 = r8.getString("result_desc");     // Catch: Exception -> L22
        L10:
            com.yy.base.logger.m.l("LoginRequestManager", "revokeDeleteAccount resultCode = %s, resultDescrip = %s", new Object[]{r0, r3});     // Catch: Exception -> L22
            if (r0 != null) goto L13;
        L18:
            Function1 r9 = this.a;     // Catch: Exception -> L22
            if (r9 == null) goto L31;
            Boolean r10 = Boolean.FALSE;     // Catch: Exception -> L22
        L17:
            r9.invoke(r10);     // Catch: Exception -> L22
            return;
        L31:
            return;
        L13:
            if (r0.equals("00000") == false) goto L18;
            r9 = this.a;     // Catch: Exception -> L22
            if (r9 == null) goto L29;
            r10 = Boolean.TRUE;     // Catch: Exception -> L22
            goto L17
        L29:
            return;
        L6:
            r0 = null;
        L22:
            e = move-exception;
            com.yy.base.logger.m.c("LoginRequestManager", "revokeDeleteAccount error = %s", e, new Object[0]);
            Function1 r11 = this.a;
            if (r11 == null) goto L32;
            r11.invoke(Boolean.FALSE);
            return;
        }
    }

    class l implements com.hiyo.grace.h<String> {
        final /* synthetic */ x a;
        final /* synthetic */ LoginRequestManager b;

        class a implements Runnable {
            final /* synthetic */ r1 a;
            final /* synthetic */ l b;

            /* JADX INFO: renamed from: com.yy.hiyo.login.request.LoginRequestManager$l$a$a, reason: collision with other inner class name */
            class RunnableC2065a implements Runnable {
                final /* synthetic */ String a;
                final /* synthetic */ com.yy.hiyo.login.request.c b;
                final /* synthetic */ String c;
                final /* synthetic */ String d;
                final /* synthetic */ a f;

                RunnableC2065a(a r1, String r2, com.yy.hiyo.login.request.c r3, String r4, String r5) {
                    this.f = r1;
                    this.a = r2;
                    this.b = r3;
                    this.c = r4;
                    this.d = r5;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (p1.k(this.a, "00000") == false) goto L7;
                    com.yy.hiyo.login.request.c r0 = this.b;
                    if (r0 == null) goto L11;
                    r0.onSuccess(this.c);
                    return;
                L11:
                    return;
                L7:
                    com.yy.hiyo.login.request.c r1 = this.b;
                    if (r1 == null) goto L13;
                    r1.a(this.a, new Exception(this.d));
                    return;
                }
            }

            a(l r1, r1 r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String r0 = "";
                String r1 = null;
                JSONObject r2 = com.yy.base.utils.json.a.f((String) this.a.c());     // Catch: Exception -> L5
                String r3 = r2.optString("result_code", "113");     // Catch: Exception -> L5
                r1 = r2.optString("result_desc");     // Catch: Exception -> L5
                r0 = r2.optString("whatsapp_key", "");     // Catch: Exception -> L5
            L7:
                String r6 = r3;
                com.yy.hiyo.login.request.c r7 = this.b.a.e;
                com.yy.base.taskexecutor.u.W(new RunnableC2065a(this, r6, r7, r0, r1));
                return;
            L5:
                e = move-exception;
                com.yy.base.logger.m.c("LoginRequestManager", "queryWhatsAppToken parse response error", e, new Object[0]);
                r3 = "112";
                goto L7
            }
        }

        l(LoginRequestManager r1, x r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<String> r3, Throwable r4) {
            com.yy.base.logger.m.c("LoginRequestManager", "queryWhatsAppToken error: ", r4, new Object[0]);
            com.yy.hiyo.login.request.c r5 = this.a.e;
            if (r5 == null) goto L6;
            r5.a("111", r4);
            return;
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<String> r3, r1<String> r4) {
            if (com.yy.base.g.f == false) goto L5;
            com.yy.base.logger.m.l("LoginRequestManager", "queryWhatsAppToken response: " + r4, new Object[0]);
        L5:
            com.yy.base.taskexecutor.u.q(new a(this, r4));
        }
    }

    class m implements com.hiyo.grace.h<String> {
        final /* synthetic */ w a;
        final /* synthetic */ LoginRequestManager b;

        m(LoginRequestManager r1, w r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<String> r3, Throwable r4) {
            com.yy.base.logger.m.c("LoginRequestManager ", "requestVerificationCode error =", r4, new Object[0]);
            com.yy.hiyo.login.request.d r5 = this.a.j;
            if (r5 == null) goto L6;
            r5.b("111", "", "");
            return;
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<String> r4, r1<String> r5) {
            if (com.yy.base.g.f == false) goto L5;
            com.yy.base.logger.m.l("LoginRequestManager", "on requestVerificationCode response =" + r5, new Object[0]);
        L5:
            com.yy.base.logger.m.l("LoginRequestManager", "on requestVerificationCode url: %s", new Object[]{this.a.c});
            LoginRequestManager.A(this.b, r5.c(), this.a.j);
        }
    }

    class n extends Request.a<BaseResponseBean<LoginUpdateInfoBean>> {
        final /* synthetic */ LoginRequestManager a;

        n(LoginRequestManager r1) {
            this.a = r1;
        }
    }

    class o implements com.hiyo.grace.h<BaseResponseBean<LoginUpdateInfoBean>> {
        final /* synthetic */ com.yy.hiyo.login.base.n a;
        final /* synthetic */ String b;
        final /* synthetic */ LoginRequestManager c;

        o(LoginRequestManager r1, com.yy.hiyo.login.base.n r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<BaseResponseBean<LoginUpdateInfoBean>> r4, Throwable r5) {
            com.yy.base.logger.m.l("LoginRequestManager", "on reportLocation %s error = %s", new Object[]{this.b, r5});
            com.yy.hiyo.login.base.n r6 = this.a;
            if (r6 == null) goto L6;
            r6.onError(com.yy.base.utils.network.g.s(r5), "" + r5);
            return;
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<BaseResponseBean<LoginUpdateInfoBean>> r4, r1<BaseResponseBean<LoginUpdateInfoBean>> r5) {
            if (com.yy.base.g.f == false) goto L6;
            com.yy.base.logger.m.l("LoginRequestManager", "on reportLocation response =" + r5, new Object[0]);
        L6:
            if (this.a == null) goto L18;
            BaseResponseBean<LoginUpdateInfoBean> r6 = r5.c();
            if (r6 != null) goto L10;
        L12:
            com.yy.hiyo.login.base.n r7 = this.a;
            StringBuilder r1 = new StringBuilder();
            r1.append("code is ");
            if (r6 == null) goto L15;
            Object r8 = Integer.valueOf(r6.code);
        L16:
            r1.append(r8);
            r7.onError(-1, r1.toString());
            return;
        L15:
            r8 = "parseData is null";
            goto L16
        L10:
            if (r6.code != 1) goto L12;
            this.a.a(r6.data);
            return;
        }
    }

    class p implements com.hiyo.grace.h<String> {
        final /* synthetic */ u a;
        final /* synthetic */ LoginRequestManager b;

        p(LoginRequestManager r1, u r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void c(p r0, r1 r1, com.hiyo.grace.g r2, u r3) {
            r0.d(r1, r2, r3);
        }

        private /* synthetic */ void d(r1 r6, com.hiyo.grace.g r7, u r8) {
            com.yy.base.logger.m.m("LoginRequestManager", "on loginWithVerificationCode isMainThread: %b, response: %s", new Object[]{Boolean.valueOf(com.yy.base.taskexecutor.u.O()), r6.c()});
            SparseArray r0 = LoginRequestManager.B(this.b);
            monitor-enter(r0);
            Request r9 = r7.request();     // Catch: Throwable -> L15
            if (r9 == null) goto L9;
            Object r10 = r9.K(Integer.class);     // Catch: Throwable -> L15
            if ((r10 instanceof Integer) == false) goto L9;
            Map r1 = (Map) LoginRequestManager.B(this.b).get(((Integer) r10).intValue());     // Catch: Throwable -> L15
            LoginRequestManager.B(this.b).remove(((Integer) r10).intValue());     // Catch: Throwable -> L15
        L10:
            monitor-exit(r0);     // Catch: Throwable -> L15
            if (r1 != null) goto L13;
            return;
        L13:
            LoginRequestManager.C(this.b, (String) r6.c(), r1, r8.d);
            return;
        L9:
            r1 = null;
        L15:
            th = move-exception;
            throw th;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<String> r5, Throwable r6) {
            com.yy.base.logger.m.c("LoginRequestManager", "loginWithVerificationCode error =", r6, new Object[0]);
            SparseArray r0 = LoginRequestManager.B(this.b);
            monitor-enter(r0);
            Request<String> r7 = r5.request();     // Catch: Throwable -> L14
            if (r7 == null) goto L9;
            Object r8 = r7.K(Integer.class);     // Catch: Throwable -> L14
            if ((r8 instanceof Integer) == false) goto L9;
            LoginRequestManager.B(this.b).remove(((Integer) r8).intValue());     // Catch: Throwable -> L14
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L14
            com.yy.hiyo.loginrequest.i r9 = this.a.d;
            if (r9 == null) goto L19;
            r9.b("111", "" + r6, "" + r6);
            return;
        L19:
            return;
        L14:
            th = move-exception;
            throw th;
        }

        @Override // com.hiyo.grace.h
        public void onResponse(final com.hiyo.grace.g<String> r4, final r1<String> r5) {
            com.yy.base.logger.m.l("LoginRequestManager", "on loginWithVerificationCode url: %s", new Object[]{this.a.c});
            final u r0 = this.a;
            com.yy.base.taskexecutor.u.q(new com.yy.hiyo.login.request.l(this, r5, r4, r0));
        }
    }

    class q implements Runnable {
        final /* synthetic */ com.yy.hiyo.loginrequest.i a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ LoginRequestManager h;

        q(LoginRequestManager r1, com.yy.hiyo.loginrequest.i r2, String r3, String r4, String r5, String r6, String r7) {
            this.h = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
        }

        @Override // java.lang.Runnable
        public void run() {
            u r0 = new u();
            r0.a(this.a);
            r0.e = this.b;
            if (p1.E(this.c) == false) goto L7;
            r0.h = this.d;
            r0.i = this.f;
            r0.j = 1;
            String r1 = UriProvider.F;
        L5:
            r0.c = r1;
            r0.f = this.g;
            r0.g = this.c;
            LoginRequestManager.D(this.h, r0);
            return;
        L7:
            if (p1.G(this.d) == false) goto L9;
        L12:
            r0.h = this.d;
            r0.i = this.f;
            int r2 = 2;
        L13:
            r0.j = r2;
            r1 = UriProvider.v;
            goto L5
        L9:
            if (p1.G(this.f) == true) goto L12;
            r2 = 0;
            goto L13
        }
    }

    class r implements Runnable {
        final /* synthetic */ com.yy.hiyo.loginrequest.i a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ LoginRequestManager d;

        r(LoginRequestManager r1, com.yy.hiyo.loginrequest.i r2, String r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            t r0 = new t();
            r0.c = UriProvider.G;
            r0.a(this.a);
            r0.e = this.b;
            r0.h = this.c;
            AccountInfo r1 = com.yy.hiyo.login.account.m.q().n();
            if (r1 == null) goto L5;
            r0.i = r1.sessionKey;
        L5:
            LoginRequestManager.E(this.d, r0);
        }
    }

    class s implements Runnable {
        final /* synthetic */ com.yy.hiyo.loginrequest.i a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ LoginRequestManager d;

        s(LoginRequestManager r1, com.yy.hiyo.loginrequest.i r2, String r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            t r0 = new t();
            r0.c = UriProvider.H;
            r0.a(this.a);
            r0.f = this.b;
            r0.h = this.c;
            AccountInfo r1 = com.yy.hiyo.login.account.m.q().n();
            if (r1 == null) goto L5;
            r0.i = r1.sessionKey;
        L5:
            LoginRequestManager.E(this.d, r0);
        }
    }

    private static class t extends com.yy.hiyo.loginrequest.d.e {
        String e;
        String f;
        String g;
        String h;
        String i;

        t() {
            this.a = 2;
        }

        @Override // com.yy.hiyo.loginrequest.d.e
        protected com.yy.hiyo.login.account.n b(com.yy.hiyo.login.account.n r2) {
            com.yy.hiyo.login.account.o r0 = new com.yy.hiyo.login.account.o(r2);
            r0.t = this.h;
            r0.u = this.g;
            r0.q = true;
            return r0;
        }
    }

    private static class u extends com.yy.hiyo.loginrequest.d.e {
        String e;
        String f;
        String g;
        String h;
        String i;
        int j;

        u() {
            this.a = 2;
        }
    }

    private static final class v {
        private static final LoginRequestManager a = null;

        static {
            a = new LoginRequestManager(null);
        }

        static /* synthetic */ LoginRequestManager a() {
            return a;
        }
    }

    private static class w extends com.yy.hiyo.loginrequest.d.C2073d {
        String d;
        String e;
        String f;
        String g;
        String h;
        boolean i;
        com.yy.hiyo.login.request.d j;

        private w() {
            this.h = "0";
        }

        /* synthetic */ w(a r1) {
            this();
        }

        public String toString() {
            return "SmsRequestItem{phoneNum='" + this.d + "', countryCode='" + this.e + "', whatsAppToken='" + this.f + "', riskToken='" + this.g + "', isWhatsAppInstalled=" + this.i + '}';
        }
    }

    private static class x extends com.yy.hiyo.loginrequest.d.C2073d {
        String d;
        com.yy.hiyo.login.request.c e;

        private x() {
        }

        /* synthetic */ x(a r1) {
            this();
        }
    }

    static {
    }

    private LoginRequestManager() {
        this.b = new SparseArray(5);
    }

    /* synthetic */ LoginRequestManager(a r1) {
        this();
    }

    static /* synthetic */ void A(LoginRequestManager r0, String r1, com.yy.hiyo.login.request.d r2) {
        r0.V(r1, r2);
    }

    static /* synthetic */ SparseArray B(LoginRequestManager r0) {
        return r0.b;
    }

    static /* synthetic */ void C(LoginRequestManager r0, String r1, Map r2, com.yy.hiyo.loginrequest.i r3) {
        r0.T(r1, r2, r3);
    }

    static /* synthetic */ void D(LoginRequestManager r0, u r1) {
        r0.S(r1);
    }

    static /* synthetic */ void E(LoginRequestManager r0, t r1) {
        r0.R(r1);
    }

    static /* synthetic */ String F(LoginRequestManager r0, String r1, String r2, com.yy.hiyo.loginrequest.i r3) {
        return r0.m(r1, r2, r3);
    }

    private Map<String, String> H(AccountInfo r5, int r6, String r7, String r8, String r9, String r10, String r11) {
        HashMap r1 = new HashMap(14);
        if (p1.E(r8) == true) goto L29;
        if (r5 == null) goto L29;
        String r12 = com.yy.base.utils.k.b(String.valueOf(System.currentTimeMillis()), r11);     // Catch: Exception -> L9
    L11:
        r1.put("ts", r12);
        if (r9 != null) goto L15;
        r9 = "";
    L15:
        r1.put("open_id", r9);
        if (p1.G(r10) == false) goto L18;
        r1.put("mail", r10);
    L18:
        r1.put("open_source", String.valueOf(r6));
        r1.put("access_token", r8);
        r1.put("open_key", r7);
        r1.put("device_id", k());
        r1.put("dev_type", "11");
        r1.put("appId", "ikxd");
        if (com.yy.base.env.a.c() == true) goto L22;
        r1.put("app", "olaparty");
    L22:
        if (r6 == 31) goto L24;
    L26:
        com.yy.hiyo.loginrequest.d.f r13 = j(r5.uuid, r5.token, r5.sessionKey);
        if (r13 == null) goto L29;
        r1.put("s_t", r13.b);
        r1.put("c_auth", r13.a);
        goto L29
    L24:
        if (ServiceManagerProxy.d() == null) goto L26;
        r1.put("refresh_token", ((e0) ServiceManagerProxy.d().U(e0.class)).M().getUser().getRefreshToken());
    L9:
        e = move-exception;
        com.yy.base.logger.m.e("LoginRequestManager", e);
        r12 = "";
    L29:
        return r1;
    }

    private Map<String, String> I(String r5, String r6, String r7) {
        HashMap r0 = new HashMap(2);
        String r1 = "";
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        if (r7 != null) goto L7;
        r7 = "";
    L7:
        if (r6 != null) goto L16;
        r6 = "";
    L16:
        r1 = new com.google.gson.e().u(new Location(r5, r6, r7));     // Catch: Exception -> L12
    L14:
        r0.put(RemoteMessageConst.DATA, r1);
        return r0;
    L12:
        e = move-exception;
        com.yy.base.logger.m.e("LoginRequestManager", e);
        goto L14
    }

    private Map<String, String> J() {
        String r0 = String.valueOf(System.currentTimeMillis());
        String r1 = k();
        String r2 = com.yy.base.utils.k.b(r0, z0.g(r1));     // Catch: Exception -> L5
    L7:
        HashMap r3 = new HashMap();
        r3.put("ts", r2);
        r3.put("device_id", r1);
        r3.put("dev_type", "11");
        r3.put("timestamp", r0);
        r3.put("appId", "ikxd");
        if (com.yy.base.env.a.c() == true) goto L10;
        r3.put("app", "olaparty");
    L10:
        com.yy.hiyo.loginrequest.l.b(r3);
        return r3;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("LoginRequestManager", e);
        r2 = "";
        goto L7
    }

    private Map<String, String> K(u r12) {
        HashMap r0 = new HashMap();
        String r1 = String.valueOf(System.currentTimeMillis());
        String r2 = r12.f + r12.e;
        String r3 = k();
        String r4 = r12.h;
        String r5 = r12.i;
        if (p1.E(r5) == false) goto L8;
        if (p1.G(r4) == false) goto L8;
        r5 = z0.g(r4);
        r12.i = r5;
    L8:
        if (p1.G(r5) == false) goto L10;
        r0.put("password", r5);
        r0.put("set_password", "1");
        String r6 = z0.g(r5);
    L11:
        String r7 = r12.g;
        if (p1.G(r7) == false) goto L14;
        r0.put("sms_code", r7);
        r6 = z0.g(r7);
    L14:
        com.yy.base.logger.m.m("LoginRequestManager", "create login param pwd: %s, pwdHash: %s, smsCode: %s, secret: %s", new Object[]{r4, r5, r7, r6});
        r0.put("mobile", r2);
        r0.put("country_code", r12.f);
        r0.put("device_id", r3);
        r0.put("dev_type", "11");
        r0.put("timestamp", r1);
        if (r6 != null) goto L34;
    L20:
        String r13 = "";
    L21:
        r0.put("ts", r13);
        r0.put("appId", "ikxd");
        if (com.yy.base.env.a.c() == true) goto L24;
        r0.put("app", "olaparty");
    L24:
        com.yy.hiyo.loginrequest.l.b(r0);
        AccountInfo r14 = com.yy.hiyo.login.account.m.q().n();
        if (r14 != null) goto L27;
    L33:
        return r0;
    L27:
        if (r14.isValid() == false) goto L33;
        if (r14.loginType != 10) goto L33;
        com.yy.hiyo.loginrequest.d.f r15 = j(r14.uuid, r14.token, r14.sessionKey);
        if (r15 == null) goto L33;
        r0.put("guest_s_t", r15.b);
        r0.put("guest_c_auth", r15.a);
        com.yy.base.logger.m.l("LoginRequestManager", "createLoginWithSmsCodeParams s_t:%s, c_auth:%s", new Object[]{r15.b, r15.a});
        goto L33
    L34:
        r13 = com.yy.base.utils.k.b(r1, r6);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        com.yy.base.logger.m.e("LoginRequestManager", e);
        goto L20
    L10:
        r6 = null;
        goto L11
    }

    private Map<String, String> L(long r3, String r5, String r6) {
        HashMap r0 = new HashMap();
        if (p1.E(r5) == false) goto L5;
        return r0;
    L5:
        com.yy.hiyo.loginrequest.d.f r4 = j(r3, r5, r6);
        if (r4 == null) goto L8;
        r0.put("s_t", r4.b);
        r0.put("c_auth", r4.a);
    L8:
        r0.put("appId", "ikxd");
        if (com.yy.base.env.a.c() == true) goto L11;
        r0.put("app", "olaparty");
    L11:
        return r0;
    }

    private Map<String, String> M(t r9) {
        HashMap r0 = new HashMap();
        String r1 = r9.e;
        if (r1 == null) goto L9;
        r0.put("sms_code", r1);
        if (p1.G(r9.h) == false) goto L7;
        String r2 = z0.g(r9.h);
        r9.g = r2;
        r0.put("password", r2);
    L7:
        com.yy.base.logger.m.m("LoginRequestManager", "createSetPasswordParams smsCode: %s, password: %s, passwordSha: %s", new Object[]{r9.e, r9.h, r9.g});
    L15:
        r0.put("appId", "ikxd");
        if (com.yy.base.env.a.c() == true) goto L18;
        r0.put("app", "olaparty");
    L18:
        AccountInfo r10 = com.yy.hiyo.login.account.m.q().n();
        if (r10 != null) goto L21;
    L27:
        return r0;
    L21:
        if (r10.isValid() == false) goto L27;
        com.yy.hiyo.loginrequest.d.f r11 = j(r10.uuid, r10.token, r10.sessionKey);
        if (r11 != null) goto L26;
        return null;
    L26:
        r0.put("s_t", r11.b);
        r0.put("c_auth", r11.a);
        com.yy.base.logger.m.l("LoginRequestManager", "createLoginWithSmsCodeParams s_t: %s, c_auth:%s", new Object[]{r11.b, r11.a});
        goto L27
    L9:
        if (p1.G(r9.f) == false) goto L12;
        r0.put("old_password", z0.g(r9.f));
    L12:
        if (p1.G(r9.h) == false) goto L14;
        String r3 = z0.g(r9.h);
        r9.g = r3;
        r0.put("new_password", r3);
        r0.put("confirm_password", r9.g);
    L14:
        com.yy.base.logger.m.m("LoginRequestManager", "createSetPasswordParams old: %s, confirm: %s", new Object[]{r9.f, r9.g});
        goto L15
    }

    private Map<String, String> N(String r10, String r11, String r12, String r13) {
        String r0 = String.valueOf(System.currentTimeMillis());
        String r1 = r0 + "2333";
        String r14 = r11 + r10;
        String r2 = "nonstr" + ContainerUtils.KEY_VALUE_DELIMITER + r1 + ContainerUtils.FIELD_DELIMITER + "timestamp" + ContainerUtils.KEY_VALUE_DELIMITER + r0 + ContainerUtils.FIELD_DELIMITER + "mobile" + ContainerUtils.KEY_VALUE_DELIMITER + r14 + ContainerUtils.FIELD_DELIMITER + "oper_type" + ContainerUtils.KEY_VALUE_DELIMITER + r13 + ContainerUtils.FIELD_DELIMITER + "country_code" + ContainerUtils.KEY_VALUE_DELIMITER + r11;
        HashMap r4 = new HashMap();
        r4.put("mobile", r14);
        r4.put("country_code", r11);
        r4.put("whatsapp_key", r12);
        r4.put("oper_type", r13);
        r4.put("nonstr", r1);
        r4.put("timestamp", r0);
        r4.put("sign", z0.g(r2));
        r4.put("appId", "ikxd");
        if (com.yy.base.env.a.c() == true) goto L5;
        r4.put("app", "olaparty");
    L5:
        return r4;
    }

    private Map<String, String> O(@Nullable Map<String, String> r1) {
        return r1;
    }

    public static LoginRequestManager P() {
        return v.a();
    }

    private com.yy.hiyo.loginrequest.d.f Q(long r8, String r10, String r11) {
        String r1 = null;
        String r12 = URLDecoder.decode(r10, "UTF-8");     // Catch: UnsupportedEncodingException -> L5
    L8:
        if (p1.E(r12) == false) goto L10;
        return null;
    L10:
        String[] r13 = r12.split(",");
        if (r13.length >= 2) goto L13;
        return null;
    L13:
        com.yy.hiyo.loginrequest.d.f r2 = new com.yy.hiyo.loginrequest.d.f();
        JSONObject r3 = com.yy.base.utils.json.a.e();
        long r4 = System.currentTimeMillis();     // Catch: Exception -> L20
        r3.put("uuid", r8);     // Catch: Exception -> L20
        r3.put("timestamp", r4);     // Catch: Exception -> L20
        String r5 = r3.toString();     // Catch: Exception -> L20
        r2.c = r8;     // Catch: Exception -> L20
        r2.d = r4;     // Catch: Exception -> L20
        r2.f = r5;     // Catch: Exception -> L20
        r2.e = r11;     // Catch: Exception -> L20
        r1 = com.yy.base.utils.k.b(r5, r11);     // Catch: UnsupportedEncodingException -> L17 Exception -> L20
    L24:
    L22:
        r2.b = r13[1];
        r2.a = r1;
        return r2;
    L17:
        e = move-exception;
        com.yy.base.logger.m.e("LoginRequestManager", e);     // Catch: Exception -> L20
    L20:
        e = move-exception;
        com.yy.base.logger.m.e("LoginRequestManager", e);
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("LoginRequestManager", e);
        r12 = null;
        goto L8
    }

    private void R(t r4) {
        String r0 = r4.c;
        Request.a<String> r1 = com.yy.base.okhttp.g.P(r0, M(r4), O(null));
        g(r1, r4.a);
        com.yy.base.okhttp.g.r().S(r1.build()).enqueue(new b(this, r4, r0));
    }

    private void S(u r8) {
        String r0 = r8.c;
        com.yy.base.logger.m.l("LoginRequestManager", "url %s phoneNum %s countryCode %s smsCheckCode %s", new Object[]{r0, r8.e, r8.f, r8.g});
        Map<String, String> r1 = K(r8);
        SparseArray<Map<String, String>> r2 = this.b;
        monitor-enter(r2);
        this.b.put(c, r1);     // Catch: Throwable -> L8
        monitor-exit(r2);     // Catch: Throwable -> L8
        Request.a<String> r3 = com.yy.base.okhttp.g.P(r0, r1, O(null)).tag(Integer.class, Integer.valueOf(c));
        g(r3, r8.a);
        com.yy.base.okhttp.g.r().S(r3.build()).enqueue(new p(this, r8));
        c++;
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void T(String r10, Map<String, String> r11, com.yy.hiyo.loginrequest.i r12) {
        if (r11 != null) goto L4;
    L15:
        if (r12 == null) goto L19;
        r12.b("115", "", "");
        return;
    L19:
        return;
    L4:
        if (r11.size() <= 0) goto L15;
        String r7 = r11.get("mobile");
        String r6 = r11.get("country_code");
        String r0 = r11.get("sms_code");
        String r1 = r11.get("password");
        String r5 = r11.get("password_origin");
        if (p1.E(r1) == false) goto L9;
        String r4 = r11.get("confirm_password");
    L11:
        if (p1.E(r0) == true) goto L13;
        String r13 = z0.g(r0);
    L14:
        n(r10, r13, true, new i(this, r12, r4, r5, r6, r7));
        return;
    L13:
        r13 = z0.g(r4);
        goto L14
    L9:
        r4 = r1;
        goto L11
    }

    private void U(String r17, com.yy.hiyo.login.request.b r18) {
        SparseArray<String> r7 = new SparseArray(1);
        String r10 = null;
        JSONObject r11 = com.yy.base.utils.json.a.f(r17);     // Catch: Exception -> L30
        if (r11.has("result_code") == false) goto L6;
        String r6 = r11.getString("result_code");     // Catch: Exception -> L30
    L8:
        if (r11.has("result_desc") == false) goto L10;
        String r4 = r11.getString("result_desc");     // Catch: Exception -> L30
    L12:
        if (r11.has("bind_info") == false) goto L14;
        JSONArray r3 = r11.optJSONArray("bind_info");     // Catch: Exception -> L30
    L15:
        if (r3 == null) goto L29;
        int r12 = r3.length();     // Catch: Exception -> L30
        int r13 = 0;
    L17:
        if (r13 >= r12) goto L29;
        JSONObject r14 = r3.optJSONObject(r13);     // Catch: Exception -> L30
        if (r14 != null) goto L22;
    L28:
        r13 = r13 + 1;
        goto L17
    L22:
        if (r14.has("open_source") == false) goto L28;
        int r15 = r14.getInt("open_source");     // Catch: Exception -> L30
        if (r14.has("open_id") == false) goto L28;
        String r16 = r14.getString("open_id");     // Catch: Exception -> L30
        if (p1.G(r16) == false) goto L28;
        r7.put(r15, r16);     // Catch: Exception -> L30
    L29:
        r10 = r4;
    L32:
        if (r6 != null) goto L34;
    L39:
        if (r18 == null) goto L41;
        r18.a(r6, new Exception());
    L41:
        com.yy.base.logger.m.d("LoginRequestManager", "CodeCallBack %s, %s ", new Object[]{r6, r10});
        return;
    L34:
        if (r6.equals("00000") == false) goto L36;
    L37:
        if (r18 == null) goto L51;
        r18.b(r7);
        return;
    L51:
        return;
    L36:
        if (r6.equals("20414") == false) goto L39;
    L14:
        r3 = null;
        goto L15
    L10:
        r4 = null;
        goto L12
    L6:
        r6 = null;
    L30:
        e = move-exception;
        com.yy.base.logger.m.e("LoginRequestManager", e);
        r6 = "112";
        goto L32
    }

    private void V(String r11, com.yy.hiyo.login.request.d r12) {
        String r2 = "";
        String r4 = null;
        JSONObject r7 = com.yy.base.utils.json.a.f(r11);     // Catch: Exception -> L16
        if (r7.has("result_code") == false) goto L6;
        String r1 = r7.getString("result_code");     // Catch: Exception -> L16
    L8:
        if (r7.has("result_desc") == false) goto L10;
        String r0 = r7.getString("result_desc");     // Catch: Exception -> L16
    L11:
        boolean r8 = r7.optBoolean("send_wa", false);     // Catch: Exception -> L16
        r2 = r7.optString("anticheat_resp", "");     // Catch: Exception -> L14
        r4 = r0;
    L19:
        if (r1 != null) goto L21;
    L25:
        com.yy.base.logger.m.d("LoginRequestManager", "handleVerificationCodeCallBack %s, %s", new Object[]{r1, r4});
        if (r1 != null) goto L28;
    L30:
        if (r1 == null) goto L35;
        if (r1.equals("20004") == false) goto L35;
        r1 = "200";
    L37:
        if (r12 == null) goto L45;
        r12.b(r1, r4, r2);
        return;
    L45:
        return;
    L35:
        if ("30004".equals(r1) == false) goto L37;
        com.yy.base.logger.m.w("LoginRequestManager", "handleVerificationCodeCallBack 触发 风控验证, %s", new Object[]{r2});
        goto L37
    L28:
        if (r1.equals("20103") == false) goto L30;
        r1 = "119";
        goto L37
    L21:
        if (r1.equals("00000") == false) goto L25;
        if (r12 == null) goto L24;
        r12.a(r8);
    L24:
        com.yy.base.logger.m.l("LoginRequestManager", "handleVerificationCodeCallBack desc: %s", new Object[]{r4});
        ToastUtils.q(com.yy.base.g.b, r4, 1);
        return;
    L14:
        e = e;
    L18:
        com.yy.base.logger.m.c("LoginRequestManager", "response %s", e, new Object[]{r11});
        r1 = "112";
        goto L19
    L10:
        r0 = null;
        goto L11
    L6:
        r1 = null;
    L16:
        e = e;
        r8 = false;
        goto L18
    }

    private void X(com.yy.hiyo.loginrequest.i r11, long r12) {
        String r6 = UriProvider.D;
        String r2 = z0.g(k());
        Request.a<String> r0 = com.yy.base.okhttp.g.P(r6, J(), O(null));
        g(r0, 1);
        com.yy.base.okhttp.g.r().S(r0.build()).enqueue(new h(this, r2, r11, r12, r6, 1));
    }

    private void Z(x r5) {
        com.yy.base.logger.m.l("LoginRequestManager", "queryWhatsAppToken url: %s, curTimes: %d, whatsappToken: %s", new Object[]{r5.c, Integer.valueOf(r5.b), r5.d});
        String r0 = r5.c;
        HashMap r1 = new HashMap();
        r1.put("whatsapp_key", r5.d + "");
        r1.put("device_id", k());
        r1.put("dev_type", "11");
        r1.put("appId", "ikxd");
        if (com.yy.base.env.a.c() == true) goto L5;
        r1.put("app", "olaparty");
    L5:
        Request.a<String> r2 = com.yy.base.okhttp.g.P(r0, r1, O(null));
        g(r2, r5.a);
        com.yy.base.okhttp.g.r().S(r2.build()).enqueue(new l(this, r5));
    }

    private native void e0(w r1);

    static /* synthetic */ String x(LoginRequestManager r0, String r1, String r2, com.yy.hiyo.loginrequest.i r3) {
        return r0.m(r1, r2, r3);
    }

    static /* synthetic */ void y(LoginRequestManager r0, String r1, com.yy.hiyo.login.request.b r2) {
        r0.U(r1, r2);
    }

    static /* synthetic */ String z(LoginRequestManager r0, String r1, String r2, com.yy.hiyo.loginrequest.i r3) {
        return r0.m(r1, r2, r3);
    }

    public void G(AccountInfo r14, int r15, String r16, String r17, String r18, String r19, com.yy.hiyo.loginrequest.i r20) {
        if (r20 == null) goto L5;
        c r10 = new c(this, r20);
    L6:
        String r11 = UriProvider.A;
        String r12 = z0.g(r18);
        Request.a<String> r0 = com.yy.base.okhttp.g.P(r11, H(r14, r15, r16, r17, r18, r19, r12), O(null));
        g(r0, -1);
        com.yy.base.okhttp.g.r().S(r0.build()).enqueue(new d(this, r12, r10));
        return;
    L5:
        r10 = null;
        goto L6
    }

    public void W(com.yy.hiyo.loginrequest.i r4) {
        if (r4 == null) goto L4;
        g r0 = new g(this, r4);
    L5:
        X(r0, SystemClock.elapsedRealtime());
        return;
    L4:
        r0 = null;
        goto L5
    }

    public void Y(String r10, String r11, String r12, String r13, String r14, com.yy.hiyo.loginrequest.i r15) {
        com.yy.base.taskexecutor.u.q(new q(this, r15, r10, r12, r13, r14, r11));
    }

    @Override // com.yy.hiyo.login.request.a
    public void a(String r3, com.yy.hiyo.login.request.c r4) {
        x r0 = new x(null);
        r0.d = r3;
        r0.c = UriProvider.E;
        if (r4 == null) goto L5;
        r0.e = new a(this, r4);
    L5:
        r0.a = 2;
        r0.b = 0;
        Z(r0);
    }

    public void a0(String r5, String r6, String r7, com.yy.hiyo.login.base.n r8) {
        String r0 = UriProvider.C;
        com.yy.base.logger.m.l("LoginRequestManager", "url %s", new Object[]{r0});
        Request.a<BaseResponseBean<LoginUpdateInfoBean>> r9 = new n(this).url(r0).addHeader(O(null)).method(RequestMethod.POST, I(r5, r6, r7));
        g(r9, -1);
        com.yy.base.okhttp.g.r().S(r9.build()).enqueue(new o(this, r8, r0));
    }

    @Override // com.yy.hiyo.login.request.a
    public void b(AccountInfo r6, com.yy.hiyo.login.request.b r7) {
        if (r7 == null) goto L5;
        e r1 = new e(this, r7);
    L6:
        if (r6 != null) goto L10;
        if (r1 == null) goto L12;
        r1.a("118", new RuntimeException());
        return;
    L12:
        return;
    L10:
        Request.a<String> r8 = com.yy.base.okhttp.g.P(UriProvider.B, L(r6.uuid, r6.token, r6.sessionKey), O(null));
        g(r8, -1);
        com.yy.base.okhttp.g.r().S(r8.build()).enqueue(new f(this, r1));
        return;
    L5:
        r1 = null;
        goto L6
    }

    public void b0(com.yy.hiyo.login.b r5, AccountInfo r6) {
        String r7 = UriProvider.z;
        HashMap r0 = new HashMap();
        com.yy.hiyo.loginrequest.d.f r8 = Q(r6.uuid, r6.token, r6.sessionKey);
        if (r8 != null) goto L6;
        com.yy.base.logger.m.d("LoginRequestManager", "reportLoginAuth token is null", new Object[0]);
        return;
    L6:
        r0.put("appId", "ikxd");
        r0.put("c_auth", r8.a);
        r0.put("s_t", r8.b);
        r0.put("app", "olaparty");
        Request.a<String> r9 = com.yy.base.okhttp.g.P(r7, r0, O(null));
        g(r9, -1);
        com.yy.base.okhttp.g.r().S(r9.build()).enqueue(new j(this));
    }

    public void c0(String r8, String r9, String r10, String r11, com.yy.hiyo.login.request.d r12) {
        d0(r8, r9, r10, r11, "0", r12);
    }

    public void d0(String r3, String r4, String r5, String r6, String r7, com.yy.hiyo.login.request.d r8) {
        w r0 = new w(null);
        r0.h = r7;
        r0.c = UriProvider.u;
        r0.d = r3;
        r0.e = r4;
        r0.f = r5;
        if (r8 == null) goto L5;
        r0.j = r8;
    L5:
        r0.a = 2;
        r0.b = 0;
        r0.g = r6;
        r0.i = com.yy.hiyo.login.phone.j.c();
        e0(r0);
    }

    public void f0(String r2, String r3, com.yy.hiyo.loginrequest.i r4) {
        com.yy.base.taskexecutor.u.q(new s(this, r4, r2, r3));
    }

    public void g0(Function1 r8) {
        HashMap r0 = new HashMap();
        AccountInfo r1 = com.yy.hiyo.login.account.m.q().n();
        if (r1 != null) goto L5;
    L10:
        String r2 = UriProvider.I;
        com.yy.base.logger.m.l("LoginRequestManager", "revokeDeleteAccount url = " + r2, new Object[0]);
        com.yy.base.okhttp.g.r().S(com.yy.base.okhttp.g.P(r2, r0, O(null)).build()).enqueue(new k(this, r8));
        return;
    L5:
        if (r1.isValid() == false) goto L10;
        com.yy.hiyo.loginrequest.d.f r3 = j(r1.uuid, r1.token, r1.sessionKey);
        if (r3 != null) goto L9;
        return;
    L9:
        r0.put("appId", "ikxd");
        r0.put("s_t", r3.b);
        r0.put("c_auth", r3.a);
        com.yy.base.logger.m.l("LoginRequestManager", "revokeDeleteAccount s_t: %s, c_auth:%s", new Object[]{r3.b, r3.a});
        goto L10
    }

    public void h0(String r2, String r3, com.yy.hiyo.loginrequest.i r4) {
        com.yy.base.taskexecutor.u.q(new r(this, r4, r2, r3));
    }

    @Override // com.yy.hiyo.loginrequest.d
    protected Map<String, String> i(int r1, String r2, String r3, String r4, String r5, String r6, String r7) {
        Map<String, String> r8 = super.i(r1, r2, r3, r4, r5, r6, r7);
        if (r8 != null) goto L5;
    L9:
        return r8;
    L5:
        if (r1 != 31) goto L9;
        if (ServiceManagerProxy.d() == null) goto L9;
        r8.put("refresh_token", ((e0) ServiceManagerProxy.d().U(e0.class)).M().getUser().getRefreshToken());
        goto L9
    }

    @Override // com.yy.hiyo.loginrequest.d
    protected String l(int r2) {
        if (r2 != 31) goto L7;
        return UriProvider.y;
    L7:
        return super.l(r2);
    }
}
