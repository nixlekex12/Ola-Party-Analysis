package com.bytedance.adsdk.lottie;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class zM {
    private boolean icD;
    private final Map<String, String> pvs;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final String icD(String r2, String r3) {
        if (this.icD == true) goto L5;
    L8:
        String r4 = pvs(r2, r3);
        if (this.icD == false) goto L11;
        this.pvs.put(r3, r4);
    L11:
        return r4;
    L5:
        if (this.pvs.containsKey(r3) == false) goto L8;
        return this.pvs.get(r3);
    }

    public String pvs(String r1) {
        return r1;
    }

    public String pvs(String r1, String r2) {
        return pvs(r2);
    }
}
