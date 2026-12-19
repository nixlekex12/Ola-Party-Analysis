package com.yy.base.logger;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class i {
    public static /* synthetic */ void a(float r0, File[] r1, List r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ int b(File r0, File r1) {
        return f(r0, r1);
    }

    private static boolean c(String r1) {
        if (r1.endsWith(".zip") == false) goto L5;
        return true;
    L5:
        if (r1.endsWith(".7z") == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static void d(@NonNull File[] r16, @NonNull final List<File> r17, long r18, long r20, final float r22) {
        final File[] r0 = r16;
        Runnable r3 = new g(r22, r0, r17);
        if (r18 > 0) goto L7;
        r3.run();
        return;
    L7:
        if (r20 > r18) goto L9;
        long r4 = r18 + 8640000;
    L10:
        SimpleDateFormat r6 = new SimpleDateFormat("yyyy_MM_dd_HH_mm", Locale.US);
        Calendar r7 = Calendar.getInstance();
        r7.setTimeInMillis(r18 * 1000);
        String r10 = r6.format(r7.getTime());
        r7.setTimeInMillis(r4 * 1000);
        String r5 = r6.format(r7.getTime());
        g(r16);
        int r8 = r0.length - 1;
        float r9 = r22;
    L11:
        if (r8 < 0) goto L60;
        File r11 = r0[r8];
        if (r11 == null) goto L58;
        if (TextUtils.isEmpty(r11.getName()) == true) goto L58;
        String r12 = r11.getName();
        int r13 = 0;
        byte r14 = 0;
        byte r15 = 0;
        int r19 = -1;
    L19:
        if (r13 >= r12.length()) goto L46;
        char r21 = r12.charAt(r13);
        if (r19 < 0) goto L23;
    L27:
        if (r19 < 0) goto L45;
        int r110 = r13 - r19;
        if (r110 >= r10.length()) goto L46;
        char r1 = r10.charAt(r110);
        char r111 = r5.charAt(r110);
        if (r21 == r1) goto L37;
        if (r14 != 0) goto L37;
        if (r21 <= r1) goto L36;
        r14 = 1;
        goto L37
    L36:
        r14 = -1;
    L37:
        if (r21 == r111) goto L42;
        if (r15 != 0) goto L42;
        if (r21 <= r111) goto L41;
        r15 = 1;
        goto L42
    L41:
        r15 = -1;
    L42:
        if (r14 == 0) goto L45;
        if (r15 != 0) goto L46;
    L45:
        r13 = r13 + 1;
        goto L19
    L23:
        if (r21 < '0') goto L27;
        if (r21 > '9') goto L27;
        r19 = r13;
    L46:
        if (r14 < 0) goto L58;
        if (r15 > 0) goto L58;
        boolean r2 = c(r12);
        long r112 = r11.length();
        if (r2 == false) goto L55;
        if ((r9 - r112) < 0.0f) goto L58;
        float r23 = r11.length();
    L57:
        r9 = r9 - r23;
        r17.add(r11);
        goto L58
    L55:
        if ((r9 - (r112 * 0.2f)) < 0.0f) goto L60;
        r23 = r11.length() * 0.2f;
    L58:
        r8 = r8 - 1;
        r0 = r16;
    L60:
        if (r9 != r22) goto L77;
        r3.run();
        return;
    L77:
        return;
    L9:
        r4 = r20;
        goto L10
    }

    private static /* synthetic */ void e(float r6, File[] r7, List r8) {
        int r0 = 0;
    L4:
        if (r0 >= r7.length) goto L19;
        File r1 = r7[r0];
        if (r1 == null) goto L18;
        if (r1.isFile() == false) goto L18;
        boolean r2 = c(r1.getName());
        long r4 = r1.length();
        if (r2 == false) goto L15;
        if ((r6 - r4) < 0.0f) goto L18;
        float r3 = r1.length();
    L17:
        r6 = r6 - r3;
        r8.add(r1);
        goto L18
    L15:
        if ((r6 - (r4 * 0.2f)) < 0.0f) goto L26;
        r3 = r1.length() * 0.2f;
        goto L17
    L26:
        return;
    L18:
        r0 = r0 + 1;
        goto L4
    }

    private static /* synthetic */ int f(File r2, File r3) {
        return Long.compare(r2.lastModified(), r3.lastModified());
    }

    private static void g(File[] r1) {
        Arrays.sort(r1, new h());
    }
}
