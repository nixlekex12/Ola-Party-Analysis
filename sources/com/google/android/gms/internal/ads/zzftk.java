package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzftk {

    @VisibleForTesting
    final zzftn zza;

    @VisibleForTesting
    final boolean zzb;

    private zzftk(zzftn r1) {
        this.zza = r1;
        if (r1 == null) goto L5;
        boolean r2 = true;
    L6:
        this.zzb = r2;
        return;
    L5:
        r2 = false;
        goto L6
    }

    public static zzftk zzb(Context r3, String r4, String r5) {
        IBinder r6 = DynamiteModule.load(r3, DynamiteModule.PREFER_REMOTE, ModuleDescriptor.MODULE_ID).instantiate("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");     // Catch: Exception -> L16
        if (r6 != null) goto L7;
        zzftn r1 = null;
    L11:
        r1.zze(ObjectWrapper.wrap(r3), r4, null);     // Catch: Throwable -> L19 Throwable -> L19 Throwable -> L19 Throwable -> L19
        Log.i("GASS", "GassClearcutLogger Initialized.");     // Catch: Throwable -> L19 Throwable -> L19 Throwable -> L19 Throwable -> L19
        return new zzftk(r1);
    L7:
        IInterface r2 = r6.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");     // Catch: Exception -> L16
        if ((r2 instanceof zzftn) == false) goto L10;
        r1 = (zzftn) r2;     // Catch: Exception -> L16
        goto L11
    L10:
        r1 = new zzftl(r6);     // Catch: Exception -> L16
        goto L11
    L16:
        e = move-exception;
        throw new zzfsm(e);     // Catch: Throwable -> L19 Throwable -> L19 Throwable -> L19 Throwable -> L19
    L13:
        e = move-exception;
        throw new zzfsm(e);     // Catch: Exception -> L16
    L20:
        return new zzftk(new zzfto());
    }

    public static zzftk zzc() {
        return new zzftk(new zzfto());
    }

    public final zzftj zza(byte[] r3) {
        return new zzftj(this, r3, null);
    }
}
