package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.text.TextUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzan implements zzd {
    private final Application zza;
    private final zzap zzb;
    private final Executor zzc;

    public zzan(Application r1, zzap r2, Executor r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzd
    public final Executor zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzd
    public final boolean zzb(String r6, JSONObject r7) {
        int r0 = r6.hashCode();
        int r2 = 0;
        if (r0 == 94746189) goto L11;
        if (r0 == 113399775) goto L8;
    L13:
        byte r8 = -1;
    L14:
        if (r8 == 0) goto L32;
        if (r8 == 1) goto L17;
        return false;
    L17:
        JSONArray r9 = r7.optJSONArray("keys");
        if (r9 != null) goto L20;
    L30:
        r7.toString();
    L31:
        return true;
    L20:
        if (r9.length() == 0) goto L30;
        HashSet r10 = new HashSet();
        int r1 = r9.length();
    L23:
        if (r2 >= r1) goto L29;
        String r3 = r9.optString(r2);
        if (TextUtils.isEmpty(r3) == true) goto L28;
        r10.add(r3);
    L28:
        r2 = r2 + 1;
        goto L23
    L29:
        zzco.zzb(this.zza, r10);
        goto L31
    L32:
        zzcn r4 = new zzcn(this.zza);
        Iterator<String> r11 = r7.keys();
    L34:
        if (r11.hasNext() == false) goto L38;
        String r5 = r11.next();
        Object r12 = r7.opt(r5);
        String.valueOf(r12);
        if (r4.zzc(r5, r12) == false) goto L34;
        this.zzb.zzd().add(r5);
        goto L34
    L38:
        this.zzb.zzf();
        r4.zzb();
        return true;
    L8:
        if (r6.equals("write") == false) goto L13;
        r8 = 0;
        goto L14
    L11:
        if (r6.equals("clear") == false) goto L13;
        r8 = 1;
        goto L14
    }
}
