package org.chromium.base;

import java.util.concurrent.atomic.AtomicReference;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@MainDex
public abstract class b {
    private static final AtomicReference<b> a = null;

    static {
        a = new AtomicReference();
    }

    private b() {
    }

    public static b a() {
        return a.get();
    }

    public abstract String b(String r1);

    public abstract boolean c(String r1);
}
