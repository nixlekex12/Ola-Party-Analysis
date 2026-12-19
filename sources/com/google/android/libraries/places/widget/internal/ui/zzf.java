package com.google.android.libraries.places.widget.internal.ui;

import androidx.activity.b;

/* JADX INFO: loaded from: classes3.dex */
final class zzf extends b {
    final /* synthetic */ AutocompleteImplFragment zza;

    zzf(AutocompleteImplFragment r1, boolean r2) {
        this.zza = r1;
        super(true);
    }

    @Override // androidx.activity.b
    public final void handleOnBackPressed() {
        AutocompleteImplFragment.zzb(this.zza).zzj();
    }
}
