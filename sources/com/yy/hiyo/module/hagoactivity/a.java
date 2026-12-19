package com.yy.hiyo.module.hagoactivity;

import android.text.TextUtils;
import com.yy.hiyo.game.base.GameModel;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    public static String a(GameModel r2) {
        if (r2 != null) goto L5;
        return "";
    L5:
        return (String) r2.getExt("key_activity", "");
    }

    public static boolean b(GameModel r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        return !TextUtils.isEmpty((CharSequence) r2.getExt("key_activity", ""));
    }
}
