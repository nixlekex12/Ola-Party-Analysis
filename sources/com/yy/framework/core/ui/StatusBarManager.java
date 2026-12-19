package com.yy.framework.core.ui;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.RequiresApi;
import com.huawei.hms.api.ConnectionResult;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"colorParseUsage"})
public final enum StatusBarManager extends Enum<StatusBarManager> {
    private static final /* synthetic */ StatusBarManager[] $VALUES = null;
    public static final int COLOR_GREEN = 0;
    public static final int COLOR_MAIN = 0;
    public static final int COLOR_TRANSLUCENT = 0;
    public static final int COLOR_WHITE = 0;
    private static final int FAKE_TRANSLUCENT_VIEW_ID = 0;
    public static final StatusBarManager INSTANCE = null;
    private static boolean isMIUIStatusBarModeNotUsable;
    private static Boolean mEnvSwitch;
    public static Boolean mIsInBlack;
    private static Boolean mIsSwitchOn;
    private boolean isMIUIMode;

    static {
        StatusBarManager r0 = new StatusBarManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new StatusBarManager[]{r0};
        COLOR_MAIN = Color.parseColor("#F3F3F3");
        COLOR_WHITE = Color.parseColor("#FFFFFF");
        COLOR_GREEN = Color.parseColor("#01a38e");
        COLOR_TRANSLUCENT = Color.parseColor("#33000000");
        FAKE_TRANSLUCENT_VIEW_ID = R.id.statusbarutil_translucent_view;
        mIsSwitchOn = null;
        mIsInBlack = null;
        mEnvSwitch = null;
        isMIUIStatusBarModeNotUsable = false;
    }

    private StatusBarManager(String r1, int r2) {
        super(r1, r2);
    }

    private int changeStatusBarModeRetainFlag(Window r3, int r4) {
        return retainSystemUiFlag(r3, retainSystemUiFlag(r3, retainSystemUiFlag(r3, retainSystemUiFlag(r3, retainSystemUiFlag(r3, retainSystemUiFlag(r3, r4, Segment.SHARE_MINIMUM), 4), 2), 4096), Segment.SHARE_MINIMUM), 512);
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static void clearPreviousSetting(Activity r1) {
        View r2 = ((ViewGroup) r1.getWindow().getDecorView()).findViewById(FAKE_TRANSLUCENT_VIEW_ID);
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.getParent() == null) goto L9;
        ((ViewGroup) r2.getParent()).removeView(r2);
        return;
    }

    private View createTranslucentStatusBarView(Activity r4, @ColorInt int r5) {
        YYView r0 = new YYView(r4);
        r0.setLayoutParams(new LinearLayout.LayoutParams(-1, getStatusBarHeightWithDefault(r4)));
        r0.setBackgroundColor(r5);
        r0.setId(FAKE_TRANSLUCENT_VIEW_ID);
        return r0;
    }

    private boolean isTranslucentConfigEnable() {
        if (mIsSwitchOn != null) goto L6;
        mIsSwitchOn = Boolean.TRUE;
    L6:
        if (mIsInBlack != null) goto L9;
        mIsInBlack = Boolean.FALSE;
    L9:
        if (mEnvSwitch != null) goto L12;
        mEnvSwitch = Boolean.TRUE;
    L12:
        if (com.yy.base.utils.SystemUtils.w() == false) goto L14;
        boolean r0 = mEnvSwitch.booleanValue();
    L15:
        if (r0 == true) goto L17;
    L21:
        return false;
    L17:
        if (mIsSwitchOn.booleanValue() == false) goto L21;
        if (mIsInBlack.booleanValue() == true) goto L21;
        return true;
    L14:
        r0 = true;
        goto L15
    }

