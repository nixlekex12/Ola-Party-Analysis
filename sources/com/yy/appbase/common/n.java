package com.yy.appbase.common;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class n<T> extends m<T> {
    private final T b;

    public n(T r2) {
        super(null);
        this.b = r2;
    }

    public final T a() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "RequestSuccess(data=" + this.b + ')';
    }
}
