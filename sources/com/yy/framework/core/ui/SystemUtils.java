package com.yy.framework.core.ui;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.view.Window;
import androidx.annotation.Keep;
import com.huawei.hms.api.ConnectionResult;
import java.util.ArrayList;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
class SystemUtils {
    private static final String[] a = null;
    private static int b;
    private static boolean c;
    private static int d;
    private static int e;
    private static boolean f;
    private static boolean g;
    private static boolean h;
    private static boolean i;
    private static boolean j;
    private static boolean k;
    private static Runnable l;
    private static volatile String m;
    private static volatile String n;
    private static int o;
    private static int p;

    public static final enum ButtonOrder extends Enum<ButtonOrder> {
        private static final /* synthetic */ ButtonOrder[] $VALUES = null;
        public static final ButtonOrder LEFT_TO_RIGHT = null;
        public static final ButtonOrder RIGHT_TO_LEFT = null;

        static {
            ButtonOrder r0 = new ButtonOrder("LEFT_TO_RIGHT", 0);
            LEFT_TO_RIGHT = r0;
            ButtonOrder r1 = new ButtonOrder("RIGHT_TO_LEFT", 1);
            RIGHT_TO_LEFT = r1;
            $VALUES = new ButtonOrder[]{r0, r1};
        }

        private ButtonOrder(String r1, int r2) {
            super(r1, r2);
        }

        public static ButtonOrder valueOf(String r1) {
            return (ButtonOrder) Enum.valueOf(ButtonOrder.class, r1);
        }

        public static ButtonOrder[] values() {
            return (ButtonOrder[]) $VALUES.clone();
        }
    }

    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            System.gc();
        }
    }

    static {
        a = new String[]{"M040", "M045"};
        d = -1;
        e = -1;
        i = true;
        j = true;
        k = true;
        l = new a();
        m = "";
        n = "";
        o = -1;
        p = -1;
    }

    SystemUtils() {
    }

    public static boolean a() {
        return h;
    }

    public static boolean b(Context r0) {
        if (g == false) goto L7;
        return f;
    L7:
        return f;
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static void c(Window r1) {
        if (r1 == null) goto L5;
        r1.setFlags(67108864, 67108864);
        return;
    }

    public static int d(Context r5) {
        if (c == false) goto L13;
        return b;
    L13:
        int r1 = r5.getResources().getIdentifier("status_bar_height", "dimen", "android");     // Catch: Exception -> L9
        b = r5.getResources().getDimensionPixelSize(r1);     // Catch: Exception -> L9
        c = true;     // Catch: Exception -> L9
    L12:
        return b;
    L9:
        e = move-exception;
        b = e(r5);
        c = true;
        com.yy.base.a.e(e);
        goto L12
    }

    private static int e(Context r1) {
        if (r1 == null) goto L11;
        return Math.round(r1.getResources().getDisplayMetrics().density * 25.0f);
    L5:
        e = move-exception;
        com.yy.base.a.e(e);
        return 0;
    L11:
        return 0;
    }

    public static boolean f() {
        return h;
    }

    public static boolean g(Activity r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        Window r4 = r3.getWindow();
        if (r4 != null) goto L8;
        return false;
    L8:
        if (r4.getAttributes() == null) goto L15;
        int r5 = r4.getAttributes().flags;
        if ((r5 & Segment.SHARE_MINIMUM) != 1024) goto L12;
        return true;
    L12:
        int r6 = r5 & 2048;
        return false;
    L15:
        return false;
    }

    public static boolean h() {
        return f;
    }

    @Keep
    public static List<ApplicationInfo> hookGetInstalledApplications() {
        return new ArrayList();
    }
}
