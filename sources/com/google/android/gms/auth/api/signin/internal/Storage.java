package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class Storage {
    private static final Lock zaa = null;

    @Nullable
    @GuardedBy
    private static Storage zab;
    private final Lock zac;

    @GuardedBy
    private final SharedPreferences zad;

    static {
        zaa = new ReentrantLock();
    }

    @VisibleForTesting
    Storage(Context r3) {
        this.zac = new ReentrantLock();
        this.zad = r3.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    @NonNull
    @KeepForSdk
    public static Storage getInstance(@NonNull Context r2) {
        Preconditions.checkNotNull(r2);
        Lock r0 = zaa;
        r0.lock();
    L9:
        th = move-exception;
        zaa.unlock();
        throw th;
    L4:
        if (zab != null) goto L6;
        zab = new Storage(r2.getApplicationContext());     // Catch: Throwable -> L9
    L6:
        Storage r3 = zab;     // Catch: Throwable -> L9
        r0.unlock();
        return r3;
    }

    private static final String zae(String r1, String r2) {
        return r1 + ":" + r2;
    }

    @KeepForSdk
    public void clear() {
        this.zac.lock();
        this.zad.edit().clear().apply();     // Catch: Throwable -> L6
        this.zac.unlock();
        return;
    L6:
        th = move-exception;
        this.zac.unlock();
        throw th;
    }

    @Nullable
    @KeepForSdk
    public GoogleSignInAccount getSavedDefaultGoogleSignInAccount() {
        String r0 = zaa("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(r0) == true) goto L13;
        String r1 = zaa(zae("googleSignInAccount", r0));
        if (r1 == null) goto L12;
        return GoogleSignInAccount.zab(r1);
    L14:
        return null;
    L12:
        return null;
    L13:
        return null;
    }

    @Nullable
    @KeepForSdk
    public GoogleSignInOptions getSavedDefaultGoogleSignInOptions() {
        String r0 = zaa("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(r0) == true) goto L13;
        String r1 = zaa(zae("googleSignInOptions", r0));
        if (r1 == null) goto L12;
        return GoogleSignInOptions.zab(r1);
    L14:
        return null;
    L12:
        return null;
    L13:
        return null;
    }

    @Nullable
    @KeepForSdk
    public String getSavedRefreshToken() {
        return zaa("refreshToken");
    }

    @KeepForSdk
    public void saveDefaultGoogleSignInAccount(@NonNull GoogleSignInAccount r3, @NonNull GoogleSignInOptions r4) {
        Preconditions.checkNotNull(r3);
        Preconditions.checkNotNull(r4);
        zad("defaultGoogleSignInAccount", r3.zac());
        Preconditions.checkNotNull(r3);
        Preconditions.checkNotNull(r4);
        String r0 = r3.zac();
        zad(zae("googleSignInAccount", r0), r3.zad());
        zad(zae("googleSignInOptions", r0), r4.zaf());
    }

    @Nullable
    protected final String zaa(@NonNull String r3) {
        this.zac.lock();
        String r4 = this.zad.getString(r3, null);     // Catch: Throwable -> L6
        this.zac.unlock();
        return r4;
    L6:
        th = move-exception;
        this.zac.unlock();
        throw th;
    }

    protected final void zab(@NonNull String r2) {
        this.zac.lock();
        this.zad.edit().remove(r2).apply();     // Catch: Throwable -> L6
        this.zac.unlock();
        return;
    L6:
        th = move-exception;
        this.zac.unlock();
        throw th;
    }

    public final void zac() {
        String r1 = zaa("defaultGoogleSignInAccount");
        zab("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return;
    L5:
        zab(zae("googleSignInAccount", r1));
        zab(zae("googleSignInOptions", r1));
    }

    protected final void zad(@NonNull String r2, @NonNull String r3) {
        this.zac.lock();
        this.zad.edit().putString(r2, r3).apply();     // Catch: Throwable -> L6
        this.zac.unlock();
        return;
    L6:
        th = move-exception;
        this.zac.unlock();
        throw th;
    }
}
