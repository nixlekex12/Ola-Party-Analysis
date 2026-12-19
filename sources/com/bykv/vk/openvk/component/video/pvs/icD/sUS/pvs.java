package com.bykv.vk.openvk.component.video.pvs.icD.sUS;

import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.vG.vG;
import com.bykv.vk.openvk.component.video.pvs.icD.Jd;
import com.bykv.vk.openvk.component.video.pvs.icD.NB;
import com.bykv.vk.openvk.component.video.pvs.icD.sUS;
import com.yy.base.taskexecutor.hook.f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    public static final boolean pvs = false;
    private HashMap<String, Boolean> icD;
    private C0186pvs vG;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.component.video.pvs.icD.sUS.pvs$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class icD {
        private static final pvs pvs = null;

        static {
            pvs = new pvs(null);
        }

        static /* synthetic */ pvs pvs() {
            return pvs;
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.component.video.pvs.icD.sUS.pvs$pvs, reason: collision with other inner class name */
    class C0186pvs extends Thread {
        private final Queue<C0187pvs> Jd;
        private Queue<C0187pvs> NB;
        private Queue<C0187pvs> icD;
        final /* synthetic */ pvs pvs;
        private boolean vG;

        /* JADX INFO: renamed from: com.bykv.vk.openvk.component.video.pvs.icD.sUS.pvs$pvs$pvs, reason: collision with other inner class name */
        private class C0187pvs {
            public int Jd;
            public String NB;
            public String icD;
            public int pvs;
            public vG sUS;
            public String[] vG;
            final /* synthetic */ C0186pvs yiw;

            public C0187pvs(C0186pvs r1) {
                this.yiw = r1;
            }
        }

        public C0186pvs(pvs r2) {
            this.pvs = r2;
            super("\u200bcom.bykv.vk.openvk.component.video.pvs.icD.sUS.pvs$pvs");
            this.Jd = new ArrayBlockingQueue(10);
            this.icD = new LinkedBlockingQueue();
            this.vG = true;
            this.NB = new LinkedBlockingQueue();
        }

        private synchronized void icD(C0187pvs r2) {
            monitor-enter(this);
            this.NB.add(r2);     // Catch: Throwable -> L6
            notify();     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        private C0187pvs pvs(int r2, vG r3) {
            this.Jd.size();
            C0187pvs r0 = this.Jd.poll();
            if (r0 != null) goto L5;
            r0 = new C0187pvs(this);
        L5:
            r0.pvs = r2;
            r0.sUS = r3;
            return r0;
        }

        private void pvs() {
        L2:
            C0187pvs r0 = this.NB.poll();
            if (r0 == null) goto L12;
            r0.icD = r0.sUS.Ju();
            r0.vG = new String[]{r0.sUS.Ju()};
            int r1 = r0.sUS.pvs();
            if (r1 > 0) goto L8;
            r1 = r0.sUS.vG();
        L8:
            r0.Jd = r1;
            r0.NB = r0.sUS.IP();
            if (TextUtils.isEmpty(r0.sUS.IP()) == true) goto L11;
            r0.icD = r0.sUS.IP();
        L11:
            r0.sUS = null;
            vG(r0);
            goto L2
        }

        private void pvs(C0187pvs r3) {
            r3.vG = null;
            r3.icD = null;
            r3.pvs = -1;
            r3.sUS = null;
            this.Jd.offer(r3);
        }

        private void vG(C0187pvs r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            this.icD.offer(r2);
            notify();
        }

        public void pvs(vG r2) {
            icD(pvs(0, r2));
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
        L3:
            if (this.vG == false) goto L55;
            monitor-enter(this);
        L52:
            th = move-exception;
            throw th;
        L6:
            if (this.NB.isEmpty() == true) goto L9;
            pvs();     // Catch: Throwable -> L52
        L9:
            if (this.icD.isEmpty() == true) goto L59;
            C0187pvs r0 = this.icD.poll();     // Catch: Throwable -> L52
            if (r0 == null) goto L9;
            int r1 = r0.pvs;     // Catch: Throwable -> L52
            if (r1 == 0) goto L32;
            if (r1 != 1) goto L16;
            Jd.vG().pvs(r0.icD);     // Catch: Throwable -> L52
        L47:
            pvs(r0);     // Catch: Throwable -> L52
            goto L9
        L16:
            if (r1 != 2) goto L18;
            Jd.vG().Jd();     // Catch: Throwable -> L52
            goto L47
        L18:
            if (r1 != 3) goto L20;
            Jd.vG().Jd();     // Catch: Throwable -> L52
            if (NB.vG() != null) goto L28;
            if (NB.icD() == null) goto L47;
            NB.icD().pvs();     // Catch: Throwable -> L52
            goto L47
        L28:
            NB.vG();     // Catch: Throwable -> L52
            throw null;     // Catch: Throwable -> L52
        L20:
            if (r1 != 4) goto L47;
            Jd.vG().Jd();     // Catch: Throwable -> L52
            this.vG = false;     // Catch: Throwable -> L52
            goto L47
        L32:
            String[] r2 = r0.vG;     // Catch: Throwable -> L52
            if (r2 == null) goto L47;
            if (r2.length <= 0) goto L47;
            ArrayList r3 = new ArrayList();     // Catch: Throwable -> L52
            String[] r4 = r0.vG;     // Catch: Throwable -> L52
            int r5 = r4.length;     // Catch: Throwable -> L52
            int r6 = 0;
        L37:
            if (r6 >= r5) goto L42;
            String r7 = r4[r6];     // Catch: Throwable -> L52
            if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r7) == false) goto L41;
            r3.add(r7);     // Catch: Throwable -> L52
        L41:
            r6 = r6 + 1;     // Catch: Throwable -> L52
            goto L37
        L42:
            String[] r9 = (String[]) r3.toArray(new String[r3.size()]);     // Catch: Throwable -> L52
            if (TextUtils.isEmpty(r0.NB) == true) goto L45;
            boolean r8 = true;
        L46:
            Jd.vG().pvs(false, r8, r0.Jd, r0.icD, r9);     // Catch: Throwable -> L52
            goto L47
        L45:
            r8 = false;
            goto L46
        L59:
            wait();     // Catch: InterruptedException -> L56 Throwable -> L52
        L50:
            monitor-exit(this);     // Catch: Throwable -> L52
            goto L3
        }
    }

    static {
        pvs = com.bykv.vk.openvk.component.video.api.sUS.vG.vG();
    }

    private pvs() {
        this.icD = new HashMap();
        icD();
    }

    /* synthetic */ pvs(AnonymousClass1 r1) {
        this();
    }

    public static pvs pvs() {
        return icD.pvs();
    }

    private static com.bykv.vk.openvk.component.video.pvs.icD.pvs.vG vG() {
        File r0 = new File(com.bykv.vk.openvk.component.video.api.vG.pvs().getCacheDir(), "proxy_cache");
        if (r0.exists() == true) goto L14;
        r0.mkdirs();
    L14:
        com.bykv.vk.openvk.component.video.pvs.icD.pvs.vG r1 = new com.bykv.vk.openvk.component.video.pvs.icD.pvs.vG(r0);     // Catch: IOException -> L9
        r1.pvs(104857600);     // Catch: IOException -> L11
        return r1;
    L17:
        return r1;
    L9:
        return null;
    }

    public String icD(vG r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        boolean r0 = !TextUtils.isEmpty(r6.IP());
        if (r0 == false) goto L8;
        String r2 = r6.IP();
    L10:
        return sUS.pvs().pvs(false, r0, r2, new String[]{r6.Ju()});
    L8:
        r2 = r6.Ju();
        goto L10
    }

    public boolean icD() {
        if (this.vG == null) goto L5;
        return true;
    L5:
        com.bykv.vk.openvk.component.video.pvs.icD.pvs.vG r1 = vG();
        if (r1 != null) goto L8;
        return false;
    L8:
        NB.pvs(true);
        NB.icD(true);
        NB.pvs(1);
        sUS.pvs().Jd();
        C0186pvs r4 = new C0186pvs(this);     // Catch: Exception -> L12
        this.vG = r4;     // Catch: Exception -> L12
        r4.setName(f.f("csj_video_cache_preloader", "\u200bcom.bykv.vk.openvk.component.video.pvs.icD.sUS.pvs"));     // Catch: Exception -> L12
        f.h(this.vG, "\u200bcom.bykv.vk.openvk.component.video.pvs.icD.sUS.pvs").start();     // Catch: Exception -> L12
        NB.pvs(r1, com.bykv.vk.openvk.component.video.api.vG.pvs());     // Catch: Exception -> L12
        Jd.vG();     // Catch: Exception -> L12
        Jd.vG().pvs(10485759);
        return true;
    L12:
        return false;
    }

    public boolean pvs(vG r2) {
        if (icD() == false) goto L6;
        this.vG.pvs(r2);
        return true;
    L6:
        return false;
    }
}
