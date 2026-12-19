package com.bytedance.sdk.openadsdk.utils;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Picture;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.g1;
import androidx.core.view.p3;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Pj {
    private static int Jd = -1;
    private static final Object Mxy = null;
    private static int NB = -1;
    private static int icD = -1;
    private static float pvs = -1.0f;
    private static WindowManager sUS = null;
    private static Boolean so = null;
    private static float vG = -1.0f;
    private static float yiw = -1.0f;

    static {
        Mxy = new Object();
    }

    public static boolean IP(Context r4) {
        Resources r5 = r4.getResources();     // Catch: Exception -> L13
        int r1 = r5.getIdentifier("config_mainBuiltInDisplayCutout", "string", "android");     // Catch: Exception -> L13
        if (r1 <= 0) goto L6;
        String r6 = r5.getString(r1);     // Catch: Exception -> L13
    L7:
        if (r6 == null) goto L12;
        if (TextUtils.isEmpty(r6) == true) goto L12;
        return true;
    L6:
        r6 = null;
    L12:
        return false;
    }

    public static int Jd(Context r0) {
        pvs(r0);
        return NB;
    }

    public static boolean Jd(Activity r3) {
        if (Build.VERSION.SDK_INT < 28) goto L15;
        DisplayCutout r0 = null;
        WindowInsets r4 = g1.a(r3.getWindow().getDecorView());     // Catch: Exception -> L10
        if (r4 == null) goto L8;
        r0 = p3.a(r4);     // Catch: Exception -> L10
    L8:
        if (r0 != null) goto L17;
        return false;
    L17:
        return true;
    L10:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("UIUtils", e.getMessage());
        return false;
    L15:
        return false;
    }

    public static boolean Jd(View r0) {
        if (r0 != null) goto L4;
        return false;
    L4:
        if (r0.getVisibility() != 0) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean Ju(Context r1) {
        String r2 = Build.MODEL;
        if (r2.equals("IN2010") == false) goto L5;
        return true;
    L5:
        if (r2.equals("IN2020") == false) goto L7;
        return true;
    L7:
        if (r2.equals("KB2000") == false) goto L9;
        return true;
    L9:
        if (r2.startsWith("ONEPLUS") == true) goto L17;
        return false;
    L17:
        return true;
    }

    public static int Mxy(Context r0) {
        return ((Integer) so(r0).second).intValue();
    }

    public static float NB(Context r1) {
        pvs(r1, true);
        return pvs;
    }

    public static void NB(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        final WeakReference r0 = new WeakReference(r3);
        ObjectAnimator r4 = ObjectAnimator.ofFloat(r3, "alpha", new float[]{1.0f, 0.0f});
        r4.addListener(new AnonymousClass1(r0));
        r4.setDuration(800);
        r4.start();
    }

    public static int Wyp(Context r0) {
        return ((Integer) so(r0).first).intValue();
    }

    public static boolean bNS(Context r1) {
        return r1.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    public static int icD(Context r1, float r2) {
        return Float.valueOf(pvs(r1, r2, true)).intValue();
    }

    private static Bitmap icD(SSWebView r4) {
        if (r4 != null) goto L8;
        return null;
    L8:
        Bitmap r1 = Bitmap.createBitmap(r4.getWidth(), r4.getHeight(), Bitmap.Config.RGB_565);     // Catch: Throwable -> L7
        r4.draw(new Canvas(r1));     // Catch: Throwable -> L7
        return r1;
    L7:
        return null;
    }

    private static ArrayList<Integer> icD(Bitmap r11) {
        if (r11 != null) goto L11;
        return null;
    L11:
        int r7 = r11.getWidth();     // Catch: Throwable -> L10
        int r8 = r11.getHeight();     // Catch: Throwable -> L10
        int r9 = r7 * r8;     // Catch: Throwable -> L10
        int[] r10 = new int[r9];     // Catch: Throwable -> L10
        r11.getPixels(r10, 0, r7, 0, 0, r7, r8);     // Catch: Throwable -> L10
        ArrayList<Integer> r12 = new ArrayList();     // Catch: Throwable -> L10
        int r1 = 0;
    L6:
        if (r1 >= r9) goto L9;
        int r2 = r10[r1];     // Catch: Throwable -> L10
        r12.add(Integer.valueOf(Color.rgb((16711680 & r2) >> 16, (65280 & r2) >> 8, r2 & 255)));     // Catch: Throwable -> L10
        r1 = r1 + 1;
        goto L6
    L9:
        return r12;
    L10:
        return null;
    }

    public static void icD(Activity r2) {
        if (r2 != null) goto L7;
        return;
    L7:
        r2.getWindow().getDecorView().setSystemUiVisibility(1792);     // Catch: Exception -> L6
        r2.getWindow().clearFlags(1792);     // Catch: Exception -> L6
        return;
    }

    public static void icD(View r1, final float r2) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (r2 > 0.0f) goto L7;
        return;
    L7:
        r1.setOutlineProvider(new AnonymousClass5(r2));
        r1.setClipToOutline(true);
    }

    public static void icD(View r8, int r9, int r10, int r11, int r12) {
        if (r8 != null) goto L4;
        return;
    L4:
        ViewGroup.LayoutParams r0 = r8.getLayoutParams();
        if (r0 != null) goto L8;
        return;
    L8:
        if ((r0 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        pvs(r8, (ViewGroup.MarginLayoutParams) r0, r9, r10, r11, r12);
        return;
    }

    static /* synthetic */ void icD(com.bytedance.sdk.openadsdk.core.model.cR r0, String r1, String r2, Bitmap r3, String r4, long r5) {
        vG(r0, r1, r2, r3, r4, r5);
    }

    private static boolean icD() {
        if (pvs >= 0.0f) goto L5;
        return true;
    L5:
        if (icD >= 0) goto L7;
        return true;
    L7:
        if (vG >= 0.0f) goto L9;
        return true;
    L9:
        if (Jd >= 0) goto L11;
        return true;
    L11:
        if (NB < 0) goto L20;
        return false;
    L20:
        return true;
    }

    public static int[] icD(Context r11) {
        if (r11 != null) goto L6;
        return null;
    L6:
        if (sUS != null) goto L8;
        sUS = (WindowManager) com.bytedance.sdk.openadsdk.core.mnm.pvs().getSystemService("window");
    L8:
        int[] r0 = new int[2];
        WindowManager r1 = sUS;
        if (r1 == null) goto L14;
        Display r2 = r1.getDefaultDisplay();
        DisplayMetrics r4 = new DisplayMetrics();
        r2.getMetrics(r4);
        int r5 = r4.widthPixels;
        int r6 = r4.heightPixels;
        Point r7 = new Point();     // Catch: Exception -> L19
        Display.class.getMethod("getRealSize", new Class[]{Point.class}).invoke(r2, new Object[]{r7});     // Catch: Exception -> L19
        r5 = r7.x;     // Catch: Exception -> L19
        r6 = r7.y;     // Catch: Exception -> L19
    L12:
        r0[0] = r5;
        r0[1] = r6;
    L14:
        if (r0[0] > 0) goto L16;
    L17:
        DisplayMetrics r12 = r11.getResources().getDisplayMetrics();
        r0[0] = r12.widthPixels;
        r0[1] = r12.heightPixels;
    L18:
        return r0;
    L16:
        if (r0[1] > 0) goto L18;
        goto L17
    }

    public static int[] icD(View r1) {
        if (r1 == null) goto L4;
        int[] r0 = new int[2];
        r1.getLocationOnScreen(r0);
        return r0;
    L4:
        return null;
    }

    public static boolean kj(Context r5) {
        Class<?> r6 = r5.getClassLoader().loadClass("android.util.FtFeature");     // Catch: Throwable -> L5
        return ((Boolean) r6.getMethod("isFeatureSupport", new Class[]{Integer.TYPE}).invoke(r6, new Object[]{32})).booleanValue();
    L8:
        return false;
    }

    public static float pvs() {
        float r0 = yiw;
        if (r0 <= 0.0f) goto L5;
        return r0;
    L5:
        Resources r1 = com.bytedance.sdk.openadsdk.core.mnm.pvs().getResources();
        int r2 = r1.getIdentifier("status_bar_height", "dimen", "android");
        if (r2 <= 0) goto L9;
        float r3 = r1.getDimensionPixelSize(r2);
        yiw = r3;
        return r3;
    L9:
        return 0.0f;
    }

    public static float pvs(Context r0, float r1, boolean r2) {
        pvs(r0);
        float r3 = r1 * NB(r0);
        if (r2 == false) goto L5;
        float r4 = 0.5f;
    L7:
        return r3 + r4;
    L5:
        r4 = 0.0f;
        goto L7
    }

    public static int pvs(Context r1, float r2) {
        pvs(r1);
        float r3 = sUS(r1);
        if (r3 > 0.0f) goto L6;
        r3 = 1.0f;
    L6:
        return (int) ((r2 / r3) + 0.5f);
    }

    public static int pvs(Bitmap r6) {
        ArrayList<Integer> r1 = icD(r6);     // Catch: Throwable -> L25
        if (r1 != null) goto L6;
        return -1;
    L6:
        HashMap r2 = new HashMap();     // Catch: Throwable -> L25
        Iterator<Integer> r3 = r1.iterator();     // Catch: Throwable -> L25
    L8:
        if (r3.hasNext() == false) goto L14;
        Integer r4 = r3.next();     // Catch: Throwable -> L25
        if (r2.containsKey(r4) == false) goto L13;
        int r5 = Integer.valueOf(((Integer) r2.get(r4)).intValue() + 1);     // Catch: Throwable -> L25
        r2.remove(r4);     // Catch: Throwable -> L25
    L12:
        r2.put(r4, r5);     // Catch: Throwable -> L25
        goto L8
    L13:
        r5 = 1;     // Catch: Throwable -> L25
        goto L12
    L14:
        Iterator r7 = r2.entrySet().iterator();     // Catch: Throwable -> L25
        int r8 = 0;
        int r9 = 0;
    L16:
        if (r7.hasNext() == false) goto L20;
        Map.Entry r10 = (Map.Entry) r7.next();     // Catch: Throwable -> L25
        int r11 = ((Integer) r10.getValue()).intValue();     // Catch: Throwable -> L25
        if (r9 >= r11) goto L16;
        r8 = ((Integer) r10.getKey()).intValue();     // Catch: Throwable -> L25
        r9 = r11;
        goto L16
    L20:
        if (r8 != 0) goto L22;
        return -1;
    L22:
        return (int) ((r9 / ((r6.getWidth() * r6.getHeight()) * 1.0f)) * 100.0f);
    L25:
        return -1;
    }

    public static int pvs(String r6, Activity r7) {
        if (ny.NB() == false) goto L19;
        Class<?> r8 = r7.getClassLoader().loadClass("android.os.SystemProperties");     // Catch: Throwable -> L6 IllegalArgumentException -> L8 IllegalAccessException -> L10 NoSuchMethodException -> L12 ClassNotFoundException -> L14
        return ((Integer) r8.getMethod("getInt", new Class[]{String.class, Integer.TYPE}).invoke(r8, new Object[]{new String(r6), 0})).intValue();
    L6:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("UIUtils", e.getMessage());
        return 0;
    L19:
        return 0;
    }

    private static Bitmap pvs(WebView r4) {
        Bitmap r0 = null;
        Picture r5 = r4.capturePicture();     // Catch: Throwable -> L5
        r0 = Bitmap.createBitmap(r5.getWidth(), r5.getHeight(), Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L5
        r5.draw(new Canvas(r0));     // Catch: Throwable -> L5
        return r0;
    L5:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("UIUtils", th.getMessage());
        return r0;
    }

    public static Bitmap pvs(SSWebView r4) {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        return null;
    L5:
        WebView r0 = r4.getWebView();
        int r2 = r0.getLayerType();
        r0.setLayerType(1, null);
        Bitmap r5 = icD(r4);
        if (r5 != null) goto L8;
        r5 = pvs(r0);
    L8:
        r0.setLayerType(r2, null);
        if (r5 != null) goto L12;
        return null;
    L12:
        return com.bytedance.sdk.component.utils.Jd.pvs(r5, r5.getWidth() / 6, r5.getHeight() / 6);
    }

    public static void pvs(Activity r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isFinishing() == true) goto L14;
        r2.getWindow().getDecorView().setSystemUiVisibility(3846);     // Catch: Exception -> L8
        r2.getWindow().addFlags(1792);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("UIUtils", e.getMessage());
        return;
    }

    public static void pvs(Context r1) {
        pvs(r1, false);
    }

    public static void pvs(Context r2, boolean r3) {
        if (r2 != null) goto L4;
        Context r0 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
    L5:
        if (r0 != null) goto L7;
        return;
    L7:
        sUS = (WindowManager) r0.getSystemService("window");
        if (icD() == true) goto L10;
        if (r3 == true) goto L10;
    L11:
        if (r2 != null) goto L13;
        return;
    L13:
        if (r2.getResources() != null) goto L15;
        return;
    L15:
        if (r2.getResources().getConfiguration() != null) goto L17;
        return;
    L17:
        if (r2.getResources().getConfiguration().orientation != 1) goto L22;
        int r4 = Jd;
        int r5 = NB;
        if (r4 <= r5) goto L29;
        Jd = r5;
        NB = r4;
        return;
    L29:
        return;
    L22:
        int r6 = Jd;
        int r7 = NB;
        if (r6 >= r7) goto L30;
        Jd = r7;
        NB = r6;
        return;
    L30:
        return;
    L10:
        DisplayMetrics r8 = r0.getResources().getDisplayMetrics();
        pvs = r8.density;
        icD = r8.densityDpi;
        vG = r8.scaledDensity;
        Jd = r8.widthPixels;
        NB = r8.heightPixels;
        goto L11
    L4:
        r0 = r2;
        goto L5
    }

    public static void pvs(View r0, float r1) {
        if (r0 != null) goto L4;
        return;
    L4:
        r0.setAlpha(r1);
    }

    public static void pvs(View r1, int r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.getVisibility() != r2) goto L6;
        return;
    L6:
        if (pvs(r2) == false) goto L12;
        r1.setVisibility(r2);
        return;
    }

    public static void pvs(View r2, int r3, int r4, int r5, int r6) {
        Rect r0 = new Rect();
        r2.getHitRect(r0);
        r0.top -= r3;
        r0.bottom += r4;
        r0.left -= r5;
        r0.right += r6;
        ((View) r2.getParent()).setTouchDelegate(new com.bytedance.sdk.component.utils.yiw(r0, r2));
    }

    public static void pvs(View r0, View.OnClickListener r1, String r2) {
        if (r0 != null) goto L5;
        com.bytedance.sdk.component.utils.Ju.pvs("OnclickListener ", r2 + " is null , can not set OnClickListener !!!");
        return;
    L5:
        r0.setOnClickListener(r1);
    }

    public static void pvs(View r0, View.OnTouchListener r1, String r2) {
        if (r0 != null) goto L5;
        com.bytedance.sdk.component.utils.Ju.pvs("OnTouchListener ", r2 + " is null , can not set OnTouchListener !!!");
        return;
    L5:
        r0.setOnTouchListener(r1);
    }

    private static void pvs(View r1, ViewGroup.MarginLayoutParams r2, int r3, int r4, int r5, int r6) {
        if (r1 == null) goto L24;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.leftMargin != r3) goto L14;
        if (r2.topMargin != r4) goto L14;
        if (r2.rightMargin != r5) goto L14;
        if (r2.bottomMargin != r6) goto L14;
        return;
    L14:
        if (r3 == (-3)) goto L16;
        r2.leftMargin = r3;
    L16:
        if (r4 == (-3)) goto L18;
        r2.topMargin = r4;
    L18:
        if (r5 == (-3)) goto L20;
        r2.rightMargin = r5;
    L20:
        if (r6 == (-3)) goto L22;
        r2.bottomMargin = r6;
    L22:
        r1.setLayoutParams(r2);
        return;
    }

    public static void pvs(TextView r2, int r3, Context r4, String r5) {
        String r6 = com.bytedance.sdk.component.utils.uc.pvs(r4, r5);
        if (r3 <= 10000) goto L5;
        String r7 = (r3 / 1000) + "k";
    L6:
        r2.setText(String.format(r6, new Object[]{r7}));
        if (r3 != (-1)) goto L10;
        r2.setVisibility(8);
        return;
    L10:
        return;
    L5:
        r7 = String.valueOf(r3);
        goto L6
    }

    public static void pvs(TextView r1, com.bytedance.sdk.openadsdk.core.model.cR r2, Context r3, String r4) {
        if (r2.Ca() == null) goto L5;
        int r5 = r2.Ca().NB();
    L6:
        pvs(r1, r5, r3, r4);
        return;
    L5:
        r5 = -1;
        goto L6
    }

    public static void pvs(TextView r4, TTRatingBar2 r5, double r6, int r8) {
        if (r6 == (-1.0d)) goto L5;
        if (r4 == null) goto L11;
        r4.setText(String.format(Locale.getDefault(), "%.1f", new Object[]{Double.valueOf(r6)}));
    L11:
        pvs(r5, r6, r8);
        return;
    L5:
        if (r4 == null) goto L7;
        r4.setVisibility(8);
    L7:
        r5.setVisibility(8);
    }

    public static void pvs(TextView r1, TTRatingBar2 r2, com.bytedance.sdk.openadsdk.core.model.cR r3) {
        pvs(r1, r2, r3, 14);
    }

    public static void pvs(TextView r2, TTRatingBar2 r3, com.bytedance.sdk.openadsdk.core.model.cR r4, int r5) {
        if (r4 != null) goto L4;
    L6:
        double r0 = -1.0d;
    L7:
        pvs(r2, r3, r0, r5);
        return;
    L4:
        if (r4.Ca() == null) goto L6;
        r0 = r4.Ca().Jd();
        goto L7
    }

    public static void pvs(TextView r1, CharSequence r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        r1.setText(r2);
        return;
    }

    public static void pvs(final com.bytedance.sdk.openadsdk.core.model.cR r10, final String r11, final String r12, final Bitmap r13, final String r14, final long r15) {
        final String r1 = "startCheckPlayableStatusPercentage";
        ae.icD(new AnonymousClass3(r1, r10, r11, r12, r13, r14, r15), 10);
    }

    public static void pvs(TTRatingBar2 r3, double r4, int r6) {
        if (r4 >= 0.0d) goto L6;
        r3.setVisibility(8);
        return;
    L6:
        r3.setVisibility(0);
        r3.pvs(r4, r6);
    }

    private static boolean pvs(int r1) {
        if (r1 != 0) goto L4;
        return true;
    L4:
        if (r1 != 8) goto L6;
        return true;
    L6:
        if (r1 == 4) goto L13;
        return false;
    L13:
        return true;
    }

    @Nullable
    public static int[] pvs(View r1) {
        if (r1 != null) goto L4;
    L6:
        return null;
    L4:
        if (r1.getVisibility() != 0) goto L6;
        int[] r0 = new int[2];
        r1.getLocationOnScreen(r0);
        return r0;
    }

    public static boolean qh(Context r3) {
        Class<?> r4 = r3.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");     // Catch: Throwable -> L5
        return ((Boolean) r4.getMethod("hasNotchInScreen", new Class[0]).invoke(r4, new Object[0])).booleanValue();
    L8:
        return false;
    }

    public static float sUS(Context r0) {
        pvs(r0);
        return vG;
    }

    public static void sUS(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        pvs(r2, 0);
        ObjectAnimator r3 = ObjectAnimator.ofFloat(r2, "alpha", new float[]{0.0f, 1.0f});
        r3.addListener(new AnonymousClass2());
        r3.setDuration(300);
        r3.start();
    }

    public static Pair<Integer, Integer> so(Context r2) {
        if (r2 != null) goto L4;
        r2 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
    L4:
        Display r3 = ((WindowManager) r2.getSystemService("window")).getDefaultDisplay();
        Point r0 = new Point();
        r3.getRealSize(r0);
        return new Pair(Integer.valueOf(r0.x), Integer.valueOf(r0.y));
    }

    public static int vG(Context r0) {
        pvs(r0);
        return Jd;
    }

    public static int vG(Context r1, float r2) {
        pvs(r1, true);
        float r3 = NB(r1);
        if (r3 > 0.0f) goto L6;
        r3 = 1.0f;
    L6:
        return (int) ((r2 / r3) + 0.5f);
    }

    private static void vG(final com.bytedance.sdk.openadsdk.core.model.cR r9, String r10, String r11, final Bitmap r12, final String r13, final long r14) {
        if (r12 == null) goto L17;
    L12:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("UIUtils", "(Developers can ignore this detection exception)checkWebViewIsTransparent->throwable ex>>>".concat(String.valueOf(th)));
        return;
    L4:
        if (r12.getWidth() > 0) goto L6;
        return;
    L6:
        if (r12.getHeight() > 0) goto L8;
        return;
    L8:
        if (r12.isRecycled() == true) goto L20;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(System.currentTimeMillis(), r9, r10, r11, new AnonymousClass4(r12, r13, r14, r9));     // Catch: Throwable -> L12
        return;
    L20:
        return;
    }

    public static boolean vG(Activity r3) {
        if (so != null) goto L31;
        Object r0 = Mxy;
        monitor-enter(r0);
    L27:
        th = move-exception;
        throw th;
    L7:
        if (so != null) goto L25;
        boolean r2 = true;
        if (Jd(r3) == false) goto L11;
    L24:
        so = Boolean.valueOf(r2);     // Catch: Throwable -> L27
        goto L25
    L11:
        if (pvs("ro.miui.notch", r3) == 1) goto L24;
        if (qh(r3) == true) goto L24;
        if (bNS(r3) == true) goto L24;
        if (kj(r3) == true) goto L24;
        if (Ju(r3) == true) goto L24;
        if (IP(r3) == true) goto L24;
        r2 = false;
    L25:
        monitor-exit(r0);     // Catch: Throwable -> L27
    L31:
        return so.booleanValue();
    }

    @Nullable
    public static int[] vG(View r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return new int[]{r3.getWidth(), r3.getHeight()};
    }

    public static int yiw(Context r0) {
        pvs(r0);
        return icD;
    }

    public static void yiw(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        ViewParent r0 = r2.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L8;
        ((ViewGroup) r0).removeView(r2);
        return;
    }
}
