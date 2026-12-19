package com.hiyo.grace;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class l0 extends d {

    @NotNull
    public static final b g = null;

    @NotNull
    private static final k0 h = null;

    @NotNull
    private static final k0 i = null;

    @NotNull
    private static final k0 j = null;

    @NotNull
    private static final k0 k = null;

    @NotNull
    private static final k0 l = null;

    @NotNull
    private static final byte[] m = null;

    @NotNull
    private static final byte[] n = null;

    @NotNull
    private static final byte[] o = null;

    @NotNull
    private final ByteString b;

    @NotNull
    private final k0 c;

    @NotNull
    private final k0 d;

    @NotNull
    private final List<c> e;
    private long f;

    @Metadata
    public static final class a {

        @NotNull
        private final ByteString a;

        @NotNull
        private k0 b;

        @NotNull
        private final List<c> c;

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @JvmOverloads
        public a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "boundary");
            this.b = l0.g.c();
            this.c = new ArrayList();
            this.a = ByteString.Companion.encodeUtf8(r2);
        }

        public /* synthetic */ a(String r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = com.hago.kmmbase.a.a.e();
        L5:
            this(r1);
        }

        @NotNull
        public final a a(@Nullable c r2) {
            if (r2 == null) goto L6;
            this.c.add(r2);
            return this;
        L6:
            throw new NullPointerException("part == null");
        }

        @NotNull
        public final l0 b() {
            if (this.c.isEmpty() == true) goto L7;
            return new l0(this.a, this.b, this.c);
        L7:
            throw new IllegalStateException("Multipart body must have at least one part.");
        }

        @NotNull
        public final a c(@Nullable k0 r4) {
            if (r4 == null) goto L10;
            if (Intrinsics.c(r4.g(), "multipart") == false) goto L8;
            this.b = r4;
            return this;
        L8:
            throw new IllegalArgumentException("multipart != " + r4);
        L10:
            throw new NullPointerException("type == null");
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
        public final StringBuilder a(@NotNull StringBuilder r6, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r6, "target");
            Intrinsics.checkNotNullParameter(r7, "key");
            r6.append('\"');
            int r1 = r7.length();
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L15;
            char r3 = r7.charAt(r2);
            if (r3 != '\n') goto L9;
            String r4 = "%0A";
        L7:
            r6.append(r4);
        L14:
            r2 = r2 + 1;
            goto L3
        L9:
            if (r3 != '\r') goto L11;
            r4 = "%0D";
            goto L7
        L11:
            if (r3 != '\"') goto L13;
            r4 = "%22";
            goto L7
        L13:
            r6.append(r3);
            goto L14
        L15:
            r6.append('\"');
            return r6;
        }

        @NotNull
        public final k0 b() {
            return l0.e();
        }

        @NotNull
        public final k0 c() {
            return l0.f();
        }
    }

    @Metadata
    public static final class c {

        @NotNull
        public static final a c = null;

        @Nullable
        private final f0 a;

        @NotNull
        private final d b;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final c a(@Nullable f0 r3, @Nullable d r4) {
                if (r4 == null) goto L18;
                if (r3 != null) goto L5;
            L9:
                if (r3 == null) goto L16;
                if (r3.a("Content-Length") == null) goto L16;
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            L16:
                return new c(r3, r4, null);
            L5:
                if (r3.a("Content-Type") == null) goto L9;
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            L18:
                throw new NullPointerException("body == null");
            }

            @NotNull
            public final c b(@NotNull String r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r3, "name");
                Intrinsics.checkNotNullParameter(r4, "value");
                return c(r3, null, d.a.c(null, r4));
            }

            @NotNull
            public final c c(@NotNull String r4, @Nullable String r5, @NotNull d r6) {
                Intrinsics.checkNotNullParameter(r4, "name");
                Intrinsics.checkNotNullParameter(r6, "body");
                StringBuilder r0 = new StringBuilder("form-data; name=");
                b r1 = l0.g;
                r1.a(r0, r4);
                if (r5 == null) goto L6;
                r0.append("; filename=");
                r1.a(r0, r5);
            L6:
                return a(f0.b.g(new String[]{"Content-Disposition", r0.toString()}), r6);
            }
        }

        static {
            c = new a(null);
        }

        private c(f0 r1, d r2) {
            this.a = r1;
            this.b = r2;
        }

        public /* synthetic */ c(f0 r1, d r2, DefaultConstructorMarker r3) {
            this(r1, r2);
        }

        @NotNull
        public final d a() {
            return this.b;
        }

        @Nullable
        public final f0 b() {
            return this.a;
        }
    }

    static {
        g = new b(null);
        k0.a r0 = k0.e;
        h = r0.a("multipart/mixed");
        i = r0.a("multipart/alternative");
        j = r0.a("multipart/digest");
        k = r0.a("multipart/parallel");
        l = r0.a("multipart/form-data");
        m = new byte[]{58, 32};
        n = new byte[]{13, 10};
        o = new byte[]{45, 45};
    }

    public l0(@NotNull ByteString r3, @NotNull k0 r4, @Nullable List<c> r5) {
        Intrinsics.checkNotNullParameter(r3, "boundary");
        Intrinsics.checkNotNullParameter(r4, "type");
        this.f = -1;
        this.b = r3;
        this.c = r4;
        this.d = k0.e.a(r4 + "; boundary=" + r3.utf8());
        if (r5 == null) goto L6;
        List<c> r6 = kotlin.collections.r.X0(r5);
        if (r6 == null) goto L6;
    L7:
        this.e = r6;
        return;
    L6:
        r6 = new ArrayList();
        goto L7
    }

    public static final /* synthetic */ k0 e() {
        return l;
    }

    public static final /* synthetic */ k0 f() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long g(BufferedSink r14, boolean r15) throws IOException {
        if (r15 == false) goto L4;
        r14 = new Buffer();
        Buffer r0 = r14;
    L5:
        int r1 = this.e.size();
        long r3 = 0;
        int r5 = 0;
    L6:
        if (r5 >= r1) goto L61;
        c r6 = this.e.get(r5);
        f0 r7 = r6.b();
        d r8 = r6.a();
        if (r14 == null) goto L10;
        r14.write(o);
    L10:
        if (r14 == null) goto L12;
        r14.write(this.b);
    L12:
        if (r14 == null) goto L14;
        r14.write(n);
    L14:
        if (r7 == null) goto L33;
        int r9 = r7.e();
        int r10 = 0;
    L16:
        if (r10 >= r9) goto L33;
        if (r14 == null) goto L32;
        String r11 = r7.b(r10);
        String r12 = "";
        if (r11 != null) goto L21;
        r11 = "";
    L21:
        BufferedSink r13 = r14.writeUtf8(r11);
        if (r13 == null) goto L32;
        BufferedSink r16 = r13.write(m);
        if (r16 == null) goto L32;
        String r17 = r7.g(r10);
        if (r17 == null) goto L29;
        r12 = r17;
    L29:
        BufferedSink r18 = r16.writeUtf8(r12);
        if (r18 == null) goto L32;
        r18.write(n);
    L32:
        r10 = r10 + 1;
    L33:
        k0 r19 = r8.b();
        if (r19 == null) goto L41;
        if (r14 == null) goto L41;
        BufferedSink r20 = r14.writeUtf8("Content-Type: ");
        if (r20 == null) goto L41;
        BufferedSink r21 = r20.writeUtf8(r19.toString());
        if (r21 == null) goto L41;
        r21.write(n);
    L41:
        long r22 = r8.a();
        if (r22 == (-1)) goto L49;
        if (r14 == null) goto L52;
        BufferedSink r23 = r14.writeUtf8("Content-Length: ");
        if (r23 == null) goto L52;
        BufferedSink r24 = r23.writeDecimalLong(r22);
        if (r24 == null) goto L52;
        r24.write(n);
    L52:
        if (r14 == null) goto L54;
        r14.write(n);
    L54:
        if (r15 == false) goto L56;
        r3 = r3 + r22;
    L58:
        if (r14 == null) goto L60;
        r14.write(n);
    L60:
        r5 = r5 + 1;
        goto L6
    L56:
        if (r14 == null) goto L58;
        r8.d(r14);
        goto L58
    L49:
        if (r15 == false) goto L52;
        Intrinsics.e(r0);
        r0.clear();
        return -1;
    L61:
        if (r14 == null) goto L63;
        r14.write(o);
    L63:
        if (r14 == null) goto L65;
        r14.write(this.b);
    L65:
        if (r14 == null) goto L67;
        r14.write(o);
    L67:
        if (r14 == null) goto L69;
        r14.write(n);
    L69:
        if (r15 == false) goto L82;
        Intrinsics.e(r0);
        long r4 = r3 + r0.size();
        r0.clear();
        return r4;
    L82:
        return r3;
    L4:
        r0 = 0;
        goto L5
    }

    @Override // com.hiyo.grace.d
    public long a() throws IOException {
        long r0 = this.f;
        if (r0 != (-1)) goto L7;
        long r1 = g(null, true);
        this.f = r1;
        return r1;
    L7:
        return r0;
    }

    @Override // com.hiyo.grace.d
    @NotNull
    public k0 b() {
        return this.d;
    }

    @Override // com.hiyo.grace.d
    public void d(@NotNull BufferedSink r2) {
        Intrinsics.checkNotNullParameter(r2, "sink");
        g(r2, false);
    }
}
