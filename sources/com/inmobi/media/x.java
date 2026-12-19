package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<x> CREATOR = null;
    public final long a;

    @Nullable
    public String b;

    @Nullable
    public Map<String, String> c;

    @Nullable
    public String d;

    @Nullable
    public final String e;

    @Nullable
    public String f;

    @Nullable
    public String g;

    @NotNull
    public String h;

    @NotNull
    public String i;
    public boolean j;

    @Nullable
    public String k;

    public static final class a {

        @NotNull
        private final String a;
        private long b;

        @Nullable
        private Map<String, String> c;

        @Nullable
        private String d;

        @Nullable
        private String e;

        @NotNull
        private final String f;

        @NotNull
        private String g;
        private boolean h;

        @NotNull
        private String i;

        @Nullable
        private String j;

        public a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "mAdType");
            this.a = r3;
            this.b = Long.MIN_VALUE;
            this.f = zd.a.a();
            this.g = "";
            this.i = "activity";
        }

        private static /* synthetic */ void b() {
        }

        private static /* synthetic */ void c() {
        }

        @NotNull
        public final a a(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final a a(@NotNull x r3) {
            Intrinsics.checkNotNullParameter(r3, "placement");
            this.b = r3.g();
            this.i = r3.j();
            this.c = r3.f();
            this.g = r3.a();
            return this;
        }

        @NotNull
        public final a a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "adSize");
            this.g = r2;
            return this;
        }

        @NotNull
        public final a a(@Nullable Map<String, String> r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final a a(boolean r1) {
            this.h = r1;
            return this;
        }

        @NotNull
        public final x a() throws IllegalStateException {
            long r1 = this.b;
            if (r1 == Long.MIN_VALUE) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L16;
            Map<String, String> r2 = this.c;
            if (r2 == null) goto L12;
            String r3 = r2.get("tp");
            if (r3 == null) goto L12;
        L13:
            x r7 = new x(r1, r3, this.a, this.e, null);
            x.b(r7, this.d);
            r7.a(this.c);
            r7.a(this.g);
            r7.b(this.i);
            x.c(r7, this.f);
            x.a(r7, this.h);
            x.a(r7, this.j);
            return r7;
        L12:
            r3 = "";
            goto L13
        L16:
            throw new IllegalStateException("When the integration type is IM, IM-Plc can't be empty".toString());
        L5:
            r0 = false;
            goto L6
        }

        @NotNull
        public final a b(@Nullable String r1) {
            this.j = r1;
            return this;
        }

        @NotNull
        public final a c(@Nullable String r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final a d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "m10Context");
            this.i = r2;
            return this;
        }

        @NotNull
        public final a e(@Nullable String r1) {
            this.e = r1;
            return this;
        }
    }

    public static final class b implements Parcelable.Creator<x> {
        public b() {
        }

        @Override // android.os.Parcelable.Creator
        public x createFromParcel(Parcel r3) {
            Intrinsics.checkNotNullParameter(r3, "source");
            return new x(r3, null);
        }

        @Override // android.os.Parcelable.Creator
        public x[] newArray(int r1) {
            return new x[r1];
        }
    }

    static {
        CREATOR = new b();
    }

    public x(long r3, String r5, String r6, String r7) {
        this.h = "";
        this.i = "activity";
        this.a = r3;
        this.b = r5;
        this.e = r6;
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        this.b = r5;
        this.f = r7;
    }

    public /* synthetic */ x(long r1, String r3, String r4, String r5, DefaultConstructorMarker r6) {
        this(r1, r3, r4, r5);
    }

    public x(Parcel r3) {
        this.h = "";
        this.i = "activity";
        this.a = r3.readLong();
        this.i = i5.a.a(r3.readString());
        this.e = r3.readString();
    }

    public /* synthetic */ x(Parcel r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ void a(x r0, String r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void a(x r0, boolean r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void b(x r0, String r1) {
        r0.d = r1;
    }

    public static /* synthetic */ void c() {
    }

    public static final /* synthetic */ void c(x r0, String r1) {
        r0.g = r1;
    }

    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void n() {
    }

    @NotNull
    public final String a() {
        return this.h;
    }

    public final void a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void a(@Nullable Map<String, String> r1) {
        this.c = r1;
    }

    @Nullable
    public final String b() {
        return this.e;
    }

    public final void b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    @NotNull
    public final String d() {
        String r0 = this.g;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String e() {
        return this.k;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof x) == true) goto L8;
        return false;
    L8:
        x r9 = (x) r8;
        if (this.a == r9.a) goto L11;
    L17:
        return false;
    L11:
        if (Intrinsics.c(this.i, r9.i) == false) goto L17;
        if (Intrinsics.c(this.b, r9.b) == false) goto L17;
        if (Intrinsics.c(this.e, r9.e) == false) goto L17;
        return true;
    }

    @Nullable
    public final Map<String, String> f() {
        return this.c;
    }

    public final long g() {
        return this.a;
    }

    @NotNull
    public final String h() {
        return "im";
    }

    public int hashCode() {
        long r0 = this.a;
        int r1 = ((int) (r0 ^ (r0 >>> 32))) * 31;
        String r2 = this.e;
        if (r2 == null) goto L5;
        int r3 = r2.hashCode();
    L7:
        return ((r1 + r3) * 30) + this.i.hashCode();
    L5:
        r3 = 0;
        goto L7
    }

    @Nullable
    public final String i() {
        return this.d;
    }

    @NotNull
    public final String j() {
        return this.i;
    }

    public final long l() {
        return this.a;
    }

    @Nullable
    public final String m() {
        return this.f;
    }

    @Nullable
    public final String o() {
        return this.b;
    }

    public final boolean p() {
        return this.j;
    }

    @NotNull
    public String toString() {
        return String.valueOf(this.a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "dest");
        r3.writeLong(this.a);
        r3.writeString(this.i);
        r3.writeString(this.e);
    }
}
