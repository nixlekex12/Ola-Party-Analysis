package com.hiyo.grace.dns;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class i {

    @NotNull
    public static final a f = null;

    @NotNull
    private final String a;
    private final int b;

    @Nullable
    private List<String> c;
    private long d;

    @Nullable
    private String e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a(int r2) {
            if (r2 != 0) goto L4;
            return "gslb_server";
        L4:
            if (r2 != 1) goto L6;
            return "gslb_local";
        L6:
            if (r2 != 2) goto L8;
            return "system";
        L8:
            if (r2 != 3) goto L10;
            return "hardcode";
        L10:
            if (r2 == 4) goto L12;
            return "unknown";
        L12:
            return "redirect";
        }
    }

    static {
        f = new a(null);
    }

    public i(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "host");
        this.a = r2;
        this.b = r3;
    }

    public final long a() {
        return this.d;
    }

    public final int b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @Nullable
    public final List<String> d() {
        return this.c;
    }

    @Nullable
    public final String e() {
        return this.e;
    }

    public final boolean f() {
        List<String> r0 = this.c;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        return !r1;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L10
    }

    public final void g(@Nullable List<String> r1, long r2, @Nullable String r4) {
        this.c = r1;
        this.d = r2;
        this.e = r4;
        boolean r3 = false;
        if (r4 != null) goto L5;
    L8:
        boolean r5 = true;
    L9:
        if (r5 == false) goto L17;
        if (r1 != null) goto L12;
    L13:
        r3 = true;
    L14:
        if (r3 == false) goto L18;
        this.e = "get ips null";
        return;
    L18:
        return;
    L12:
        if (r1.isEmpty() == false) goto L14;
    L17:
        return;
    L5:
        if (r4.length() == 0) goto L8;
        r5 = false;
        goto L9
    }

    @NotNull
    public String toString() {
        return "DnsLookupResult(from=" + f.a(this.b) + ", host='" + this.a + "', ipList=" + this.c + ", duration=" + this.d + ", reason=" + this.e + ')';
    }
}
