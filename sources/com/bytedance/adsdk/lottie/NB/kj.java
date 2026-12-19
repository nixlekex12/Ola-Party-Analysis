package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class kj implements SE<Float> {
    public static final kj pvs = null;

    static {
        pvs = new kj();
    }

    private kj() {
    }

    @Override // com.bytedance.adsdk.lottie.NB.SE
    public /* synthetic */ Float icD(JsonReader r1, float r2) throws IOException {
        return pvs(r1, r2);
    }

    public Float pvs(JsonReader r1, float r2) throws IOException {
        return Float.valueOf(zM.icD(r1) * r2);
    }
}
