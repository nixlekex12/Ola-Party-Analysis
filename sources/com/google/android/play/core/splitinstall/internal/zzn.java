package com.google.android.play.core.splitinstall.internal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzn {
    private final List zza;

    public zzn() {
        this.zza = new ArrayList();
    }

    public final List zza() {
        ArrayList r0 = new ArrayList();
        Iterator r1 = this.zza.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        zzp r2 = (zzp) r1.next();
        Bundle r3 = new Bundle();
        r3.putInt("event_type", r2.zza());
        r3.putLong("event_timestamp", r2.zzb());
        r0.add(r3);
        goto L4
    L6:
        return r0;
    }

    public final void zzb(int r4) {
        this.zza.add(zzp.zzc(r4, System.currentTimeMillis()));
    }
}
