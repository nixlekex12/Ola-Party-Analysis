package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzaa implements Continuation {
    final /* synthetic */ Collection zza;

    zzaa(Collection r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* bridge */ /* synthetic */ Object then(@NonNull Task r3) throws Exception {
        ArrayList r4 = new ArrayList();
        Iterator r0 = this.zza.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r4.add(((Task) r0.next()).getResult());
        goto L4
    L6:
        return r4;
    }
}
