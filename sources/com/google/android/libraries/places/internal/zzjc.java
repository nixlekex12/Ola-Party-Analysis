package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjc {
    private final zzio zza;
    private final zzja zzb;

    private zzjc(zzja r2) {
        zzin r0 = zzin.zza;
        this.zzb = r2;
        this.zza = r0;
    }

    static /* bridge */ /* synthetic */ zzio zza(zzjc r0) {
        return r0.zza;
    }

    public static zzjc zzb(char r2) {
        return new zzjc(new zzja(new zzil('.')));
    }

    public final List zzc(CharSequence r3) {
        zziz r0 = new zziz(this.zzb, this, "3.1.0");
        ArrayList r4 = new ArrayList();
    L4:
        if (r0.hasNext() == false) goto L7;
        r4.add((String) r0.next());
        goto L4
    L7:
        return Collections.unmodifiableList(r4);
    }
}
