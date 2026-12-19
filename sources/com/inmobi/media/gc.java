package com.inmobi.media;

import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class gc<T> {

    @Nullable
    public ca a;

    @Nullable
    public Map<String, ? extends List<String>> b;

    @Nullable
    public byte[] c;

    @Nullable
    public Integer d;
    public int e;

    public gc() {
    }

    @NotNull
    public String toString() {
        return "STATUS_CODE:" + this.d + " | ERROR:" + this.a + " | HEADERS:" + this.b + " | RESPONSE: " + da.a(this.c);
    }
}
