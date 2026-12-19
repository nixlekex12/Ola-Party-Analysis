package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.view.View;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static String a() {
        StackTraceElement r0 = new Throwable().getStackTrace()[1];
        return ".(" + r0.getFileName() + ":" + r0.getLineNumber() + ")";
    }

    public static String b(Context r1, int r2) {
        if (r2 != (-1)) goto L10;
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L10:
        return r1.getResources().getResourceEntryName(r2);
    L9:
        return "?" + r2;
    }

    public static String c(View r1) {
        return r1.getContext().getResources().getResourceEntryName(r1.getId());
    L4:
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    }

    public static String d(MotionLayout r1, int r2) {
        if (r2 != (-1)) goto L7;
        return "UNDEFINED";
    L7:
        return r1.getContext().getResources().getResourceEntryName(r2);
    }

    public static void e(String r3, String r4, int r5) {
        StackTraceElement[] r6 = new Throwable().getStackTrace();
        int r0 = 1;
        int r7 = Math.min(r5, r6.length - 1);
        String r1 = " ";
    L3:
        if (r0 > r7) goto L5;
        StackTraceElement r2 = r6[r0];
        r6[r0].getFileName();
        r6[r0].getLineNumber();
        r6[r0].getMethodName();
        r1 = r1 + " ";
        r0 = r0 + 1;
        goto L3
    }
}
