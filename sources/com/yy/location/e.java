package com.yy.location;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;

/* JADX INFO: loaded from: classes9.dex */
public class e {

    @SerializedName("latitude")
    double a;

    @SerializedName("longitude")
    double b;

    @SerializedName("accuracy")
    float c;

    @SerializedName("address")
    String d;

    @SerializedName("country")
    String e;

    @SerializedName("province")
    String f;

    @SerializedName("city")
    String g;

    @SerializedName("district")
    String h;

    @SerializedName("street")
    String i;

    @SerializedName("streetNum")
    String j;

    @SerializedName("cityCode")
    String k;

    @SerializedName("adCode")
    String l;

    @SerializedName("aoiName")
    String m;

    @SerializedName("buildingId")
    String n;

    @SerializedName("floor")
    String o;

    @SerializedName("gpsAccuracyStatus")
    int p;

    @SerializedName(CrashHianalyticsData.TIME)
    long q;

    @SerializedName("bearing")
    float r;

    @SerializedName("speed")
    float s;

    @SerializedName("altitude")
    double t;
    String u;
    String v;
    int w;
    String x;
    String y;

    public static final class a {
        double a;
        double b;
        float c;
        String d;
        String e;
        String f;
        String g;
        String h;
        String i;
        String j;
        String k;
        String l;
        String m;
        String n;
        String o;
        int p;
        long q;
        float r;
        float s;
        double t;
        String u;
        String v;
        int w;
        String x;
        String y;

        public a() {
            this.d = "";
            this.e = "";
            this.f = "";
            this.g = "";
            this.h = "";
            this.i = "";
            this.j = "";
            this.k = "";
            this.l = "";
            this.m = "";
            this.n = "";
            this.o = "";
            this.u = "";
            this.v = "";
            this.x = "";
            this.y = "";
        }

        public e a() {
            e r0 = new e();
            r0.t = this.t;
            r0.v = this.v;
            r0.h = this.h;
            r0.g = this.g;
            r0.b = this.b;
            r0.n = this.n;
            r0.e = this.e;
            r0.q = this.q;
            r0.u = this.u;
            r0.f = this.f;
            r0.w = this.w;
            r0.s = this.s;
            r0.k = this.k;
            r0.c = this.c;
            r0.i = this.i;
            r0.y = this.y;
            r0.r = this.r;
            r0.m = this.m;
            r0.x = this.x;
            r0.a = this.a;
            r0.j = this.j;
            r0.p = this.p;
            r0.l = this.l;
            r0.d = this.d;
            r0.o = this.o;
            return r0;
        }

        public a b(String r1) {
            this.l = r1;
            return this;
        }

        public a c(String r1) {
            this.d = r1;
            return this;
        }

        public a d(double r1) {
            this.t = r1;
            return this;
        }

        public a e(float r1) {
            this.r = r1;
            return this;
        }

        public a f(String r1) {
            this.g = r1;
            return this;
        }

        public a g(String r1) {
            this.e = r1;
            return this;
        }

        public a h(String r1) {
            this.x = r1;
            return this;
        }

        public a i(String r1) {
            this.y = r1;
            return this;
        }

        public a j(double r1) {
            this.a = r1;
            return this;
        }

        public a k(double r1) {
            this.b = r1;
            return this;
        }

        public a l(String r1) {
            this.f = r1;
            return this;
        }

        public a m(float r1) {
            this.s = r1;
            return this;
        }

        public a n(long r1) {
            this.q = r1;
            return this;
        }
    }

    public e() {
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.m = "";
        this.n = "";
        this.o = "";
        this.u = "";
        this.v = "";
        this.x = "";
        this.y = "";
    }

    public String a() {
        String r0 = this.g;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public String b() {
        String r0 = this.e;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public String c() {
        String r0 = this.x;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public String d() {
        String r0 = this.y;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public double e() {
        return this.a;
    }

    public double f() {
        return this.b;
    }

    public String g() {
        String r0 = this.f;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public long h() {
        return this.q;
    }

    public String toString() {
        return "LocationInfo{latitude=" + this.a + ", longitude=" + this.b + ", accuracy=" + this.c + ", address='" + this.d + "', country='" + this.e + "', province='" + this.f + "', city='" + this.g + "', district='" + this.h + "', street='" + this.i + "', streetNum='" + this.j + "', cityCode='" + this.k + "', adCode='" + this.l + "', aoiName='" + this.m + "', buildingId='" + this.n + "', floor='" + this.o + "', gpsAccuracyStatus=" + this.p + ", time=" + this.q + ", bearing=" + this.r + ", speed=" + this.s + ", altitude=" + this.t + ", locationDetail='" + this.u + "', errorInfo='" + this.v + "', errorCode=" + this.w + ", geocoderCity='" + this.x + "', geocoderCountry='" + this.y + "'}";
    }
}
