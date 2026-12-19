package com.google.android.gms.ads;

import android.app.IntentService;
import android.content.Intent;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.util.client.zzm;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.ads.zzbrb;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class AdService extends IntentService {
    public AdService() {
        super("AdService");
    }

    @Override // android.app.IntentService
    protected final void onHandleIntent(@NonNull Intent r3) {
        zzay.zza().zzm(this, new zzbrb()).zze(r3);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        zzm.zzg("RemoteException calling handleNotificationIntent: ".concat(e.toString()));
    }
}
