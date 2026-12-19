package com.bykv.vk.openvk.component.video.pvs.icD.NB;

import android.text.TextUtils;
import com.bytedance.sdk.component.icD.pvs.Ju;
import com.bytedance.sdk.component.icD.pvs.bNS;
import com.bytedance.sdk.component.icD.pvs.qh;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Jd implements icD {
    private qh pvs;

    public Jd() {
        this.pvs = com.bykv.vk.openvk.component.video.api.vG.Jd();
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.icD.NB.icD
    public pvs pvs(NB r6) throws IOException {
        Ju.pvs r0 = new Ju.pvs();
        Map<String, String> r1 = r6.NB;     // Catch: Throwable -> L16
        if (r1 == null) goto L14;
        Iterator<Map.Entry<String, String>> r2 = r1.entrySet().iterator();     // Catch: Throwable -> L16
    L7:
        if (r2.hasNext() == false) goto L14;
        Map.Entry<String, String> r3 = r2.next();     // Catch: Throwable -> L16
        String r4 = r3.getKey();     // Catch: Throwable -> L16
        if (TextUtils.isEmpty(r4) == true) goto L7;
        String r5 = r3.getValue();     // Catch: Throwable -> L16
        if (r5 != null) goto L13;
        r5 = "";
    L13:
        r0.icD(r4, r5);     // Catch: Throwable -> L16
    L14:
        Ju r7 = r0.icD(r6.icD).pvs().pvs("videoPreloadLowVersion").pvs(6).icD();     // Catch: Throwable -> L16
        bNS r8 = this.pvs.pvs(r7).pvs();     // Catch: Throwable -> L16
        r8.vG();     // Catch: Throwable -> L16
        return new sUS(r8, r6);
    L16:
        return null;
    }
}
