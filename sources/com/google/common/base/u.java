package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class u {
    private static final u a = null;

    class a extends u {
        a() {
        }

        @Override // com.google.common.base.u
        public long a() {
            return n.g();
        }
    }

    static {
        a = new a();
    }

    protected u() {
    }

    public static u b() {
        return a;
    }

    public abstract long a();
}
