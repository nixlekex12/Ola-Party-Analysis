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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class y extends d {

    @NotNull
    public static final b d = null;

    @NotNull
    private static final k0 e = null;

    @NotNull
    private final List<String> b;

    @NotNull
    private final List<String> c;

    @Metadata
    public static final class a {

        @NotNull
        private final List<String> a;

        @NotNull
        private final List<String> b;

        @Nullable
        private final com.hiyo.grace.bridge.a c;

        @JvmOverloads
        public a(@Nullable com.hiyo.grace.bridge.a r2) {
            this.a = new ArrayList();
            this.b = new ArrayList();
            this.c = r2;
        }

        public /* synthetic */ a(com.hiyo.grace.bridge.a r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = null;
        L5:
            this(r1);
        }

        @NotNull
        public final a a(@Nullable String r11, @Nullable String r12) {
            if (r11 != null) goto L4;
            return this;
        L4:
            if (r12 != null) goto L6;
            return this;
        L6:
            List<String> r0 = this.a;
            e0 r9 = e0.a;
            r0.add(r9.c(r11, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.c));
            this.b.add(r9.c(r12, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.c));
            return this;
        }

        @NotNull
        public final y b() {
            return new y(this.a, this.b);
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new b(null);
        e = k0.e.a("application/x-www-form-urlencoded");
    }

    public y(@Nullable List<String> r1, @Nullable List<String> r2) {
        if (r1 != null) goto L5;
        r1 = new ArrayList();
    L5:
        this.b = r1;
        if (r2 != null) goto L8;
        r2 = new ArrayList();
    L8:
        this.c = r2;
    }

    private final long e(BufferedSink r4, boolean r5) {
        if (r5 == false) goto L4;
        Buffer r6 = new Buffer();
    L5:
        int r0 = 0;
        int r1 = this.b.size();
    L6:
        if (r0 >= r1) goto L10;
        if (r0 <= 0) goto L9;
        r6.writeByte(38);
    L9:
        r6.writeUtf8(this.b.get(r0));
        r6.writeByte(61);
        r6.writeUtf8(this.c.get(r0));
        r0 = r0 + 1;
        goto L6
    L10:
        if (r5 == false) goto L12;
        long r2 = r6.size();
        r6.clear();
        return r2;
    L12:
        return 0;
    L4:
        Intrinsics.e(r4);
        r6 = r4.getBuffer();
        goto L5
    }

    @Override // com.hiyo.grace.d
    public long a() {
        return e(null, true);
    }

    @Override // com.hiyo.grace.d
    @Nullable
    public k0 b() {
        return e;
    }

    @Override // com.hiyo.grace.d
    public void d(@NotNull BufferedSink r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "sink");
        e(r2, false);
    }
}
