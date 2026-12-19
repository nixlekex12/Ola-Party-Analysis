package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: loaded from: classes2.dex */
public final class zbn {

    @Nullable
    private static zbn zbd;

    @VisibleForTesting
    final Storage zba;

    @Nullable
    @VisibleForTesting
    GoogleSignInAccount zbb;

    @Nullable
    @VisibleForTesting
    GoogleSignInOptions zbc;

    static {
    }

    private zbn(Context r2) {
        Storage r3 = Storage.getInstance(r2);
        this.zba = r3;
        this.zbb = r3.getSavedDefaultGoogleSignInAccount();
        this.zbc = r3.getSavedDefaultGoogleSignInOptions();
    }

    public static synchronized zbn zbc(@NonNull Context r1) {
        monitor-enter(zbn.class);
        zbn r2 = zbf(r1.getApplicationContext());     // Catch: Throwable -> L7
        monitor-exit(zbn.class);
        return r2;
    L7:
        th = move-exception;
        throw th;
    }

    private static synchronized zbn zbf(Context r2) {
        monitor-enter(zbn.class);
        zbn r1 = zbd;     // Catch: Throwable -> L11
        if (r1 == null) goto L8;
        monitor-exit(zbn.class);
        return r1;
    L8:
        zbn r3 = new zbn(r2);     // Catch: Throwable -> L11
        zbd = r3;     // Catch: Throwable -> L11
        monitor-exit(zbn.class);
        return r3;
    L11:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized GoogleSignInAccount zba() {
        monitor-enter(this);
        GoogleSignInAccount r0 = this.zbb;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized GoogleSignInOptions zbb() {
        monitor-enter(this);
        GoogleSignInOptions r0 = this.zbc;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zbd() {
        monitor-enter(this);
        this.zba.clear();     // Catch: Throwable -> L6
        this.zbb = null;     // Catch: Throwable -> L6
        this.zbc = null;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zbe(GoogleSignInOptions r2, GoogleSignInAccount r3) {
        monitor-enter(this);
        this.zba.saveDefaultGoogleSignInAccount(r3, r2);     // Catch: Throwable -> L6
        this.zbb = r3;     // Catch: Throwable -> L6
        this.zbc = r2;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
