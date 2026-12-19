package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class rq {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final boolean e;
    private final int f;
    private final int g;
    private final int h;
    private final float i;
    private final float j;

    public rq(JSONObject r3, com.applovin.impl.sdk.k r4) {
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        r4.L().d("VideoButtonProperties", "Updating video button properties with JSON = " + JsonUtils.maybeConvertToIndentedString(r3));
    L5:
        this.a = JsonUtils.getInt(r3, "width", 64);
        this.b = JsonUtils.getInt(r3, "height", 7);
        this.c = JsonUtils.getInt(r3, "margin", 20);
        this.d = JsonUtils.getInt(r3, "gravity", 85);
        this.e = JsonUtils.getBoolean(r3, "tap_to_fade", Boolean.FALSE).booleanValue();
        this.f = JsonUtils.getInt(r3, "tap_to_fade_duration_milliseconds", 500);
        this.g = JsonUtils.getInt(r3, "fade_in_duration_milliseconds", 500);
        this.h = JsonUtils.getInt(r3, "fade_out_duration_milliseconds", 500);
        this.i = JsonUtils.getFloat(r3, "fade_in_delay_seconds", 1.0f);
        this.j = JsonUtils.getFloat(r3, "fade_out_delay_seconds", 6.0f);
    }

    public float a() {
        return this.i;
    }

    public long b() {
        return this.g;
    }

    public float c() {
        return this.j;
    }

    public long d() {
        return this.h;
    }

    public int e() {
        return this.d;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L42:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L42;
        rq r6 = (rq) r5;
        if (this.a == r6.a) goto L14;
        return false;
    L14:
        if (this.b == r6.b) goto L17;
        return false;
    L17:
        if (this.c == r6.c) goto L20;
        return false;
    L20:
        if (this.d == r6.d) goto L23;
        return false;
    L23:
        if (this.e == r6.e) goto L26;
        return false;
    L26:
        if (this.f == r6.f) goto L29;
        return false;
    L29:
        if (this.g == r6.g) goto L32;
        return false;
    L32:
        if (this.h == r6.h) goto L35;
        return false;
    L35:
        if (Float.compare(r6.i, this.i) == 0) goto L38;
        return false;
    L38:
        if (Float.compare(r6.j, this.j) == 0) goto L43;
        return false;
    L43:
        return true;
    }

    public int f() {
        return this.b;
    }

    public int g() {
        return this.c;
    }

    public long h() {
        return this.f;
    }

    public int hashCode() {
        int r0 = ((((((((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + (this.e ? 1 : 0)) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31;
        float r1 = this.i;
        int r2 = 0;
        if (r1 == 0.0f) goto L5;
        int r3 = Float.floatToIntBits(r1);
    L6:
        int r4 = (r0 + r3) * 31;
        float r5 = this.j;
        if (r5 == 0.0f) goto L10;
        r2 = Float.floatToIntBits(r5);
    L10:
        return r4 + r2;
    L5:
        r3 = 0;
        goto L6
    }

    public int i() {
        return this.a;
    }

    public boolean j() {
        return this.e;
    }

    public String toString() {
        return "VideoButtonProperties{widthPercentOfScreen=" + this.a + ", heightPercentOfScreen=" + this.b + ", margin=" + this.c + ", gravity=" + this.d + ", tapToFade=" + this.e + ", tapToFadeDurationMillis=" + this.f + ", fadeInDurationMillis=" + this.g + ", fadeOutDurationMillis=" + this.h + ", fadeInDelay=" + this.i + ", fadeOutDelay=" + this.j + '}';
    }
}
