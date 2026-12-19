package com.thunder.livesdk.helper;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public static AtomicReference<b> a;

    static {
        a = new AtomicReference(null);
    }

    public static b a() {
        return a.get();
    }
}
