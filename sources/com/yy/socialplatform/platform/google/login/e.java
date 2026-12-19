package com.yy.socialplatform.platform.google.login;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.data.LoginErrorResult;

/* JADX INFO: loaded from: classes10.dex */
public class e extends com.yy.socialplatform.platform.google.login.a {
    private static int i = 10003;
    private Activity b;
    private GoogleSignInClient c;
    private i d;
    private String e;
    private String f;
    private Exception g;
    private int h;

    class a implements OnCompleteListener<Void> {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(@NonNull Task<Void> r3) {
            m.d("GoogleLoginManager_SERVERCODE", "signOut complete!", new Object[0]);
        }
    }

    static {
    }

    public e(Activity r4) {
        this.e = "";
        this.f = "";
        int r0 = i + 1;
        i = r0;
        this.h = r0;
        this.b = r4;
        GoogleSignInOptions r5 = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestServerAuthCode(f()).requestEmail().build();     // Catch: Exception -> L5
        this.c = GoogleSignIn.getClient(this.b, r5);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        this.g = e;
        m.c("GoogleLoginManager_SERVERCODE", "signinClient init error", e, new Object[0]);
    }

    private void k(Task<GoogleSignInAccount> r5) {
        String r0 = "";
        GoogleSignInAccount r6 = r5.getResult(ApiException.class);     // Catch: ApiException -> L11
        com.yy.socialplatformbase.data.c r1 = new com.yy.socialplatformbase.data.c();     // Catch: ApiException -> L11
        com.yy.socialplatformbase.data.b r2 = new com.yy.socialplatformbase.data.b();     // Catch: ApiException -> L11
        r1.a = r2;     // Catch: ApiException -> L11
        r2.c = x0.k(R.string.google_login_app_id);     // Catch: ApiException -> L11
        r1.a.d = r6.getEmail();     // Catch: ApiException -> L11
        r1.a.b = r6.getServerAuthCode();     // Catch: ApiException -> L11
        com.yy.socialplatformbase.data.b r3 = r1.a;     // Catch: ApiException -> L11
        r3.e = "";     // Catch: ApiException -> L11
        r3.a = r6.getId();     // Catch: ApiException -> L11
        this.a = r1.a;     // Catch: ApiException -> L11
        this.e = r6.getDisplayName();     // Catch: ApiException -> L11
        if (r6.getPhotoUrl() == null) goto L7;
        r0 = r6.getPhotoUrl().toString();     // Catch: ApiException -> L11
    L7:
        this.f = r0;     // Catch: ApiException -> L11
        i r7 = this.d;     // Catch: ApiException -> L11
        if (r7 == null) goto L18;
        r7.b(r1);     // Catch: ApiException -> L11
        return;
    L18:
        return;
    L11:
        e = move-exception;
        m.d("GoogleLoginManager_SERVERCODE", "signInResult:failed statuscode: %d, errorInfo:", new Object[]{Integer.valueOf(e.getStatusCode()), e.toString()});
        LoginErrorResult r4 = new LoginErrorResult();
        r4.a = e.getStatusCode();
        r4.b = e;
        i r8 = this.d;
        if (r8 == null) goto L19;
        r8.a(r4);
        return;
    }

    private void l() {
        int r0 = i + 1;     // Catch: Exception -> L4
        i = r0;     // Catch: Exception -> L4
        this.h = r0;     // Catch: Exception -> L4
        Intent r1 = this.c.getSignInIntent();     // Catch: Exception -> L4
        this.b.startActivityForResult(r1, this.h);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        LoginErrorResult r2 = new LoginErrorResult();
        r2.a = 2;
        r2.b = e;
        i r3 = this.d;
        if (r3 == null) goto L11;
        r3.a(r2);
        return;
    }

    private void m() {
        this.c.signOut().addOnCompleteListener(this.b, new a(this));
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public String b() {
        String r0 = this.f;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public String e() {
        String r0 = this.e;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public void h(i r3) {
        this.d = r3;
        if (this.c != null) goto L7;
        if (r3 == null) goto L9;
        LoginErrorResult r0 = new LoginErrorResult();
        r0.a = 5;
        r0.b = this.g;
        r3.a(r0);
        return;
    L9:
        return;
    L7:
        l();
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public void i() {
        m();
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public void j(int r4, int r5, Intent r6) {
        m.d("GoogleLoginManager_SERVERCODE", "onActivityResult requestCode: %d resultCode:%d mRcGetAuthCode:%d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(this.h)});
        if (r4 != this.h) goto L6;
        k(GoogleSignIn.getSignedInAccountFromIntent(r6));
        return;
    }
}
