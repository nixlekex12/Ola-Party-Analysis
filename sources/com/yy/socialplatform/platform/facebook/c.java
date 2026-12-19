package com.yy.socialplatform.platform.facebook;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.facebook.AccessToken;
import com.facebook.FacebookAuthorizationException;
import com.facebook.FacebookDialogException;
import com.facebook.FacebookException;
import com.facebook.FacebookGraphResponseException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookSdkNotInitializedException;
import com.facebook.FacebookServiceException;
import com.facebook.l;
import com.facebook.login.LoginBehavior;
import com.facebook.login.s;
import com.facebook.login.t;
import com.facebook.w;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.r1;
import com.yy.base.utils.x0;
import com.yy.socialplatformbase.data.LoginErrorResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
class c extends com.yy.socialplatform.platform.facebook.a {
    private com.facebook.i c;
    private boolean d;
    private ArrayList<com.yy.socialplatformbase.callback.i> e;

    class a implements l<t> {
        private int a;
        private boolean b;
        final /* synthetic */ boolean c;
        final /* synthetic */ c d;

        a(c r1, boolean r2) {
            this.d = r1;
            this.c = r2;
            this.b = r2;
        }

        @Override // com.facebook.l
        public void a(FacebookException r6) {
            int r0 = this.a + 1;
            this.a = r0;
            if (r0 >= 2) goto L5;
            s.m().t((Activity) this.d.a, Arrays.asList(new String[]{"public_profile", "email", "user_birthday", "user_friends"}));
            return;
        L5:
            c.e(this.d, false);
            m.e("FaceBookLoginController", r6);
            LoginErrorResult r1 = new LoginErrorResult();
            r1.b = r6;
            r1.d = com.yy.socialplatformbase.data.d.b(c.k(r6));
            r1.e = this.b;
            r1.f = this.a;
            c.h(this.d, r1);
            c.f(this.d).clear();
        }

        public void b(t r4) {
            c.e(this.d, false);
            this.d.b.e();
            if (c.f(this.d).size() > 0) goto L5;
            return;
        L5:
            c.g(this.d, r4, this.b, this.a);
            c.f(this.d).clear();
        }

        @Override // com.facebook.l
        public void onCancel() {
            c.e(this.d, false);
            m.l("FaceBookLoginController", "login canceled!", new Object[0]);
            if (c.f(this.d).size() > 0) goto L5;
            return;
        L5:
            Iterator r0 = c.f(this.d).iterator();
        L7:
            if (r0.hasNext() == false) goto L11;
            com.yy.socialplatformbase.callback.i r1 = (com.yy.socialplatformbase.callback.i) r0.next();
            if (r1 == null) goto L7;
            r1.onCancel();
            goto L7
        L11:
            c.f(this.d).clear();
        }

        @Override // com.facebook.l
        public /* bridge */ /* synthetic */ void onSuccess(t r1) {
            b(r1);
        }
    }

    class b implements AccessToken.b {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.facebook.AccessToken.b
        public void a(FacebookException r1) {
        }

        @Override // com.facebook.AccessToken.b
        public void b(AccessToken r1) {
        }
    }

    c(Context r2, i r3) {
        super(r2, r3);
        this.e = new ArrayList(3);
        h.a();
        m();     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        String r4 = th.getMessage();
        if ((th instanceof FacebookSdkNotInitializedException) == true) goto L12;
        if (r4 != null) goto L10;
    L14:
        r1.c(th);
        return;
    L10:
        if (r4.contains("make sure to call FacebookSdk.sdkInitialize()") == false) goto L14;
    L12:
        if (w.H() == true) goto L14;
        w.O(this.a.getApplicationContext());
        m();
    }

