package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    static com.bytedance.adsdk.lottie.vG.pvs.yiw Jd(JsonReader r2, com.bytedance.adsdk.lottie.sUS r3) throws IOException {
        return new com.bytedance.adsdk.lottie.vG.pvs.yiw(pvs(r2, r3, cRf.pvs));
    }

    static com.bytedance.adsdk.lottie.vG.pvs.so NB(JsonReader r3, com.bytedance.adsdk.lottie.sUS r4) throws IOException {
        return new com.bytedance.adsdk.lottie.vG.pvs.so(pvs(r3, com.bytedance.adsdk.lottie.sUS.sUS.pvs(), r4, sP.pvs));
    }

    static com.bytedance.adsdk.lottie.vG.pvs.Jd icD(JsonReader r2, com.bytedance.adsdk.lottie.sUS r3) throws IOException {
        return new com.bytedance.adsdk.lottie.vG.pvs.Jd(pvs(r2, r3, cR.pvs));
    }

    public static com.bytedance.adsdk.lottie.vG.pvs.icD pvs(JsonReader r1, com.bytedance.adsdk.lottie.sUS r2) throws IOException {
        return pvs(r1, r2, true);
    }

    public static com.bytedance.adsdk.lottie.vG.pvs.icD pvs(JsonReader r2, com.bytedance.adsdk.lottie.sUS r3, boolean r4) throws IOException {
        if (r4 == false) goto L5;
        float r5 = com.bytedance.adsdk.lottie.sUS.sUS.pvs();
    L7:
        return new com.bytedance.adsdk.lottie.vG.pvs.icD(pvs(r2, r5, r3, kj.pvs));
    L5:
        r5 = 1.0f;
        goto L7
    }

    static com.bytedance.adsdk.lottie.vG.pvs.vG pvs(JsonReader r2, com.bytedance.adsdk.lottie.sUS r3, int r4) throws IOException {
        return new com.bytedance.adsdk.lottie.vG.pvs.vG(pvs(r2, r3, new bNS(r4)));
    }

    private static <T> List<com.bytedance.adsdk.lottie.yiw.pvs<T>> pvs(JsonReader r1, float r2, com.bytedance.adsdk.lottie.sUS r3, SE<T> r4) throws IOException {
        return rCZ.pvs(r1, r3, r2, r4, false);
    }

    private static <T> List<com.bytedance.adsdk.lottie.yiw.pvs<T>> pvs(JsonReader r2, com.bytedance.adsdk.lottie.sUS r3, SE<T> r4) throws IOException {
        return rCZ.pvs(r2, r3, 1.0f, r4, false);
    }

    static com.bytedance.adsdk.lottie.vG.pvs.Wyp sUS(JsonReader r3, com.bytedance.adsdk.lottie.sUS r4) throws IOException {
        return new com.bytedance.adsdk.lottie.vG.pvs.Wyp(pvs(r3, com.bytedance.adsdk.lottie.sUS.sUS.pvs(), r4, Mxy.pvs));
    }

    static com.bytedance.adsdk.lottie.vG.pvs.sUS vG(JsonReader r4, com.bytedance.adsdk.lottie.sUS r5) throws IOException {
        return new com.bytedance.adsdk.lottie.vG.pvs.sUS(rCZ.pvs(r4, r5, com.bytedance.adsdk.lottie.sUS.sUS.pvs(), Gp.pvs, true));
    }

    static com.bytedance.adsdk.lottie.vG.pvs.pvs yiw(JsonReader r2, com.bytedance.adsdk.lottie.sUS r3) throws IOException {
        return new com.bytedance.adsdk.lottie.vG.pvs.pvs(pvs(r2, r3, yiw.pvs));
    }
}
