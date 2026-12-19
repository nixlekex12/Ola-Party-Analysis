package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpr implements zzfpo {
    private final int[] zza;

    public zzfpr() {
        this.zza = new int[2];
    }

    @Override // com.google.android.gms.internal.ads.zzfpo
    public final JSONObject zza(View r5) {
        if (r5 == null) goto L5;
        int[] r1 = this.zza;
        int r2 = r5.getWidth();
        int r3 = r5.getHeight();
        r5.getLocationOnScreen(r1);
        int[] r6 = this.zza;
        return zzfpy.zza(r6[0], r6[1], r2, r3);
    L5:
        return zzfpy.zza(0, 0, 0, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzfpo
    public final void zzb(View r8, JSONObject r9, zzfpn r10, boolean r11, boolean r12) {
        if ((r8 instanceof ViewGroup) == false) goto L24;
        ViewGroup r13 = (ViewGroup) r8;
        int r0 = 0;
        if (r11 == false) goto L22;
        HashMap r14 = new HashMap();
        int r1 = 0;
    L9:
        if (r1 >= r13.getChildCount()) goto L14;
        View r2 = r13.getChildAt(r1);
        ArrayList r3 = (ArrayList) r14.get(Float.valueOf(r2.getZ()));
        if (r3 != null) goto L13;
        r3 = new ArrayList();
        r14.put(Float.valueOf(r2.getZ()), r3);
    L13:
        r3.add(r2);
        r1 = r1 + 1;
        goto L9
    L14:
        ArrayList r15 = new ArrayList(r14.keySet());
        Collections.sort(r15);
        int r4 = r15.size();
        int r5 = 0;
    L15:
        if (r5 >= r4) goto L31;
        ArrayList r6 = (ArrayList) r14.get((Float) r15.get(r5));
        int r7 = r6.size();
        int r16 = 0;
    L17:
        int r17 = r5 + 1;
        if (r16 >= r7) goto L20;
        r10.zza((View) r6.get(r16), this, r9, r12);
        r16 = r16 + 1;
        goto L17
    L20:
        r5 = r17;
        goto L15
    L31:
        return;
    L22:
        if (r0 >= r13.getChildCount()) goto L32;
        r10.zza(r13.getChildAt(r0), this, r9, r12);
        r0 = r0 + 1;
        goto L22
    L32:
        return;
    }
}
