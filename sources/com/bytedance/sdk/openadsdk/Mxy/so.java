package com.bytedance.sdk.openadsdk.Mxy;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: classes2.dex */
public class so {
    private int icD;
    private final AudioManager pvs;
    private boolean vG;

    public so(Context r2) {
        this.icD = -1;
        this.pvs = (AudioManager) r2.getApplicationContext().getSystemService("audio");
    }

    private void pvs(int r2, int r3, int r4) {
        this.pvs.setStreamVolume(r2, r3, r4);     // Catch: Throwable -> L4
        return;
    }

    public boolean icD() {
        if (this.vG == false) goto L6;
        this.vG = false;
        return true;
    L6:
        return false;
    }

    public int pvs() {
        return this.icD;
    }

    public void pvs(int r1) {
        this.icD = r1;
    }

    public void pvs(boolean r2) {
        pvs(r2, false);
    }

    public void pvs(boolean r5, boolean r6) {
        if (this.pvs != null) goto L5;
        return;
    L5:
        int r1 = 0;
        if (r5 == false) goto L13;
        int r7 = DeviceUtils.yiw();
        if (r7 == 0) goto L10;
        this.icD = r7;
    L10:
        pvs(3, 0, 0);
    L11:
        this.vG = true;
        return;
    L13:
        int r8 = this.icD;
        if (r8 != 0) goto L16;
    L15:
        r8 = DeviceUtils.Mxy() / 15;
        r1 = 1;
    L20:
        this.icD = -1;
        pvs(3, r8, r1);
        goto L11
    L16:
        if (r8 != (-1)) goto L20;
        if (r6 == true) goto L15;
    }
}
