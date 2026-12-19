package com.yy.billing.base;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @SerializedName("productId")
    @NotNull
    private String a;

    @SerializedName("type")
    @NotNull
    private String b;

    @SerializedName("price")
    @NotNull
    private String c;

    @SerializedName("priceAmountMicros")
    private long d;

    @SerializedName("priceCurrencyCode")
    @NotNull
    private String e;

    @SerializedName("title")
    @NotNull
    private String f;

    @SerializedName("description")
    @NotNull
    private String g;

    @SerializedName("subscriptionPeriod")
    @NotNull
    private String h;

    @SerializedName("freeTrialPeriod")
    @NotNull
    private String i;

    @SerializedName("introductoryPrice")
    @NotNull
    private String j;

    @SerializedName("introductoryPriceAmountMicros")
    private long k;

    @SerializedName("introductoryPricePeriod")
    @NotNull
    private String l;

    @SerializedName("introductoryPriceCycles")
    private int m;

    @SerializedName("timestamp")
    private long n;

    @SerializedName("originalJson")
    @NotNull
    private String o;

    public static final class a {

        @NotNull
        private String a;

        @NotNull
        private String b;

        @NotNull
        private String c;
        private long d;

        @NotNull
        private String e;

        @NotNull
        private String f;

        @NotNull
        private String g;

        @NotNull
        private String h;

        @NotNull
        private String i;

        @NotNull
        private String j;
        private long k;

        @NotNull
        private String l;
        private int m;

        @NotNull
        private String n;

        public a() {
            this.a = "";
            this.b = "";
            this.c = "";
            this.e = "";
            this.f = "";
            this.g = "";
            this.h = "";
            this.i = "";
            this.j = "";
            this.l = "";
            this.n = "";
        }

        @NotNull
        public final a A(@Nullable String r1) {
            if (r1 == null) goto L4;
            this.h = r1;
        L4:
            return this;
        }

        @NotNull
        public final a B(@Nullable String r1) {
            if (r1 == null) goto L4;
            this.f = r1;
        L4:
            return this;
        }

        @NotNull
        public final a C(@Nullable String r1) {
            if (r1 == null) goto L4;
            this.b = r1;
        L4:
            return this;
        }

        @NotNull
        public final c a() {
            return new c(this, null);
        }

        @NotNull
        public final a b(@Nullable String r1) {
            if (r1 == null) goto L4;
            this.g = r1;
        L4:
            return this;
        }

        @NotNull
        public final a c(@Nullable String r1) {
            if (r1 == null) goto L4;
            this.i = r1;
        L4:
            return this;
        }

        @NotNull
        public final String d() {
            return this.g;
        }

        @NotNull
        public final String e() {
            return this.i;
        }

        @NotNull
        public final String f() {
            return this.j;
        }

        public final long g() {
            return this.k;
        }

        public final int h() {
            return this.m;
        }

        @NotNull
        public final String i() {
            return this.l;
        }

        @NotNull
        public final String j() {
            return this.n;
        }

        @NotNull
        public final String k() {
            return this.c;
        }

        public final long l() {
            return this.d;
        }

        @NotNull
        public final String m() {
            return this.e;
        }

        @NotNull
        public final String n() {
            return this.a;
        }

        @NotNull
        public final String o() {
            return this.h;
        }

        @NotNull
        public final String p() {
            return this.f;
        }

        @NotNull
        public final String q() {
            return this.b;
        }

        @NotNull
        public final a r(@Nullable String r1) {
            if (r1 == null) goto L4;
            this.j = r1;
        L4:
            return this;
        }

        @NotNull
        public final a s(@Nullable Long r3) {
            if (r3 == null) goto L4;
            this.k = r3.longValue();
        L4:
            return this;
        }

        @NotNull
        public final a t(@Nullable Integer r1) {
            if (r1 == null) goto L4;
            this.m = r1.intValue();
        L4:
            return this;
        }

        @NotNull
        public String toString() {
            return "productId: " + this.a + ", priceCurrencyCode: " + this.e;
        }

        @NotNull
        public final a u(@Nullable String r1) {
            if (r1 == null) goto L4;
            this.l = r1;
        L4:
            return this;
        }

        @NotNull
        public final a v(@Nullable String r1) {
            if (r1 == null) goto L4;
            this.n = r1;
        L4:
            return this;
        }

        @NotNull
        public final a w(@Nullable String r1) {
            if (r1 == null) goto L4;
            this.c = r1;
        L4:
            return this;
        }

        @NotNull
        public final a x(@Nullable Long r3) {
            if (r3 == null) goto L4;
            this.d = r3.longValue();
        L4:
            return this;
        }

        @NotNull
        public final a y(@Nullable String r1) {
            if (r1 == null) goto L4;
            this.e = r1;
        L4:
            return this;
        }

        @NotNull
        public final a z(@Nullable String r1) {
            if (r1 == null) goto L4;
            this.a = r1;
        L4:
            return this;
        }
    }

    private c(a r3) {
        this.a = "";
        this.b = "";
        this.c = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.l = "";
        this.o = "";
        this.a = r3.n();
        this.b = r3.q();
        this.c = r3.k();
        this.d = r3.l();
        this.e = r3.m();
        this.f = r3.p();
        this.g = r3.d();
        this.h = r3.o();
        this.i = r3.e();
        this.j = r3.f();
        this.k = r3.g();
        this.l = r3.i();
        this.m = r3.h();
        this.o = r3.j();
        this.n = System.currentTimeMillis();
    }

    public /* synthetic */ c(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @NotNull
    public final String a() {
        return this.o;
    }

    @NotNull
    public final String b() {
        return this.e;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    public final long d() {
        return this.n;
    }
}