    private void offsetViewInner(Context r6, View r7) {
        Object r1 = r7.getTag(-123);
        if (r1 != null) goto L5;
    L7:
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r7.getLayoutParams();
        if (r2 == null) goto L11;
        r2.setMargins(r2.leftMargin, r2.topMargin + getStatusBarHeightWithDefault(r6), r2.rightMargin, r2.bottomMargin);
        r7.setTag(-123, Boolean.TRUE);
        r7.setLayoutParams(r2);
        return;
    L11:
        return;
    L5:
        if (((Boolean) r1).booleanValue() == false) goto L7;
    }

    private int retainSystemUiFlag(Window r1, int r2, int r3) {
        if ((r1.getDecorView().getSystemUiVisibility() & r3) == r3) goto L5;
        return r2;
    L5:
        return r2 | r3;
    }

    private boolean setFlymeStatusBarMode(Activity r7, boolean r8) {
        Window r9 = r7.getWindow();
        if (r9 == null) goto L15;
        WindowManager.LayoutParams r2 = r9.getAttributes();     // Catch: Exception -> L10
        Field r3 = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");     // Catch: Exception -> L10
        Field r4 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");     // Catch: Exception -> L10
        r3.setAccessible(true);     // Catch: Exception -> L10
        r4.setAccessible(true);     // Catch: Exception -> L10
        int r5 = r3.getInt(null);     // Catch: Exception -> L10
        int r6 = r4.getInt(r2);     // Catch: Exception -> L10
        if (r8 == false) goto L7;
        int r10 = r6 | r5;     // Catch: Exception -> L10
    L8:
        r4.setInt(r2, r10);     // Catch: Exception -> L10
        r9.setAttributes(r2);     // Catch: Exception -> L10
        return true;
    L7:
        r10 = (~r5) & r6;     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.yy.base.a.c("StatusBarManager", "%s", new Object[]{e});
        return false;
    L15:
        return false;
    }

