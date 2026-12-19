package org.apache.commons.lang3.concurrent;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    static Throwable a(Throwable r3) {
        if (r3 == null) goto L9;
        if ((r3 instanceof RuntimeException) == true) goto L9;
        if ((r3 instanceof Error) == true) goto L9;
        return r3;
    L9:
        throw new IllegalArgumentException("Not a checked exception: " + r3);
    }
}
