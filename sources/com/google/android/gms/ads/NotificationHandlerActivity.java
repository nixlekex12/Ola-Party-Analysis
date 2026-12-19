package com.google.android.gms.ads;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.util.client.zzm;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.ads.zzbrb;
import com.google.android.gms.internal.ads.zzbuz;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class NotificationHandlerActivity extends Activity {
    public NotificationHandlerActivity() {
    }

    @Override // android.app.Activity
    protected final void onCreate(@Nullable Bundle r2) {
        super.onCreate(r2);
        zzbuz r3 = zzay.zza().zzm(this, new zzbrb());     // Catch: RemoteException -> L9
        if (r3 != null) goto L7;
        zzm.zzg("OfflineUtils is null");     // Catch: RemoteException -> L9
        return;
    L7:
        r3.zze(getIntent());     // Catch: RemoteException -> L9
        return;
    L9:
        e = move-exception;
        zzm.zzg("RemoteException calling handleNotificationIntent: ".concat(e.toString()));
    }

    @Override // android.app.Activity
    protected final void onResume() {
        super.onResume();
        finish();
    }
}
