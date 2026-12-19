package com.yy.hiyo.mixmodule.discover.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes8.dex */
public class e implements com.yy.hiyo.mixmodule.discover.bean.a {

    @SerializedName("uid")
    private long a;

    @SerializedName("nickname")
    private String b;

    @SerializedName("headPic")
    private String c;

    @SerializedName("distance")
    private float d;

    @SerializedName("type")
    private int e;

    @SerializedName("sex")
    private int f;

    static /* synthetic */ class a {
    }

    public static final class b {
        private long a;
        private String b;
        private String c;
        private float d;
        private int e;
        private int f;

        public b() {
            this.b = "";
        }

        static /* synthetic */ long a(b r2) {
            return r2.a;
        }

        static /* synthetic */ String b(b r0) {
            return r0.b;
        }

        static /* synthetic */ String c(b r0) {
            return r0.c;
        }

        static /* synthetic */ float d(b r0) {
            return r0.d;
        }

        static /* synthetic */ int e(b r0) {
            return r0.e;
        }

        static /* synthetic */ int f(b r0) {
            return r0.f;
        }

        public e g() {
            return new e(this, null);
        }

        public b h(Float r1) {
            if (r1 != null) goto L4;
            float r2 = -1.0f;
        L5:
            this.d = r2;
            return this;
        L4:
            r2 = r1.floatValue();
            goto L5
        }

        public b i(String r1) {
            this.c = r1;
            return this;
        }

        public b j(String r1) {
            this.b = r1;
            return this;
        }

        public b k(int r1) {
            this.f = r1;
            return this;
        }

        public b l(int r1) {
            this.e = r1;
            return this;
        }

        public b m(long r1) {
            this.a = r1;
            return this;
        }
    }

    private e(b r3) {
        this.b = "";
        this.d = -1.0f;
        this.e = 1;
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.c(r3);
        this.d = b.d(r3);
        this.e = b.e(r3);
        this.f = b.f(r3);
    }

    /* synthetic */ e(b r1, a r2) {
        this(r1);
    }

    public static b i() {
        return new b();
    }

    @Override // com.yy.hiyo.mixmodule.discover.bean.a
    public int a() {
        return 1003;
    }

    @Override // com.yy.hiyo.mixmodule.discover.bean.a
    public boolean b() {
        return false;
    }

    public float c() {
        return this.d;
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.b;
    }

    public boolean equals(Object r5) {
        if ((r5 instanceof e) == false) goto L10;
        if (this.a != ((e) r5).h()) goto L7;
        return true;
    L7:
        return false;
    L10:
        return super.equals(r5);
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.e;
    }

    public long h() {
        return this.a;
    }

    public String toString() {
        return "{uid=" + this.a + ", nickname='" + this.b + "'}";
    }
}
