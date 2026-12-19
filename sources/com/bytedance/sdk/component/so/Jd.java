package com.bytedance.sdk.component.so;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.Ju;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    private static int Jd;
    private static int NB;
    public static final String[] icD = null;
    public static final String[] pvs = null;
    private static AtomicInteger vG;

    public static class pvs {
        public String Jd;
        public String icD;
        public int pvs;
        public String vG;

        public pvs(String r1, int r2, String r3, String r4) {
            this.vG = r1;
            this.pvs = r2;
            this.Jd = r3;
            this.icD = r4;
        }

        public int pvs() {
            return this.pvs;
        }

        public void pvs(int r1) {
            this.pvs = r1;
        }

        public String toString() {
            return "ThreadModel{times=" + this.pvs + ", name='" + this.icD + "', lastStackStack='" + this.vG + "'}";
        }
    }

    static {
        vG = new AtomicInteger(0);
        pvs = new String[]{"com.bytedance.sdk", "com.bykv.vk", "com.ss", "tt_pangle"};
        icD = new String[]{"tt_pangle", "bd_tracker"};
        Jd = 0;
        NB = 0;
    }

    private static void icD() {
        vG r0 = sUS.Mxy();
        if (r0 != null) goto L5;
        return;
    L5:
        int r2 = 1;
        int r1 = vG.addAndGet(1);
        int r3 = sUS.vG;
        if (r3 >= 0) goto L8;
        return;
    L8:
        if ((r1 % r3) == 0) goto L10;
        return;
    L10:
        if (Looper.getMainLooper() == Looper.myLooper()) goto L75;
        Map<Thread, StackTraceElement[]> r4 = Thread.getAllStackTraces();
        HashMap r5 = new HashMap();
        if (r4 != null) goto L15;
        return;
    L15:
        boolean r6 = Ju.pvs();
        int r7 = r4.size();
        if (r7 <= NB) goto L18;
        NB = r7;
    L18:
        Iterator<Map.Entry<Thread, StackTraceElement[]>> r8 = r4.entrySet().iterator();
        int r9 = 0;
        int r10 = 0;
    L20:
        if (r8.hasNext() == false) goto L55;
        Map.Entry<Thread, StackTraceElement[]> r11 = r8.next();
        r10 = r10 + r2;
        Thread r12 = r11.getKey();
        StackTraceElement[] r13 = r11.getValue();
        StringBuilder r14 = new StringBuilder("\n");
        if (r6 == false) goto L24;
        r14.append("Thread Name is : " + r12.getName());
        r14.append("\n");
    L24:
        String r15 = null;
        int r16 = r13.length;
        int r17 = 0;
    L25:
        if (r17 >= r16) goto L39;
        String r18 = r13[r17].toString();
        Iterator<Map.Entry<Thread, StackTraceElement[]>> r19 = r8;
        if (r6 == false) goto L30;
        r14.append(r18 + "\n");
    L30:
        if (TextUtils.isEmpty(r15) == false) goto L38;
        if (pvs(r18, pvs) == true) goto L37;
        if (pvs(r12.getName(), icD) == false) goto L38;
    L37:
        r9 = r9 + 1;
        r15 = r18;
    L38:
        r17 = r17 + 1;
        r8 = r19;
        goto L25
    L39:
        Iterator<Map.Entry<Thread, StackTraceElement[]>> r110 = r8;
        if (r6 == false) goto L53;
        if (TextUtils.isEmpty(r15) == true) goto L50;
        String r20 = r15 + ContainerUtils.FIELD_DELIMITER + r12.getName();
        pvs r21 = (pvs) r5.get(r20);
        if (r21 == null) goto L46;
        r21.pvs(r21.pvs() + 1);
    L47:
        r5.put(r20, r21);
        goto L50
    L46:
        r21 = new pvs(r20, 1, r14.toString(), r12.getName());
    L50:
        if (TextUtils.isEmpty(r14.toString()) == true) goto L53;
        Log.e("PoolTaskStatistics", "Thread index = " + r10 + "   &&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
        Log.w("PoolTaskStatistics", r14.toString());
    L53:
        r8 = r110;
        r2 = 1;
        goto L20
    L55:
        if (r9 <= Jd) goto L57;
        Jd = r9;
    L57:
        if (r6 == false) goto L62;
        Log.e("PoolTaskStatistics", "SDK current threads=" + r9 + ", SDK Max threads=" + Jd + ", Application threads = " + r7 + ", Application max threads = " + NB);
        Iterator r22 = r5.entrySet().iterator();
    L60:
        if (r22.hasNext() == false) goto L62;
        Log.i("PoolTaskStatistics", ((pvs) ((Map.Entry) r22.next()).getValue()).toString());
    L62:
        r0.pvs(new com.bytedance.sdk.component.so.icD.pvs(r9, Jd, r7, NB));
        return;
    }

    public static void pvs() {
        icD();     // Catch: Throwable -> L4
        return;
    }

    private static boolean pvs(String r4, String[] r5) {
        if (TextUtils.isEmpty(r4) == true) goto L13;
        if (r5 == null) goto L13;
        int r0 = r5.length;
        int r2 = 0;
    L7:
        if (r2 >= r0) goto L13;
        if (r4.contains(r5[r2]) == true) goto L10;
        r2 = r2 + 1;
        goto L7
    L10:
        return true;
    L13:
        return false;
    }
}
