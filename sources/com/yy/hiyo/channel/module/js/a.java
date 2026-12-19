package com.yy.hiyo.channel.module.js;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @SerializedName("touchArea")
    @Nullable
    private C1404a a;

    @SerializedName("webWidth")
    private float b;

    @SerializedName("webHeight")
    private float c;

    @NotNull
    private String d;

    @NotNull
    private String e;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.js.a$a, reason: collision with other inner class name */
    public static final class C1404a {

        @SerializedName("left")
        private float a;

        @SerializedName("top")
        private float b;

        @SerializedName("w")
        private float c;

        @SerializedName("h")
        private float d;
    }

    public a() {
        this.d = "";
        this.e = "";
    }

    @NotNull
    public final String a() {
        return this.e;
    }

    public final float b() {
        return this.c;
    }

    @Nullable
    public final C1404a c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    public final float e() {
        return this.b;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }
}
