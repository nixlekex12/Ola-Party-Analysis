package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class cR implements SE<Integer> {
    public static final cR pvs = null;

    static {
        pvs = new cR();
    }

    private cR() {
    }

    @Override // com.bytedance.adsdk.lottie.NB.SE
    public /* synthetic */ Integer icD(JsonReader r1, float r2) throws IOException {
        return pvs(r1, r2);
    }

    public Integer pvs(JsonReader r1, float r2) throws IOException {
        return Integer.valueOf(Math.round(zM.icD(r1) * r2));
    }
}
