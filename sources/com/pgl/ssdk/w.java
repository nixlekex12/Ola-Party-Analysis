package com.pgl.ssdk;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.text.TextUtils;
import android.view.Display;

/* JADX INFO: loaded from: classes4.dex */
public class w {
    private static volatile DisplayManager.DisplayListener a;
    private static volatile boolean b;
    private static String c;
    private static String d;
    private static String e;
    private static DisplayManager f;

    static class a implements DisplayManager.DisplayListener {
        a() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int r2) {
            w.a(r2, 1);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int r2) {
            w.a(r2, 3);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int r2) {
            w.a(r2, 2);
        }
    }

    private static String a(Display r7) {
        String r0 = r7.getName();
        Object r1 = J.a(r7, r7.getClass(), "getType", new Class[0], new Object[0]);
        Object r3 = J.a(r7, r7.getClass(), "getOwnerPackageName", new Class[0], new Object[0]);
        Object r8 = J.a(null, r7.getClass(), "TYPE_VIRTUAL", null);
        if (r1 == null) goto L8;
        if (r8 == null) goto L8;
        if (((Integer) r1).intValue() != ((Integer) r8).intValue()) goto L8;
        boolean r9 = true;
    L10:
        return String.format("%s#%s#%b", new Object[]{r3, r0, Boolean.valueOf(r9)});
    L8:
        r9 = false;
        goto L10
    }

    static void a(int r1, int r2) {
        if (r1 == 0) goto L28;
        Display r3 = f.getDisplay(r1);     // Catch: Throwable -> L26
        if (r3 == null) goto L7;
        String r4 = a(r3);     // Catch: Throwable -> L26
    L9:
        if (r2 == 1) goto L23;
        if (r2 == 2) goto L19;
        if (r2 == 3) goto L15;
        return;
    L15:
        if (r4.equals(e) == true) goto L30;
        e = r4;     // Catch: Throwable -> L26
        return;
    L30:
        return;
    L19:
        if (r4.equals(d) == true) goto L31;
        d = r4;     // Catch: Throwable -> L26
        return;
    L31:
        return;
    L23:
        if (r4.equals(c) == true) goto L32;
        c = r4;     // Catch: Throwable -> L26
        return;
    L32:
        return;
    L7:
        r4 = "pd";
        goto L9
    L33:
        return;
    }

    public static boolean a(Context r5) {
        if (c == null) goto L5;
    L34:
        return true;
    L5:
        if (d != null) goto L34;
        if (e != null) goto L34;
        if (r5 != null) goto L11;
    L33:
        return false;
    L11:
        if (f != null) goto L13;
        f = (DisplayManager) r5.getSystemService("display");
    L13:
        DisplayManager r6 = f;
        if (r6 == null) goto L29;
        Display[] r7 = r6.getDisplays();
        if (r7 == null) goto L29;
        StringBuffer r2 = new StringBuffer();
        int r3 = 0;
    L19:
        if (r3 >= r7.length) goto L28;
        Display r4 = r7[r3];
        if (r4 == null) goto L27;
        if (r4.getDisplayId() == 0) goto L27;
        r2.append(a(r7[r3]));
        if (r3 == (r7.length - 1)) goto L27;
        r2.append(",");
    L27:
        r3 = r3 + 1;
        goto L19
    L28:
        String r8 = r2.toString();
    L31:
        if (TextUtils.isEmpty(r8) == true) goto L33;
        return true;
    L29:
        r8 = "";
        goto L31
    }

    public static void b(Context r2) {
        if (b == false) goto L5;
        return;
    L5:
        b = true;
        if (a != null) goto L9;
        a = new a();
    L9:
        if (f != null) goto L12;
        f = (DisplayManager) r2.getSystemService("display");
    L12:
        if (f == null) goto L17;
        Q r3 = M.a().c();
        if (r3 == null) goto L18;
        f.registerDisplayListener(a, r3);
        return;
    L18:
        return;
    }
}
