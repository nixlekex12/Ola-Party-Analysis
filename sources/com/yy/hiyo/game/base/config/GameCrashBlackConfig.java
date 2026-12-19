package com.yy.hiyo.game.base.config;

import android.os.Build;
import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.a;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameCrashBlackConfig extends a {
    private static String deviceType;
    private static boolean hasGetBlack;
    private static boolean isBlack;
    private static List<String> mBlacks;

    static {
        mBlacks = new CopyOnWriteArrayList();
        hasGetBlack = false;
        isBlack = false;
    }

    public GameCrashBlackConfig() {
    }

    private static String encodeHeadInfo(String r6) {
        StringBuffer r0 = new StringBuffer();
        int r1 = r6.length();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L13;
        char r4 = r6.charAt(r3);
        if (r4 > 31) goto L7;
    L10:
        r0.append(String.format("\\u%04x", new Object[]{Integer.valueOf(r4)}));
    L11:
        r3 = r3 + 1;
        goto L3
    L7:
        if (r4 >= 127) goto L10;
        r0.append(r4);
        goto L11
    L13:
        return r0.toString();
    }

    public static String getDeviceType() {
        if (TextUtils.isEmpty(deviceType) == false) goto L5;
        deviceType = encodeHeadInfo(Build.MANUFACTURER + " " + Build.MODEL);
    L5:
        String r0 = deviceType;
        if (r0 != null) goto L10;
        return "";
    L10:
        return r0;
    }

    public static boolean isGameBlackDevice() {
        if (hasGetBlack == true) goto L14;
        hasGetBlack = true;
        Iterator<String> r1 = mBlacks.iterator();
    L6:
        if (r1.hasNext() == false) goto L14;
        String r2 = r1.next();
        if (p1.G(r2) == false) goto L6;
        if (r2.equalsIgnoreCase(getDeviceType()) == false) goto L6;
        isBlack = true;
        return true;
    L14:
        return isBlack;
    }

    public List<String> getBlacks() {
        return mBlacks;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.GAME_CRASH_BLACK;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r2) {
        mBlacks.clear();
        if (p1.E(r2) == true) goto L15;
        List r3 = com.yy.base.utils.json.a.i(r2, String.class);     // Catch: Exception -> L10
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.isEmpty() == true) goto L17;
        mBlacks.addAll(r3);     // Catch: Exception -> L10
        return;
    L17:
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    }
}