    private boolean setMIUIStatusBarMode(Activity r10, boolean r11) {
        Window r12 = r10.getWindow();
        if (isMIUIStatusBarModeNotUsable == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        isMIUIStatusBarModeNotUsable = r0;
        if (r12 == null) goto L20;
        if (r0 == true) goto L20;
        Class<?> r1 = r12.getClass();
        Class<?> r4 = Class.forName("android.view.MiuiWindowManager$LayoutParams");     // Catch: Exception -> L18
        int r5 = r4.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(r4);     // Catch: Exception -> L18
        Class<?> r8 = Integer.TYPE;     // Catch: Exception -> L18
        Method r2 = r1.getMethod("setExtraFlags", new Class[]{r8, r8});     // Catch: Exception -> L18
        if (r11 == false) goto L16;
        r2.invoke(r12, new Object[]{Integer.valueOf(r5), Integer.valueOf(r5)});     // Catch: Exception -> L18
    L22:
        return true;
    L16:
        r2.invoke(r12, new Object[]{0, Integer.valueOf(r5)});     // Catch: Exception -> L18
    L18:
        e = move-exception;
        com.yy.base.a.d("StatusBarManager", e);
        isMIUIStatusBarModeNotUsable = true;
        d1.u("MIUI_STATUS_BAR_NOT_SUPPORT", true);
    L20:
        return false;
    L5:
        if (d1.g("MIUI_STATUS_BAR_NOT_SUPPORT", false) == true) goto L8;
        r0 = false;
        goto L9
    }

    public static StatusBarManager valueOf(String r1) {
        return (StatusBarManager) Enum.valueOf(StatusBarManager.class, r1);
    }

    public static StatusBarManager[] values() {
        return (StatusBarManager[]) $VALUES.clone();
    }

    public void addTopPadding(Activity r2, View r3) {
        addTopPadding(r2, r3, null);
    }

    public void addTopPadding(Activity r4, View r5, AbstractWindow r6) {
        if (r5 == null) goto L16;
        if (r6 != null) goto L8;
        if (isTranslucent() == false) goto L17;
    L9:
        Object r0 = r5.getTag(-123);
        if (r0 != null) goto L12;
    L14:
        r5.setPadding(r5.getPaddingLeft(), r5.getPaddingTop() + getStatusBarHeightWithDefault(r4), r5.getPaddingRight(), r5.getPaddingBottom());
        r5.setTag(-123, Boolean.TRUE);
        return;
    L12:
        if (((Boolean) r0).booleanValue() == false) goto L14;
        return;
    L17:
        return;
    L8:
        if (isTranslucent(r6) == true) goto L9;
        return;
    }

    public void addTranslucentView(Activity r3, @ColorInt int r4) {
        ViewGroup r0 = (ViewGroup) r3.findViewById(android.R.id.content);
        View r1 = r0.findViewById(FAKE_TRANSLUCENT_VIEW_ID);
        if (r1 != null) goto L5;
        r0.addView(createTranslucentStatusBarView(r3, r4));
        return;
    L5:
        if (r1.getVisibility() == 0) goto L7;
        r1.setVisibility(0);
    L7:
        r1.setBackgroundColor(r4);
    }

    public int getStatusBarHeight(Context r1) {
        return com.yy.base.utils.SystemUtils.m(r1);
    }

    public int getStatusBarHeightWithDefault(Context r2) {
        int r0 = getStatusBarHeight(r2);
        if (r0 == 0) goto L5;
        return r0;
    L5:
        return (int) w0.b(24.0f, r2);
    }

    public boolean isStatusBarVisible(Activity r1) {
        if ((r1.getWindow().getAttributes().flags & Segment.SHARE_MINIMUM) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isSupportStatusBar() {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        return true;
    L5:
        return false;
    }

    @Deprecated
    public boolean isTranslucent() {
        if (isTranslucentConfigEnable() == true) goto L5;
    L7:
        return false;
    L5:
        if (isSupportStatusBar() == false) goto L7;
        return true;
    }

    public boolean isTranslucent(AbstractWindow r2) {
        if (isTranslucentConfigEnable() == false) goto L11;
        if (r2 == null) goto L9;
        if (r2.isTranslucentBar() == false) goto L11;
    L9:
        if (isSupportStatusBar() == false) goto L11;
        return true;
    L11:
        return false;
    }

    public void offsetView(Context r2, View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (isTranslucent() == false) goto L8;
        offsetViewInner(r2, r3);
        return;
    }

    public void offsetView(Context r1, View r2, AbstractWindow r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (isTranslucent(r3) == false) goto L8;
        offsetViewInner(r1, r2);
        return;
    }

    public void offsetView(Context r1, View r2, boolean r3) {
        if (r2 == null) goto L8;
        if (r3 == false) goto L5;
    L6:
        offsetViewInner(r1, r2);
        return;
    L5:
        if (isTranslucent() == true) goto L6;
        return;
    }

    public void removeTopPadding(Activity r4, View r5, AbstractWindow r6) {
        if (r5 == null) goto L15;
        if (r6 != null) goto L8;
        if (isTranslucent() == false) goto L16;
    L9:
        Object r0 = r5.getTag(-123);
        if (r0 != null) goto L12;
        return;
    L12:
        if (((Boolean) r0).booleanValue() == false) goto L19;
        r5.setPadding(r5.getPaddingLeft(), r5.getPaddingTop() - getStatusBarHeightWithDefault(r4), r5.getPaddingRight(), r5.getPaddingBottom());
        r5.setTag(-123, Boolean.FALSE);
        return;
    L19:
        return;
    L16:
        return;
    L8:
        if (isTranslucent(r6) == true) goto L9;
        return;
    }

    public void reset(Activity r4, boolean r5, AbstractWindow r6) {
        if (isTranslucent(r6) == true) goto L11;
        Window r7 = r4.getWindow();
        r7.getDecorView().setSystemUiVisibility(0);
        r7.clearFlags(Segment.SHARE_MINIMUM);
        r7.clearFlags(67108864);
        r7.addFlags(Integer.MIN_VALUE);
        if (Build.VERSION.SDK_INT < 23) goto L9;
        if (r5 == false) goto L8;
        r7.setStatusBarColor(-1);
        r7.getDecorView().setSystemUiVisibility(Segment.SIZE);
        goto L9
    L8:
        r7.setStatusBarColor(-16777216);
        r7.getDecorView().setSystemUiVisibility(0);
    L9:
        clearPreviousSetting(r4);
        return;
    }

    public void resetView(Activity r6, View r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (isSupportStatusBar() == false) goto L13;
        Object r1 = r7.getTag(-123);
        if (r1 != null) goto L8;
        return;
    L8:
        if (((Boolean) r1).booleanValue() == false) goto L15;
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r7.getLayoutParams();
        r2.setMargins(r2.leftMargin, r2.topMargin - getStatusBarHeightWithDefault(r6), r2.rightMargin, r2.bottomMargin);
        r7.setTag(-123, Boolean.FALSE);
        return;
    L15:
        return;
    }

    @RequiresApi
    public boolean setInitTransparentState(Activity r1, boolean r2, boolean r3) {
        if (r2 == true) goto L4;
        this.isMIUIMode = r3;
        setTransparentState(r1);
    L9:
        return this.isMIUIMode;
    L4:
        if (setMIUIStatusBarLightMode(r1, true) == false) goto L6;
        this.isMIUIMode = true;
        goto L9
    L6:
        this.isMIUIMode = false;
        setNotMIUITransparentState(r1, true);
        goto L9
    }

    public boolean setMIUIStatusBarLightMode(Activity r10, boolean r11) {
        Window r0 = r10.getWindow();
        if (r0 == null) goto L24;
        Class<?> r3 = r0.getClass();
    L21:
        e = e;
        boolean r12 = false;
    L23:
        com.yy.base.a.c("StatusBarManager", "%s", new Object[]{e});
        return r12;
    L6:
        if (r3.getName().toLowerCase().contains("miui") == false) goto L27;
        Class<?> r4 = Class.forName("android.view.MiuiWindowManager$LayoutParams");     // Catch: Exception -> L21
        int r5 = r4.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(r4);     // Catch: Exception -> L21
        Class<?> r8 = Integer.TYPE;     // Catch: Exception -> L21
        Method r6 = r3.getMethod("setExtraFlags", new Class[]{r8, r8});     // Catch: Exception -> L21
        if (r11 == false) goto L10;
        r6.invoke(r0, new Object[]{Integer.valueOf(r5), Integer.valueOf(r5)});     // Catch: Exception -> L21
        goto L27
    L10:
        r6.invoke(r0, new Object[]{0, Integer.valueOf(r5)});     // Catch: Exception -> L21
    L27:
    L19:
        e = e;
        r12 = true;
        goto L23
    L12:
        if (Build.VERSION.SDK_INT < 23) goto L17;
        r0.clearFlags(Segment.SHARE_MINIMUM);     // Catch: Exception -> L19
        r0.clearFlags(67108864);     // Catch: Exception -> L19
        r0.addFlags(Integer.MIN_VALUE);     // Catch: Exception -> L19
        if (r11 == false) goto L16;
        r0.setStatusBarColor(-1);     // Catch: Exception -> L19
        r10.getWindow().getDecorView().setSystemUiVisibility(Segment.SIZE);     // Catch: Exception -> L19
        goto L17
    L16:
        r0.setStatusBarColor(-16777216);     // Catch: Exception -> L19
        r10.getWindow().getDecorView().setSystemUiVisibility(0);     // Catch: Exception -> L19
    L17:
        clearPreviousSetting(r10);     // Catch: Exception -> L19
        return true;
    L24:
        return false;
    }

    @RequiresApi
    public void setNotMIUITransparentState(Activity r4, boolean r5) {
    L11:
        e = move-exception;
        com.yy.base.a.c("StatusBarManager", "setNotMIUITransparentState error: %s", new Object[]{e});
        return;
    L4:
        if (isSupportStatusBar() == false) goto L16;
        Window r1 = r4.getWindow();     // Catch: Exception -> L11
        r1.clearFlags(Segment.SHARE_MINIMUM);     // Catch: Exception -> L11
        r1.clearFlags(67108864);     // Catch: Exception -> L11
        r1.addFlags(Integer.MIN_VALUE);     // Catch: Exception -> L11
        if (r5 == false) goto L8;
        r1.setStatusBarColor(-1);     // Catch: Exception -> L11
        r1.getDecorView().setSystemUiVisibility(Segment.SIZE);     // Catch: Exception -> L11
    L9:
        clearPreviousSetting(r4);     // Catch: Exception -> L11
        return;
    L8:
        r1.setStatusBarColor(-16777216);     // Catch: Exception -> L11
        r1.getDecorView().setSystemUiVisibility(0);     // Catch: Exception -> L11
        goto L9
    }

    public void setStatusBarColor(Activity r2, int r3) {
        if (isSupportStatusBar() == false) goto L6;
        r2.getWindow().setStatusBarColor(r3);
        return;
    }

    public void setStatusBarMode(Activity r3, boolean r4) {
        String r0 = Build.BRAND;
        if (r0.equals("Xiaomi") == false) goto L6;
        setMIUIStatusBarMode(r3, r4);
    L6:
        if (r0.equals("Meizu") == false) goto L8;
        setFlymeStatusBarMode(r3, r4);
    L8:
        View r5 = r3.getWindow().getDecorView();
        int r1 = r5.getSystemUiVisibility();
        if (r4 == false) goto L11;
        int r6 = Segment.SIZE;
    L12:
        r5.setSystemUiVisibility(r6 | r1);
        return;
    L11:
        r6 = 256;
        goto L12
    }

    public void setTranslucent(Activity r2, AbstractWindow r3, boolean r4, @ColorInt int r5, View r6) {
        if (isTranslucent(r3) == true) goto L5;
        return;
    L5:
        translucentStatusBar(r2, r5);
        setStatusBarMode(r2, r4);
        offsetView(r2, r6, r3);
    }

    public void setTranslucent(Activity r7, boolean r8, @ColorInt int r9, View r10) {
        setTranslucent(r7, r8, r9, r10, false);
    }

    public void setTranslucent(Activity r2, boolean r3, @ColorInt int r4, View r5, boolean r6) {
        if (isTranslucent() == true) goto L6;
        if (r6 == true) goto L6;
        return;
    L6:
        translucentStatusBar(r2, r4);
        setStatusBarMode(r2, r3);
        offsetView(r2, r5, r6);
    }

    @RequiresApi
    public void setTransparentState(Activity r3) {
        if (isSupportStatusBar() == true) goto L5;
        return;
    L5:
        if (this.isMIUIMode == false) goto L7;
        setMIUIStatusBarLightMode(r3, true);
        return;
    L7:
        setNotMIUITransparentState(r3, true);
    }

    @RequiresApi
    public void setTransparentState(Activity r2, boolean r3) {
    L9:
        e = move-exception;
        com.yy.base.a.l("StatusBarManager", "setTransparentState error: %s", new Object[]{e});
        return;
    L3:
        if (isSupportStatusBar() == true) goto L5;
    L12:
        return;
    L5:
        if (this.isMIUIMode == false) goto L7;
        setMIUIStatusBarLightMode(r2, r3);     // Catch: Exception -> L9
        goto L12
    L7:
        setNotMIUITransparentState(r2, r3);     // Catch: Exception -> L9
        goto L12
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public void translucentStatusBar(Activity r6, @ColorInt int r7) {
        int r0 = Build.VERSION.SDK_INT;
        Window r1 = r6.getWindow();
        r1.getDecorView().setSystemUiVisibility(1280);
        r1.clearFlags(67108864);
        r1.addFlags(Integer.MIN_VALUE);
        if (r0 < 23) goto L5;
        r1.setStatusBarColor(r7);
        return;
    L5:
        if (r7 == 0) goto L7;
        addTranslucentView(r6, r7);
        return;
    L7:
        r1.setStatusBarColor(r7);
        clearPreviousSetting(r6);
    }
}