    static /* synthetic */ boolean e(c r0, boolean r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ ArrayList f(c r0) {
        return r0.e;
    }

    static /* synthetic */ void g(c r0, t r1, boolean r2, int r3) {
        r0.l(r1, r2, r3);
    }

    static /* synthetic */ void h(c r0, LoginErrorResult r1) {
        r0.q(r1);
    }

    public static String k(Exception r3) {
        if (r3 != null) goto L6;
        return "99999";
    L6:
        if ((r3 instanceof FacebookAuthorizationException) == false) goto L10;
        return "101";
    L10:
        if ((r3 instanceof FacebookDialogException) == false) goto L15;
        int r4 = ((FacebookDialogException) r3).getErrorCode();
    L13:
        return String.valueOf(r4);
    L15:
        if ((r3 instanceof FacebookGraphResponseException) == false) goto L23;
        FacebookGraphResponseException r1 = (FacebookGraphResponseException) r3;
        if (r1.getGraphResponse() == null) goto L23;
        if (r1.getGraphResponse().b() == null) goto L23;
        FacebookRequestError r5 = r1.getGraphResponse().b();
    L21:
        r4 = r5.getErrorCode();
    L23:
        if ((r3 instanceof FacebookOperationCanceledException) == false) goto L27;
        return "102";
    L27:
        if ((r3 instanceof FacebookSdkNotInitializedException) == false) goto L31;
        return "103";
    L31:
        if ((r3 instanceof FacebookServiceException) == false) goto L35;
        FacebookServiceException r6 = (FacebookServiceException) r3;
        if (r6.getRequestError() == null) goto L35;
        r5 = r6.getRequestError();
    L35:
        return "99999";
    }

    private void l(t r8, boolean r9, int r10) {
        if (r8 != null) goto L5;
    L21:
        LoginErrorResult r11 = new LoginErrorResult();
        r11.a = 108;
        r11.b = new RuntimeException("");
        r11.d = com.yy.socialplatformbase.data.d.a("100");
        r11.e = r9;
        r11.f = r10;
        q(r11);
        return;
    L5:
        if (r8.a() == null) goto L21;
        AccessToken r12 = r8.a();
        if (com.yy.base.g.f == false) goto L14;
        Set<String> r1 = r12.getPermissions();
        Set<String> r2 = r12.getDeclinedPermissions();
        if (r1 == null) goto L12;
        m.l("FaceBookLoginController", "Permissions:" + r1.toString(), new Object[0]);
    L12:
        if (r2 == null) goto L14;
        m.l("FaceBookLoginController", "DenyPermissions:" + r2.toString(), new Object[0]);
    L14:
        com.yy.socialplatformbase.data.c r3 = new com.yy.socialplatformbase.data.c();
        r3.a.b = r12.getToken();
        r3.a.a = r12.getUserId();
        r3.a.c = x0.k(R.string.facebook_app_id);
        com.yy.socialplatformbase.data.b r13 = r3.a;
        r13.d = "";
        r13.g = r9;
        r13.h = r10;
        Iterator<com.yy.socialplatformbase.callback.i> r14 = this.e.iterator();
    L16:
        if (r14.hasNext() == false) goto L20;
        com.yy.socialplatformbase.callback.i r15 = r14.next();
        if (r15 == null) goto L16;
        r15.b(r3);
        goto L16
    }

    private void m() throws FacebookSdkNotInitializedException {
        this.c = com.facebook.i.b.a();
    }

    private void q(LoginErrorResult r3) {
        if (this.e.size() > 0) goto L5;
        return;
    L5:
        Iterator<com.yy.socialplatformbase.callback.i> r0 = this.e.iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        com.yy.socialplatformbase.callback.i r1 = r0.next();
        if (r1 == null) goto L7;
        r1.a(r3);
        goto L7
    }

    private void s(boolean r4) {
        s.m().y(this.c, new a(this, r4));
    }

    public void i() {
        if (AccessToken.getCurrentAccessToken() == null) goto L6;
        AccessToken.refreshCurrentAccessTokenAsync(new b(this));
        return;
    }

    public void j() {
        AccessToken r0 = AccessToken.getCurrentAccessToken();     // Catch: Throwable -> L4
    L14:
        if (r0 != null) goto L16;
        return;
    L16:
        if (r0.isExpired() == false) goto L22;
        p();
        return;
    L22:
        return;
    L4:
        th = move-exception;
        String r1 = th.getMessage();
        if ((th instanceof FacebookSdkNotInitializedException) == true) goto L11;
        if (r1 != null) goto L9;
    L13:
        r1.c(th);
        r0 = null;
        goto L14
    L9:
        if (r1.contains("make sure to call FacebookSdk.sdkInitialize()") == false) goto L13;
    L11:
        if (w.H() == true) goto L13;
        w.O(this.a.getApplicationContext());
        r0 = AccessToken.getCurrentAccessToken();
        goto L14
    }

    public boolean n() {
        AccessToken r0 = AccessToken.getCurrentAccessToken();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isExpired() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public void o(com.yy.socialplatformbase.callback.i r6) {
        if (r6 == null) goto L7;
        if (this.e.contains(r6) == true) goto L7;
        this.e.add(r6);
    L7:
        if (this.d == true) goto L22;
        this.d = true;
        s(this.b.d());
        int r0 = d1.l("facebooklogintype", 1);
        if (1 != r0) goto L13;
    L10:
        s r7 = s.m();
        LoginBehavior r1 = LoginBehavior.NATIVE_WITH_FALLBACK;
    L11:
        r7.F(r1);
        s.m().t((Activity) this.a, Arrays.asList(new String[]{"public_profile", "email", "user_birthday", "user_friends"}));
        return;
    L13:
        if (2 != r0) goto L18;
        if (this.b.d() == false) goto L10;
        r7 = s.m();
        r1 = LoginBehavior.NATIVE_ONLY;
        goto L11
    L18:
        if (3 != r0) goto L10;
        r7 = s.m();
        r1 = LoginBehavior.WEB_ONLY;
        goto L11
    }

    public void p() {
        if (AccessToken.getCurrentAccessToken() == null) goto L5;
        s.m().u();
    L5:
        this.b.c();
    }

    public void r(int r2, int r3, Intent r4) {
        this.c.onActivityResult(r2, r3, r4);
    }
}
