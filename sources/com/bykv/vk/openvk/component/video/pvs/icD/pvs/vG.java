package com.bykv.vk.openvk.component.video.pvs.icD.pvs;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.pvs.icD.Jd;
import com.bykv.vk.openvk.component.video.pvs.icD.NB;
import com.bytedance.sdk.component.so.sUS;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class vG extends com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs {
    private final ReentrantReadWriteLock.ReadLock Jd;
    private final icD Mxy;
    private final ReentrantReadWriteLock.WriteLock NB;
    private final Runnable Wyp;
    private final LinkedHashMap<String, File> icD;
    public final File pvs;
    private final Handler qh;
    private final Set<pvs> sUS;
    private volatile float so;
    private final ReentrantReadWriteLock vG;
    private volatile long yiw;

    private static final class icD {
        private final Map<String, Integer> pvs;

        private icD() {
            this.pvs = new HashMap();
        }

        /* synthetic */ icD(AnonymousClass1 r1) {
            this();
        }

        synchronized void icD(String r4) {
            monitor-enter(this);
        L15:
            th = move-exception;
            throw th;
        L4:
            if (TextUtils.isEmpty(r4) == true) goto L13;
            Integer r0 = this.pvs.get(r4);     // Catch: Throwable -> L15
            if (r0 == null) goto L13;
            if (r0.intValue() != 1) goto L12;
            this.pvs.remove(r4);     // Catch: Throwable -> L15
            monitor-exit(this);
            return;
        L12:
            this.pvs.put(r4, Integer.valueOf(r0.intValue() - 1));     // Catch: Throwable -> L15
        L13:
            monitor-exit(this);
        }

        synchronized void pvs(String r4) {
            monitor-enter(this);
        L13:
            th = move-exception;
            throw th;
        L4:
            if (TextUtils.isEmpty(r4) == true) goto L11;
            Integer r0 = this.pvs.get(r4);     // Catch: Throwable -> L13
            if (r0 != null) goto L10;
            this.pvs.put(r4, 1);     // Catch: Throwable -> L13
            monitor-exit(this);
            return;
        L10:
            this.pvs.put(r4, Integer.valueOf(r0.intValue() + 1));     // Catch: Throwable -> L13
        L11:
            monitor-exit(this);
        }

        synchronized boolean vG(String r2) {
            monitor-enter(this);
        L11:
            th = move-exception;
            throw th;
        L4:
            if (TextUtils.isEmpty(r2) == true) goto L9;
            boolean r3 = this.pvs.containsKey(r2);     // Catch: Throwable -> L11
            monitor-exit(this);
            return r3;
        L9:
            monitor-exit(this);
            return false;
        }
    }

    public interface pvs {
        void pvs(String r1);

        void pvs(Set<String> r1);
    }

    public vG(File r5) throws IOException {
        this.icD = new LinkedHashMap(0, 0.75f, true);
        ReentrantReadWriteLock r0 = new ReentrantReadWriteLock();
        this.vG = r0;
        this.Jd = r0.readLock();
        this.NB = r0.writeLock();
        this.sUS = Collections.newSetFromMap(new ConcurrentHashMap());
        this.yiw = 104857600;
        this.so = 0.5f;
        this.Mxy = new icD(null);
        this.Wyp = new AnonymousClass1(this);
        this.qh = new Handler(Looper.getMainLooper());
        if (r5 != null) goto L5;
    L15:
        if (r5 != null) goto L17;
        String r6 = " dir null";
    L19:
        throw new IOException("dir error!  ".concat(String.valueOf(r6)));
    L17:
        r6 = "exists: " + r5.exists() + ", isDirectory: " + r5.isDirectory() + ", canRead: " + r5.canRead() + ", canWrite: " + r5.canWrite();
        goto L19
    L5:
        if (r5.exists() == false) goto L15;
        if (r5.isDirectory() == false) goto L15;
        if (r5.canRead() == false) goto L15;
        if (r5.canWrite() == false) goto L15;
        this.pvs = r5;
        final int r1 = 5;
        final String r2 = "DiskLruCache";
        sUS.icD(new AnonymousClass2(this, r2, r1));
    }

    private void icD() {
        this.NB.lock();
        File[] r0 = this.pvs.listFiles();     // Catch: Throwable -> L20
        if (r0 != null) goto L6;
    L18:
        this.NB.unlock();
        vG();
        return;
    L6:
        if (r0.length <= 0) goto L18;
        final HashMap r1 = new HashMap(r0.length);     // Catch: Throwable -> L20
        ArrayList r2 = new ArrayList(r0.length);     // Catch: Throwable -> L20
        int r3 = r0.length;     // Catch: Throwable -> L20
        int r4 = 0;
    L8:
        if (r4 >= r3) goto L13;
        File r5 = r0[r4];     // Catch: Throwable -> L20
        if (r5.isFile() == false) goto L12;
        r2.add(r5);     // Catch: Throwable -> L20
        r1.put(r5, Long.valueOf(r5.lastModified()));     // Catch: Throwable -> L20
    L12:
        r4 = r4 + 1;     // Catch: Throwable -> L20
        goto L8
    L13:
        Collections.sort(r2, new AnonymousClass3(this, r1));     // Catch: Throwable -> L20
        Iterator r6 = r2.iterator();     // Catch: Throwable -> L20
    L14:
        if (r6.hasNext() == false) goto L18;
        File r7 = (File) r6.next();     // Catch: Throwable -> L20
        this.icD.put(pvs(r7), r7);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        this.NB.unlock();
        throw th;
    }

    private void icD(long r13) {
        final HashSet r0 = new HashSet();
        this.NB.lock();
        long r1 = 0;
        Iterator<Map.Entry<String, File>> r3 = this.icD.entrySet().iterator();     // Catch: Throwable -> L35
    L5:
        if (r3.hasNext() == false) goto L9;
        r1 = r1 + r3.next().getValue().length();
        goto L5
    L9:
        if (r1 > r13) goto L13;
        this.NB.unlock();
        return;
    L13:
        long r14 = (long) (r13 * this.so);     // Catch: Throwable -> L35
        HashSet r4 = new HashSet();     // Catch: Throwable -> L35
        Iterator<Map.Entry<String, File>> r5 = this.icD.entrySet().iterator();     // Catch: Throwable -> L42
    L16:
        if (r5.hasNext() == false) goto L30;
        Map.Entry<String, File> r6 = r5.next();     // Catch: Throwable -> L42
        File r7 = r6.getValue();     // Catch: Throwable -> L42
        if (r7 != null) goto L20;
    L27:
        String r8 = r6.getKey();     // Catch: Throwable -> L42
    L26:
        r4.add(r8);     // Catch: Throwable -> L42
    L29:
        if (r1 > r14) goto L16;
    L20:
        if (r7.exists() == false) goto L27;
        if (this.Mxy.vG(pvs(r7)) == true) goto L29;
        long r9 = r7.length();     // Catch: Throwable -> L42
        File r10 = new File(r7.getAbsolutePath() + "-tmp");     // Catch: Throwable -> L42
        if (r7.renameTo(r10) == false) goto L29;
        r0.add(r10);     // Catch: Throwable -> L42
        r1 = r1 - r9;     // Catch: Throwable -> L42
        r8 = r6.getKey();     // Catch: Throwable -> L42
    L30:
        Iterator r15 = r4.iterator();     // Catch: Throwable -> L42
    L31:
        if (r15.hasNext() == false) goto L36;
        this.icD.remove((String) r15.next());     // Catch: Throwable -> L42
    L36:
        this.NB.unlock();
        Iterator<pvs> r16 = this.sUS.iterator();
    L38:
        if (r16.hasNext() == false) goto L40;
        r16.next().pvs(r4);
        goto L38
    L40:
        final int r17 = 1;
        final String r2 = "trimSize";
        sUS.icD(new AnonymousClass5(this, r2, r17, r0));
        return;
    L35:
        r4 = null;
        goto L36
    }

    static /* synthetic */ void icD(vG r0) {
        r0.icD();
    }

    static /* synthetic */ long pvs(vG r2) {
        return r2.yiw;
    }

    private String pvs(File r1) {
        return r1.getName();
    }

    static /* synthetic */ void pvs(vG r0, long r1) {
        r0.icD(r1);
    }

    private void vG() {
        this.qh.removeCallbacks(this.Wyp);
        this.qh.postDelayed(this.Wyp, 10000);
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs
    public File Jd(String r2) {
        if (this.Jd.tryLock() == false) goto L6;
        File r3 = this.icD.get(r2);
        this.Jd.unlock();
        return r3;
    L6:
        return null;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs
    public void icD(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        this.Mxy.icD(r2);
        return;
    }

    public void pvs() {
        Jd.vG().Jd();
        Context r0 = NB.pvs();
        if (r0 == null) goto L5;
        com.bykv.vk.openvk.component.video.pvs.icD.icD.vG.pvs(r0).pvs(0);
    L5:
        this.qh.removeCallbacks(this.Wyp);
        final int r1 = 1;
        final String r2 = "clear";
        sUS.icD(new AnonymousClass4(this, r2, r1));
    }

    public void pvs(long r1) {
        this.yiw = r1;
        vG();
    }

    public void pvs(pvs r2) {
        if (r2 == null) goto L5;
        this.sUS.add(r2);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs
    public void pvs(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        this.Mxy.pvs(r2);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs
    public File vG(String r4) {
        this.Jd.lock();
        File r0 = this.icD.get(r4);
        this.Jd.unlock();
        if (r0 == null) goto L5;
        return r0;
    L5:
        File r1 = new File(this.pvs, r4);
        this.NB.lock();
        this.icD.put(r4, r1);
        this.NB.unlock();
        Iterator<pvs> r2 = this.sUS.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        r2.next().pvs(r4);
        goto L7
    L9:
        vG();
        return r1;
    }
}
