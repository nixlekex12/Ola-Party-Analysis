package com.tp.common;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import com.tp.adx.sdk.common.GlobalInner;
import com.tp.adx.sdk.util.ViewUtils;

/* JADX INFO: loaded from: classes4.dex */
public class InnerImpressionUtils {
    public InnerImpressionUtils() {
    }

    public static boolean checkValidArea(View r10, TPPayloadInfo r11, TPPayloadInfo.SeatBid.Bid r12) {
        if (r10 != null) goto L5;
        return false;
    L5:
        int r13 = getViewValidArea(r11);
        if (r13 != 0) goto L9;
        return true;
    L9:
        if (((((long) ViewUtils.dp2px(r10.getContext(), r10.getWidth())) * ((long) ViewUtils.dp2px(r10.getContext(), r10.getHeight()))) * 100) <= ((r12.getW() * r12.getH()) * ((long) r13))) goto L11;
        return true;
    L11:
        return false;
    }

    public static int getValidCount(TPPayloadInfo r0) {
        if (r0 == null) goto L9;
        TPPayloadInfo.Ext r1 = r0.getExt();
        if (r1 == null) goto L11;
        TPPayloadInfo.Ext.EffectiveDisplay r2 = r1.getEffective_display();
        if (r2 != null) goto L8;
        return 0;
    L8:
        return r2.getMin_duration();
    L11:
        return 0;
    L9:
        return 0;
    }

    public static int getViewValidArea(TPPayloadInfo r0) {
        if (r0 == null) goto L9;
        TPPayloadInfo.Ext r1 = r0.getExt();
        if (r1 == null) goto L11;
        TPPayloadInfo.Ext.EffectiveDisplay r2 = r1.getEffective_display();
        if (r2 != null) goto L8;
        return 0;
    L8:
        return r2.getMin_area_ratio();
    L11:
        return 0;
    L9:
        return 0;
    }

    public static boolean isCover(View r7, TPPayloadInfo r8, int r9, int r10) {
        Log.i("InnerSDK", "w = " + r9 + " h = " + r10);
        int r11 = getViewValidArea(r8);
        if (r11 == 0) goto L47;
        Rect r1 = new Rect();
        boolean r2 = r7.getGlobalVisibleRect(r1);
        if ((((r1.right - r1.left) * (r1.bottom - r1.top)) * 100) < ((DeviceUtils.dip2px(GlobalInner.getInstance().getContext(), r10) * DeviceUtils.dip2px(GlobalInner.getInstance().getContext(), r9)) * r11)) goto L7;
        boolean r12 = true;
    L8:
        if (r2 == false) goto L11;
        if (r12 == false) goto L11;
        boolean r13 = true;
    L12:
        if (r13 == true) goto L14;
        return true;
    L14:
        View r14 = r7;
    L16:
        if ((r14.getParent() instanceof ViewGroup) == false) goto L47;
        ViewGroup r3 = (ViewGroup) r14.getParent();
        if (r3.getVisibility() != 0) goto L19;
        int r4 = 0;
    L22:
        if (r4 >= r3.getChildCount()) goto L27;
        if (r3.getChildAt(r4) == r14) goto L27;
        r4 = r4 + 1;
    L27:
        r4 = r4 + 1;
        if (r4 >= r3.getChildCount()) goto L46;
        Rect r15 = new Rect();
        r7.getGlobalVisibleRect(r15);
        View r5 = r3.getChildAt(r4);
        if (r5 == null) goto L27;
        if (r5.getVisibility() != 0) goto L27;
        Drawable r6 = r5.getBackground();
        if (r6 == null) goto L27;
        if ((r6 instanceof ColorDrawable) == false) goto L41;
        if (((ColorDrawable) r6).getAlpha() == 0) goto L27;
    L41:
        Rect r16 = new Rect();
        r5.getGlobalVisibleRect(r16);
        if (Rect.intersects(r15, r16) == false) goto L27;
        if ((((Math.min(r15.bottom, r16.bottom) - Math.max(r15.top, r16.top)) * (Math.min(r15.right, r16.right) - Math.max(r15.left, r16.left))) * 100) < ((r7.getMeasuredWidth() * r7.getMeasuredHeight()) * r11)) goto L27;
        return true;
    L46:
        r14 = r3;
        goto L16
    L19:
        return true;
    L11:
        r13 = false;
        goto L12
    L7:
        r12 = false;
    L47:
        return false;
    }

    public static boolean isDefaultImpressionSetting(TPPayloadInfo r2) {
        if (r2 != null) goto L5;
        return true;
    L5:
        TPPayloadInfo.Ext r3 = r2.getExt();
        if (r3 != null) goto L8;
        return true;
    L8:
        TPPayloadInfo.Ext.EffectiveDisplay r4 = r3.getEffective_display();
        if (r4 != null) goto L12;
        return true;
    L12:
        if (r4.isCheck_visible() == false) goto L14;
    L18:
        return false;
    L14:
        if (r4.getMin_area_ratio() != 0) goto L18;
        if (r4.getMin_duration() != 0) goto L18;
        return true;
    }

    public static boolean needViewVisible(TPPayloadInfo r0) {
        if (r0 == null) goto L9;
        TPPayloadInfo.Ext r1 = r0.getExt();
        if (r1 == null) goto L11;
        TPPayloadInfo.Ext.EffectiveDisplay r2 = r1.getEffective_display();
        if (r2 != null) goto L8;
        return true;
    L8:
        return r2.isCheck_visible();
    L11:
        return true;
    L9:
        return true;
    }
}
