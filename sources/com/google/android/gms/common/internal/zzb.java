package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
final class zzb extends com.google.android.gms.internal.common.zzi {
    final /* synthetic */ BaseGmsClient zza;

    public zzb(BaseGmsClient r1, Looper r2) {
        this.zza = r1;
        super(r2);
    }

    private static final void zza(Message r0) {
        zzc r1 = (zzc) r0.obj;
        r1.zzc();
        r1.zzg();
    }

    private static final boolean zzb(Message r2) {
        int r3 = r2.what;
        if (r3 == 2) goto L10;
        if (r3 == 1) goto L10;
        if (r3 == 7) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r8) {
        if (this.zza.zzd.get() != r8.arg1) goto L5;
        int r0 = r8.what;
        if (r0 == 1) goto L18;
        if (r0 == 7) goto L18;
        if (r0 != 4) goto L16;
        if (this.zza.enableLocalFallback() == false) goto L18;
    L16:
        if (r8.what == 5) goto L18;
    L19:
        int r1 = r8.what;
        PendingIntent r6 = null;
        if (r1 != 4) goto L34;
        BaseGmsClient.zzg(this.zza, new ConnectionResult(r8.arg2));
        if (BaseGmsClient.zzo(this.zza) == false) goto L28;
        BaseGmsClient r9 = this.zza;
        if (BaseGmsClient.zzm(r9) == true) goto L28;
        BaseGmsClient.zzi(r9, 3, null);
        return;
    L28:
        BaseGmsClient r10 = this.zza;
        if (BaseGmsClient.zza(r10) == null) goto L31;
        ConnectionResult r11 = BaseGmsClient.zza(r10);
    L32:
        this.zza.zzc.onReportServiceBinding(r11);
        this.zza.onConnectionFailed(r11);
        return;
    L31:
        r11 = new ConnectionResult(8);
        goto L32
    L34:
        if (r1 != 5) goto L41;
        BaseGmsClient r12 = this.zza;
        if (BaseGmsClient.zza(r12) == null) goto L38;
        ConnectionResult r13 = BaseGmsClient.zza(r12);
    L39:
        this.zza.zzc.onReportServiceBinding(r13);
        this.zza.onConnectionFailed(r13);
        return;
    L38:
        r13 = new ConnectionResult(8);
        goto L39
    L41:
        if (r1 != 3) goto L48;
        Object r2 = r8.obj;
        if ((r2 instanceof PendingIntent) == false) goto L45;
        r6 = (PendingIntent) r2;
    L45:
        ConnectionResult r3 = new ConnectionResult(r8.arg2, r6);
        this.zza.zzc.onReportServiceBinding(r3);
        this.zza.onConnectionFailed(r3);
        return;
    L48:
        if (r1 != 6) goto L55;
        BaseGmsClient.zzi(this.zza, 5, null);
        BaseGmsClient r4 = this.zza;
        if (BaseGmsClient.zzb(r4) == null) goto L52;
        BaseGmsClient.zzb(r4).onConnectionSuspended(r8.arg2);
    L52:
        this.zza.onConnectionSuspended(r8.arg2);
        BaseGmsClient.zzn(this.zza, 5, 1, null);
        return;
    L55:
        if (r1 != 2) goto L62;
        if (this.zza.isConnected() == true) goto L62;
        zza(r8);
        return;
    L62:
        if (zzb(r8) == false) goto L65;
        ((zzc) r8.obj).zze();
        return;
    L65:
        Log.wtf("GmsClient", "Don't know how to handle message: " + r8.what, new Exception());
        return;
    L18:
        if (this.zza.isConnecting() == true) goto L19;
        zza(r8);
        return;
    L5:
        if (zzb(r8) == false) goto L69;
        zza(r8);
        return;
    }
}
