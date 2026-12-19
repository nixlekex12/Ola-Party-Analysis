package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes2.dex */
public class AccountAccessor extends IAccountAccessor.Stub {
    @Nullable
    @KeepForSdk
    public static Account getAccountBinderSafe(@NonNull IAccountAccessor r4) {
        Account r0 = null;
        if (r4 == null) goto L13;
        long r1 = Binder.clearCallingIdentity();
        r0 = r4.zzb();     // Catch: Throwable -> L7 RemoteException -> L9
    L6:
        Binder.restoreCallingIdentity(r1);
        goto L13
    L9:
        Log.w("AccountAccessor", "Remote account accessor probably died");     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        Binder.restoreCallingIdentity(r1);
        throw th;
    L13:
        return r0;
    }

    public final boolean equals(@Nullable Object r1) {
        throw null;
    }

    @Override // com.google.android.gms.common.internal.IAccountAccessor
    @NonNull
    public final Account zzb() {
        throw null;
    }
}
