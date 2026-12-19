package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
final class zzab implements Continuation {
    final /* synthetic */ Collection zza;

    zzab(Collection r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* bridge */ /* synthetic */ Object then(@NonNull Task r2) throws Exception {
        ArrayList r3 = new ArrayList();
        r3.addAll(this.zza);
        return Tasks.forResult(r3);
    }
}
