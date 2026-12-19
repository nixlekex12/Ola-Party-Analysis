package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfqo implements zzfpn {
    private static final zzfqo zza = null;
    private static final Handler zzb = null;
    private static Handler zzc;
    private static final Runnable zzd = null;
    private static final Runnable zze = null;
    private final List zzf;
    private int zzg;
    private boolean zzh;
    private final List zzi;
    private final zzfpp zzj;
    private final zzfqh zzk;
    private final zzfqi zzl;
    private long zzm;

    static {
        zza = new zzfqo();
        zzb = new Handler(Looper.getMainLooper());
        zzc = null;
        zzd = new zzfqk();
        zze = new zzfql();
    }

    zzfqo() {
        this.zzf = new ArrayList();
        this.zzh = false;
        this.zzi = new ArrayList();
        this.zzk = new zzfqh();
        this.zzj = new zzfpp();
        this.zzl = new zzfqi(new zzfqr());
    }

    static /* bridge */ /* synthetic */ Handler zzb() {
        return zzc;
    }

    static /* bridge */ /* synthetic */ zzfqi zzc(zzfqo r0) {
        return r0.zzl;
    }

    public static zzfqo zzd() {
        return zza;
    }

    static /* bridge */ /* synthetic */ Runnable zze() {
        return zze;
    }

    static /* bridge */ /* synthetic */ Runnable zzf() {
        return zzd;
    }

    static /* bridge */ /* synthetic */ void zzg(zzfqo r10) {
        r10.zzg = 0;
        r10.zzi.clear();
        r10.zzh = false;
        Iterator r0 = zzfpe.zza().zzb().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        zzfon r1 = (zzfon) r0.next();
        goto L4
    L6:
        r10.zzm = System.nanoTime();
        r10.zzk.zzi();
        long r2 = System.nanoTime();
        zzfpo r5 = r10.zzj.zza();
        if (r10.zzk.zze().size() <= 0) goto L21;
        Iterator r3 = r10.zzk.zze().iterator();
    L10:
        if (r3.hasNext() == false) goto L21;
        String r4 = (String) r3.next();
        JSONObject r6 = r5.zza(null);
        View r7 = r10.zzk.zza(r4);
        zzfpo r8 = r10.zzj.zzb();
        String r9 = r10.zzk.zzc(r4);
        if (r9 == null) goto L19;
        JSONObject r11 = r8.zza(r7);
        zzfpy.zzb(r11, r4);
        r11.put("notVisibleReason", r9);     // Catch: JSONException -> L16
    L18:
        zzfpy.zzc(r6, r11);
    L16:
        e = move-exception;
        zzfpz.zza("Error with setting not visible reason", e);
    L19:
        zzfpy.zzf(r6);
        HashSet r12 = new HashSet();
        r12.add(r4);
        r10.zzl.zzc(r6, r12, r2);
    L21:
        if (r10.zzk.zzf().size() <= 0) goto L23;
        JSONObject r13 = r5.zza(null);
        r10.zzk(null, r5, r13, 1, false);
        zzfpy.zzf(r13);
        r10.zzl.zzd(r13, r10.zzk.zzf(), r2);
    L24:
        r10.zzk.zzg();
        long r14 = System.nanoTime() - r10.zzm;
        if (r10.zzf.size() <= 0) goto L32;
        Iterator r15 = r10.zzf.iterator();
    L28:
        if (r15.hasNext() == false) goto L44;
        zzfqn r16 = (zzfqn) r15.next();
        TimeUnit.NANOSECONDS.toMillis(r14);
        r16.zzb();
        if ((r16 instanceof zzfqm) == false) goto L28;
        ((zzfqm) r16).zza();
        goto L28
    L44:
        return;
    L32:
        return;
    L23:
        r10.zzl.zzb();
        goto L24
    }

    private final void zzk(View r8, zzfpo r9, JSONObject r10, int r11, boolean r12) {
        if (r11 != 1) goto L5;
        boolean r5 = true;
    L6:
        r9.zzb(r8, r10, this, r5, r12);
        return;
    L5:
        r5 = false;
        goto L6
    }

    private static final void zzl() {
        Handler r0 = zzc;
        if (r0 == null) goto L6;
        r0.removeCallbacks(zze);
        zzc = null;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzfpn
    public final void zza(View r10, zzfpo r11, JSONObject r12, boolean r13) {
        if (zzfqe.zza(r10) != null) goto L38;
        int r5 = this.zzk.zzk(r10);
        if (r5 == 3) goto L39;
        JSONObject r4 = r11.zza(r10);
        zzfpy.zzc(r12, r4);
        String r14 = this.zzk.zzd(r10);
        if (r14 == null) goto L15;
        zzfpy.zzb(r4, r14);
        r4.put("hasWindowFocus", Boolean.valueOf(this.zzk.zzj(r10)));     // Catch: JSONException -> L12
    L14:
        this.zzk.zzh();
    L32:
        this.zzg++;
        return;
    L12:
        e = move-exception;
        zzfpz.zza("Error with setting has window focus", e);
        goto L14
    L15:
        zzfqg r15 = this.zzk.zzb(r10);
        if (r15 == null) goto L25;
        zzfph r2 = r15.zza();
        JSONArray r3 = new JSONArray();
        ArrayList r16 = r15.zzb();
        int r6 = r16.size();
        int r7 = 0;
    L18:
        if (r7 >= r6) goto L36;
        r3.put((String) r16.get(r7));
        r7 = r7 + 1;
        goto L18
    L36:
        r4.put("isFriendlyObstructionFor", r3);     // Catch: JSONException -> L22
        r4.put("friendlyObstructionClass", r2.zzd());     // Catch: JSONException -> L22
        r4.put("friendlyObstructionPurpose", r2.zza());     // Catch: JSONException -> L22
        r4.put("friendlyObstructionReason", r2.zzc());     // Catch: JSONException -> L22
    L24:
        boolean r17 = true;
    L26:
        if (r13 == true) goto L30;
        if (r17 == true) goto L30;
        boolean r8 = false;
    L31:
        zzk(r10, r11, r4, r5, r8);
    L30:
        r8 = true;
    L22:
        e = move-exception;
        zzfpz.zza("Error with setting friendly obstruction", e);
        goto L24
    L25:
        r17 = false;
        goto L26
    L39:
        return;
    }

    public final void zzh() {
        zzl();
    }

    public final void zzi() {
        if (zzc != null) goto L6;
        Handler r0 = new Handler(Looper.getMainLooper());
        zzc = r0;
        r0.post(zzd);
        zzc.postDelayed(zze, 200);
        return;
    }

    public final void zzj() {
        zzl();
        this.zzf.clear();
        zzb.post(new zzfqj(this));
    }
}
