package com.tp.ads;

import com.tp.adx.open.AdError;
import com.tp.adx.open.TPInnerAdListener;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q {
    public static void a(int r1, String r2, TPInnerAdListener r3) {
        r3.onAdLoadFailed(new AdError(r1, r2));
    }
}
