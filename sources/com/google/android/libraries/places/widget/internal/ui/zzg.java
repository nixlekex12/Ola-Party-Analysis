package com.google.android.libraries.places.widget.internal.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.internal.zzgt;

/* JADX INFO: loaded from: classes3.dex */
final class zzg extends RecyclerView.q {
    final /* synthetic */ AutocompleteImplFragment zza;

    zzg(AutocompleteImplFragment r1) {
        this.zza = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public final void onScrollStateChanged(RecyclerView r1, int r2) {
        if (r2 == 1) goto L12;
        return;
    L12:
        AutocompleteImplFragment.zzb(this.zza).zzg();     // Catch: Throwable -> L6 Error -> L8
        AutocompleteImplFragment.zza(this.zza).clearFocus();     // Catch: Throwable -> L6 Error -> L8
        return;
    L6:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }
}
