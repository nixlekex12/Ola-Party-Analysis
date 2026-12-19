package com.bykv.vk.openvk.component.video.pvs.pvs.pvs;

import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class pvs implements com.bykv.vk.openvk.component.video.api.pvs.icD {
    private String Jd;
    private String Mxy;
    private String NB;
    private String icD;
    private String pvs;
    private String sUS;
    private String so;
    private String vG;
    private String yiw;

    public pvs() {
        this.pvs = "video_reward_full";
        this.icD = "video_brand";
        this.vG = "video_splash";
        this.Jd = "video_default";
    }

    private static void pvs(File[] r1, int r2, Set<String> r3) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r1 != null) goto L18;
        return;
    L18:
        if (r1.length <= r2) goto L24;
        List r4 = Arrays.asList(r1);     // Catch: Throwable -> L17
        Collections.sort(r4, new AnonymousClass1());     // Catch: Throwable -> L17
    L9:
        if (r2 >= r4.size()) goto L26;
        File r0 = (File) r4.get(r2);     // Catch: Throwable -> L17
        if (r3 == null) goto L15;
        if (r3.contains(r0.getAbsolutePath()) == true) goto L15;
        ((File) r4.get(r2)).delete();     // Catch: Throwable -> L17
    L15:
        r2 = r2 + 1;
        goto L9
    L26:
        return;
    L24:
        return;
    }

    private List<com.bykv.vk.openvk.component.video.api.pvs.pvs> sUS() {
        ArrayList r0 = new ArrayList();
        r0.add(new com.bykv.vk.openvk.component.video.api.pvs.pvs(new File(pvs()).listFiles(), com.bykv.vk.openvk.component.video.pvs.pvs.vG()));
        r0.add(new com.bykv.vk.openvk.component.video.api.pvs.pvs(new File(icD()).listFiles(), com.bykv.vk.openvk.component.video.pvs.pvs.icD()));
        r0.add(new com.bykv.vk.openvk.component.video.api.pvs.pvs(new File(NB()).listFiles(), com.bykv.vk.openvk.component.video.pvs.pvs.Jd()));
        r0.add(new com.bykv.vk.openvk.component.video.api.pvs.pvs(new File(vG()).listFiles(), com.bykv.vk.openvk.component.video.pvs.pvs.NB()));
        return r0;
    }

    private Set<String> yiw() {
        HashSet r0 = new HashSet();
        Iterator<com.bykv.vk.openvk.component.video.pvs.pvs.pvs> r1 = com.bykv.vk.openvk.component.video.pvs.pvs.pvs.pvs.values().iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        com.bykv.vk.openvk.component.video.pvs.pvs.pvs r2 = r1.next();
        if (r2 == null) goto L4;
        if (r2.pvs() == null) goto L4;
        com.bykv.vk.openvk.component.video.api.vG.vG r3 = r2.pvs();
        r0.add(com.bykv.vk.openvk.component.video.pvs.NB.icD.icD(r3.icD(), r3.IP()).getAbsolutePath());
        r0.add(com.bykv.vk.openvk.component.video.pvs.NB.icD.vG(r3.icD(), r3.IP()).getAbsolutePath());
        goto L4
    L10:
        Iterator<com.bykv.vk.openvk.component.video.pvs.pvs.icD.icD> r4 = com.bykv.vk.openvk.component.video.pvs.pvs.icD.vG.pvs.values().iterator();
    L12:
        if (r4.hasNext() == false) goto L18;
        com.bykv.vk.openvk.component.video.pvs.pvs.icD.icD r5 = r4.next();
        if (r5 == null) goto L12;
        if (r5.pvs() == null) goto L12;
        com.bykv.vk.openvk.component.video.api.vG.vG r6 = r5.pvs();
        r0.add(com.bykv.vk.openvk.component.video.pvs.NB.icD.icD(r6.icD(), r6.IP()).getAbsolutePath());
        r0.add(com.bykv.vk.openvk.component.video.pvs.NB.icD.vG(r6.icD(), r6.IP()).getAbsolutePath());
        goto L12
    L18:
        return r0;
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs.icD
    public synchronized void Jd() {
        monitor-enter(this);
        List<com.bykv.vk.openvk.component.video.api.pvs.pvs> r0 = sUS();     // Catch: Throwable -> L21
        if (Build.VERSION.SDK_INT < 23) goto L19;
        Set<String> r1 = null;
        Iterator<com.bykv.vk.openvk.component.video.api.pvs.pvs> r2 = r0.iterator();     // Catch: Throwable -> L21
    L6:
        if (r2.hasNext() == false) goto L19;
        com.bykv.vk.openvk.component.video.api.pvs.pvs r3 = r2.next();     // Catch: Throwable -> L21
        File[] r4 = r3.pvs();     // Catch: Throwable -> L21
        if (r4 == null) goto L6;
        if (r4.length < r3.icD()) goto L6;
        if (r1 != null) goto L14;
        r1 = yiw();     // Catch: Throwable -> L21
    L14:
        int r5 = r3.icD() - 2;     // Catch: Throwable -> L21
        if (r5 >= 0) goto L17;
        r5 = 0;
    L17:
        pvs(r3.pvs(), r5, r1);     // Catch: Throwable -> L21
    L19:
        monitor-exit(this);
        return;
    L21:
        th = move-exception;
        throw th;
    }

    public String NB() {
        if (this.yiw != null) goto L8;
        this.yiw = this.NB + File.separator + this.icD;
        File r0 = new File(this.yiw);
        if (r0.exists() == true) goto L8;
        r0.mkdirs();
    L8:
        return this.yiw;
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs.icD
    public long icD(com.bykv.vk.openvk.component.video.api.vG.vG r3) {
        if (TextUtils.isEmpty(r3.icD()) == false) goto L5;
        return 0;
    L5:
        if (TextUtils.isEmpty(r3.IP()) == false) goto L8;
        return 0;
    L8:
        return com.bykv.vk.openvk.component.video.pvs.NB.icD.pvs(r3.icD(), r3.IP());
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs.icD
    public String icD() {
        if (this.so != null) goto L8;
        this.so = this.NB + File.separator + this.vG;
        File r0 = new File(this.so);
        if (r0.exists() == true) goto L8;
        r0.mkdirs();
    L8:
        return this.so;
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs.icD
    public String pvs() {
        if (this.sUS != null) goto L8;
        this.sUS = this.NB + File.separator + this.pvs;
        File r0 = new File(this.sUS);
        if (r0.exists() == true) goto L8;
        r0.mkdirs();
    L8:
        return this.sUS;
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs.icD
    public void pvs(String r1) {
        this.NB = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs.icD
    public boolean pvs(com.bykv.vk.openvk.component.video.api.vG.vG r3) {
        if (TextUtils.isEmpty(r3.icD()) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r3.IP()) == false) goto L8;
        return false;
    L8:
        return new File(r3.icD(), r3.IP()).exists();
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs.icD
    public String vG() {
        if (this.Mxy != null) goto L8;
        this.Mxy = this.NB + File.separator + this.Jd;
        File r0 = new File(this.Mxy);
        if (r0.exists() == true) goto L8;
        r0.mkdirs();
    L8:
        return this.Mxy;
    }
}
