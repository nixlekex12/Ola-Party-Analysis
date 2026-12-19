package com.yy.videoplayer.codecrank;

import android.text.TextUtils;
import com.yy.videoplayer.utils.n;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static a f;
    private final int a;
    private boolean b;
    private boolean c;
    private final HashMap<String, C2710a> d;
    private ArrayList<Object> e;

    /* JADX INFO: renamed from: com.yy.videoplayer.codecrank.a$a, reason: collision with other inner class name */
    static class C2710a {
        boolean a;
        String b;
        int c;
        int d;
        ArrayList<Integer> e;
        float f;

        public C2710a() {
            this.e = new ArrayList();
            this.f = -1.0f;
        }

        public String toString() {
            return "LogicCpuInfo{ _name='" + this.b + "', _online=" + this.a + ", _cpu_max_freq=" + this.c + ", _cpu_min_freq=" + this.d + ", _range_scalable_frequencies=" + this.e + '}';
        }
    }

    static {
    }

    private a() {
        this.a = Runtime.getRuntime().availableProcessors();
        this.b = false;
        this.d = new HashMap();
        this.e = new ArrayList();
    }

    public static a b() {
        monitor-enter(a.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (f != null) goto L7;
        f = new a();     // Catch: Throwable -> L10
    L7:
        a r1 = f;     // Catch: Throwable -> L10
        monitor-exit(a.class);     // Catch: Throwable -> L10
        return r1;
    }

    static String c(String r4) {
        RandomAccessFile r0 = null;
        RandomAccessFile r1 = new RandomAccessFile(r4, "r");     // Catch: Throwable -> L17 Exception -> L24
        StringBuffer r5 = new StringBuffer();     // Catch: Throwable -> L14 Exception -> L16
    L5:
        String r2 = r1.readLine();     // Catch: Throwable -> L14 Exception -> L16
        if (r2 == null) goto L8;
        r5.append(r2);     // Catch: Throwable -> L14 Exception -> L16
        r5.append("\n");     // Catch: Throwable -> L14 Exception -> L16
        goto L5
    L8:
        String r6 = r5.toString();     // Catch: Throwable -> L14 Exception -> L16
        String r7 = r6.substring(0, r6.length() - 1);     // Catch: Throwable -> L14 Exception -> L16
        r1.close();     // Catch: IOException -> L11
    L13:
        return r7;
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L13
    L14:
        th = th;
        r0 = r1;
    L18:
        if (r0 != null) goto L33;
    L23:
        throw th;
    L33:
        r0.close();     // Catch: IOException -> L21
    L21:
        e = move-exception;
        e.printStackTrace();
    L25:
        if (r1 != null) goto L35;
    L30:
        return null;
    L35:
        r1.close();     // Catch: IOException -> L28
    L28:
        e = move-exception;
        e.printStackTrace();
        goto L30
    L24:
        r1 = null;
    L17:
        th = th;
        goto L18
    }

    private void d() {
        this.c = true;
        n.e(this, "[Prepare]", "Runtime.getRuntime.availableProcessors : " + this.a);
        int r3 = 0;
    L4:
        if (r3 >= this.a) goto L31;
        String r5 = "/sys/devices/system/cpu/cpu" + r3 + "/cpufreq/scaling_available_frequencies";
        String r4 = c("/sys/devices/system/cpu/cpu" + r3 + "/cpufreq/cpuinfo_max_freq");
        String r6 = c("/sys/devices/system/cpu/cpu" + r3 + "/cpufreq/cpuinfo_min_freq");
        C2710a r7 = new C2710a();
        r7.b = "cpu" + r3;
    L15:
        e = move-exception;
        e.printStackTrace();
        r7.c = 0;
        r7.d = 0;
    L17:
        String r8 = c(r5);
        if (r8 != null) goto L20;
    L29:
        r7.a = false;
        this.c = false;
    L30:
        r3 = r3 + 1;
        goto L4
    L20:
        if (TextUtils.isEmpty(r8) == true) goto L29;
        String[] r9 = r8.split("[ ]+");     // Catch: Exception -> L26
        int r10 = r9.length;     // Catch: Exception -> L26
        int r11 = 0;
    L23:
        if (r11 >= r10) goto L28;
        r7.e.add(Integer.valueOf(Integer.parseInt(r9[r11])));     // Catch: Exception -> L26
        r11 = r11 + 1;
    L28:
        r7.a = true;
        this.d.put(r7.b, r7);
        n.e(this, "[Prepare]", r7.toString());
    L26:
        e = move-exception;
        e.printStackTrace();
        goto L28
    L8:
        if (TextUtils.isEmpty(r4) == false) goto L10;
        r4 = "0";
    L10:
        r7.c = Integer.parseInt(r4);     // Catch: Exception -> L15
        if (TextUtils.isEmpty(r6) == false) goto L13;
        r6 = "0";
    L13:
        r7.d = Integer.parseInt(r6);     // Catch: Exception -> L15
        goto L17
    }

    public static void e() {
        a r0 = b();
        monitor-enter(a.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r0.b == true) goto L7;
        r0.d();     // Catch: Throwable -> L9
        r0.b = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(a.class);     // Catch: Throwable -> L9
    }

    public float a() {
        if (this.c == true) goto L5;
        n.p(this, "[RankTask]", "isInitAllLogicCpuInfo false");
        d();
    L5:
        Set<String> r0 = this.d.keySet();
        if (r0.size() != 0) goto L9;
        n.p(this, "[RankTask]", "LogicCpuInfoMap size is 0!");
        return Float.NaN;
    L9:
        float r1 = 0.0f;
        Iterator<String> r2 = r0.iterator();
    L11:
        if (r2.hasNext() == false) goto L14;
        r1 = r1 + this.d.get(r2.next()).c;
        goto L11
    L14:
        return r1 / r0.size();
    }
}
