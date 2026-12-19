package com.yy.base.event.core;

import androidx.annotation.NonNull;
import com.yy.base.utils.b0;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private final Object a;
    private final int b;

    public a(@NonNull Object r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    public int a() {
        return this.b;
    }

    public <T> T b() {
        return (T) this.a;
    }

    public boolean c() {
        return b0.a(this.b, 1);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (getClass() == r3.getClass()) goto L7;
        return false;
    L7:
        return b().equals(((a) r3).b());
    }

    public int hashCode() {
        return toString().hashCode();
    }

    @NonNull
    public String toString() {
        return p1.e(new Object[]{getClass(), "-", Integer.valueOf(this.b), "-", this.a});
    }
}
