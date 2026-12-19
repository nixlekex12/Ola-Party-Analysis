package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class v1 {

    @NotNull
    public static final a c = null;

    @SerializedName("uid")
    private long a;

    @SerializedName("status")
    private int b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public v1() {
    }

    public final int a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final void c(int r1) {
        this.b = r1;
    }

    public final void d(long r1) {
        this.a = r1;
    }

    @NotNull
    public String toString() {
        return "uid = " + this.a + ", status = " + this.b;
    }
}
