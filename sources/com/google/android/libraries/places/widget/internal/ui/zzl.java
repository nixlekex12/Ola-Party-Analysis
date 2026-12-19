package com.google.android.libraries.places.widget.internal.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;
import com.google.android.libraries.places.internal.zzgt;

/* JADX INFO: loaded from: classes3.dex */
final class zzl implements View.OnFocusChangeListener {
    private zzl() {
    }

    /* synthetic */ zzl(zzk r1) {
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View r3, boolean r4) {
        InputMethodManager r0 = (InputMethodManager) ContextCompat.getSystemService(r3.getContext(), InputMethodManager.class);     // Catch: RuntimeException -> L10 Throwable -> L12
        if (r0 != null) goto L5;
        return;
    L5:
        if (r4 == false) goto L8;
        r0.showSoftInput(r3, 1);     // Catch: RuntimeException -> L10 Throwable -> L12
        return;
    L8:
        r0.hideSoftInputFromWindow(r3.getWindowToken(), 0);     // Catch: RuntimeException -> L10 Throwable -> L12
        return;
    L12:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }
}
