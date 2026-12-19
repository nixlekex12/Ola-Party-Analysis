package com.yy.transvod.player.statistics;

import com.yy.transvod.player.log.TLog;
import com.yy.transvod.preference.OnPlayerStatistics;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;

/* JADX INFO: loaded from: classes10.dex */
public class PlayStatistics {
    private static Charset mCharset;
    private static CharsetDecoder mDecoder;
    private static OnPlayerStatistics mStatisticsCallback;

    static {
        Charset r0 = Charset.forName("UTF-8");
        mCharset = r0;
        mDecoder = r0.newDecoder();
    }

    public PlayStatistics() {
    }

    private static void postStatistics(int r2, int r3, ByteBuffer r4) {
        String r5 = mDecoder.decode(r4).toString();     // Catch: Error -> L7 Exception -> L9
        OnPlayerStatistics r1 = mStatisticsCallback;     // Catch: Error -> L7 Exception -> L9
        if (r1 == null) goto L15;
        r1.onStatistics(r2, r3, r5);     // Catch: Error -> L7 Exception -> L9
    L16:
        return;
    L15:
        return;
    L7:
        e = e;
        e.printStackTrace();
        StringBuilder r6 = new StringBuilder();
        String r7 = "postStatistics Error : ";
    L11:
        r6.append(r7);
        r6.append(e.toString());
        TLog.error("[vod-java]", r6.toString());
        return;
    L9:
        e = e;
        e.printStackTrace();
        r6 = new StringBuilder();
        r7 = "postStatistics Exception : ";
        goto L11
    }

    public static void registerStatisticsListener(OnPlayerStatistics r0) {
        mStatisticsCallback = r0;
    }
}
