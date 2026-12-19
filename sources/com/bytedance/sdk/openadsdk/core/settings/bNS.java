package com.bytedance.sdk.openadsdk.core.settings;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.cR;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bNS implements NB {
    private final Object Jd;
    private volatile boolean Mxy;
    private final Object NB;
    private pvs Wyp;
    private final CountDownLatch sUS;
    private Properties so;
    private final ConcurrentHashMap<String, Object> vG;
    private final String yiw;

    public class icD implements NB.pvs {
        private final Map<String, Object> icD;
        final /* synthetic */ bNS pvs;
        private final Object vG;

        public icD(bNS r1) {
            this.pvs = r1;
            this.icD = new HashMap();
            this.vG = new Object();
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.NB.pvs
        public NB.pvs pvs(String r3) {
            Object r0 = this.vG;
            monitor-enter(r0);
            this.icD.put(r3, this);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.NB.pvs
        public NB.pvs pvs(String r3, float r4) {
            Object r0 = this.vG;
            monitor-enter(r0);
            this.icD.put(r3, Float.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.NB.pvs
        public NB.pvs pvs(String r3, int r4) {
            Object r0 = this.vG;
            monitor-enter(r0);
            this.icD.put(r3, Integer.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.NB.pvs
        public NB.pvs pvs(String r3, long r4) {
            Object r0 = this.vG;
            monitor-enter(r0);
            this.icD.put(r3, Long.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.NB.pvs
        public NB.pvs pvs(String r3, String r4) {
            Object r0 = this.vG;
            monitor-enter(r0);
            this.icD.put(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.NB.pvs
        public NB.pvs pvs(String r3, boolean r4) {
            Object r0 = this.vG;
            monitor-enter(r0);
            this.icD.put(r3, Boolean.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.NB.pvs
        public void pvs() {
            Properties r0 = new Properties();
            Object r1 = this.vG;
            monitor-enter(r1);
            r0.putAll(bNS.pvs(this.pvs));     // Catch: Throwable -> L27
            Iterator<Map.Entry<String, Object>> r2 = this.icD.entrySet().iterator();     // Catch: Throwable -> L27
            boolean r3 = false;
        L6:
            if (r2.hasNext() == false) goto L22;
            Map.Entry<String, Object> r4 = r2.next();     // Catch: Throwable -> L27
            String r5 = r4.getKey();     // Catch: Throwable -> L27
            Object r6 = r4.getValue();     // Catch: Throwable -> L27
            if (r6 == this) goto L19;
            if (r6 == null) goto L19;
            if (r0.containsKey(r5) == false) goto L17;
            Object r7 = r0.get(r5);     // Catch: Throwable -> L27
            if (r7 == null) goto L17;
            if (r7.equals(r6) == true) goto L6;
        L17:
            r0.put(r5, String.valueOf(r6));     // Catch: Throwable -> L27
        L21:
            r3 = true;
        L19:
            if (r0.containsKey(r5) == false) goto L6;
            r0.remove(r5);     // Catch: Throwable -> L27
            goto L21
        L22:
            this.icD.clear();     // Catch: Throwable -> L27
            if (r3 == false) goto L25;
            bNS.pvs(this.pvs, r0);     // Catch: Throwable -> L27
            bNS.icD(this.pvs, r0);     // Catch: Throwable -> L27
            bNS.icD(this.pvs).clear();     // Catch: Throwable -> L27
        L25:
            monitor-exit(r1);     // Catch: Throwable -> L27
            return;
        L27:
            th = move-exception;
            throw th;
        }
    }

    public interface pvs {
        void icD();

        void pvs();
    }

    public bNS(String r3, pvs r4) {
        this.vG = new ConcurrentHashMap();
        this.Jd = new Object();
        this.NB = new Object();
        this.sUS = new CountDownLatch(1);
        this.so = new Properties();
        this.Mxy = false;
        this.yiw = r3;
        this.Wyp = r4;
        final String r5 = "SetL_".concat(String.valueOf(r3));
        ae.pvs(new AnonymousClass1(this, r5));
    }

    private void NB() {
        if (this.Mxy == true) goto L15;
        SystemClock.elapsedRealtime();     // Catch: InterruptedException -> L10
        if (ae.NB() == false) goto L7;
        int r0 = 4;
    L8:
        this.sUS.await(r0, TimeUnit.SECONDS);     // Catch: InterruptedException -> L10
        return;
    L7:
        r0 = 8;
    L10:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("SdkSettings.Prop", "awaitLoadedLocked: ", e);
        return;
    }

    static /* synthetic */ Properties icD(bNS r0, Properties r1) {
        r0.so = r1;
        return r1;
    }

    static /* synthetic */ ConcurrentHashMap icD(bNS r0) {
        return r0.vG;
    }

    static /* synthetic */ Properties pvs(bNS r0) {
        return r0.so;
    }

    static /* synthetic */ void pvs(bNS r0, Properties r1) {
        r0.pvs(r1);
    }

    private void pvs(Properties r5) {
        Object r0 = this.NB;
        monitor-enter(r0);
        File r1 = sUS();     // Catch: Throwable -> L26
        FileOutputStream r2 = null;
        FileOutputStream r3 = new FileOutputStream(r1);     // Catch: Throwable -> L14 Exception -> L16
        r5.store(r3, null);     // Catch: Throwable -> L10 Exception -> L12
        r1.getAbsolutePath();     // Catch: Throwable -> L10 Exception -> L12
        com.bytedance.sdk.openadsdk.utils.Wyp.pvs(r3);     // Catch: Throwable -> L26
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L26
        mnm.nS();
        return;
    L12:
        e = e;
        r2 = r3;
    L17:
        com.bytedance.sdk.component.utils.Ju.pvs("SdkSettings.Prop", "saveToLocal: ", e);     // Catch: Throwable -> L14
        if (r2 == null) goto L20;
        com.bytedance.sdk.openadsdk.utils.Wyp.pvs(r2);     // Catch: Throwable -> L26
    L10:
        th = th;
        r2 = r3;
    L23:
        if (r2 == null) goto L25;
        com.bytedance.sdk.openadsdk.utils.Wyp.pvs(r2);     // Catch: Throwable -> L26
    L25:
        throw th;     // Catch: Throwable -> L26
    L16:
        e = e;
    L14:
        th = th;
    L26:
        th = move-exception;
        throw th;
    }

    private File sUS() {
        return new File(com.bytedance.sdk.openadsdk.core.mnm.pvs().getFilesDir(), this.yiw);
    }

    protected void Jd() {
        pvs r0 = this.Wyp;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    public boolean icD() {
        return this.Mxy;
    }

    public float pvs(String r3, float r4) {
        if (r3 != null) goto L4;
    L11:
        return r4;
    L4:
        if (r3.isEmpty() == true) goto L11;
        NB();
        return Float.parseFloat(this.so.getProperty(r3, String.valueOf(r4)));
    L9:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("SdkSettings.Prop", "", e);
        goto L11
    }

    public int pvs(String r3, int r4) {
        if (r3 != null) goto L4;
    L11:
        return r4;
    L4:
        if (r3.isEmpty() == true) goto L11;
        NB();
        return Integer.parseInt(this.so.getProperty(r3, String.valueOf(r4)));
    L9:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("SdkSettings.Prop", "", e);
        goto L11
    }

    public long pvs(String r3, long r4) {
        if (r3 != null) goto L4;
    L11:
        return r4;
    L4:
        if (r3.isEmpty() == true) goto L11;
        NB();
        return Long.parseLong(this.so.getProperty(r3, String.valueOf(r4)));
    L9:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("SdkSettings.Prop", "", e);
        goto L11
    }

    public NB.pvs pvs() {
        return new icD(this);
    }

    public <T> T pvs(String r3, T r4, NB.icD<T> r5) {
        if (r3 != null) goto L4;
    L21:
        return r4;
    L4:
        if (r3.isEmpty() == true) goto L21;
        if (this.vG.containsKey(r3) == true) goto L22;
        NB();
        String r0 = this.so.getProperty(r3, null);
        if (r0 != null) goto L16;
        return r4;
    L16:
        if (r5 == null) goto L21;
        T r6 = r5.icD(r0);
        if (r6 == null) goto L21;
        this.vG.put(r3, r6);
        return r6;
    L22:
        return (T) this.vG.get(r3);
    L10:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("SdkSettings.Prop", "", e);
        return r4;
    }

    public String pvs(String r2, String r3) {
        if (r2 != null) goto L4;
    L8:
        return r3;
    L4:
        if (r2.isEmpty() == true) goto L8;
        NB();
        return this.so.getProperty(r2, r3);
    }

    public void pvs(boolean r9) {
        Object r0 = this.Jd;
        monitor-enter(r0);
    L68:
        th = move-exception;
        throw th;
    L5:
        if (this.Mxy == false) goto L9;
        if (r9 == true) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L68
        return;
    L9:
        File r10 = sUS();     // Catch: Throwable -> L68
        if (r10.exists() == false) goto L43;
        Properties r1 = new Properties();     // Catch: Throwable -> L68
        FileInputStream r3 = null;
        FileInputStream r4 = new FileInputStream(r10);     // Catch: Throwable -> L23 OutOfMemoryError -> L72
        goto L74
    L80:
        r1.load(r4);     // Catch: Throwable -> L20 OutOfMemoryError -> L22
        r1.size();     // Catch: Throwable -> L20 OutOfMemoryError -> L22
        new StringBuilder("items from ").append(r10.getAbsolutePath());     // Catch: Throwable -> L20 OutOfMemoryError -> L22
        if (r1.isEmpty() == true) goto L17;
        this.so = r1;     // Catch: Throwable -> L20 OutOfMemoryError -> L22
        this.vG.clear();     // Catch: Throwable -> L20 OutOfMemoryError -> L22
    L17:
        com.bytedance.sdk.openadsdk.utils.Wyp.pvs(r4);     // Catch: Throwable -> L68
        Object r11 = this.Jd;     // Catch: Throwable -> L68
    L18:
        r11.notifyAll();     // Catch: Throwable -> L68
    L61:
        if (this.Mxy == true) goto L65;
        pvs r12 = this.Wyp;     // Catch: Throwable -> L68
        if (r12 == null) goto L65;
        r12.pvs();     // Catch: Throwable -> L68
    L65:
        this.Mxy = true;     // Catch: Throwable -> L68
        this.sUS.countDown();     // Catch: Throwable -> L68
        monitor-exit(r0);     // Catch: Throwable -> L68
        return;
    L22:
        r3 = r4;
    L20:
        th = th;
        r3 = r4;
    L24:
        com.bytedance.sdk.component.utils.Ju.pvs("SdkSettings.Prop", "reload: ", th);     // Catch: Throwable -> L29
        if (r3 == null) goto L27;
        com.bytedance.sdk.openadsdk.utils.Wyp.pvs(r3);     // Catch: Throwable -> L68
    L27:
        r11 = this.Jd;     // Catch: Throwable -> L68
    L29:
        th = move-exception;
        if (r3 == null) goto L40;
        com.bytedance.sdk.openadsdk.utils.Wyp.pvs(r3);     // Catch: Throwable -> L68
    L40:
        this.Jd.notifyAll();     // Catch: Throwable -> L68
        throw th;     // Catch: Throwable -> L68
    L23:
        th = th;
    L74:
        com.bytedance.sdk.component.utils.sUS.vG(r10);     // Catch: Throwable -> L33
    L35:
        if (r3 == null) goto L37;
        com.bytedance.sdk.openadsdk.utils.Wyp.pvs(r3);     // Catch: Throwable -> L68
    L37:
        r11 = this.Jd;     // Catch: Throwable -> L68
        goto L18
    L33:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("SdkSettings.Prop", "delete: ", th);     // Catch: Throwable -> L29
        goto L35
    L43:
        if (cR.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs()) == false) goto L61;
        if ("tt_sdk_settings.prop".equals(this.yiw) == false) goto L61;
        boolean r5 = false;
        SharedPreferences r13 = com.bytedance.sdk.openadsdk.core.mnm.pvs().getSharedPreferences("tt_sdk_settings", 0);     // Catch: Exception -> L71 Throwable -> L68
        if (r13.getAll().isEmpty() == true) goto L61;
        NB.pvs r2 = pvs();     // Catch: Exception -> L71 Throwable -> L68
        Iterator<Map.Entry<String, ?>> r6 = r13.getAll().entrySet().iterator();     // Catch: Exception -> L71 Throwable -> L68
    L50:
        if (r6.hasNext() == false) goto L57;
        Map.Entry<String, ?> r7 = r6.next();     // Catch: Exception -> L71 Throwable -> L68
        String r8 = r7.getKey();     // Catch: Exception -> L71 Throwable -> L68
        Object r14 = r7.getValue();     // Catch: Exception -> L71 Throwable -> L68
        if (r8 == null) goto L50;
        if (r8.isEmpty() == true) goto L50;
        if (r14 == null) goto L50;
        r2.pvs(r8, r14.toString());     // Catch: Exception -> L71 Throwable -> L68
        r5 = true;
        goto L50
    L57:
        if (r5 == false) goto L59;
        r2.pvs();     // Catch: Exception -> L71 Throwable -> L68
    L59:
        r13.edit().clear().commit();     // Catch: Exception -> L71 Throwable -> L68
        goto L61
    }

    public boolean pvs(String r3, boolean r4) {
        if (r3 != null) goto L4;
    L11:
        return r4;
    L4:
        if (r3.isEmpty() == true) goto L11;
        NB();
        return Boolean.parseBoolean(this.so.getProperty(r3, String.valueOf(r4)));
    L9:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("SdkSettings.Prop", "", e);
        goto L11
    }

    public void vG() {
        File r0 = sUS();
        if (r0.exists() == false) goto L6;
        r0.delete();
        return;
    }
}
