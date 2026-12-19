package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class e {
    e() {
    }

    public static e compile(String r0) {
        return n.a(r0);
    }

    public static boolean isPcreLike() {
        return n.e();
    }

    public abstract int flags();

    public abstract d matcher(CharSequence r1);

    public abstract String pattern();

    public abstract String toString();
}
