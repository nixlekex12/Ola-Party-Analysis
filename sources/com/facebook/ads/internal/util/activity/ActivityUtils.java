package com.facebook.ads.internal.util.activity;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.facebook.ads.internal.util.common.ANActivityLifecycleCallbacksListener;
import com.facebook.ads.redexgen.X.AbstractC3417Ki;
import com.facebook.ads.redexgen.X.C3369Ih;
import com.facebook.ads.redexgen.X.C3422Kp;
import com.facebook.ads.redexgen.X.C3779Ym;
import com.facebook.ads.redexgen.X.C3780Yn;
import com.facebook.ads.redexgen.X.C8A;
import com.facebook.ads.redexgen.X.C8B;
import com.facebook.ads.redexgen.X.ExecutorC3441Li;
import com.facebook.ads.redexgen.X.InterfaceC3420Kl;
import com.facebook.ads.redexgen.X.RunnableC3419Kk;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ActivityUtils implements Application.ActivityLifecycleCallbacks {
    public static Context A01;
    public static C3779Ym A02;
    public static byte[] A03;
    public static String[] A04;
    public static final C3422Kp A05 = null;
    public static final List<InterfaceC3420Kl> A06 = null;
    public static final List<Runnable> A07 = null;
    public static final Map<Activity, Integer> A08 = null;
    public final Class<? extends Activity> A00;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A04;
        String r1 = r2[4];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L11;
        String[] r9 = A04;
        r9[4] = "4AKSMNDzmxTAf23dNNcZP8";
        r9[7] = "cH1";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 12);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A03 = new byte[]{54, 58, 91, 121, 110, 115, 108, 115, 110, 99, 32, 58, 92, 80, 2, 21, 22, 74, 80, 115, 81, 70, 91, 68, 91, 70, 75, 18, 86, 91, 65, 81, 64, 87, 66, 83, 92, 81, 91, 87, 65, 28, 55, 6, 6, 53, 25, 24, 2, 19, 14, 2, 86, 31, 5, 86, 24, 25, 2, 86, 55, 6, 6, 26, 31, 21, 23, 2, 31, 25, 24, 88, 40, 4, 5, 8, 30, 25, 25, 14, 5, 31, 75, 6, 4, 15, 2, 13, 2, 8, 10, 31, 2, 4, 5, 75, 14, 19, 8, 14, 27, 31, 2, 4, 5, 75, 31, 3, 25, 4, 28, 5, 15, 30, 25, 2, 5, 12, 75, 25, 14, 12, 2, 24, 31, 14, 25, 42, 8, 31, 2, 29, 2, 31, 18, 40, 10, 7, 7, 9, 10, 8, 0, 24, 39, 2, 24, 31, 14, 5, 14, 25, 10, 41, 33, 101, 36, 38, 49, 44, 51, 44, 49, 60, 101, 54, 49, 36, 49, 32, 127, 101, 115, 66, 86, 80, 70, 71, 3, 66, 64, 87, 74, 85, 74, 87, 90, 3, 74, 80, 3, 77, 76, 87, 3, 81, 70, 80, 86, 78, 70, 71, 13, 74, 125, 107, 34, 56, 31, 29, 10, 33, 11, 10, 23, 18, 4, 21, 12, 81, 80, 127, 93, 74, 87, 72, 87, 74, 71, 125, 76, 91, 95, 74, 91, 90};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static synchronized void A04(C3779Ym r8, Class<? extends Activity> r9) {
        monitor-enter(ActivityUtils.class);
        A02 = r8;     // Catch: Throwable -> L22
        Context r0 = r8.getApplicationContext();     // Catch: Throwable -> L22
        A01 = r0;     // Catch: Throwable -> L22
        if ((r0 instanceof Application) == false) goto L19;
        ANActivityLifecycleCallbacksListener r1 = ANActivityLifecycleCallbacksListener.getANActivityLifecycleCallbacksListener();     // Catch: Throwable -> L22
        if (r1 == null) goto L18;
        Map<Activity, Integer> r6 = r1.getActivityStateMap();     // Catch: Throwable -> L22
        monitor-enter(r6);     // Catch: Throwable -> L22
        A08.putAll(r6);     // Catch: ConcurrentModificationException -> L11 Throwable -> L14
    L12:
        monitor-exit(r6);     // Catch: Throwable -> L14
    L17:
        ANActivityLifecycleCallbacksListener.unregisterActivityCallbacks(r8);     // Catch: Throwable -> L22
        goto L18
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L22
    L11:
        r8.A07().A9a(A01(208, 8, 114), C8A.A02, new C8B(A01(72, 80, 103)));     // Catch: Throwable -> L14
    L18:
        ActivityUtils r2 = new ActivityUtils(r9);     // Catch: Throwable -> L22
        ((Application) A01).registerActivityLifecycleCallbacks(r2);     // Catch: Throwable -> L22
    L20:
        monitor-exit(ActivityUtils.class);
        return;
    L19:
        r8.A07().A9a(A01(216, 3, LocationRequest.PRIORITY_NO_POWER), C8A.A0d, new C8B(A01(42, 30, 122)));     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    }

    static {
        A04 = new String[]{"ouMPsLdF8VOzsynXqmRiTnVq9sCULlEK", "RDluICFSUJyOT3sC2lXOFgStPQc7gg7Y", "UmtUlnThENixw5hdz8sG1KFdsGmJDk97", "fTn296Ch3TXxkAVBDyGQxp9TrJ", "IUqXVRs0X8uhoFuXuWrDHC", "AqSoSQ8lTXl56yd6tw1FPxb5AEpw6", "5ylHfIThOZnGyEtaFkstDkkPbeVs18fd", "i0x"};
        A02();
        A08 = Collections.synchronizedMap(new WeakHashMap());
        A06 = Collections.synchronizedList(new ArrayList());
        A07 = new ArrayList();
        A05 = C3422Kp.A00();
    }

    public ActivityUtils(Class<? extends Activity> adsActivityClass) {
        this.A00 = adsActivityClass;
    }

    public static synchronized Activity A00() {
        monitor-enter(ActivityUtils.class);
        Activity r6 = null;
        Iterator<Map.Entry<Activity, Integer>> r3 = A08.entrySet().iterator();     // Catch: Throwable -> L30
    L7:
        if (r3.hasNext() == false) goto L11;
        Map.Entry<Activity, Integer> r2 = r3.next();     // Catch: Throwable -> L30
        if (r2.getValue().intValue() != 3) goto L7;
        r6 = r2.getKey();     // Catch: Throwable -> L30
    L11:
        Activity r5 = null;
        if (r6 != null) goto L14;
    L17:
        boolean r1 = true;
    L18:
        if (r1 == false) goto L21;
        r5 = AbstractC3417Ki.A00();     // Catch: Throwable -> L30
    L21:
        if (A02 == null) goto L25;
        if (r1 == false) goto L25;
        if (r6 == r5) goto L25;
        C8B r4 = new C8B(A01(19, 23, 62), A01(203, 5, 20) + r6 + A01(12, 7, 124) + r5);     // Catch: Throwable -> L30
        r4.A05(1);     // Catch: Throwable -> L30
        A02.A07().A9a(A01(208, 8, 114), C8A.A03, r4);     // Catch: Throwable -> L30
    L25:
        if (r6 == null) goto L28;
        monitor-exit(ActivityUtils.class);
        return r6;
    L28:
        monitor-exit(ActivityUtils.class);
        return r5;
    L14:
        if (Build.VERSION.SDK_INT < 28) goto L17;
        r1 = false;
    L30:
        th = move-exception;
        throw th;
    }

    public static void A03(C3780Yn r4) {
        if (C3369Ih.A1N(r4) == true) goto L6;
        return;
    L6:
        if (Build.VERSION.SDK_INT < 29) goto L8;
        return;
    L8:
        RunnableC3419Kk r3 = new RunnableC3419Kk(r4);
        List<Runnable> r1 = A07;
        monitor-enter(r1);
        r1.add(r3);     // Catch: Throwable -> L14
        monitor-exit(r1);     // Catch: Throwable -> L14
        ExecutorC3441Li.A01.A01().postDelayed(r3, 2000);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r4, Bundle r5) {
        A08.put(r4, 1);
        Iterator<InterfaceC3420Kl> r1 = A06.iterator();
        if (r1.hasNext() == false) goto L6;
        r1.next();
        throw new NullPointerException(A01(219, 17, 50));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r3) {
        A08.put(r3, 6);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r8) {
        Map<Activity, Integer> r5 = A08;
        Integer r4 = r5.get(r8);
        if (r4 != null) goto L5;
    L6:
        C8B r6 = new C8B(A01(172, 31, 47), A01(152, 20, 73) + r4 + A01(0, 12, 22) + r8);
        r6.A05(0);
        A02.A07().A9a(A01(208, 8, 114), C8A.A03, r6);
    L7:
        r5.put(r8, 4);
        if (r8.getClass() == this.A00) goto L20;
        List<Runnable> r1 = A07;
        monitor-enter(r1);
        ArrayList r0 = new ArrayList(r1);     // Catch: Throwable -> L17
        r1.clear();     // Catch: Throwable -> L17
        monitor-exit(r1);     // Catch: Throwable -> L17
        Iterator r2 = r0.iterator();
    L15:
        if (r2.hasNext() == false) goto L20;
        ExecutorC3441Li.A01.A01().removeCallbacks((Runnable) r2.next());
    L17:
        th = move-exception;
        throw th;
    L20:
        A05.A01();
        return;
    L5:
        if (r4.intValue() == 3) goto L7;
        goto L6
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r3) {
        A08.put(r3, 3);
        A05.A02();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r3) {
        A08.put(r3, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r3) {
        A08.put(r3, 5);
    }
}
