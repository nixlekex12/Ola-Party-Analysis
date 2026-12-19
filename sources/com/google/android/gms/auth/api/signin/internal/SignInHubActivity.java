package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
@KeepName
public class SignInHubActivity extends FragmentActivity {
    private static boolean zba;
    private boolean zbb;
    private SignInConfiguration zbc;
    private boolean zbd;
    private int zbe;
    private Intent zbf;

    static {
    }

    public SignInHubActivity() {
    }

    static /* bridge */ /* synthetic */ int zba(SignInHubActivity r0) {
        return r0.zbe;
    }

    static /* bridge */ /* synthetic */ Intent zbb(SignInHubActivity r0) {
        return r0.zbf;
    }

    private final void zbc() {
        getSupportLoaderManager().d(0, null, new zbw(this, null));
        zba = false;
    }

    private final void zbd(int r3) {
        Status r0 = new Status(r3);
        Intent r4 = new Intent();
        r4.putExtra("googleSignInStatus", r0);
        setResult(0, r4);
        finish();
        zba = false;
    }

    private final void zbe(String r3) {
        Intent r0 = new Intent(r3);
        if (r3.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") == false) goto L5;
        String r4 = "com.google.android.gms";
    L6:
        r0.setPackage(r4);
        r0.putExtra("config", this.zbc);
        startActivityForResult(r0, 40962);     // Catch: ActivityNotFoundException -> L9
        return;
    L9:
        this.zbb = true;
        Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
        zbd(17);
        return;
    L5:
        r4 = getPackageName();
        goto L6
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(@NonNull AccessibilityEvent r1) {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected final void onActivityResult(int r4, int r5, @Nullable Intent r6) {
        if (this.zbb == false) goto L5;
        return;
    L5:
        setResult(0);
        if (r4 == 40962) goto L9;
        return;
    L9:
        if (r6 == null) goto L23;
        SignInAccount r1 = (SignInAccount) r6.getParcelableExtra("signInAccount");
        if (r1 == null) goto L17;
        if (r1.zba() == null) goto L17;
        GoogleSignInAccount r7 = r1.zba();
        zbn r2 = zbn.zbc(this);
        GoogleSignInOptions r3 = this.zbc.zba();
        r7.getClass();
        r2.zbe(r3, r7);
        r6.removeExtra("signInAccount");
        r6.putExtra("googleSignInAccount", r7);
        this.zbd = true;
        this.zbe = r5;
        this.zbf = r6;
        zbc();
        return;
    L17:
        if (r6.hasExtra("errorCode") == false) goto L23;
        int r8 = r6.getIntExtra("errorCode", 8);
        if (r8 != 13) goto L21;
        r8 = 12501;
    L21:
        zbd(r8);
        return;
    L23:
        zbd(8);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected final void onCreate(@Nullable Bundle r5) {
        super.onCreate(r5);
        Intent r0 = getIntent();
        String r1 = r0.getAction();
        r1.getClass();
        if ("com.google.android.gms.auth.NO_IMPL".equals(r1) == false) goto L7;
        zbd(12500);
        return;
    L7:
        if (r1.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") == false) goto L9;
    L13:
        Bundle r2 = r0.getBundleExtra("config");
        r2.getClass();
        SignInConfiguration r3 = (SignInConfiguration) r2.getParcelable("config");
        if (r3 != null) goto L17;
        Log.e("AuthSignInClient", "Activity started with invalid configuration.");
        setResult(0);
        finish();
        return;
    L17:
        this.zbc = r3;
        if (r5 == null) goto L20;
        boolean r4 = r5.getBoolean("signingInGoogleApiClients");
        this.zbd = r4;
        if (r4 == false) goto L29;
        this.zbe = r5.getInt("signInResultCode");
        Intent r6 = (Intent) r5.getParcelable("signInResultData");
        r6.getClass();
        this.zbf = r6;
        zbc();
        return;
    L29:
        return;
    L20:
        if (zba == false) goto L23;
        setResult(0);
        zbd(12502);
        return;
    L23:
        zba = true;
        zbe(r1);
        return;
    L9:
        if (r1.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN") == true) goto L13;
        Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(r0.getAction())));
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        zba = false;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected final void onSaveInstanceState(@NonNull Bundle r3) {
        super.onSaveInstanceState(r3);
        r3.putBoolean("signingInGoogleApiClients", this.zbd);
        if (this.zbd == false) goto L6;
        r3.putInt("signInResultCode", this.zbe);
        r3.putParcelable("signInResultData", this.zbf);
        return;
    }
}
