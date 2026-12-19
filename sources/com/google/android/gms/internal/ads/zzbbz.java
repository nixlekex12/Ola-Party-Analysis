package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbbz {
    private final zzbbo zza;
    private final int zzb;
    private String zzc;
    private final int zzd;

    public zzbbz(int r1, int r2, int r3) {
        this.zzb = r1;
        if (r2 > 64) goto L5;
        if (r2 < 0) goto L5;
    L6:
        if (r3 > 0) goto L8;
        this.zzd = 1;
    L9:
        this.zza = new zzbbx(r2);
        return;
    L8:
        this.zzd = r3;
    L5:
        r2 = 64;
        goto L6
    }

    public final String zza(ArrayList r17, ArrayList r18) {
        Collections.sort(r18, new zzbby(this));
        HashSet r2 = new HashSet();
        int r4 = 0;
    L4:
        if (r4 >= r18.size()) goto L60;
        String[] r5 = Normalizer.normalize((CharSequence) r17.get(((zzbbn) r18.get(r4)).zze()), Normalizer.Form.NFKC).toLowerCase(Locale.US).split("\n");
        if (r5.length == 0) goto L59;
        int r7 = 0;
    L10:
        if (r7 >= r5.length) goto L59;
        String r8 = r5[r7];
        if (r8.contains("'") == false) goto L37;
        StringBuilder r9 = new StringBuilder(r8);
        int r11 = 1;
        boolean r12 = false;
    L14:
        int r13 = r11 + 2;
        if (r13 > r9.length()) goto L32;
        if (r9.charAt(r11) != '\'') goto L31;
        if (r9.charAt(r11 - 1) == ' ') goto L29;
        int r14 = r11 + 1;
        if (r9.charAt(r14) == 's') goto L25;
        if (r9.charAt(r14) != 'S') goto L29;
    L25:
        if (r13 != r9.length()) goto L27;
    L28:
        r9.insert(r11, ' ');
        r11 = r13;
    L30:
        r12 = true;
        goto L31
    L27:
        if (r9.charAt(r13) == ' ') goto L28;
    L29:
        r9.setCharAt(r11, ' ');
    L31:
        r11 = r11 + 1;
        goto L14
    L32:
        if (r12 == false) goto L34;
        String r3 = r9.toString();
    L35:
        if (r3 == null) goto L37;
        this.zzc = r3;
        r8 = r3;
        goto L37
    L34:
        r3 = null;
    L37:
        String[] r6 = zzbbs.zzb(r8, true);
        if (r6.length < this.zzd) goto L58;
        int r10 = 0;
    L42:
        if (r10 >= r6.length) goto L56;
        String r15 = "";
        int r16 = 0;
    L45:
        if (r16 >= this.zzd) goto L52;
        int r19 = r10 + r16;
        if (r19 >= r6.length) goto L56;
        if (r16 <= 0) goto L51;
        r15 = r15.concat(" ");
    L51:
        r15 = r15.concat(String.valueOf(r6[r19]));
        r16 = r16 + 1;
        goto L45
    L52:
        r2.add(r15);
        if (r2.size() >= this.zzb) goto L60;
        r10 = r10 + 1;
    L56:
        if (r2.size() >= this.zzb) goto L60;
    L58:
        r7 = r7 + 1;
    L59:
        r4 = r4 + 1;
    L60:
        zzbbq r20 = new zzbbq();
        Iterator r0 = r2.iterator();
    L62:
        if (r0.hasNext() == false) goto L69;
        r20.zzb.write(this.zza.zzb((String) r0.next()));     // Catch: IOException -> L66
    L66:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error while writing hash to byteStream", e);
    L69:
        return r20.toString();
    }
}
