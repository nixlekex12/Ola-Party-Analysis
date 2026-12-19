package com.huawei.hms.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ResourceLoaderUtil {
    public static Context a;
    public static String b;

    public ResourceLoaderUtil() {
    }

    public static int getAnimId(String r3) {
        return a.getResources().getIdentifier(r3, "anim", b);
    }

    public static int getColorId(String r3) {
        return a.getResources().getIdentifier(r3, RemoteMessageConst.Notification.COLOR, b);
    }

    public static Drawable getDrawable(String r1) {
        return a.getResources().getDrawable(getDrawableId(r1));
    }

    public static int getDrawableId(String r3) {
        return a.getResources().getIdentifier(r3, "drawable", b);
    }

    public static int getIdId(String r3) {
        return a.getResources().getIdentifier(r3, "id", b);
    }

    public static int getLayoutId(String r3) {
        return a.getResources().getIdentifier(r3, "layout", b);
    }

    public static String getString(String r1) {
        return a.getResources().getString(getStringId(r1));
    }

    public static String getString(String r1, Object... r2) {
        return a.getResources().getString(getStringId(r1), r2);
    }

    public static int getStringId(String r3) {
        return a.getResources().getIdentifier(r3, "string", b);
    }

    public static int getStyleId(String r3) {
        return a.getResources().getIdentifier(r3, "style", b);
    }

    public static Context getmContext() {
        return a;
    }

    public static void setmContext(Context r0) {
        a = r0;
        b = r0.getPackageName();
    }
}
