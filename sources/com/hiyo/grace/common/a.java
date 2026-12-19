package com.hiyo.grace.common;

import com.hiyo.grace.RequestMethod;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a {

    @NotNull
    private static final ByteString a = null;

    @NotNull
    private static final ByteString b = null;

    @NotNull
    private static final ByteString c = null;

    @NotNull
    private static final ByteString d = null;

    @NotNull
    private static final ByteString e = null;

    @NotNull
    private static final Options f = null;

    @NotNull
    private static final Regex g = null;

    static {
        ByteString.Companion r0 = ByteString.Companion;
        a = r0.decodeHex("efbbbf");
        b = r0.decodeHex("feff");
        c = r0.decodeHex("fffe");
        d = r0.decodeHex("0000ffff");
        e = r0.decodeHex("ffff0000");
        f = Options.Companion.of(new ByteString[]{r0.decodeHex("efbbbf"), r0.decodeHex("feff"), r0.decodeHex("fffe"), r0.decodeHex("0000ffff"), r0.decodeHex("ffff0000")});
        g = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    @Nullable
    public static final com.hiyo.grace.bridge.a a(@NotNull BufferedSource r4, @Nullable com.hiyo.grace.bridge.a r5) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "source");
        ByteString r0 = a;
        if (r4.rangeEquals(0, r0) == false) goto L6;
        r4.skip(r0.size());
        return com.hiyo.grace.bridge.b.e();
    L6:
        ByteString r1 = b;
        if (r4.rangeEquals(0, r1) == false) goto L10;
        r4.skip(r1.size());
        return com.hiyo.grace.bridge.b.a();
    L10:
        ByteString r2 = c;
        if (r4.rangeEquals(0, r2) == false) goto L14;
        r4.skip(r2.size());
        return com.hiyo.grace.bridge.b.b();
    L14:
        ByteString r3 = d;
        if (r4.rangeEquals(0, r3) == false) goto L18;
        r4.skip(r3.size());
        return com.hiyo.grace.bridge.b.c();
    L18:
        ByteString r6 = e;
        if (r4.rangeEquals(0, r6) == false) goto L22;
        r4.skip(r6.size());
        return com.hiyo.grace.bridge.b.d();
    L22:
        return r5;
    }

    public static final void b(long r5, long r7, long r9) {
        if ((r7 | r9) < 0) goto L10;
        if (r7 > r5) goto L10;
        if ((r5 - r7) < r9) goto L10;
        return;
    L10:
        throw new ArrayIndexOutOfBoundsException("");
    }

    public static final void c(@NotNull com.hiyo.grace.bridge.h r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.a();     // Catch: Exception -> L7 RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        throw e;
    }

    public static final void d(@NotNull Closeable r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.close();     // Catch: Exception -> L7 RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        throw e;
    }

    @Nullable
    public static final Map<String, String> e(@Nullable Map<String, ? extends List<String>> r3) {
        LinkedHashMap r0 = new LinkedHashMap();
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return r0;
    L11:
        Iterator<Map.Entry<String, ? extends List<String>>> r4 = r3.entrySet().iterator();
    L13:
        if (r4.hasNext() == false) goto L20;
        Map.Entry<String, ? extends List<String>> r2 = r4.next();
        List<String> r5 = r2.getValue();
        String r6 = r2.getKey();
        if (r5 == null) goto L18;
        String r7 = (String) r.v0(r5);
        if (r7 == null) goto L18;
    L19:
        r0.put(r6, r7);
    L18:
        r7 = "";
        goto L19
    L20:
        return r0;
    L5:
        if (r3.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    public static final boolean f(@Nullable Object r0, @Nullable Object r1) {
        if (r0 != null) goto L5;
        if (r1 != null) goto L5;
        return true;
    L5:
        if (r0 != null) goto L8;
        return false;
    L8:
        return Intrinsics.c(r0, r1);
    }

    public static final boolean g(@Nullable String r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return g.matches(r1);
    }

    public static final boolean h(@NotNull RequestMethod r1) {
        Intrinsics.checkNotNullParameter(r1, "method");
        if (r1 != RequestMethod.GET) goto L5;
    L7:
        return false;
    L5:
        if (r1 == RequestMethod.HEAD) goto L7;
        return true;
    }

    @NotNull
    public static final com.hiyo.grace.bridge.a i(@NotNull BufferedSource r1, @NotNull com.hiyo.grace.bridge.a r2) throws IOException {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "default");
        int r3 = r1.select(f);
        if (r3 == (-1)) goto L21;
        if (r3 == 0) goto L20;
        if (r3 == 1) goto L25;
        if (r3 == 2) goto L24;
        if (r3 == 3) goto L23;
        if (r3 != 4) goto L15;
        return com.hiyo.grace.bridge.b.d();
    L15:
        throw new AssertionError();
    L23:
        return com.hiyo.grace.bridge.b.c();
    L24:
        return com.hiyo.grace.bridge.b.b();
    L25:
        return com.hiyo.grace.bridge.b.a();
    L20:
        return com.hiyo.grace.bridge.b.e();
    L21:
        return r2;
    }
}
