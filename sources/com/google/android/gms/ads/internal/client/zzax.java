package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgf;
import com.google.android.gms.internal.ads.zzbgt;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzax {

    @Nullable
    private static final zzce zza = null;

    static {
        zzce r0 = null;
        Object r1 = zzaw.class.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L15
        if ((r1 instanceof IBinder) == true) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("ClientApi class is not an instance of IBinder.");     // Catch: Exception -> L15
    L16:
        zza = r0;
        return;
    L6:
        IBinder r2 = (IBinder) r1;     // Catch: Exception -> L15
        if (r2 == null) goto L16;
        IInterface r3 = r2.queryLocalInterface("com.google.android.gms.ads.internal.client.IClientApi");     // Catch: Exception -> L15
        if ((r3 instanceof zzce) == false) goto L13;
        zzce r4 = (zzce) r3;     // Catch: Exception -> L15
    L12:
        r0 = r4;
        goto L16
    L13:
        r4 = new zzcc(r2);     // Catch: Exception -> L15
    L15:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to instantiate ClientApi class.");
        goto L16
    }

    zzax() {
    }

    @Nullable
    private final Object zze() {
        zzce r0 = zza;
        if (r0 != null) goto L11;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("ClientApi class cannot be loaded.");
        return null;
    L11:
        return zzb(r0);
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Cannot invoke local loader using ClientApi class.", e);
        return null;
    }

    @Nullable
    private final Object zzf() {
        return zzc();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Cannot invoke remote loader.", e);
        return null;
    }

    @NonNull
    protected abstract Object zza();

    @Nullable
    protected abstract Object zzb(zzce r1) throws RemoteException;

    @Nullable
    protected abstract Object zzc() throws RemoteException;

    public final Object zzd(Context r9, boolean r10) {
        if (r10 == true) goto L7;
        zzay.zzb();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzt(r9, 12451000) == true) goto L7;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Google Play Services is not available.");
        r10 = true;
    L7:
        boolean r3 = false;
        if (DynamiteModule.getLocalVersion(r9, ModuleDescriptor.MODULE_ID) <= DynamiteModule.getRemoteVersion(r9, ModuleDescriptor.MODULE_ID)) goto L10;
        boolean r1 = false;
    L11:
        boolean r2 = !r1;
        zzbep.zza(r9);
        if (((Boolean) zzbgf.zza.zze()).booleanValue() == false) goto L15;
    L13:
        boolean r11 = false;
    L18:
        if (r3 == false) goto L23;
        Object r12 = zze();
        if (r12 != null) goto L31;
        if (r11 == true) goto L31;
        r12 = zzf();
    L31:
        if (r12 == null) goto L33;
        return r12;
    L33:
        return zza();
    L23:
        Object r13 = zzf();
        if (r13 == null) goto L26;
    L28:
        if (r13 != null) goto L30;
        r12 = zze();
        goto L31
    L30:
        r12 = r13;
        goto L31
    L26:
        if (zzay.zze().nextInt(((Long) zzbgt.zza.zze()).intValue()) != 0) goto L28;
        Bundle r6 = new Bundle();
        r6.putString("action", "dynamite_load");
        r6.putInt("is_missing", 1);
        zzay.zzb().zzo(r9, zzay.zzc().afmaVersion, "gmob-apps", r6, true);
        goto L28
    L15:
        if (((Boolean) zzbgf.zzb.zze()).booleanValue() == false) goto L17;
        r11 = true;
        r3 = true;
        goto L18
    L17:
        r3 = r10 | r2;
        goto L13
    L10:
        r1 = true;
        goto L11
    }
}
