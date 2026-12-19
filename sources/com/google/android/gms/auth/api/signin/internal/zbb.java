package com.google.android.gms.auth.api.signin.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.PendingResults;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.StatusPendingResult;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.yy.base.taskexecutor.hook.f;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public final class zbb implements Runnable {
    private static final Logger zba = null;
    private final String zbb;
    private final StatusPendingResult zbc;

    static {
        zba = new Logger("RevokeAccessOperation", new String[0]);
    }

    public zbb(String r2) {
        this.zbb = Preconditions.checkNotEmpty(r2);
        this.zbc = new StatusPendingResult(null);
    }

    public static PendingResult zba(@Nullable String r3) {
        if (r3 == null) goto L4;
        zbb r0 = new zbb(r3);
        f.h(new f(r0, "\u200bcom.google.android.gms.auth.api.signin.internal.zbb", "com.google.android.gms.auth.api.signin.internal.zbb#zba"), "\u200bcom.google.android.gms.auth.api.signin.internal.zbb").start();
        return r0.zbc;
    L4:
        return PendingResults.immediateFailedResult(new Status(4), null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Status r0 = Status.RESULT_INTERNAL_ERROR;
        HttpURLConnection r2 = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.zbb).openConnection();     // Catch: Exception -> L9 IOException -> L11
        r2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");     // Catch: Exception -> L9 IOException -> L11
        int r3 = r2.getResponseCode();     // Catch: Exception -> L9 IOException -> L11
        if (r3 != 200) goto L6;
        r0 = Status.RESULT_SUCCESS;     // Catch: Exception -> L9 IOException -> L11
    L7:
        zba.d("Response Code: " + r3, new Object[0]);     // Catch: Exception -> L9 IOException -> L11
    L15:
        this.zbc.setResult(r0);
        return;
    L6:
        zba.e("Unable to revoke access!", new Object[0]);     // Catch: Exception -> L9 IOException -> L11
    L11:
        e = move-exception;
        zba.e("IOException when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]);
    L9:
        e = move-exception;
        zba.e("Exception when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]);
        goto L15
    }
}
