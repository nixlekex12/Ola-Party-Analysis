package com.bytedance.sdk.openadsdk.component.sUS;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class icD implements Handler.Callback {
    private int Jd;
    private int NB;
    private final com.bytedance.sdk.openadsdk.component.so.pvs icD;
    private Handler pvs;
    private int sUS;
    private pvs vG;
    private boolean yiw;

    public icD(com.bytedance.sdk.openadsdk.component.so.pvs r3) {
        this.pvs = new Handler(Looper.myLooper(), this);
        this.Jd = 0;
        this.NB = 5;
        this.sUS = 0;
        this.icD = r3;
    }

    public void Jd() {
        Handler r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.removeMessages(100);
        return;
    }

    public void NB() {
        this.pvs.removeCallbacksAndMessages(null);
        this.pvs = null;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message r5) {
        if (r5.what == 100) goto L5;
    L9:
        return true;
    L5:
        if (this.pvs == null) goto L9;
        int r6 = r5.arg1;
        pvs(r6);
        if (r6 <= 0) goto L9;
        Message r0 = Message.obtain();
        r0.what = 100;
        r0.arg1 = r6 - 1;
        this.pvs.sendMessageDelayed(r0, 1000);
        goto L9
    }

    public void icD() {
        Handler r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.sendMessage(r0.obtainMessage(100, this.NB, 0));
        return;
    }

    public void icD(int r1) {
        this.sUS = r1;
    }

    public int pvs() {
        return this.sUS;
    }

    public void pvs(float r1) {
        int r2 = (int) r1;
        this.NB = r2;
        if (r2 > 0) goto L6;
        this.NB = 5;
        return;
    }

    public void pvs(int r5) {
        this.Jd = r5;
        int r0 = this.NB - r5;
        this.icD.pvs(r0);
        boolean r1 = true;
        if (r5 > 0) goto L11;
        pvs r6 = this.vG;
        if (r6 != null) goto L7;
    L9:
        r5 = 0;
        goto L11
    L7:
        if (this.yiw == true) goto L9;
        r6.icD();
        this.yiw = true;
    L11:
        if (r0 >= this.sUS) goto L14;
        r1 = false;
    L14:
        pvs r2 = this.vG;
        if (r2 == null) goto L18;
        r2.pvs(r5, r0, r1);
        return;
    }

    public void pvs(pvs r1) {
        this.vG = r1;
    }

    public void vG() {
        if (this.pvs == null) goto L6;
        Message r0 = Message.obtain();
        r0.what = 100;
        r0.arg1 = this.Jd;
        this.pvs.sendMessage(r0);
        return;
    }
}
