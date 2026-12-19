package com.bytedance.sdk.openadsdk.dislike;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.vA;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static volatile pvs pvs;
    private final vA<com.bytedance.sdk.openadsdk.icD.pvs> icD;

    private pvs() {
        this.icD = mnm.vG();
    }

    public static pvs pvs() {
        if (pvs != null) goto L15;
        monitor-enter(pvs.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new pvs();     // Catch: Throwable -> L11
    L9:
        monitor-exit(pvs.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    public void pvs(@NonNull String r7, List<FilterWord> r8, String r9) {
        pvs(r7, r8, null, null, r9);
    }

    public void pvs(@NonNull String r7, List<FilterWord> r8, String r9, String r10, String r11) {
        this.icD.pvs(r7, r8, r9, r10, r11);
    }
}
