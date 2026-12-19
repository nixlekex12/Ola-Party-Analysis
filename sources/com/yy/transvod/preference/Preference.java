package com.yy.transvod.preference;

import android.util.Log;
import com.yy.hiyo.aab.aop.a;
import com.yy.transvod.net.NetRequestClientFactory;
import com.yy.transvod.player.core.TransVodManager;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.statistics.PlayStatistics;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class Preference {
    private static CronetConfig mCronetConfig = null;
    private static OnDnsHostResolveCallback mHostResolveCallback = null;
    private static OnLogCallback mLogCallback = null;
    private static boolean mOpenBackgroundPlay = true;
    private static OnPlayerStatistics mStatisticsCallback;

    static {
        Log.i("Preference", "loadLibrary: transvod");     // Catch: UnsatisfiedLinkError -> L5
        a.d("transvod");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        TLog.error("Preference", "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
    }

    public Preference() {
    }

    public static native NetRequestClientFactory findNetClientFactory(int r0);

    public static CronetConfig getCronetConfig() {
        return mCronetConfig;
    }

    public static OnDnsHostResolveCallback getDnsHostResolveCallback() {
        return mHostResolveCallback;
    }

    public static OnLogCallback getLogCallback() {
        return mLogCallback;
    }

    public static OnPlayerStatistics getStatisticsCallback() {
        return mStatisticsCallback;
    }

    public static boolean isOpenBackgroundPlay() {
        return mOpenBackgroundPlay;
    }

    public static void loadSoLibForAabMode() {
        TransVodManager.loadSoLibForAabMode();
    }

    public static native void nativeSetMediaConfig(HashMap<String, String> r0);

    public static void openBackgroundPlay(boolean r2) {
        TLog.info("Preference", "setBackgroundPlayMode: " + r2);
        mOpenBackgroundPlay = r2;
    }

    public static native void registerNetClientFactory(int r0, NetRequestClientFactory r1);

    public static void setCronetConfig(CronetConfig r0) {
        mCronetConfig = r0;
    }

    public static void setDnsHostResolveCallback(OnDnsHostResolveCallback r0) {
        mHostResolveCallback = r0;
    }

    public static void setLogCallback(OnLogCallback r0) {
        mLogCallback = r0;
        TLog.registerLogger(r0);
    }

    public static void setMediaConfig(HashMap<String, String> r5) {
        if (r5 != null) goto L5;
        TLog.error("[vod-java]", "setMediaConfig fail, configs is null");
    L5:
        StringBuilder r1 = new StringBuilder("mediaConfig:");
        Iterator<String> r2 = r5.keySet().iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        String r3 = r2.next();
        r1.append(" ");
        r1.append(r3);
        r1.append("-");
        r1.append(r5.get(r3));
        goto L7
    L9:
        TLog.error("[vod-java]", r1.toString());
        nativeSetMediaConfig(r5);
    }

    public static void setStatisticsCallback(OnPlayerStatistics r0) {
        mStatisticsCallback = r0;
        PlayStatistics.registerStatisticsListener(r0);
    }
}
