package com.bytedance.sdk.component.sUS.pvs;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.cR;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    public static final Jd pvs = null;

    static {
        pvs = new Jd();
    }

    public Jd() {
    }

    private void icD(int r2) {
        if (r2 != 0) goto L6;
        com.bytedance.sdk.component.sUS.pvs.icD.icD.pvs.icD();
        return;
    L6:
        if (r2 != 1) goto L9;
        com.bytedance.sdk.component.sUS.pvs.icD.icD.icD.icD();
        return;
    }

    private void icD(final com.bytedance.sdk.component.sUS.pvs.Jd.pvs r5) {
        final NB r0 = so.yiw().mnm();
        if (r5 == null) goto L24;
        if (r0 != null) goto L6;
        return;
    L6:
        if (so.yiw().sUS() != null) goto L8;
        return;
    L8:
        if (r0.Jd() != null) goto L11;
        return;
    L11:
        if (so.yiw().icD() == true) goto L13;
        so.yiw().pvs(r5);
        return;
    L13:
        if (pvs(so.yiw().sUS(), r0) == false) goto L16;
        so.yiw().pvs(r5);
        return;
    L16:
        vG();
        if (vG() == false) goto L20;
        final String r3 = "dispatchEvent";
        r0.Jd().execute(new AnonymousClass4(this, r3, r5, r0));
        return;
    L20:
        pvs(r5, r0.sUS());
        return;
    }

    static /* synthetic */ void icD(Jd r0, int r1) {
        r0.icD(r1);
    }

    private void icD(pvs r2, Context r3) {
        vG.pvs(r3, "context == null");
        vG.pvs(r2, "AdLogConfig == null");
        vG.pvs(r2.Jd(), "AdLogDepend ==null");
    }

    private void pvs(int r2) {
        if (r2 != 0) goto L6;
        com.bytedance.sdk.component.sUS.pvs.icD.icD.pvs.pvs();
        return;
    L6:
        if (r2 != 1) goto L9;
        com.bytedance.sdk.component.sUS.pvs.icD.icD.icD.pvs();
        return;
    }

    private void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r2, int r3) {
        if (r3 != 0) goto L6;
        com.bytedance.sdk.component.sUS.pvs.icD.icD.pvs.pvs(r2);
        return;
    L6:
        if (r3 != 1) goto L9;
        com.bytedance.sdk.component.sUS.pvs.icD.icD.icD.pvs(r2);
        return;
    }

    static /* synthetic */ void pvs(Jd r0, int r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ void pvs(Jd r0, com.bytedance.sdk.component.sUS.pvs.Jd.pvs r1, int r2) {
        r0.pvs(r1, r2);
    }

    static /* synthetic */ void pvs(Jd r0, String r1, int r2, boolean r3) {
        r0.pvs(r1, r2, r3);
    }

    static /* synthetic */ void pvs(Jd r0, String r1, List r2, boolean r3, int r4, int r5, String r6) {
        r0.pvs(r1, r2, r3, r4, r5, r6);
    }

    private void pvs(pvs r3) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
    L8:
        NB r4 = r3.Jd();
        if (r4 != null) goto L11;
        return;
    L11:
        if (com.bytedance.sdk.component.sUS.pvs.vG.pvs.icD() == false) goto L17;
        Executor r5 = r4.NB();
        if (r5 == null) goto L18;
        r5.execute(new AnonymousClass1(this));
        return;
    L18:
        return;
    L17:
        return;
    L5:
        if (com.bytedance.sdk.component.sUS.pvs.vG.pvs.icD() == false) goto L8;
        com.bytedance.sdk.component.sUS.pvs.vG.pvs.pvs();
    }

    private void pvs(String r2, int r3, boolean r4) {
        if (r3 != 0) goto L6;
        com.bytedance.sdk.component.sUS.pvs.icD.icD.pvs.pvs(r2);
        return;
    L6:
        if (r3 != 1) goto L9;
        com.bytedance.sdk.component.sUS.pvs.icD.icD.icD.pvs(r2, r4);
        return;
    }

    private void pvs(String r2, List<String> r3, boolean r4, int r5, int r6, String r7) {
        if (r5 != 0) goto L6;
        com.bytedance.sdk.component.sUS.pvs.icD.icD.pvs.pvs(r2, r3, r4);
        return;
    L6:
        if (r5 != 1) goto L9;
        com.bytedance.sdk.component.sUS.pvs.icD.icD.icD.pvs(r2, r3, r4, r6, r7);
        return;
    }

    private boolean pvs(Context r4, NB r5) {
        if (r4 == null) goto L17;
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5.sUS() != 2) goto L9;
        return true;
    L9:
        if (r5.sUS() == 1) goto L11;
        return cR.pvs(r4);
    L14:
        th = move-exception;
        th.getMessage();
        return true;
    L11:
        return r5.IP();
    L17:
        return false;
    }

    private boolean vG() {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L6;
        return true;
    L6:
        return false;
    }

    public void icD() {
        final NB r0 = so.yiw().mnm();
        if (r0 != null) goto L5;
        return;
    L5:
        if (so.yiw().sUS() != null) goto L7;
        return;
    L7:
        if (r0.Jd() != null) goto L10;
        return;
    L10:
        if (so.yiw().icD() == true) goto L12;
        so.yiw().qh();
        return;
    L12:
        if (pvs(so.yiw().sUS(), r0) == false) goto L16;
        so.yiw().qh();
        return;
    L16:
        if (vG() == false) goto L19;
        final String r3 = "stop";
        r0.Jd().execute(new AnonymousClass3(this, r3, r0));
        return;
    L19:
        icD(r0.sUS());
    }

    public void pvs() {
        final NB r0 = so.yiw().mnm();
        if (r0 != null) goto L5;
        return;
    L5:
        if (so.yiw().sUS() != null) goto L7;
        return;
    L7:
        if (r0.Jd() != null) goto L10;
        return;
    L10:
        if (so.yiw().icD() == true) goto L12;
        so.yiw().Mxy();
        return;
    L12:
        if (pvs(so.yiw().sUS(), r0) == false) goto L16;
        so.yiw().Mxy();
        return;
    L16:
        if (vG() == false) goto L19;
        final String r3 = "start";
        r0.Jd().execute(new AnonymousClass2(this, r3, r0));
        return;
    L19:
        pvs(r0.sUS());
    }

    public void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r1) {
        icD(r1);
    }

    public void pvs(pvs r3, Context r4) {
        icD(r3, r4);
        so.yiw().pvs(r4);
        so.yiw().pvs(r3.Wyp());
        so.yiw().icD(r3.yiw());
        so.yiw().vG(r3.so());
        so.yiw().pvs(r3.icD());
        so.yiw().Jd(r3.Mxy());
        so.yiw().NB(r3.sUS());
        so r5 = so.yiw();
        if (r3.pvs() != null) goto L5;
        com.bytedance.sdk.component.sUS.pvs.pvs.NB r0 = com.bytedance.sdk.component.sUS.pvs.pvs.pvs.NB.pvs;
    L6:
        r5.pvs(r0);
        so.yiw().icD(r3.qh());
        so.yiw().pvs(r3.Jd());
        so.yiw().pvs(r3.vG());
        so.yiw().pvs(r3.NB());
        com.bytedance.sdk.component.sUS.pvs.icD.vG.vG.pvs(r3.Ju());
        com.bytedance.sdk.component.sUS.pvs.icD.vG.vG.icD(r3.kj());
        pvs(r3);
        return;
    L5:
        r0 = r3.pvs();
        goto L6
    }

    public void pvs(final String r13, final List<String> r14, final boolean r15, Map<String, String> r16, final int r17, final String r18) {
        final NB r6 = so.yiw().mnm();
        if (r6 == null) goto L41;
        if (so.yiw().sUS() == null) goto L41;
        if (r6.Jd() == null) goto L41;
        if (r6.so() == true) goto L13;
        return;
    L13:
        if (r6.sUS() != 1) goto L19;
        if (r14 != null) goto L16;
        return;
    L16:
        if (r14.isEmpty() == false) goto L27;
        return;
    L27:
        if (so.yiw().icD() == false) goto L38;
        if (pvs(so.yiw().sUS(), r6) == true) goto L38;
        if (vG() == false) goto L35;
        final String r2 = "trackFailed";
        r6.Jd().execute(new AnonymousClass5(this, r2, r13, r14, r15, r6, r17, r18));
        return;
    L35:
        pvs(r13, r14, r15, r6.sUS(), r17, r18);
        return;
    L38:
        so.yiw().pvs(r13, r14, r15, r16, r17, r18);
        return;
    L19:
        if (r6.sUS() != 0) goto L27;
        if (TextUtils.isEmpty(r13) == true) goto L25;
        if (r14 != null) goto L24;
        return;
    L24:
        if (r14.isEmpty() == false) goto L27;
        return;
    L25:
        return;
    }

    public void pvs(final String r9, final boolean r10) {
        final NB r5 = so.yiw().mnm();
        if (r5 != null) goto L5;
        return;
    L5:
        if (so.yiw().sUS() != null) goto L7;
        return;
    L7:
        if (r5.Jd() != null) goto L10;
        return;
    L10:
        if (r5.so() == true) goto L13;
        return;
    L13:
        if (r5.sUS() != 0) goto L18;
        if (TextUtils.isEmpty(r9) == false) goto L18;
        return;
    L18:
        if (so.yiw().icD() == true) goto L20;
    L28:
        so.yiw().pvs(r9, r10);
        return;
    L20:
        if (pvs(so.yiw().sUS(), r5) == true) goto L28;
        if (vG() == false) goto L26;
        final String r3 = "trackFailed";
        r5.Jd().execute(new AnonymousClass6(this, r3, r9, r5, r10));
        return;
    L26:
        pvs(r9, r5.sUS(), r10);
    }

    public void pvs(boolean r2) {
        so.yiw().pvs(r2);
    }
}
