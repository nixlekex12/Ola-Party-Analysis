package com.google.android.libraries.places.widget.internal.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.google.android.libraries.places.internal.zzgt;

/* JADX INFO: loaded from: classes3.dex */
final class zzj implements TextWatcher {
    final /* synthetic */ AutocompleteImplFragment zza;

    /* synthetic */ zzj(AutocompleteImplFragment r1, zzi r2) {
        this.zza = r1;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable r2) {
        AutocompleteImplFragment.zzb(this.zza).zzm(r2.toString());     // Catch: RuntimeException -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
    }
}
