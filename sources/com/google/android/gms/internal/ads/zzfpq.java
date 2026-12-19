package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpq implements zzfpo {
    private final zzfpo zza;

    public zzfpq(zzfpo r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfpo
    public final JSONObject zza(View r4) {
        boolean r5 = false;
        JSONObject r0 = zzfpy.zza(0, 0, 0, 0);
        int r1 = zzfqb.zzb();
        int r2 = r1 - 1;
        if (r1 == 0) goto L13;
        if (r2 != 0) goto L14;
        r5 = true;
    L14:
        r0.put("noOutputDevice", r5);     // Catch: JSONException -> L9
    L11:
        return r0;
    L9:
        e = move-exception;
        zzfpz.zza("Error with setting output device status", e);
        goto L11
    L13:
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzfpo
    public final void zzb(View r7, JSONObject r8, zzfpn r9, boolean r10, boolean r11) {
        ArrayList r12 = new ArrayList();
        zzfpe r13 = zzfpe.zza();
        if (r13 == null) goto L31;
        Collection r14 = r13.zzb();
        int r0 = r14.size();
        IdentityHashMap r1 = new IdentityHashMap((r0 + r0) + 3);
        Iterator r15 = r14.iterator();
    L6:
        if (r15.hasNext() == false) goto L31;
        View r2 = ((zzfon) r15.next()).zzf();
        if (r2 == null) goto L6;
        if (r2.isAttachedToWindow() == false) goto L6;
        if (r2.isShown() == false) goto L6;
        View r3 = r2;
    L14:
        if (r3 == null) goto L21;
        if (r3.getAlpha() == 0.0f) goto L6;
        Object r4 = r3.getParent();
        if ((r4 instanceof View) == true) goto L19;
        r3 = null;
        goto L14
    L19:
        r3 = (View) r4;
        goto L14
    L21:
        View r5 = r2.getRootView();
        if (r5 == null) goto L6;
        if (r1.containsKey(r5) == true) goto L6;
        r1.put(r5, r5);
        float r6 = r5.getZ();
        int r16 = r12.size();
    L26:
        if (r16 <= 0) goto L30;
        int r17 = r16 - 1;
        if (((View) r12.get(r17)).getZ() <= r6) goto L30;
        r16 = r17;
    L30:
        r12.add(r16, r5);
    L31:
        int r18 = r12.size();
        int r19 = 0;
    L32:
        if (r19 >= r18) goto L34;
        r9.zza((View) r12.get(r19), this.zza, r8, r11);
        r19 = r19 + 1;
        goto L32
    }
}
