package com.google.android.gms.ads.internal.util.client;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzq {
    public static Context zza(Context r0) throws zzp {
        return zzc(r0).getModuleContext();
    }

    public static Object zzb(Context r0, String r1, zzo r2) throws zzp {
        return r2.zza(zzc(r0).instantiate(r1));
    L4:
        e = move-exception;
        throw new zzp(e);
    }

    private static DynamiteModule zzc(Context r2) throws zzp {
        return DynamiteModule.load(r2, DynamiteModule.PREFER_REMOTE, ModuleDescriptor.MODULE_ID);
    L4:
        e = move-exception;
        throw new zzp(e);
    }
}
