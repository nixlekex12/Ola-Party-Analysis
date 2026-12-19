package com.vungle.ads.internal.network;

import android.security.NetworkSecurityPolicy;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ boolean a(NetworkSecurityPolicy r0, String r1) {
        return r0.isCleartextTrafficPermitted(r1);
    }
}
