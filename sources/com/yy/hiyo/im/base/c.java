package com.yy.hiyo.im.base;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class c {
    private final long a;
    private final long b;

    @Nullable
    private List<a> c;

    @NotNull
    private String d;
    private int e;

    public static final class a {

        @NotNull
        private String a;
        private int b;

        @NotNull
        private String c;
        private int d;

        public a() {
            this.a = "";
            this.c = "";
        }

        public final int a() {
            return this.d;
        }

        @NotNull
        public final String b() {
            return this.c;
        }

        public final int c() {
            return this.b;
        }

        @NotNull
        public final String d() {
            return this.a;
        }
    }

    public c(@NotNull String r2, long r3, long r5) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a = r3;
        this.b = r5;
        this.d = "";
        this.e = 3;
        JSONObject r4 = com.yy.base.utils.json.a.f(r2);     // Catch: Exception -> L5
        this.e = r4.optInt("span", 3);     // Catch: Exception -> L5
        String r6 = r4.optString("report", "");     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "json.optString(\"report\", \"\")");     // Catch: Exception -> L5
        this.d = r6;     // Catch: Exception -> L5
        this.c = com.yy.base.utils.json.a.i(r4.optString("tagList", "[]"), a.class);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    public final long a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final List<a> c() {
        List<a> r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r.m();
    }
}
