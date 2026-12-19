package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzahv extends zzaif {
    zzahv(int r2) {
        super(r2, null);
    }

    @Override // com.google.android.libraries.places.internal.zzaif
    public final void zza() {
        if (zzj() == true) goto L17;
        int r0 = 0;
    L6:
        if (r0 >= zzb()) goto L11;
        Map.Entry r1 = zzg(r0);
        if (((zzafs) r1.getKey()).zzc() == false) goto L10;
        r1.setValue(Collections.unmodifiableList((List) r1.getValue()));
    L10:
        r0 = r0 + 1;
        goto L6
    L11:
        Iterator r2 = zzc().iterator();
    L13:
        if (r2.hasNext() == false) goto L17;
        Map.Entry r3 = (Map.Entry) r2.next();
        if (((zzafs) r3.getKey()).zzc() == false) goto L13;
        r3.setValue(Collections.unmodifiableList((List) r3.getValue()));
    L17:
        super.zza();
    }
}
