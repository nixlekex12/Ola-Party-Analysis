package com.bytedance.sdk.openadsdk.core.video.icD;

import com.bytedance.sdk.component.utils.sUS;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class vG extends com.bytedance.sdk.openadsdk.pvs.icD {
    public vG(int r1, int r2) {
        super(r1, r2);
    }

    @Override // com.bytedance.sdk.openadsdk.pvs.icD, com.bytedance.sdk.openadsdk.pvs.pvs
    protected void pvs(List<File> r5) {
        int r0 = r5.size();
        if (pvs(0, r0) == true) goto L9;
        Iterator<File> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L13;
        File r3 = r6.next();
        sUS.vG(r3);
        r0 = r0 - 1;
        if (pvs(r3, 0, r0) == false) goto L6;
        return;
    L13:
        return;
    }
}
