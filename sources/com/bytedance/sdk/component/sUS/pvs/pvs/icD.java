package com.bytedance.sdk.component.sUS.pvs.pvs;

import android.text.TextUtils;
import com.bytedance.sdk.component.sUS.pvs.so;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes.dex */
public class icD extends pvs {
    private final vG icD;
    private final Jd pvs;
    private final Queue<String> vG;

    public icD() {
        ConcurrentLinkedQueue r0 = new ConcurrentLinkedQueue();
        this.vG = r0;
        this.pvs = new sUS(r0);
        this.icD = new vG();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public synchronized List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> pvs(int r9, int r10, List<String> r11) {
        monitor-enter(this);
        List r0 = this.pvs.pvs(r9, r10, r11);     // Catch: Throwable -> L80
        if (r0 != null) goto L6;
    L40:
        ArrayList r1 = new ArrayList(this.vG);     // Catch: Throwable -> L80
        if (r11 != null) goto L43;
    L45:
        List r12 = this.icD.pvs(r9, r10, r1);     // Catch: Throwable -> L80
        if (r12 != null) goto L48;
    L65:
        List r2 = r12;
    L66:
        if (r2 != null) goto L68;
    L77:
        ArrayList r13 = new ArrayList();     // Catch: Throwable -> L80
        monitor-exit(this);
        return r13;
    L68:
        if (r2.isEmpty() == true) goto L77;
        Iterator r14 = r2.iterator();     // Catch: Throwable -> L80
    L72:
        if (r14.hasNext() == false) goto L75;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r15 = (com.bytedance.sdk.component.sUS.pvs.Jd.pvs) r14.next();     // Catch: Throwable -> L80
        this.vG.offer(r15.vG());     // Catch: Throwable -> L80
        goto L72
    L75:
        monitor-exit(this);
        return r2;
    L48:
        if (r12.size() == 0) goto L65;
        HashMap r16 = new HashMap();     // Catch: Throwable -> L80
        Iterator r17 = r12.iterator();     // Catch: Throwable -> L80
    L51:
        if (r17.hasNext() == false) goto L53;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3 = (com.bytedance.sdk.component.sUS.pvs.Jd.pvs) r17.next();     // Catch: Throwable -> L80
        r16.put(r3.vG(), r3);     // Catch: Throwable -> L80
        goto L51
    L53:
        r1.size();     // Catch: Throwable -> L80
        if (r1.size() == 0) goto L61;
        Iterator r18 = r1.iterator();     // Catch: Throwable -> L80
    L57:
        if (r18.hasNext() == false) goto L61;
        String r4 = (String) r18.next();     // Catch: Throwable -> L80
        if (r16.get(r4) == null) goto L57;
        r16.remove(r4);     // Catch: Throwable -> L80
    L61:
        r12.clear();     // Catch: Throwable -> L80
        Iterator r19 = r16.keySet().iterator();     // Catch: Throwable -> L80
    L63:
        if (r19.hasNext() == false) goto L65;
        r12.add(r16.get((String) r19.next()));     // Catch: Throwable -> L80
        goto L63
    L43:
        if (r11.isEmpty() == true) goto L45;
        r1.addAll(r11);     // Catch: Throwable -> L80
        goto L45
    L6:
        if (r0.size() == 0) goto L40;
        r0.size();     // Catch: Throwable -> L80
        if (r9 == 1) goto L11;
        r2 = r0;
        if (r9 != 2) goto L66;
    L11:
        List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r20 = this.icD.icD((com.bytedance.sdk.component.sUS.pvs.Jd.pvs) r0.get(0), r0.size());     // Catch: Throwable -> L80
        r2 = r0;
        if (r20 == null) goto L66;
        r2 = r0;
        if (r20.size() == 0) goto L66;
        r20.size();     // Catch: Throwable -> L80
        HashMap r5 = new HashMap();     // Catch: Throwable -> L80
        Iterator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r6 = r20.iterator();     // Catch: Throwable -> L80
    L17:
        if (r6.hasNext() == false) goto L19;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r7 = r6.next();     // Catch: Throwable -> L80
        r5.put(r7.vG(), r7);     // Catch: Throwable -> L80
        goto L17
    L19:
        ArrayList r8 = new ArrayList(this.vG);     // Catch: Throwable -> L80
        Iterator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r21 = r20.iterator();     // Catch: Throwable -> L80
    L21:
        if (r21.hasNext() == false) goto L31;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r22 = r21.next();     // Catch: Throwable -> L80
        Iterator r23 = r8.iterator();     // Catch: Throwable -> L80
    L24:
        if (r23.hasNext() == false) goto L28;
        String r24 = (String) r23.next();     // Catch: Throwable -> L80
        if (TextUtils.equals(r22.vG(), r24) == false) goto L24;
        boolean r25 = true;
    L29:
        if (r25 == false) goto L21;
        r5.remove(r22.vG());     // Catch: Throwable -> L80
        goto L21
    L28:
        r25 = false;
        goto L29
    L31:
        Iterator r110 = r0.iterator();     // Catch: Throwable -> L80
    L33:
        if (r110.hasNext() == false) goto L35;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r111 = (com.bytedance.sdk.component.sUS.pvs.Jd.pvs) r110.next();     // Catch: Throwable -> L80
        r5.put(r111.vG(), r111);     // Catch: Throwable -> L80
        goto L33
    L35:
        r0.clear();     // Catch: Throwable -> L80
        Iterator r112 = r5.keySet().iterator();     // Catch: Throwable -> L80
    L37:
        if (r112.hasNext() == false) goto L39;
        r0.add(r5.get((String) r112.next()));     // Catch: Throwable -> L80
        goto L37
    L39:
        r20.clear();     // Catch: Throwable -> L80
        r2 = r0;
    L80:
        th = move-exception;
        throw th;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public void pvs(int r2, long r3) {
        this.icD.pvs(r2, r3);
        this.pvs.pvs(r2, r3);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public synchronized void pvs(int r4, List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r5) {
        monitor-enter(this);
        Iterator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r0 = r5.iterator();     // Catch: Throwable -> L15
    L5:
        if (r0.hasNext() == false) goto L7;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r1 = r0.next();     // Catch: Throwable -> L15
        this.vG.remove(r1.vG());     // Catch: Throwable -> L15
        goto L5
    L7:
        Jd r2 = this.pvs;     // Catch: Throwable -> L15
        if (r2 == null) goto L10;
        r2.pvs(r4, r5);     // Catch: Throwable -> L15
    L10:
        vG r3 = this.icD;     // Catch: Throwable -> L15
        if (r3 == null) goto L13;
        r3.pvs(r4, r5);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public synchronized void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3, int r4) {
        monitor-enter(this);
        if (r4 != 5) goto L20;
    L11:
        vG r0 = this.icD;     // Catch: Throwable -> L17
        if (r0 == null) goto L15;
        if (r3 == null) goto L15;
        r0.pvs(r3, r4);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    L15:
        monitor-exit(this);
        return;
    L20:
        if (so.yiw().mnm().pvs(so.yiw().sUS()) == false) goto L11;
        Jd r1 = this.pvs;     // Catch: Throwable -> L17
        if (r1 == null) goto L11;
        if (r3 == null) goto L11;
        r1.pvs(r3, r4);     // Catch: Throwable -> L17
        goto L11
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public synchronized boolean pvs(int r3, boolean r4) {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (this.pvs.pvs(r3, r4) == false) goto L8;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.jlb(), 1);     // Catch: Throwable -> L19
        monitor-exit(this);
        return true;
    L8:
        if (r3 == 1) goto L12;
        if (r3 == 2) goto L12;
    L17:
        monitor-exit(this);
        return false;
    L12:
        if (this.icD.pvs(r3, r4) == false) goto L17;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.dx(), 1);     // Catch: Throwable -> L19
        monitor-exit(this);
        return true;
    }
}
