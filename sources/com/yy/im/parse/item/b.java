package com.yy.im.parse.item;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
final class b {

    @SerializedName("seq_id")
    @NotNull
    private final String a;

    @SerializedName("props_id")
    private final int b;

    @SerializedName("props_count")
    private final int c;

    @SerializedName("used_time")
    private final long d;

    @SerializedName("resources")
    @Nullable
    private a e;

    @SerializedName("props_name")
    @NotNull
    private final String f;

    @SerializedName("expand")
    @Nullable
    private final Map<String, Object> g;

    public static final class a {

        @SerializedName("staticIcon")
        @NotNull
        private final String a;

        @SerializedName("video")
        @NotNull
        private final String b;

        @SerializedName("svga")
        @NotNull
        private final String c;

        @SerializedName("videoSize")
        @NotNull
        private final String d;

        @NotNull
        public final String a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        @NotNull
        public final String c() {
            return this.c;
        }

        @NotNull
        public final String d() {
            return this.d;
        }
    }

    public b() {
        this.a = "";
        this.f = "";
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.f;
    }

    @Nullable
    public final a d() {
        return this.e;
    }
}
