package com.yy.hiyo.report.base;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class f {

    @SerializedName("type")
    private int a;

    @SerializedName("end_time")
    private final long b;

    @SerializedName("seconds")
    private final long c;

    @SerializedName("time_type")
    private final int d;

    public f() {
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    public final int d() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "PunishItemBean(type=" + this.a + ", end_time=" + this.b + ", seconds=" + this.c + ", time_type=" + this.d + ')';
    }
}
