package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpt extends zzfps {
    @SuppressLint({"SetJavaScriptEnabled"})
    public zzfpt(String r2, WebView r3) {
        super(r2);
        if (r3.getSettings().getJavaScriptEnabled() == true) goto L5;
        r3.getSettings().setJavaScriptEnabled(true);
    L5:
        zzm(r3);
    }
}
