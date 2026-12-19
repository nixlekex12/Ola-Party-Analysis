package com.joyy.hagorpc;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class v {

    @NotNull
    public static final b o = null;

    @NotNull
    private static final v p = null;

    @JvmField
    @NotNull
    public final String a;

    @JvmField
    public final long b;

    @JvmField
    public final long c;

    @JvmField
    @NotNull
    public final String d;

    @JvmField
    @Nullable
    public final String e;

    @JvmField
    @NotNull
    public final String f;

    @JvmField
    @NotNull
    public final String g;

    @JvmField
    @NotNull
    public final String h;

    @JvmField
    @NotNull
    public final MSGTYPE i;

    @JvmField
    public final boolean j;

    @JvmField
    @Nullable
    public final byte[] k;

    @JvmField
    @NotNull
    public final Map<String, byte[]> l;

    @JvmField
    @Nullable
    public final byte[] m;

    @JvmField
    @Nullable
    public final String n;

    @Metadata
    public static final class a {

        @NotNull
        private String a;
        private long b;
        private long c;

        @NotNull
        private String d;

        @Nullable
        private String e;

        @NotNull
        private String f;

        @NotNull
        private String g;

        @NotNull
        private String h;

        @NotNull
        private MSGTYPE i;
        private boolean j;

        @Nullable
        private byte[] k;

        @NotNull
        private Map<String, byte[]> l;

        @Nullable
        private byte[] m;

        @Nullable
        private String n;

        public a() {
            this.a = "";
            this.d = "";
            this.f = "";
            this.g = "";
            this.h = "";
            this.i = MSGTYPE.MSGTYPE_UNKNOWN;
            this.l = new LinkedHashMap();
        }

        @NotNull
        public final v a() {
            return new v(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n);
        }

        @NotNull
        public final a b(@NotNull Map<String, byte[]> r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.l.putAll(r2);
            return this;
        }

        public final boolean c() {
            return this.j;
        }

        @Nullable
        public final byte[] d() {
            return this.k;
        }

        public final long e() {
            return this.c;
        }

        @NotNull
        public final Map<String, byte[]> f() {
            return this.l;
        }

        @Nullable
        public final String g() {
            return this.n;
        }

        @NotNull
        public final String h() {
            return this.d;
        }

        @NotNull
        public final String i() {
            return this.g;
        }

        @NotNull
        public final MSGTYPE j() {
            return this.i;
        }

        @NotNull
        public final String k() {
            return this.f;
        }

        @Nullable
        public final byte[] l() {
            return this.m;
        }

        public final long m() {
            return this.b;
        }

        @NotNull
        public final String n() {
            return this.a;
        }

        @Nullable
        public final String o() {
            return this.e;
        }

        @NotNull
        public final String p() {
            return this.h;
        }

        @NotNull
        public final a q(boolean r1) {
            this.j = r1;
            return this;
        }

        @NotNull
        public final a r(long r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final a s(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.d = r2;
            return this;
        }

        @NotNull
        public final a t(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.g = r2;
            return this;
        }

        @NotNull
        public final a u(@NotNull MSGTYPE r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.i = r2;
            return this;
        }

        @NotNull
        public final a v(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.f = r2;
            return this;
        }

        @NotNull
        public final a w(@NotNull byte[] r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.m = r2;
            return this;
        }

        @NotNull
        public final a x(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final a y(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.a = r2;
            return this;
        }

        @NotNull
        public final a z(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.h = r2;
            return this;
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final v a() {
            return v.a();
        }

        @NotNull
        public final a b() {
            return new a();
        }
    }

    static {
        o = new b(null);
        p = new v("", 0, 0, "", "", "", "", "", MSGTYPE.MSGTYPE_UNKNOWN, false, null, j0.h(), null, null);
    }

    public v(@NotNull String r11, long r12, long r14, @NotNull String r16, @Nullable String r17, @NotNull String r18, @NotNull String r19, @NotNull String r20, @NotNull MSGTYPE r21, boolean r22, @Nullable byte[] r23, @NotNull Map<String, byte[]> r24, @Nullable byte[] r25, @Nullable String r26) {
        Intrinsics.checkNotNullParameter(r11, "sname");
        Intrinsics.checkNotNullParameter(r16, "lang");
        Intrinsics.checkNotNullParameter(r18, "roomid");
        Intrinsics.checkNotNullParameter(r19, "method");
        Intrinsics.checkNotNullParameter(r20, "version");
        Intrinsics.checkNotNullParameter(r21, "msgtype");
        Intrinsics.checkNotNullParameter(r24, "extend");
        this.a = r11;
        this.b = r12;
        this.c = r14;
        this.d = r16;
        this.e = r17;
        this.f = r18;
        this.g = r19;
        this.h = r20;
        this.i = r21;
        this.j = r22;
        this.k = r23;
        this.l = r24;
        this.m = r25;
        this.n = r26;
    }

    public static final /* synthetic */ v a() {
        return p;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("RPCHeader(sname='");
        r0.append(this.a);
        r0.append("', seqid=");
        r0.append(this.b);
        r0.append(", code=");
        r0.append(this.c);
        r0.append(", lang='");
        r0.append(this.d);
        r0.append("', tid='");
        r0.append(this.e);
        r0.append("', roomid='");
        r0.append(this.f);
        r0.append("', method='");
        r0.append(this.g);
        r0.append("', version='");
        r0.append(this.h);
        r0.append("', msgtype=");
        r0.append(this.i);
        r0.append(", backGround=");
        r0.append(this.j);
        r0.append(", routingKey=");
        byte[] r1 = this.m;
        if (r1 == null) goto L5;
        String r2 = com.hago.kmmbase.m.c(r1);
    L6:
        r0.append(r2);
        r0.append(", gameid='");
        r0.append(this.n);
        r0.append("')");
        return r0.toString();
    L5:
        r2 = null;
        goto L6
    }
}
