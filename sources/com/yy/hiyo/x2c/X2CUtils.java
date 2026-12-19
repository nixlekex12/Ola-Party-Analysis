package com.yy.hiyo.x2c;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Trace;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.env.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;

/* JADX INFO: loaded from: classes9.dex */
public final class X2CUtils {
    private static boolean sDebug;
    private static boolean sEnable;
    private static final SparseArray<IViewCreator> sSparseArray = null;

    /* JADX INFO: renamed from: com.yy.hiyo.x2c.X2CUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class DefaultCreator implements IViewCreator {
        private DefaultCreator() {
        }

        /* synthetic */ DefaultCreator(AnonymousClass1 r1) {
            this();
        }

        @Override // com.yy.hiyo.x2c.IViewCreator
        public View createView(Context r1, ViewGroup r2) {
            return null;
        }
    }

    static {
        sSparseArray = new SparseArray();
        if (g.d() == false) goto L5;
    L10:
        boolean r0 = false;
    L11:
        sDebug = r0;
        sEnable = true;
        updateEnable();
        return;
    L5:
        if (m.e == true) goto L10;
        if (com.yy.base.g.f == false) goto L10;
        r0 = true;
        goto L11
    }

    public X2CUtils() {
    }

    public static int getResourceIdFromAttr(Context r3, int r4) {
        TypedValue r0 = new TypedValue();
        Resources.Theme r5 = r3.getTheme();
        r5.resolveAttribute(r4, r0, true);
        TypedArray r6 = r5.obtainStyledAttributes(r0.resourceId, new int[]{r4});
        return r6.getResourceId(0, 0);
    L5:
        r6.recycle();
        return 0;
    }

    public static View getView(Context r1, int r2) {
        return getView(r1, r2, null);
    }

    public static View getView(Context r11, int r12, ViewGroup r13) {
        AnonymousClass1 r1 = null;
        if (sEnable == true) goto L5;
        return null;
    L5:
        SparseArray<IViewCreator> r0 = sSparseArray;
        monitor-enter(r0);
        IViewCreator r2 = r0.get(r12);     // Catch: Throwable -> L46
        monitor-exit(r0);     // Catch: Throwable -> L46
        if (r2 == null) goto L51;
        String r5 = null;
    L49:
    L39:
        e = move-exception;
        if (sDebug == true) goto L43;
    L45:
        return null;
    L43:
        if (sEnable == false) goto L45;
        com.yy.base.logger.m.c("X2C", String.format("createView fail: %s, error: %s ", new Object[]{r5, e.getMessage()}), e, new Object[0]);
        goto L45
    L35:
        if (sDebug == false) goto L37;
        Trace.beginSection("X2C#" + r5);     // Catch: Exception -> L39
    L37:
        return r2.createView(r11, r13);
    L51:
        r5 = r11.getResources().getResourceName(r12);     // Catch: Exception -> L16
        r5 = r5.substring(r5.lastIndexOf("/") + 1);     // Catch: Exception -> L14
        r2 = (IViewCreator) r11.getClassLoader().loadClass("com.yy.hiyo.x2c.X2C_" + r5).newInstance();     // Catch: Exception -> L14
    L23:
        if (r2 != null) goto L25;
        r2 = new DefaultCreator(r1);
    L25:
        SparseArray<IViewCreator> r6 = sSparseArray;
        monitor-enter(r6);
        r6.put(r12, r2);     // Catch: Throwable -> L30
        monitor-exit(r6);     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        throw th;
    L14:
        e = e;
    L19:
        if (sDebug == false) goto L23;
        if (sEnable == false) goto L23;
        com.yy.base.logger.m.c("X2C", String.format("get view fail: %s, error: %s ", new Object[]{r5, e.getMessage()}), e, new Object[0]);
    L16:
        e = e;
        r5 = null;
    L46:
        th = move-exception;
        throw th;
    }

    public static View inflate(Context r1, int r2, ViewGroup r3) {
        if (r3 == null) goto L4;
        boolean r0 = true;
    L6:
        return inflate(r1, r2, r3, r0);
    L4:
        r0 = false;
        goto L6
    }

    public static View inflate(Context r0, int r1, ViewGroup r2, boolean r3) {
        return inflate(LayoutInflater.from(r0), r1, r2, r3);
    }

    public static View inflate(LayoutInflater r1, int r2, ViewGroup r3) {
        if (r3 == null) goto L4;
        boolean r0 = true;
    L6:
        return inflate(r1, r2, r3, r0);
    L4:
        r0 = false;
        goto L6
    }

    public static View inflate(LayoutInflater r1, int r2, ViewGroup r3, boolean r4) {
        return inflate(r1, r2, r3, r4, false);
    }

    public static View inflate(LayoutInflater r2, int r3, ViewGroup r4, boolean r5, boolean r6) {
        Context r0 = r2.getContext();
        if (r6 == false) goto L5;
        ViewGroup r1 = r4;
    L6:
        View r7 = getView(r0, r3, r1);
        if (r7 == null) goto L17;
        if (r4 == null) goto L13;
        if (r5 == false) goto L13;
        if (r6 == true) goto L13;
        r4.addView(r7);
    L13:
        if (sDebug == false) goto L15;
        Trace.endSection();
    L15:
        return r7;
    L17:
        if (sDebug == false) goto L22;
        if (sEnable == false) goto L22;
        com.yy.base.logger.m.d("X2C", String.format("get view fail: %s", new Object[]{Integer.valueOf(r3)}), new Object[0]);
    L22:
        return r2.inflate(r3, r4, r5);
    L5:
        r1 = null;
        goto L6
    }

    public static View mergeInflate(Context r2, int r3, ViewGroup r4) {
        LayoutInflater r5 = LayoutInflater.from(r2);
        if (r4 == null) goto L5;
        boolean r1 = true;
    L7:
        return inflate(r5, r3, r4, r1, true);
    L5:
        r1 = false;
        goto L7
    }

    public static void setContentView(Activity r1, int r2) {
        if (r1 == null) goto L9;
        View r0 = getView(r1, r2);
        if (r0 == null) goto L6;
        r1.setContentView(r0);
        return;
    L6:
        r1.setContentView(r2);
        return;
    L9:
        throw new IllegalArgumentException("Activity must not be null");
    }

    private static void updateEnable() {
        sEnable = d1.g("x2c_switch", true);
    }
}
