package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfqh {
    private final HashMap zza;
    private final HashMap zzb;
    private final HashMap zzc;
    private final HashSet zzd;
    private final HashSet zze;
    private final HashSet zzf;
    private final HashMap zzg;
    private final Map zzh;
    private boolean zzi;

    public zzfqh() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
        this.zzc = new HashMap();
        this.zzd = new HashSet();
        this.zze = new HashSet();
        this.zzf = new HashSet();
        this.zzg = new HashMap();
        this.zzh = new WeakHashMap();
    }

    public final View zza(String r2) {
        return (View) this.zzc.get(r2);
    }

    public final zzfqg zzb(View r3) {
        zzfqg r0 = (zzfqg) this.zzb.get(r3);
        if (r0 == null) goto L5;
        this.zzb.remove(r3);
    L5:
        return r0;
    }

    public final String zzc(String r2) {
        return (String) this.zzg.get(r2);
    }

    public final String zzd(View r3) {
        if (this.zza.size() != 0) goto L6;
        return null;
    L6:
        String r0 = (String) this.zza.get(r3);
        if (r0 == null) goto L9;
        this.zza.remove(r3);
    L9:
        return r0;
    }

    public final HashSet zze() {
        return this.zzf;
    }

    public final HashSet zzf() {
        return this.zze;
    }

    public final void zzg() {
        this.zza.clear();
        this.zzb.clear();
        this.zzc.clear();
        this.zzd.clear();
        this.zze.clear();
        this.zzf.clear();
        this.zzg.clear();
        this.zzi = false;
    }

    public final void zzh() {
        this.zzi = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzi() {
        zzfpe r0 = zzfpe.zza();
        if (r0 == null) goto L47;
        Iterator r1 = r0.zzb().iterator();
    L6:
        if (r1.hasNext() == false) goto L75;
        zzfon r2 = (zzfon) r1.next();
        View r3 = r2.zzf();
        if (r2.zzj() == false) goto L6;
        String r4 = r2.zzh();
        if (r3 != null) goto L11;
        this.zzf.add(r4);
        this.zzg.put(r4, "noAdView");
        goto L6
    L11:
        String r5 = null;
        if (r3.isAttachedToWindow() == true) goto L15;
        r5 = "notAttached";
    L34:
        if (r5 == null) goto L35;
        if (r5 == "noWindowFocus") goto L6;
        this.zzf.add(r4);
        this.zzc.put(r4, r3);
        this.zzg.put(r4, r5);
        goto L6
    L35:
        this.zze.add(r4);
        this.zza.put(r3, r4);
        Iterator r6 = r2.zzi().iterator();
    L37:
        if (r6.hasNext() == false) goto L6;
        zzfph r7 = (zzfph) r6.next();
        View r8 = (View) r7.zzb().get();
        if (r8 == null) goto L37;
        zzfqg r9 = (zzfqg) this.zzb.get(r8);
        if (r9 != null) goto L42;
        this.zzb.put(r8, new zzfqg(r7, r2.zzh()));
        goto L37
    L42:
        r9.zzc(r2.zzh());
        goto L37
    L15:
        if (r3.hasWindowFocus() == false) goto L18;
        this.zzh.remove(r3);
        Boolean r10 = Boolean.FALSE;
    L22:
        if (r10.booleanValue() == false) goto L24;
        r5 = "noWindowFocus";
        goto L34
    L24:
        HashSet r11 = new HashSet();
        View r12 = r3;
    L25:
        if (r12 == null) goto L33;
        String r13 = zzfqe.zza(r12);
        if (r13 != null) goto L28;
        r11.add(r12);
        Object r14 = r12.getParent();
        if ((r14 instanceof View) == true) goto L31;
        r12 = null;
        goto L25
    L31:
        r12 = (View) r14;
        goto L25
    L28:
        r5 = r13;
        goto L34
    L33:
        this.zzd.addAll(r11);
        goto L34
    L18:
        if (this.zzh.containsKey(r3) == false) goto L20;
        r10 = (Boolean) this.zzh.get(r3);
        goto L22
    L20:
        Map r15 = this.zzh;
        Boolean r16 = Boolean.FALSE;
        r15.put(r3, r16);
        r10 = r16;
        goto L22
    L75:
        return;
    }

    public final boolean zzj(View r3) {
        if (this.zzh.containsKey(r3) == false) goto L6;
        this.zzh.put(r3, Boolean.TRUE);
        return false;
    L6:
        return true;
    }

    public final int zzk(View r2) {
        if (this.zzd.contains(r2) == false) goto L7;
        return 1;
    L7:
        if (this.zzi == false) goto L10;
        return 2;
    L10:
        return 3;
    }
}
