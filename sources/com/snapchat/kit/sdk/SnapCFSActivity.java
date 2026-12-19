package com.snapchat.kit.sdk;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.snapchat.kit.sdk.core.controller.LoginStateController;
import com.snapchat.kit.sdk.core.networking.FetchCodeVerifierCallback;
import java.lang.ref.WeakReference;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class SnapCFSActivity extends Activity {

    @Inject
    d a;

    @Inject
    LoginStateController b;
    LoginStateController.OnLoginStateChangedListener c;

    private static final class a implements FetchCodeVerifierCallback {
        private final Uri a;
        private WeakReference<SnapCFSActivity> b;

        a(SnapCFSActivity r2, Uri r3) {
            this.b = new WeakReference(r2);
            this.a = r3;
        }

        static /* synthetic */ Uri a(a r0) {
            return r0.a;
        }

        @Override // com.snapchat.kit.sdk.core.networking.FetchCodeVerifierCallback
        public void onCodeVerifierFetchFailed(Throwable r2) {
            final SnapCFSActivity r3 = this.b.get();
            if (r3 != null) goto L5;
            return;
        L5:
            r3.runOnUiThread(new AnonymousClass2(this, r3));
        }

        @Override // com.snapchat.kit.sdk.core.networking.FetchCodeVerifierCallback
        public void onCodeVerifierFetchedSuccessfully(final String r3) {
            final SnapCFSActivity r0 = this.b.get();
            if (r0 != null) goto L5;
            return;
        L5:
            r0.runOnUiThread(new AnonymousClass1(this, r0, r3));
        }
    }

    private static final class b implements LoginStateController.OnLoginStateChangedListener {
        private WeakReference<SnapCFSActivity> a;

        b(SnapCFSActivity r2) {
            this.a = new WeakReference(r2);
        }

        @Override // com.snapchat.kit.sdk.core.controller.LoginStateController.OnLoginStateChangedListener
        public void onLoginFailed() {
            final SnapCFSActivity r0 = this.a.get();
            if (r0 != null) goto L5;
            return;
        L5:
            r0.runOnUiThread(new AnonymousClass2(this, r0));
        }

        @Override // com.snapchat.kit.sdk.core.controller.LoginStateController.OnLoginStateChangedListener
        public void onLoginSucceeded() {
            final SnapCFSActivity r0 = this.a.get();
            if (r0 != null) goto L5;
            return;
        L5:
            r0.runOnUiThread(new AnonymousClass1(this, r0));
        }

        @Override // com.snapchat.kit.sdk.core.controller.LoginStateController.OnLoginStateChangedListener
        public void onLogout() {
        }
    }

    public SnapCFSActivity() {
        this.c = new b(this);
    }

    @MainThread
    private void a(Uri r3, @NonNull String r4) {
        this.b.addOnLoginStateChangedListener(this.c);
        this.a.a(r3, r4);
    }

    static /* synthetic */ void a(SnapCFSActivity r0, Uri r1, String r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ void a(SnapCFSActivity r0, boolean r1) {
        r0.a(r1);
    }

    @MainThread
    private void a(boolean r3) {
        this.b.removeOnLoginStateChangedListener(this.c);
        Intent r4 = new Intent("android.intent.action.VIEW", Uri.parse("snapchat://cfs"));
        r4.setPackage("com.snapchat.android");
        r4.setFlags(268435456);
        if (r4.resolveActivity(getPackageManager()) == null) goto L6;
        startActivity(r4);
        return;
    }

    @NonNull
    @MainThread
    protected abstract ConnectFromSnapchatHandler getConnectFromSnapchatHandler();

    @Override // android.app.Activity
    @CallSuper
    protected void onCreate(@Nullable Bundle r5) {
        super.onCreate(r5);
        Intent r6 = getIntent();
        if (r6 != null) goto L5;
    L31:
        finish();
        return;
    L5:
        if (r6.getData() == null) goto L31;
        SnapKitComponent r0 = SnapKit.getComponent(this);
        if (r0 != null) goto L11;
        finish();
        return;
    L11:
        r0.inject(this);
        String r1 = r6.getData().getQueryParameter("code");
        String r2 = r6.getData().getQueryParameter("state");
        if (TextUtils.isEmpty(r1) == false) goto L14;
    L29:
        finish();
        return;
    L14:
        if (TextUtils.isEmpty(r2) == true) goto L29;
        ConnectFromSnapchatHandler r3 = getConnectFromSnapchatHandler();
        if (r3.needsLoginRedirect() == false) goto L20;
        finish();
        return;
    L20:
        PendingIntent r4 = (PendingIntent) r6.getParcelableExtra("CFS_PENDING_INTENT");
        if (r4 != null) goto L23;
    L27:
        finish();
        return;
    L23:
        if ("com.snapchat.android".equals(r4.getCreatorPackage()) == false) goto L27;
        r3.fetchCodeVerifier(r2, new a(this, r6.getData()));
    }
}
