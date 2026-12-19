package com.google.android.gms.internal.consent_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcn {
    private final Context zza;
    private final Map zzb;

    public zzcn(Context r2) {
        this.zzb = new HashMap();
        this.zza = r2;
    }

    static /* bridge */ /* synthetic */ SharedPreferences.Editor zza(zzcn r0, String r1) {
        return r0.zzd(r1);
    }

    private final SharedPreferences.Editor zzd(String r4) {
        if (this.zzb.containsKey(r4) == true) goto L6;
        this.zzb.put(r4, this.zza.getSharedPreferences(r4, 0).edit());
    L6:
        return (SharedPreferences.Editor) this.zzb.get(r4);
    }

    public final void zzb() {
        Iterator r0 = this.zzb.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((SharedPreferences.Editor) r0.next()).apply();
        goto L4
    }

    public final boolean zzc(String r5, @Nullable Object r6) {
        zzcm r7 = zzco.zza(this.zza, r5);
        if (r7 != null) goto L5;
        return false;
    L5:
        SharedPreferences.Editor r1 = zzd(r7.zza);
        if ((r6 instanceof Integer) == false) goto L9;
        r1.putInt(r7.zzb, ((Integer) r6).intValue());
        return true;
    L9:
        if ((r6 instanceof Long) == false) goto L12;
        r1.putLong(r7.zzb, ((Long) r6).longValue());
        return true;
    L12:
        if ((r6 instanceof Double) == false) goto L16;
        String r8 = r7.zzb;
        float r9 = ((Double) r6).floatValue();
    L14:
        r1.putFloat(r8, r9);
        return true;
    L16:
        if ((r6 instanceof Float) == false) goto L19;
        r8 = r7.zzb;
        r9 = ((Float) r6).floatValue();
        goto L14
    L19:
        if ((r6 instanceof Boolean) == false) goto L22;
        r1.putBoolean(r7.zzb, ((Boolean) r6).booleanValue());
        return true;
    L22:
        if ((r6 instanceof String) == false) goto L26;
        r1.putString(r7.zzb, (String) r6);
        return true;
    L26:
        return false;
    }
}
