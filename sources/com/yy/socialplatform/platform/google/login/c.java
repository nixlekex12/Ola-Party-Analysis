package com.yy.socialplatform.platform.google.login;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.GoogleSignInResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.data.LoginErrorResult;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class c extends com.yy.socialplatform.platform.google.login.a {
    private Activity b;
    private GoogleApiClient c;
    private i d;
    private Exception e;
    private String f;
    private String g;

    class a implements GoogleApiClient.ConnectionCallbacks {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
        public void onConnected(@Nullable Bundle r2) {
            if (c.k(this.a).isConnected() == false) goto L6;
            Auth.GoogleSignInApi.signOut(c.k(this.a));
            return;
        }

        @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
        public void onConnectionSuspended(int r1) {
        }
    }

    public c(Activity r4) {
        this.f = "";
        this.g = "";
        this.b = r4;
        GoogleSignInOptions r5 = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestServerAuthCode(f()).requestIdToken(f()).requestId().requestEmail().build();     // Catch: Exception -> L5
        this.c = new GoogleApiClient.Builder(this.b).addApi(Auth.GOOGLE_SIGN_IN_API, r5).build();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        this.e = e;
        m.c("GoogleLoginManagerOld", "signinClient init error", e, new Object[0]);
    }

    static /* synthetic */ GoogleApiClient k(c r0) {
        return r0.c;
    }

    private void l(GoogleSignInResult r11, boolean r12) {
        LoginErrorResult r0 = new LoginErrorResult();
        r0.a = 0;
        boolean r4 = true;
        if (r11 == null) goto L53;
        String r6 = "";
        if (r11.isSuccess() == false) goto L17;
        GoogleSignInAccount r13 = r11.getSignInAccount();
        if (r13 == null) goto L16;
        com.yy.socialplatformbase.data.c r14 = new com.yy.socialplatformbase.data.c();
        com.yy.socialplatformbase.data.b r1 = new com.yy.socialplatformbase.data.b();
        r14.a = r1;
        r1.c = x0.k(R.string.google_login_app_id);
        r14.a.d = r13.getEmail();
        r14.a.b = r13.getServerAuthCode();
        r14.a.a = r13.getId();
        this.a = r14.a;
        this.f = r13.getDisplayName();
        if (r13.getPhotoUrl() == null) goto L12;
        r6 = r13.getPhotoUrl().toString();
    L12:
        this.g = r6;
        com.yy.base.featurelog.c.b("google login handleSignResult success", 1);
        com.yy.base.featurelog.d.b("FTLoginGoogle", "google login handleSignResult success", new Object[0]);
        i r15 = this.d;
        if (r15 == null) goto L65;
        r15.b(r14);
        return;
    L65:
        return;
    L16:
        r0.d = com.yy.socialplatformbase.data.d.a("203");
        r0.b = new RuntimeException("account is null!");
        com.yy.base.featurelog.c.b("google login handleSignResult fail, account is null", 0);
        com.yy.base.featurelog.d.b("FTLoginGoogle", "google login handleSignResult fail, account is null", new Object[0]);
        m.d("GoogleLoginManagerOld", "[handleSignResult] sign fail, no account", new Object[0]);
    L54:
        r4 = false;
    L55:
        if (r4 == false) goto L61;
        if (r12 == true) goto L61;
        if (d1.g("gloginnetretry", false) == false) goto L61;
        n(202);
        m.d("GoogleLoginManagerOld", "[handleSignResult] network error, retry", new Object[0]);
        return;
    L61:
        i r16 = this.d;
        if (r16 == null) goto L67;
        r16.a(r0);
        return;
    L67:
        return;
    L17:
        Status r5 = r11.getStatus();
        if (r5 != null) goto L20;
    L23:
        if (r5 != null) goto L25;
    L28:
        m.d("GoogleLoginManagerOld", "[handleSignResult] sign fail, status: %s", new Object[]{r11.getStatus()});
        if (r5 != null) goto L31;
    L33:
        if (r5 != null) goto L35;
    L39:
        r4 = false;
    L40:
        if (r5 == null) goto L49;
        StringBuilder r8 = new StringBuilder();
        r8.append("error status:");
        r8.append(r5.getStatusCode());
        r8.append(" des:");
        if (r5.getStatusMessage() == null) goto L44;
        String r9 = r5.getStatusMessage();
    L45:
        r8.append(r9);
        r8.append(" resolution:");
        if (r5.getResolution() == null) goto L48;
        r6 = r5.getResolution().toString();
    L48:
        r8.append(r6);
        r0.b = new RuntimeException(r8.toString());
        goto L49
    L44:
        r9 = "";
    L49:
        if (r5 == null) goto L51;
        String r7 = com.yy.socialplatformbase.data.d.b(String.valueOf(r5.getStatusCode()));
    L52:
        r0.d = r7;
        String r17 = "google login handleSignResult fail, result.isSuccess() = " + r11.isSuccess() + "  errorResult.errorCode = " + r0.a + "  errorResult.exception = " + r0.b;
        com.yy.base.featurelog.c.b(r17, 0);
        com.yy.base.featurelog.d.b("FTLoginGoogle", r17, new Object[0]);
        goto L55
    L51:
        r7 = com.yy.socialplatformbase.data.d.a("99999");
        goto L52
    L35:
        if (r5.getStatusCode() == 8) goto L40;
        if (r5.getStatusCode() != 7) goto L39;
    L31:
        if (m(r5.getStatusCode()) == false) goto L33;
        r0.a = 1;
        goto L39
    L25:
        if (r5.isCanceled() == false) goto L28;
        r0.a = 4;
        RuntimeException r10 = new RuntimeException("error status:caceled");
    L22:
        r0.b = r10;
        r4 = false;
        goto L49
    L20:
        if (r5.isInterrupted() == false) goto L23;
        r0.a = 3;
        r10 = new RuntimeException("error status:interrupted");
        goto L22
    L53:
        r0.a = 1;
        r0.d = com.yy.socialplatformbase.data.d.a("202");
        com.yy.base.featurelog.c.b("google login handleSignResult fail, result is null", 0);
        com.yy.base.featurelog.d.b("FTLoginGoogle", "google login handleSignResult fail, result is null", new Object[0]);
        m.d("GoogleLoginManagerOld", "[handleSignResult] sign fail, null result", new Object[0]);
        goto L54
    }

    private boolean m(int r2) {
        if (r2 != 3) goto L5;
        return true;
    L5:
        if (r2 == 2) goto L11;
        return false;
    L11:
        return true;
    }

    private void n(int r5) {
        this.b.startActivityForResult(Auth.GoogleSignInApi.getSignInIntent(this.c), r5);     // Catch: Exception -> L5
        com.yy.base.featurelog.c.b("google login startActivityForResult success", 1);     // Catch: Exception -> L5
        com.yy.base.featurelog.d.b("FTLoginGoogle", "google login startActivityForResult success", new Object[0]);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        String r2 = "google login tartActivityForResult error = " + e;
        com.yy.base.featurelog.c.b(r2, 0);
        com.yy.base.featurelog.d.b("FTLoginGoogle", r2, new Object[0]);
        m.e("GoogleLoginManagerOld", e);
        if (this.d == null) goto L12;
        LoginErrorResult r0 = new LoginErrorResult();
        r0.a = 2;
        r0.b = e;
        r0.d = com.yy.socialplatformbase.data.d.a("201");
        this.d.a(r0);
        return;
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public String b() {
        String r0 = this.g;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public Map<String, String> d(String r4) {
        HashMap r0 = new HashMap();
        r0.put("grant_type", "authorization_code");
        r0.put("client_id", f());
        r0.put("client_secret", c());
        r0.put("code", r4);
        return r0;
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public String e() {
        String r0 = this.f;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public void h(i r7) {
        if (this.c != null) goto L7;
        if (r7 == null) goto L14;
        LoginErrorResult r0 = new LoginErrorResult();
        r0.a = 5;
        r0.b = this.e;
        r7.a(r0);
        return;
    L14:
        return;
    L7:
        this.d = r7;
        int r1 = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this.b);
        String r2 = "google login resultCode = " + r1;
        m.l("GoogleLoginManagerOld", r2, new Object[0]);
        com.yy.base.featurelog.c.a(r2);
        com.yy.base.featurelog.d.b("FTLoginGoogle", r2, new Object[0]);
        if (r1 == 0) goto L12;
        String r3 = "google login resultCode = " + r1 + "  PlayServicesNotAvailable!";
        com.yy.base.featurelog.c.b(r3, 0);
        com.yy.base.featurelog.d.b("FTLoginGoogle", r3, new Object[0]);
        if (r7 == null) goto L15;
        LoginErrorResult r4 = new LoginErrorResult();
        r4.a = 1;
        r4.b = new RuntimeException("PlayServicesNotAvailable!");
        r4.d = com.yy.socialplatformbase.data.d.a("200");
        r7.a(r4);
        return;
    L15:
        return;
    L12:
        n(201);
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public void i() {
        GoogleApiClient r0 = this.c;
        if (r0 == null) goto L11;
        r0.connect();     // Catch: Exception -> L6
        this.c.registerConnectionCallbacks(new a(this));     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        String r1 = "google loginOut error = " + e;
        com.yy.base.featurelog.c.b(r1, 0);
        com.yy.base.featurelog.d.b("FTLoginGoogle", r1, new Object[0]);
        m.c("GoogleLoginManagerOld", "[logout]", e, new Object[0]);
        return;
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public void j(int r6, int r7, Intent r8) {
        if (r6 == 201) goto L5;
        if (r6 == 202) goto L5;
        return;
    L5:
        boolean r2 = false;
        if (g() == false) goto L8;
        m.l("GoogleLoginManagerOld", "[onActivityResult] test env", new Object[0]);
    L8:
        String r9 = "google login onActivityResult sucess requestCode = " + r6 + " resultCode = " + r7;
        com.yy.base.featurelog.c.b(r9, 1);
        com.yy.base.featurelog.d.b("FTLoginGoogle", r9, new Object[0]);
        GoogleSignInResult r10 = Auth.GoogleSignInApi.getSignInResultFromIntent(r8);
        if (r6 != 202) goto L11;
        r2 = true;
    L11:
        l(r10, r2);
    }
}
