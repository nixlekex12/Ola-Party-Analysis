package com.google.android.gms.auth.api.signin;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.internal.zbt;

/* JADX INFO: loaded from: classes2.dex */
public final class RevocationBoundService extends Service {
    public RevocationBoundService() {
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@NonNull Intent r4) {
        if ("com.google.android.gms.auth.api.signin.RevocationBoundService.disconnect".equals(r4.getAction()) == true) goto L10;
        if ("com.google.android.gms.auth.api.signin.RevocationBoundService.clearClientState".equals(r4.getAction()) == true) goto L10;
        Log.w("RevocationService", "Unknown action sent to RevocationBoundService: ".concat(String.valueOf(r4.getAction())));
        return null;
    L10:
        if (Log.isLoggable("RevocationService", 2) == false) goto L13;
        r4.getAction();
    L13:
        return new zbt(this);
    }
}
