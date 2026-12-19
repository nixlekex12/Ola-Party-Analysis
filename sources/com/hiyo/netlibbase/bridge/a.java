package com.hiyo.netlibbase.bridge;

import com.hiyo.netlibbase.f;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {
    public static final void a() {
        b("com.hiyo.networkcronet.CronetLib");
        b("com.hiyo.networkokhttp.impl.OkhttpLib");
    }

    private static final void b(String r1) {
        Object r2 = Class.forName(r1).newInstance();     // Catch: Exception -> L6
        if ((r2 instanceof f) == false) goto L11;
        ((f) r2).doInit();     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }
}
