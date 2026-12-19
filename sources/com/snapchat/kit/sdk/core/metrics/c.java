package com.snapchat.kit.sdk.core.metrics;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class c<T> {

    @SerializedName("retry_count")
    @Expose
    private int a;

    @SerializedName("event")
    @Expose
    private T b;

    public c(T r2) {
        this(r2, 0);
    }

    public c(T r1, int r2) {
        this.a = r2;
        this.b = r1;
    }

    void a() {
        this.a++;
    }

    public int b() {
        return this.a;
    }

    public T c() {
        return this.b;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof c) == true) goto L5;
        return false;
    L5:
        c r5 = (c) r4;
        if (Objects.equals(Integer.valueOf(this.a), Integer.valueOf(r5.a)) == true) goto L8;
        return false;
    L8:
        if (Objects.equals(this.b, r5.b) == false) goto L12;
        return true;
    L12:
        return false;
    }
}
