package com.applovin.impl;

import com.amazon.device.ads.DTBAdSize;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class p0 {
    private final String a;
    private final DTBAdSize b;

    private static final enum a extends Enum {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] d = null;

        static {
            a = new a("VIDEO", 0);
            b = new a("DISPLAY", 1);
            c = new a("INTERSTITIAL", 2);
            d = a();
        }

        private a(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    public p0(String r3, JSONObject r4, MaxAdFormat r5) {
        this.a = r3;
        this.b = a(JsonUtils.getInt(r4, "type", a(r5).ordinal()), r5, r3);
    }

    private DTBAdSize a(int r2, MaxAdFormat r3, String r4) {
        if (a.a.ordinal() != r2) goto L7;
        return new DTBAdSize.DTBVideo(320, 480, r4);
    L7:
        if (a.b.ordinal() != r2) goto L11;
        return new DTBAdSize(r3.getSize().getWidth(), r3.getSize().getHeight(), r4);
    L11:
        if (a.c.ordinal() == r2) goto L13;
        return null;
    L13:
        return new DTBAdSize.DTBInterstitialAdSize(r4);
    L18:
        return null;
    }

    private a a(MaxAdFormat r1) {
        if (r1.isAdViewAd() == false) goto L6;
        return a.b;
    L6:
        return a.c;
    }

    public DTBAdSize a() {
        return this.b;
    }
}
