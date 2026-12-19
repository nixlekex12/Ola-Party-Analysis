package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.yy.base.taskexecutor.hook.f;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    private static pvs Ju;
    private static ArrayMap<File, icD> kj;
    private static boolean pvs;

    @GuardedBy
    private static ArrayMap<String, File> qh;

    @GuardedBy
    private Properties Jd;
    private final File Mxy;
    private volatile boolean NB;
    private final File Wyp;
    private final Object icD;

    @GuardedBy
    private int sUS;

    @GuardedBy
    private long so;
    private final Object vG;

    @GuardedBy
    private long yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.icD$icD, reason: collision with other inner class name */
    private static class C0213icD {

        @GuardedBy
        volatile boolean Jd;
        boolean NB;
        final Properties icD;
        final long pvs;
        final CountDownLatch vG;

        private C0213icD(long r3, Properties r5) {
            this.vG = new CountDownLatch(1);
            this.Jd = false;
            this.NB = false;
            this.pvs = r3;
            this.icD = r5;
        }

        /* synthetic */ C0213icD(long r1, Properties r3, AnonymousClass1 r4) {
            this(r1, r3);
        }

        void pvs(boolean r1, boolean r2) {
            this.NB = r1;
            this.Jd = r2;
            this.vG.countDown();
        }
    }

    public interface pvs {
        ExecutorService getExecutorService();
    }

    public class vG implements SharedPreferences.Editor {

        @GuardedBy
        private boolean Jd;
        private final Object icD;
        final /* synthetic */ icD pvs;

        @GuardedBy
        private final Map<String, Object> vG;

        public vG(icD r1) {
            this.pvs = r1;
            this.icD = new Object();
            this.vG = new HashMap();
            this.Jd = false;
        }

        private C0213icD icD() {
            Object r0 = icD.icD(this.pvs);
            monitor-enter(r0);
        L45:
            th = move-exception;
            throw th;
        L5:
            if (icD.vG(this.pvs) <= 0) goto L7;
            Properties r1 = new Properties();     // Catch: Throwable -> L45
            r1.putAll(icD.Jd(this.pvs));     // Catch: Throwable -> L45
            icD.pvs(this.pvs, r1);     // Catch: Throwable -> L45
        L7:
            Properties r2 = icD.Jd(this.pvs);     // Catch: Throwable -> L45
            icD.NB(this.pvs);     // Catch: Throwable -> L45
            Object r3 = this.icD;     // Catch: Throwable -> L45
            monitor-enter(r3);     // Catch: Throwable -> L45
            boolean r5 = false;
            if (this.Jd == true) goto L12;
        L16:
            Iterator<Map.Entry<String, Object>> r4 = this.vG.entrySet().iterator();     // Catch: Throwable -> L42
        L18:
            if (r4.hasNext() == false) goto L34;
            Map.Entry<String, Object> r6 = r4.next();     // Catch: Throwable -> L42
            String r7 = r6.getKey();     // Catch: Throwable -> L42
            Object r8 = r6.getValue();     // Catch: Throwable -> L42
            if (r8 == this) goto L31;
            if (r8 == null) goto L31;
            if (r2.containsKey(r7) == false) goto L29;
            Object r9 = r2.get(r7);     // Catch: Throwable -> L42
            if (r9 == null) goto L29;
            if (r9.equals(String.valueOf(r8)) == true) goto L18;
        L29:
            r2.put(r7, String.valueOf(r8));     // Catch: Throwable -> L42
        L33:
            r5 = true;
        L31:
            if (r2.containsKey(r7) == false) goto L18;
            r2.remove(r7);     // Catch: Throwable -> L42
            goto L33
        L34:
            this.vG.clear();     // Catch: Throwable -> L42
            if (r5 == false) goto L37;
            icD.sUS(this.pvs);     // Catch: Throwable -> L42
        L37:
            long r10 = icD.yiw(this.pvs);     // Catch: Throwable -> L42
            monitor-exit(r3);     // Catch: Throwable -> L42
            monitor-exit(r0);     // Catch: Throwable -> L45
            return new C0213icD(r10, r2, null);
        L12:
            if (r2.isEmpty() == true) goto L14;
            r2.clear();     // Catch: Throwable -> L42
            boolean r11 = true;
        L15:
            this.Jd = false;     // Catch: Throwable -> L42
            r5 = r11;
            goto L16
        L14:
            r11 = false;
        L42:
            th = move-exception;
            throw th;     // Catch: Throwable -> L45
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            C0213icD r0 = icD();
            icD.pvs(this.pvs, r0, false);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor clear() {
            return pvs();
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            if (icD.vG() == false) goto L5;
            System.currentTimeMillis();
        L5:
            C0213icD r0 = icD();
            icD.pvs(this.pvs, r0, true);
            r0.vG.await();     // Catch: Throwable -> L9 InterruptedException -> L12
            icD.vG();
            return r0.Jd;
        L12:
            icD.vG();
            return false;
        L9:
            th = move-exception;
            icD.vG();
            throw th;
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putBoolean(String r1, boolean r2) {
            return pvs(r1, r2);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putFloat(String r1, float r2) {
            return pvs(r1, r2);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putInt(String r1, int r2) {
            return pvs(r1, r2);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putLong(String r1, long r2) {
            return pvs(r1, r2);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putString(String r1, @Nullable String r2) {
            return pvs(r1, r2);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putStringSet(String r1, @Nullable Set r2) {
            return pvs(r1, r2);
        }

        public vG pvs() {
            Object r0 = this.icD;
            monitor-enter(r0);
            this.Jd = true;     // Catch: Throwable -> L8
            monitor-exit(r0);     // Catch: Throwable -> L8
            return this;
        L8:
            th = move-exception;
            throw th;
        }

        public vG pvs(String r3) {
            Object r0 = this.icD;
            monitor-enter(r0);
            this.vG.put(r3, this);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        public vG pvs(String r3, float r4) {
            Object r0 = this.icD;
            monitor-enter(r0);
            this.vG.put(r3, Float.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        public vG pvs(String r3, int r4) {
            Object r0 = this.icD;
            monitor-enter(r0);
            this.vG.put(r3, Integer.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        public vG pvs(String r3, long r4) {
            Object r0 = this.icD;
            monitor-enter(r0);
            this.vG.put(r3, Long.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        public vG pvs(String r3, @Nullable String r4) {
            Object r0 = this.icD;
            monitor-enter(r0);
            this.vG.put(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        public vG pvs(String r4, @Nullable Set<String> r5) {
            Object r0 = this.icD;
            monitor-enter(r0);
            Map<String, Object> r1 = this.vG;     // Catch: Throwable -> L11
            if (r5 != null) goto L7;
            HashSet r6 = null;
        L8:
            r1.put(r4, r6);     // Catch: Throwable -> L11
            monitor-exit(r0);     // Catch: Throwable -> L11
            return this;
        L7:
            r6 = new HashSet(r5);     // Catch: Throwable -> L11
        L11:
            th = move-exception;
            throw th;
        }

        public vG pvs(String r3, boolean r4) {
            Object r0 = this.icD;
            monitor-enter(r0);
            this.vG.put(r3, Boolean.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor remove(String r1) {
            return pvs(r1);
        }
    }

    static {
    }

    private icD(File r3) {
        Object r0 = new Object();
        this.icD = r0;
        this.vG = new Object();
        this.Jd = new Properties();
        this.NB = false;
        this.sUS = 0;
        this.Mxy = r3;
        this.Wyp = pvs(r3);
        monitor-enter(r0);
        this.NB = false;     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        pvs r4 = Ju;
        if (r4 != null) goto L9;
    L13:
        final String r1 = "TTPropHelper";
        f.h(new AnonymousClass1(this, r1), "\u200bcom.bytedance.sdk.component.icD").start();
        return;
    L9:
        if (r4.getExecutorService() == null) goto L13;
        Ju.getExecutorService().execute(new AnonymousClass2(this));
        return;
    L15:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ Properties Jd(icD r0) {
        return r0.Jd;
    }

    private void Jd() {
    L3:
        if (this.NB == true) goto L7;
        this.icD.wait();     // Catch: InterruptedException -> L6
        goto L3
    }

    static /* synthetic */ int Mxy(icD r2) {
        int r0 = r2.sUS;
        r2.sUS = r0 - 1;
        return r0;
    }

    static /* synthetic */ int NB(icD r2) {
        int r0 = r2.sUS;
        r2.sUS = r0 + 1;
        return r0;
    }

    static /* synthetic */ Object icD(icD r0) {
        return r0.icD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12, types: [long] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [long] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.FileOutputStream] */
    @GuardedBy
    private void icD(C0213icD r9, boolean r10) {
        if (pvs == false) goto L5;
        System.currentTimeMillis();
    L5:
        boolean r0 = this.Mxy.exists();
        if (pvs == false) goto L9;
        System.currentTimeMillis();
    L9:
        if (r0 == false) goto L95;
        ?? r3 = this.so;
        if (r3 >= r9.pvs) goto L25;
        if (r10 == false) goto L14;
        boolean r1 = true;
    L26:
        if (r1 == true) goto L29;
        r9.pvs(false, true);
        return;
    L29:
        boolean r11 = this.Wyp.exists();
        if (pvs == false) goto L32;
        System.currentTimeMillis();
    L32:
        if (r11 == false) goto L34;
        this.Mxy.delete();
        goto L95
    L34:
        if (this.Mxy.renameTo(this.Wyp) == true) goto L95;
        Log.e("TTPropHelper", "Couldn't rename file " + this.Mxy + " to backup file " + this.Wyp);
        r9.pvs(false, false);
        return;
    L14:
        Object r12 = this.icD;
        monitor-enter(r12);
        r3 = this.yiw;     // Catch: Throwable -> L22
        if (r3 != r9.pvs) goto L19;
        r1 = true;
    L20:
        monitor-exit(r12);     // Catch: Throwable -> L22
        goto L26
    L19:
        r1 = false;
    L22:
        th = move-exception;
        throw th;
    L25:
        r1 = false;
    L95:
        Object r13 = this.vG;     // Catch: Throwable -> L83
        monitor-enter(r13);     // Catch: Throwable -> L83
        FileOutputStream r4 = new FileOutputStream(this.Mxy);     // Catch: Throwable -> L54 Exception -> L56
    L52:
        Exception e = e;
    L58:
        Log.e("TTPropHelper", "saveToLocal: ", e);     // Catch: Throwable -> L73
        r9.pvs(false, false);     // Catch: Throwable -> L73
        if (r4 != null) goto L102;
    L64:
        monitor-exit(r13);     // Catch: Throwable -> L80
        if (pvs == false) goto L68;
        System.currentTimeMillis();     // Catch: Throwable -> L83
    L68:
        this.Wyp.delete();     // Catch: Throwable -> L83
        if (pvs == false) goto L71;
        System.currentTimeMillis();     // Catch: Throwable -> L83
    L71:
        this.so = r9.pvs;     // Catch: Throwable -> L83
        r9.pvs(true, true);     // Catch: Throwable -> L83
        return;
    L102:
        r4.close();     // Catch: Throwable -> L62
    L62:
        th = move-exception;
        String r5 = "TTPropHelper";
        String r2 = th.getMessage();     // Catch: Throwable -> L80
    L50:
        Log.w(r5, r2);     // Catch: Throwable -> L80
        goto L64
    L43:
        if (pvs == false) goto L45;
        System.currentTimeMillis();     // Catch: Exception -> L52 Throwable -> L73
    L45:
        r9.icD.store(r4, null);     // Catch: Exception -> L52 Throwable -> L73
        r4.close();     // Catch: Throwable -> L48
    L48:
        th = move-exception;
        r5 = "TTPropHelper";
        r2 = th.getMessage();     // Catch: Throwable -> L80
        goto L50
    L73:
        Throwable th = th;
    L74:
        if (r3 != 0) goto L96;
    L79:
        throw th;     // Catch: Throwable -> L80
    L96:
        r3.close();     // Catch: Throwable -> L77
    L77:
        th = move-exception;
        Log.w("TTPropHelper", th.getMessage());     // Catch: Throwable -> L80
    L56:
        e = move-exception;
        r4 = null;
        e = e;
    L54:
        th = move-exception;
        r3 = 0;
        th = th;
    L80:
        th = move-exception;
        throw th;     // Catch: Throwable -> L83
    L83:
        th = move-exception;
        Log.w("TTPropHelper", "writeToFile: Got exception:", th);
        if (this.Mxy.exists() == true) goto L87;
    L89:
        r9.pvs(false, false);
        return;
    L87:
        if (this.Mxy.delete() == true) goto L89;
        Log.e("TTPropHelper", "Couldn't clean up partially-written file " + this.Mxy);
        goto L89
    }

    static /* synthetic */ void icD(icD r0, C0213icD r1, boolean r2) {
        r0.icD(r1, r2);
    }

    @RequiresApi
    public static icD pvs(@NotNull Context r2, String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        r3 = "tt_prop";
    L6:
        monitor-enter(icD.class);
    L23:
        th = move-exception;
        throw th;
    L8:
        if (qh != null) goto L10;
        qh = new ArrayMap();     // Catch: Throwable -> L23
    L10:
        File r1 = qh.get(r3);     // Catch: Throwable -> L23
        if (r1 != null) goto L14;
        r1 = new File(r2.getFilesDir(), r3);     // Catch: Throwable -> L23
        qh.put(r3, r1);     // Catch: Throwable -> L23
    L14:
        if (kj != null) goto L16;
        kj = new ArrayMap();     // Catch: Throwable -> L23
    L16:
        icD r4 = kj.get(r1);     // Catch: Throwable -> L23
        if (r4 != null) goto L21;
        icD r5 = new icD(r1);     // Catch: Throwable -> L23
        kj.put(r1, r5);     // Catch: Throwable -> L23
        monitor-exit(icD.class);     // Catch: Throwable -> L23
        return r5;
    L21:
        monitor-exit(icD.class);
        return r4;
    }

    static /* synthetic */ File pvs(icD r0) {
        return r0.Mxy;
    }

    static File pvs(File r2) {
        return new File(r2.getPath() + ".bak");
    }

    static /* synthetic */ Properties pvs(icD r0, Properties r1) {
        r0.Jd = r1;
        return r1;
    }

    private void pvs(final C0213icD r4, final boolean r5) {
        Runnable r0 = new AnonymousClass3(this, r4, r5);
        if (r5 == false) goto L17;
        Object r1 = this.icD;
        monitor-enter(r1);
    L14:
        th = move-exception;
        throw th;
    L7:
        if (this.sUS != 1) goto L9;
        boolean r2 = true;
    L10:
        monitor-exit(r1);     // Catch: Throwable -> L14
        if (r2 == false) goto L17;
        r0.run();
        return;
    L9:
        r2 = false;
    L17:
        com.bytedance.sdk.component.vG.pvs(r0, true ^ r5);
    }

    public static void pvs(@NotNull pvs r0) {
        Ju = r0;
    }

    static /* synthetic */ void pvs(icD r0, C0213icD r1, boolean r2) {
        r0.pvs(r1, r2);
    }

    static /* synthetic */ long sUS(icD r4) {
        long r0 = r4.yiw;
        r4.yiw = 1 + r0;
        return r0;
    }

    static /* synthetic */ Object so(icD r0) {
        return r0.vG;
    }

    static /* synthetic */ int vG(icD r0) {
        return r0.sUS;
    }

    static /* synthetic */ boolean vG() {
        return pvs;
    }

    static /* synthetic */ long yiw(icD r2) {
        return r2.yiw;
    }

    public vG icD() {
        return new vG(this);
    }

    public float pvs(String r4, float r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return r5;
    L5:
        Object r0 = this.icD;
        monitor-enter(r0);
        Jd();     // Catch: Throwable -> L10 NumberFormatException -> L12
        float r6 = Float.parseFloat(this.Jd.getProperty(r4, String.valueOf(r5)));     // Catch: Throwable -> L10 NumberFormatException -> L12
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r6;
    L12:
        e = move-exception;
        Log.e("TTPropHelper", e.getMessage());     // Catch: Throwable -> L10
        return r5;
    L10:
        th = move-exception;
        throw th;
    }

    public int pvs(String r4, int r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return r5;
    L5:
        Object r0 = this.icD;
        monitor-enter(r0);
        Jd();     // Catch: Throwable -> L10 NumberFormatException -> L12
        int r6 = Integer.parseInt(this.Jd.getProperty(r4, String.valueOf(r5)));     // Catch: Throwable -> L10 NumberFormatException -> L12
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r6;
    L12:
        e = move-exception;
        Log.e("TTPropHelper", e.getMessage());     // Catch: Throwable -> L10
        return r5;
    L10:
        th = move-exception;
        throw th;
    }

    public long pvs(String r4, long r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return r5;
    L5:
        Object r0 = this.icD;
        monitor-enter(r0);
        Jd();     // Catch: Throwable -> L10 NumberFormatException -> L12
        long r6 = Long.parseLong(this.Jd.getProperty(r4, String.valueOf(r5)));     // Catch: Throwable -> L10 NumberFormatException -> L12
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r6;
    L12:
        e = move-exception;
        Log.e("TTPropHelper", e.getMessage());     // Catch: Throwable -> L10
        return r5;
    L10:
        th = move-exception;
        throw th;
    }

    public String pvs(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return r4;
    L5:
        Object r0 = this.icD;
        monitor-enter(r0);
        Jd();     // Catch: Throwable -> L10
        String r5 = this.Jd.getProperty(r3, r4);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r5;
    L10:
        th = move-exception;
        throw th;
    }

    public void pvs() {
        Object r0 = this.icD;
        monitor-enter(r0);
    L49:
        th = move-exception;
        throw th;
    L5:
        if (this.NB == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L49
        return;
    L9:
        if (this.Wyp.exists() == false) goto L11;
        this.Mxy.delete();     // Catch: Throwable -> L49
        this.Wyp.renameTo(this.Mxy);     // Catch: Throwable -> L49
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L49
        Properties r1 = null;
        if (this.Mxy.exists() == false) goto L37;
        Properties r2 = new Properties();
        FileInputStream r3 = new FileInputStream(this.Mxy);     // Catch: Throwable -> L21
        r2.load(r3);     // Catch: Throwable -> L19
        r3.close();     // Catch: Throwable -> L27
    L63:
    L29:
        r1 = r2;
    L19:
        Throwable th = th;
    L57:
        Log.e("TTPropHelper", "reload: ", th);     // Catch: Throwable -> L30
        if (r3 == null) goto L29;
        r3.close();     // Catch: Throwable -> L27
    L30:
        th = move-exception;
        if (r3 != null) goto L52;
    L36:
        throw th;
    L52:
        r3.close();     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        Log.w("TTPropHelper", th.getMessage());
    L21:
        th = move-exception;
        r3 = null;
        th = th;
    L27:
        th = move-exception;
        Log.w("TTPropHelper", th.getMessage());
    L37:
        Object r4 = this.icD;
        monitor-enter(r4);
        if (r1 != null) goto L54;
    L43:
        this.NB = true;     // Catch: Throwable -> L46
        this.icD.notifyAll();     // Catch: Throwable -> L46
        monitor-exit(r4);     // Catch: Throwable -> L46
        return;
    L46:
        th = move-exception;
        throw th;
    L54:
        if (r1.isEmpty() == true) goto L43;
        this.Jd = r1;     // Catch: Throwable -> L46
        goto L43
    }

    public boolean pvs(String r3) {
        Object r0 = this.icD;
        monitor-enter(r0);
        Jd();     // Catch: Throwable -> L7 NumberFormatException -> L9
        boolean r4 = this.Jd.containsKey(r3);     // Catch: Throwable -> L7 NumberFormatException -> L9
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L9:
        e = move-exception;
        Log.e("TTPropHelper", e.getMessage());     // Catch: Throwable -> L7
        return false;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean pvs(String r4, boolean r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return r5;
    L5:
        Object r0 = this.icD;
        monitor-enter(r0);
        Jd();     // Catch: Throwable -> L10 NumberFormatException -> L12
        boolean r6 = Boolean.parseBoolean(this.Jd.getProperty(r4, String.valueOf(r5)));     // Catch: Throwable -> L10 NumberFormatException -> L12
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r6;
    L12:
        e = move-exception;
        Log.e("TTPropHelper", e.getMessage());     // Catch: Throwable -> L10
        return r5;
    L10:
        th = move-exception;
        throw th;
    }
}
