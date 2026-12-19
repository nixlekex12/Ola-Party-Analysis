package com.bytedance.adsdk.ugeno.icD;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class pvs {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.icD.pvs$pvs, reason: collision with other inner class name */
    public static class C0200pvs {
        public int[] icD;
        public GradientDrawable.Orientation pvs;
        public float[] vG;

        public C0200pvs() {
        }
    }

    public static GradientDrawable.Orientation Jd(String r1) {
        int r2 = Integer.parseInt(r1);     // Catch: Exception -> L24
        if (r2 != 90) goto L7;
        return GradientDrawable.Orientation.LEFT_RIGHT;
    L7:
        if (r2 != 180) goto L11;
        return GradientDrawable.Orientation.TOP_BOTTOM;
    L11:
        if (r2 != 270) goto L15;
        return GradientDrawable.Orientation.RIGHT_LEFT;
    L15:
        if (r2 != 135) goto L19;
        return GradientDrawable.Orientation.TL_BR;
    L19:
        if (r2 != 45) goto L23;
        return GradientDrawable.Orientation.BL_TR;
    L23:
        return GradientDrawable.Orientation.BOTTOM_TOP;
    L25:
        return GradientDrawable.Orientation.LEFT_RIGHT;
    }

    public static C0200pvs icD(String r12) {
        if (TextUtils.isEmpty(r12) == false) goto L5;
        return null;
    L5:
        String r13 = r12.substring(r12.indexOf("(") + 1, r12.lastIndexOf(")"));
        if (TextUtils.isEmpty(r13) == false) goto L8;
        return null;
    L8:
        int r0 = pvs(r13, '%');
        int r1 = r13.indexOf(",");
        String r4 = r13.substring(0, r1);
        C0200pvs r5 = new C0200pvs();
        r5.pvs = Jd(r4);
        String r14 = r13.substring(r1 + 1);
        int[] r2 = new int[r0];
        float[] r6 = new float[r0];
        int r7 = 0;
    L9:
        if (r7 >= r0) goto L17;
        int r8 = r14.indexOf("%");
        String r9 = r14.substring(0, r8 + 1).trim();
        if (r9.contains("rgba") == false) goto L13;
        int r10 = r9.indexOf(")");
    L14:
        int r11 = r10 + 1;
        r2[r7] = pvs(r9.substring(0, r11).trim());
        r6[r7] = vG.pvs(r9.substring(r11, r9.indexOf("%")).trim(), 0.0f) / 100.0f;
        int r15 = r8 + 2;
        if (r14.length() <= r15) goto L17;
        r14 = r14.substring(r15);
        r7 = r7 + 1;
        goto L9
    L13:
        r10 = r9.indexOf(" ");
    L17:
        r5.icD = r2;
        r5.vG = r6;
        return r5;
    }

    public static int pvs(String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L6;
        return -16777216;
    L6:
        if (r7.equals("transparent") == false) goto L8;
        return 0;
    L8:
        int r5 = 1;
        if (r7.charAt(0) != '#') goto L19;
        if (r7.length() != 4) goto L19;
        StringBuilder r0 = new StringBuilder("#");
        char[] r8 = r7.toCharArray();
    L14:
        if (r5 >= r8.length) goto L17;
        r0.append(r8[r5]);
        r0.append(r8[r5]);
        r5 = r5 + 1;
        goto L14
    L17:
        return Color.parseColor(r0.toString());
    L19:
        if (r7.charAt(0) != '#') goto L25;
        if (r7.length() != 7) goto L25;
        return Color.parseColor(r7);
    L25:
        if (r7.charAt(0) != '#') goto L31;
        if (r7.length() != 9) goto L31;
        return Color.parseColor(r7);
    L31:
        if (r7.startsWith("rgba") == true) goto L33;
        return -16777216;
    L33:
        String[] r9 = r7.substring(r7.indexOf("(") + 1, r7.indexOf(")")).split(",");
        if (r9 != null) goto L36;
    L39:
        return -16777216;
    L36:
        if (r9.length != 4) goto L39;
        float r1 = Float.parseFloat(r9[0]);
        float r2 = Float.parseFloat(r9[1]);
        float r3 = Float.parseFloat(r9[2]);
        return ((((((int) ((Float.parseFloat(r9[3]) * 255.0f) + 0.5f)) << 24) | (((int) r1) << 16)) | (((int) r2) << 8)) | ((int) r3)) | 0;
    }

    public static int pvs(String r3, char r4) {
        int r1 = 0;
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return 0;
    L5:
        int r0 = 0;
    L7:
        if (r1 >= r3.length()) goto L12;
        if (r3.charAt(r1) != r4) goto L11;
        r0 = r0 + 1;
    L11:
        r1 = r1 + 1;
        goto L7
    L12:
        return r0;
    }

    public static boolean vG(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return false;
    L6:
        if (r2.startsWith("linear-gradient") == false) goto L9;
        return true;
    L9:
        return false;
    }
}
