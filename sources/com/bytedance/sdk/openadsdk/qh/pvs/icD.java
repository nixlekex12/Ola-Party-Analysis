package com.bytedance.sdk.openadsdk.qh.pvs;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.utils.Jd;
import com.bytedance.sdk.component.utils.Ju;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    private Bitmap Jd;
    private List<Object> NB;
    private byte[] icD;
    int pvs;
    private Map<String, String> sUS;
    private Bitmap vG;

    public icD(Bitmap r1, Bitmap r2, int r3) {
        this.Jd = r2;
        this.vG = r1;
        this.pvs = r3;
    }

    public icD(byte[] r1, int r2) {
        this.icD = r1;
        this.pvs = r2;
    }

    public boolean Jd() {
        if (this.vG == null) goto L5;
        return true;
    L5:
        byte[] r0 = this.icD;
        if (r0 != null) goto L8;
        return false;
    L8:
        if (r0.length <= 0) goto L12;
        return true;
    L12:
        return false;
    }

    public Bitmap icD() {
        return this.Jd;
    }

    public Bitmap pvs() {
        return this.vG;
    }

    public byte[] vG() {
    L6:
        e = move-exception;
        Ju.pvs("GifRequestResult", e.getMessage());
    L9:
        return this.icD;
    L3:
        if (this.icD != null) goto L9;
        this.icD = Jd.pvs(this.vG);     // Catch: OutOfMemoryError -> L6
        goto L9
    }
}
