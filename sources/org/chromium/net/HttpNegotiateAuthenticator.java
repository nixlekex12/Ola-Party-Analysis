package org.chromium.net;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.io.IOException;
import org.chromium.base.ApplicationStatus;
import org.chromium.base.ThreadUtils;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class HttpNegotiateAuthenticator {
    private Bundle a;
    private final String b;

    @VisibleForTesting
    class a implements AccountManagerCallback<Account[]> {
        private final d a;
        final /* synthetic */ HttpNegotiateAuthenticator b;

        public a(HttpNegotiateAuthenticator r1, d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Account[]> r11) {
            Account[] r12 = r11.getResult();     // Catch: Throwable -> L18 AuthenticatorException -> L20 OperationCanceledException -> L22
            if (r12.length != 0) goto L9;
            org.chromium.base.h.g("net_auth", "ERR_MISSING_AUTH_CREDENTIALS: No account provided for the kerberos authentication. Please verify the configuration policies and that the CONTACTS runtime permission is granted. ", new Object[0]);
            k.b().a(this.a.a, this.b, -341, null);
            return;
        L9:
            if (r12.length <= 1) goto L13;
            org.chromium.base.h.g("net_auth", "ERR_MISSING_AUTH_CREDENTIALS: Found %d accounts eligible for the kerberos authentication. Please fix the configuration by providing a single account.", new Object[]{Integer.valueOf(r12.length)});
            k.b().a(this.a.a, this.b, -341, null);
            return;
        L13:
            if (this.b.b(org.chromium.base.c.d(), "android.permission.USE_CREDENTIALS", true) == false) goto L16;
            org.chromium.base.h.a("net_auth", "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: USE_CREDENTIALS permission not granted. Aborting authentication.", new Object[0]);
            k.b().a(this.a.a, this.b, -343, null);
            return;
        L16:
            d r0 = this.a;
            Account r4 = r12[0];
            r0.e = r4;
            r0.b.getAuthToken(r4, r0.d, r0.c, true, new b(this.b, r0), new Handler(ThreadUtils.d()));
            return;
        L18:
            e = move-exception;
            org.chromium.base.h.g("net_auth", "ERR_UNEXPECTED: Error while attempting to retrieve accounts.", new Object[]{e});
            k.b().a(this.a.a, this.b, -9, null);
        }
    }

    @VisibleForTesting
    class b implements AccountManagerCallback<Bundle> {
        private final d a;
        final /* synthetic */ HttpNegotiateAuthenticator b;

        class a extends BroadcastReceiver {
            final /* synthetic */ Context a;
            final /* synthetic */ b b;

            a(b r1, Context r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context r8, Intent r9) {
                this.a.unregisterReceiver(this);
                AccountManager r0 = b.a(this.b).b;
                Account r1 = b.a(this.b).e;
                String r2 = b.a(this.b).d;
                Bundle r3 = b.a(this.b).c;
                b r10 = this.b;
                r0.getAuthToken(r1, r2, r3, true, new b(r10.b, b.a(r10)), null);
            }
        }

        public b(HttpNegotiateAuthenticator r1, d r2) {
            this.b = r1;
            this.a = r2;
        }

        static /* synthetic */ d a(b r0) {
            return r0.a;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Bundle> r9) {
            Bundle r10 = r9.getResult();     // Catch: IOException -> L8 AuthenticatorException -> L10 Throwable -> L12
            if (r10.containsKey(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK) == false) goto L6;
            Context r11 = org.chromium.base.c.d();
            r11.registerReceiver(new a(this, r11), new IntentFilter("android.accounts.LOGIN_ACCOUNTS_CHANGED"));
            return;
        L6:
            HttpNegotiateAuthenticator.a(this.b, r10, this.a);
            return;
        L12:
            e = move-exception;
            org.chromium.base.h.g("net_auth", "ERR_UNEXPECTED: Error while attempting to obtain a token.", new Object[]{e});
            k.b().a(this.a.a, this.b, -9, null);
        }
    }

    interface c {
        void a(long r1, HttpNegotiateAuthenticator r3, int r4, String r5);
    }

    static class d {
        public long a;
        public AccountManager b;
        public Bundle c;
        public String d;
        public Account e;

        d() {
        }
    }

    static {
    }

    protected HttpNegotiateAuthenticator(String r1) {
        this.b = r1;
    }

    static /* synthetic */ void a(HttpNegotiateAuthenticator r0, Bundle r1, d r2) {
        r0.c(r1, r2);
    }

    private void c(Bundle r9, d r10) {
        this.a = r9.getBundle("spnegoContext");
        switch(r9.getInt("spnegoResult", 1)) {
            case 0: goto L14;
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L6;
            case 9: goto L5;
            default: goto L13;
        };
    L5:
        int r6 = -329;
    L15:
        k.b().a(r10.a, this, r6, r9.getString("authtoken"));
        return;
    L6:
        r6 = -344;
        goto L15
    L7:
        r6 = -341;
        goto L15
    L8:
        r6 = -339;
        goto L15
    L9:
        r6 = -338;
        goto L15
    L10:
        r6 = -320;
        goto L15
    L11:
        r6 = -342;
        goto L15
    L12:
        r6 = -3;
        goto L15
    L13:
        r6 = -9;
        goto L15
    L14:
        r6 = 0;
        goto L15
    }

    @VisibleForTesting
    @CalledByNative
    static HttpNegotiateAuthenticator create(String r1) {
        return new HttpNegotiateAuthenticator(r1);
    }

    private void d(Context r17, Activity r18, d r19, String[] r20) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        String r4 = "android.permission.MANAGE_ACCOUNTS";
    L10:
        if (b(r17, r4, r1) == false) goto L13;
        org.chromium.base.h.a("net_auth", "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: %s permission not granted. Aborting authentication", new Object[]{r4});
        k.b().a(r19.a, this, -343, null);
        return;
    L13:
        r19.b.getAuthTokenByFeatures(this.b, r19.d, r20, r18, null, r19.c, new b(this, r19), new Handler(ThreadUtils.d()));
        return;
    L8:
        r4 = "android.permission.GET_ACCOUNTS";
        goto L10
    L5:
        r1 = false;
        goto L6
    }

    private void e(Context r8, d r9, String[] r10) {
        if (b(r8, "android.permission.GET_ACCOUNTS", true) == false) goto L6;
        org.chromium.base.h.a("net_auth", "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: GET_ACCOUNTS permission not granted. Aborting authentication.", new Object[0]);
        k.b().a(r9.a, this, -343, null);
        return;
    L6:
        r9.b.getAccountsByTypeAndFeatures(this.b, r10, new a(this, r9), new Handler(ThreadUtils.d()));
    }

    @VisibleForTesting
    boolean b(Context r3, String r4, boolean r5) {
        if (r5 == false) goto L8;
        if (Build.VERSION.SDK_INT < 23) goto L8;
        return false;
    L8:
        if (r3.checkPermission(r4, Process.myPid(), Process.myUid()) == 0) goto L11;
        return true;
    L11:
        return false;
    }

    @VisibleForTesting
    @CalledByNative
    void getNextAuthToken(long r5, String r7, String r8, boolean r9) {
        Context r0 = org.chromium.base.c.d();
        d r1 = new d();
        r1.d = "SPNEGO:HOSTBASED:" + r7;
        r1.b = AccountManager.get(r0);
        r1.a = r5;
        String[] r6 = {"SPNEGO"};
        Bundle r10 = new Bundle();
        r1.c = r10;
        if (r8 == null) goto L5;
        r10.putString("incomingAuthToken", r8);
    L5:
        Bundle r11 = this.a;
        if (r11 == null) goto L8;
        r1.c.putBundle("spnegoContext", r11);
    L8:
        r1.c.putBoolean("canDelegate", r9);
        Activity r12 = ApplicationStatus.c();
        if (r12 != null) goto L11;
        e(r0, r1, r6);
        return;
    L11:
        d(r0, r12, r1, r6);
    }
}
