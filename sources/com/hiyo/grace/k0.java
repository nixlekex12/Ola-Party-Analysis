package com.hiyo.grace;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class k0 {

    @NotNull
    public static final a e = null;

    @NotNull
    private static final Regex f = null;

    @NotNull
    private static final Regex g = null;

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String[] d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final k0 a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "mediaType");
            return c(r2);
        }

        @Nullable
        public final k0 b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "mediaType");
            return d(r2);
        }

        @NotNull
        public final k0 c(@NotNull String r13) {
            Intrinsics.checkNotNullParameter(r13, "<this>");
            List<String> r3 = null;
            MatchResult r0 = Regex.find$default(k0.b(), r13, 0, 2, null);
            if (r0 == null) goto L17;
            String r4 = r0.b().get(1);
            Locale r5 = Locale.ROOT;
            String r8 = r4.toLowerCase(r5);
            Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String r9 = r0.b().get(2).toLowerCase(r5);
            Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            MatchResult r1 = Regex.find$default(k0.a(), r13, 0, 2, null);
            if (r1 == null) goto L8;
            r3 = r1.b();
        L8:
            if (r3 == null) goto L13;
            String[] r2 = (String[]) r3.toArray(new String[0]);
            if (r2 == null) goto L13;
            String[] r10 = r2;
        L15:
            return new k0(r13, r8, r9, r10, null);
        L13:
            r10 = new String[0];
            goto L15
        L17:
            throw new IllegalArgumentException("No subtype found for: \"" + r13 + '\"');
        }

        @Nullable
        public final k0 d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            return c(r2);
        L5:
            return null;
        }
    }

    static {
        e = new a(null);
        f = new Regex("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
        g = new Regex(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    }

    private k0(String r1, String r2, String r3, String[] r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public /* synthetic */ k0(String r1, String r2, String r3, String[] r4, DefaultConstructorMarker r5) {
        this(r1, r2, r3, r4);
    }

    public static final /* synthetic */ Regex a() {
        return g;
    }

    public static final /* synthetic */ Regex b() {
        return f;
    }

    public static /* synthetic */ com.hiyo.grace.bridge.a d(k0 r0, com.hiyo.grace.bridge.a r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = null;
    L6:
        return r0.c(r1);
    }

    @Nullable
    public final com.hiyo.grace.bridge.a c(@Nullable com.hiyo.grace.bridge.a r3) {
        String r0 = e("charset");
        if (r0 != null) goto L8;
        return r3;
    L8:
        return com.hiyo.grace.bridge.a.b.a(r0);
    L10:
        return r3;
    }

    @Nullable
    public final String e(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "name");
        int r1 = 0;
        int r0 = kotlin.internal.c.c(0, this.d.length - 1, 2);
        if (r0 >= 0) goto L5;
        return null;
    L5:
        if (kotlin.text.h.z(this.d[r1], r5, true) == true) goto L7;
        if (r1 == r0) goto L14;
        r1 = r1 + 2;
        goto L5
    L14:
        return null;
    L7:
        return this.d[r1 + 1];
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof k0) == true) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(((k0) r2).a, this.a) == false) goto L7;
        return true;
    }

    @NotNull
    public final String f() {
        return this.c;
    }

    @NotNull
    public final String g() {
        return this.b;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return this.a;
    }
}
