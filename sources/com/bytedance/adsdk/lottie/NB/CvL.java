package com.bytedance.adsdk.lottie.NB;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class CvL implements SE<PointF> {
    public static final CvL pvs = null;

    static {
        pvs = new CvL();
    }

    private CvL() {
    }

    @Override // com.bytedance.adsdk.lottie.NB.SE
    public /* synthetic */ PointF icD(JsonReader r1, float r2) throws IOException {
        return pvs(r1, r2);
    }

    public PointF pvs(JsonReader r1, float r2) throws IOException {
        return zM.icD(r1, r2);
    }
}
