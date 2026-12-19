package com.inmobi.media;

import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class cc<T> {

    @NotNull
    public final String a;

    @NotNull
    public final b b;

    @Nullable
    public final Map<String, String> c;

    @Nullable
    public final Map<String, String> d;

    @NotNull
    public final String e;

    @NotNull
    public final c f;
    public final boolean g;

    @Nullable
    public final d h;
    public final int i;
    public final int j;
    public final boolean k;

    @Nullable
    public hc<T> l;
    public int m;

    public static final class a {

        @NotNull
        public String a;

        @NotNull
        public b b;

        @Nullable
        public Map<String, String> c;

        @Nullable
        public Map<String, String> d;

        @Nullable
        public String e;

        @Nullable
        public Boolean f;

        @Nullable
        public d g;

        @Nullable
        public Integer h;

        @Nullable
        public Integer i;

        @Nullable
        public Boolean j;

        public a(@NotNull String r2, @NotNull b r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r3, "method");
            this.a = r2;
            this.b = r3;
        }

        @Nullable
        public final Boolean a() {
            return this.j;
        }

        @Nullable
        public final Integer b() {
            return this.h;
        }

        @Nullable
        public final Boolean c() {
            return this.f;
        }

        @Nullable
        public final Map<String, String> d() {
            return this.c;
        }

        @NotNull
        public final b e() {
            return this.b;
        }

        @Nullable
        public final String f() {
            return this.e;
        }

        @Nullable
        public final Map<String, String> g() {
            return this.d;
        }

        @Nullable
        public final Integer h() {
            return this.i;
        }

        @Nullable
        public final d i() {
            return this.g;
        }

        @NotNull
        public final String j() {
            return this.a;
        }
    }

    public static final enum b extends Enum<b> {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        public static final b e = null;
        public static final /* synthetic */ b[] f = null;

        static {
            b r0 = new b("GET", 0);
            a = r0;
            b r1 = new b("POST", 1);
            b = r1;
            b r3 = new b("PUT", 2);
            c = r3;
            b r5 = new b("DELETE", 3);
            d = r5;
            b r7 = new b("PATCH", 4);
            e = r7;
            f = new b[]{r0, r1, r3, r5, r7};
        }

        public b(String r1, int r2) {
            super(r1, r2);
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) f.clone();
        }
    }

    public static final enum c extends Enum<c> {
        public static final c a = null;
        public static final c b = null;
        public static final /* synthetic */ c[] c = null;

        static {
            c r0 = new c("HIGH", 0);
            a = r0;
            c r1 = new c("LOW", 1);
            b = r1;
            c = new c[]{r0, r1};
        }

        public c(String r1, int r2) {
            super(r1, r2);
        }

        public static c valueOf(String r1) {
            return (c) Enum.valueOf(c.class, r1);
        }

        public static c[] values() {
            return (c[]) c.clone();
        }
    }

    public static final class d {
        public final int a;
        public final int b;
        public final double c;

        public d(int r1, int r2, double r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public boolean equals(@Nullable Object r6) {
            if (this != r6) goto L6;
            return true;
        L6:
            if ((r6 instanceof d) == true) goto L8;
            return false;
        L8:
            d r7 = (d) r6;
            if (this.a == r7.a) goto L12;
            return false;
        L12:
            if (this.b == r7.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(Double.valueOf(this.c), Double.valueOf(r7.c)) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + cg.a(this.c);
        }

        @NotNull
        public String toString() {
            return "RetryPolicy(maxNoOfRetries=" + this.a + ", delayInMillis=" + this.b + ", delayFactor=" + this.c + ')';
        }
    }

    public cc(a r3) {
        Intrinsics.checkNotNullExpressionValue(cc.class.getSimpleName(), "Request::class.java.simpleName");
        this.a = r3.j();
        this.b = r3.e();
        this.c = r3.d();
        this.d = r3.g();
        String r0 = r3.f();
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        this.e = r0;
        this.f = c.b;
        Boolean r1 = r3.c();
        if (r1 != null) goto L8;
        boolean r2 = true;
    L9:
        this.g = r2;
        this.h = r3.i();
        Integer r4 = r3.b();
        int r5 = 60000;
        if (r4 != null) goto L12;
        int r6 = 60000;
    L13:
        this.i = r6;
        Integer r7 = r3.h();
        if (r7 == null) goto L17;
        r5 = r7.intValue();
    L17:
        this.j = r5;
        Boolean r8 = r3.a();
        if (r8 != null) goto L20;
        boolean r9 = false;
    L21:
        this.k = r9;
        return;
    L20:
        r9 = r8.booleanValue();
        goto L21
    L12:
        r6 = r4.intValue();
        goto L13
    L8:
        r2 = r1.booleanValue();
        goto L9
    }

    @WorkerThread
    @NotNull
    public final gc<T> a() {
        Intrinsics.checkNotNullParameter(this, "request");
    L3:
        g4 r1 = null;
        gc<T> r0 = ba.a.a(this, null);
        ca r2 = r0.a;
        if (r2 == null) goto L8;
        r1 = r2.a;
    L8:
        if (r1 == g4.o) goto L3;
        return r0;
    }

    @NotNull
    public String toString() {
        return "URL:" + da.a(this.d, this.a) + " | TAG:null | METHOD:" + this.b + " | PAYLOAD:" + this.e + " | HEADERS:" + this.c + " | RETRY_POLICY:" + this.h;
    }
}
