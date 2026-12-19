package com.applovin.impl;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class e0 {
    public static MaxAdFormat a(Context r1) {
        if (AppLovinSdkUtils.isTablet(r1) == true) goto L9;
        if (AppLovinSdkUtils.isTv(r1) == true) goto L9;
        return MaxAdFormat.BANNER;
    L9:
        return MaxAdFormat.LEADER;
    }

    public static AppLovinAdSize a(AttributeSet r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r4 = r3.getAttributeValue("http://schemas.applovin.com/android/1.0", "size");
        if (StringUtils.isValidString(r4) == true) goto L8;
        return null;
    L8:
        return AppLovinAdSize.fromString(r4);
    }

    public static String a(Context r1, AttributeSet r2, String r3, String r4) {
        if (r1 == null) goto L13;
        if (r2 == null) goto L15;
        if (r3 == null) goto L16;
        if (r4 == null) goto L17;
        int r0 = r2.getAttributeResourceValue(r3, r4, 0);
        if (r0 != 0) goto L12;
        return r2.getAttributeValue(r3, r4);
    L12:
        return r1.getResources().getString(r0);
    L17:
        return null;
    L16:
        return null;
    L15:
        return null;
    L13:
        return null;
    }

    public static void a(ViewGroup r1, View r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        int r3 = r1.indexOfChild(r2);
        if (r3 != (-1)) goto L7;
        r1.removeAllViews();
        return;
    L7:
        r1.removeViews(0, r3);
        r1.removeViews(1, r1.getChildCount() - 1);
    }

    public static boolean a(View r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.getRootView() != null) goto L7;
        return false;
    L7:
        if ((r3.getRootView().getLayoutParams() instanceof WindowManager.LayoutParams) == false) goto L26;
        int r4 = ((WindowManager.LayoutParams) r3.getRootView().getLayoutParams()).type;
        if (r4 != 2002) goto L11;
    L22:
        return true;
    L11:
        if (r4 == 2007) goto L22;
        if (r4 == 2003) goto L22;
        if (r4 == 2010) goto L22;
        if (r4 == 2006) goto L22;
        if (Build.VERSION.SDK_INT >= 26) goto L21;
        return false;
    L21:
        if (r4 == 2038) goto L22;
        return false;
    L26:
        return false;
    }

    public static boolean b(AttributeSet r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.getAttributeBooleanValue("http://schemas.applovin.com/android/1.0", "loadAdOnCreate", false) == false) goto L9;
        return true;
    L9:
        return false;
    }
}
