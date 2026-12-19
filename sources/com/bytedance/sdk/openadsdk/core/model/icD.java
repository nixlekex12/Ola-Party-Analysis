package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.AdSlot;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    public ArrayList<Integer> Jd;
    public AdSlot NB;
    public int icD;
    public String pvs;
    public int vG;

    public icD() {
        this.vG = 1;
    }

    public static void pvs(final icD r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.Jd() == null) goto L15;
        int r0 = r2.icD();
        if (r0 < 0) goto L9;
        return;
    L9:
        if (r0 == (-8)) goto L16;
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs();
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("rd_client_custom_error", false, new AnonymousClass1(r2));
        return;
    L16:
        return;
    }

    public AdSlot Jd() {
        return this.NB;
    }

    public ArrayList<Integer> NB() {
        return this.Jd;
    }

    public int icD() {
        return this.icD;
    }

    public void icD(int r1) {
        this.vG = r1;
    }

    public String pvs() {
        return this.pvs;
    }

    public void pvs(int r1) {
        this.icD = r1;
    }

    public void pvs(AdSlot r1) {
        this.NB = r1;
    }

    public void pvs(String r1) {
        this.pvs = r1;
    }

    public void pvs(ArrayList<Integer> r1) {
        this.Jd = r1;
    }

    public int vG() {
        return this.vG;
    }
}
