package com.hiyo.grace;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class f0 {

    @NotNull
    public static final b b = null;

    @NotNull
    private final String[] a;

    @Metadata
    public static final class a {

        @NotNull
        private final List<String> a;

        public a() {
            this.a = new ArrayList();
        }

        private final a b(String r8, String r9) {
            this.a.add(r8);
            List<String> r10 = this.a;
            int r0 = r9.length() - 1;
            int r3 = 0;
            boolean r4 = false;
        L3:
            if (r3 > r0) goto L18;
            if (r4 == true) goto L6;
            int r5 = r3;
        L8:
            if (Intrinsics.h(r9.charAt(r5), 32) > 0) goto L10;
            boolean r6 = true;
        L11:
            if (r4 == false) goto L12;
            if (r6 == false) goto L18;
            r0 = r0 - 1;
            goto L3
        L12:
            if (r6 == false) goto L13;
            r3 = r3 + 1;
            goto L3
        L13:
            r4 = true;
            goto L3
        L10:
            r6 = false;
            goto L11
        L6:
            r5 = r0;
        L18:
            r10.add(r9.subSequence(r3, r0 + 1).toString());
            return this;
        }

        @NotNull
        public final a a(@Nullable String r3, @Nullable String r4) {
            b r0 = f0.b;
            if (b.a(r0, r3) == true) goto L5;
        L13:
            return this;
        L5:
            if (b.b(r0, r4, r3) == false) goto L13;
            if (r3 != null) goto L9;
            r3 = "";
        L9:
            if (r4 != null) goto L12;
            r4 = "";
        L12:
            return b(r3, r4);
        }

        @NotNull
        public final f0 c() {
            return new f0(this);
        }

        @NotNull
        public final List<String> d() {
            return this.a;
        }

        @NotNull
        public final a e(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "name");
            int r0 = 0;
        L4:
            if (r0 >= this.a.size()) goto L9;
            if (kotlin.text.h.z(r4, this.a.get(r0), true) == false) goto L8;
            this.a.remove(r0);
            this.a.remove(r0);
            r0 = r0 - 2;
        L8:
            r0 = r0 + 2;
            goto L4
        L9:
            return this;
        }

        @NotNull
        public final a f(@Nullable String r3, @Nullable String r4) {
            b r0 = f0.b;
            if (b.a(r0, r3) == true) goto L5;
        L16:
            return this;
        L5:
            if (b.b(r0, r4, r3) == false) goto L16;
            if (r3 != null) goto L9;
            String r1 = "";
        L10:
            e(r1);
            if (r3 != null) goto L13;
            r3 = "";
        L13:
            if (r4 != null) goto L15;
            r4 = "";
        L15:
            b(r3, r4);
            goto L16
        L9:
            r1 = r3;
            goto L10
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ boolean a(b r0, String r1) {
            return r0.d(r1);
        }

        public static final /* synthetic */ boolean b(b r0, String r1, String r2) {
            return r0.e(r1, r2);
        }

        public static final /* synthetic */ String c(b r0, String[] r1, String r2) {
            return r0.f(r1, r2);
        }

        private final boolean d(String r7) {
            if (r7 != null) goto L5;
        L8:
            boolean r2 = true;
        L9:
            if (r2 == false) goto L11;
            return false;
        L11:
            int r3 = r7.length();
            int r4 = 0;
        L12:
            if (r4 >= r3) goto L20;
            char r5 = r7.charAt(r4);
            if (Intrinsics.h(r5, 32) <= 0) goto L19;
            if (Intrinsics.h(r5, 127) >= 0) goto L19;
            r4 = r4 + 1;
        L19:
            return false;
        L20:
            return true;
        L5:
            if (r7.length() == 0) goto L8;
            r2 = false;
            goto L9
        }

        private final boolean e(String r6, String r7) {
            if (r6 != null) goto L5;
            return true;
        L5:
            int r0 = r6.length();
            int r2 = 0;
        L6:
            if (r2 >= r0) goto L15;
            char r3 = r6.charAt(r2);
            if (Intrinsics.h(r3, 31) > 0) goto L12;
            if (r3 == '\t') goto L12;
        L13:
            return false;
        L12:
            if (Intrinsics.h(r3, 127) >= 0) goto L13;
            r2 = r2 + 1;
            goto L6
        L15:
            return true;
        }

        private final String f(String[] r4, String r5) {
            int r0 = r4.length - 2;
        L3:
            if (r0 < 0) goto L9;
            if (kotlin.text.h.z(r5, r4[r0], true) == true) goto L7;
            r0 = r0 - 2;
            goto L3
        L7:
            return r4[r0 + 1];
        L9:
            return null;
        }

        @NotNull
        public final f0 g(@NotNull String... r9) {
            Intrinsics.checkNotNullParameter(r9, "namesAndValues");
            ArrayList r0 = new ArrayList();
            int r1 = kotlin.internal.c.c(0, r9.length - 1, 2);
            if (r1 < 0) goto L20;
            int r3 = 0;
        L5:
            String r4 = r9[r3];
            int r5 = r3 + 1;
            if (r5 >= r9.length) goto L9;
            String r6 = r9[r5];
            if (r6 == null) goto L9;
        L11:
            if (d(r4) == true) goto L13;
        L17:
            if (r3 == r1) goto L20;
            r3 = r3 + 2;
            goto L5
        L13:
            if (e(r6, r4) == false) goto L17;
            if (r4 != null) goto L16;
            r4 = "";
        L16:
            r0.add(r4);
            r0.add(r6);
        L9:
            r6 = "";
        L20:
            return new f0((String[]) r0.toArray(new String[0]), null);
        }
    }

    static {
        b = new b(null);
    }

    public f0(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "builder");
        this.a = (String[]) r2.d().toArray(new String[0]);
    }

    private f0(String[] r1) {
        this.a = r1;
    }

    public /* synthetic */ f0(String[] r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Nullable
    public final String a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "name");
        return b.c(b, this.a, r3);
    }

    @NotNull
    public final String b(int r2) {
        return this.a[r2 * 2];
    }

    @NotNull
    public final Set<String> c() {
        HashSet r0 = new HashSet();
        int r1 = e();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0.add(b(r2));
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    @NotNull
    public final a d() {
        a r0 = new a();
        kotlin.collections.r.B(r0.d(), this.a);
        return r0;
    }

    public final int e() {
        return this.a.length / 2;
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof f0) == true) goto L5;
    L7:
        return false;
    L5:
        if (com.hiyo.grace.common.c.a(((f0) r2).a, this.a) == false) goto L7;
        return true;
    }

    @NotNull
    public final Map<String, List<String>> f() {
        HashMap r0 = new HashMap();
        int r1 = e();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        String r3 = b(r2).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        List r4 = (List) r0.get(r3);
        if (r4 != null) goto L7;
        r4 = new ArrayList();
        r0.put(r3, r4);
    L7:
        r4.add(g(r2));
        r2 = r2 + 1;
        goto L3
    L8:
        return r0;
    }

    @NotNull
    public final String g(int r2) {
        return this.a[(r2 * 2) + 1];
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        int r1 = e();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0.append(b(r2));
        r0.append(": ");
        r0.append(g(r2));
        r0.append("\n");
        r2 = r2 + 1;
        goto L3
    L5:
        String r3 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r3, "result.toString()");
        return r3;
    }
}
