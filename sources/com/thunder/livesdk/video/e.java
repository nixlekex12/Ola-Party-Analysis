package com.thunder.livesdk.video;

import com.google.android.gms.location.LocationRequest;
import com.thunder.livesdk.log.ThunderLog;
import com.yy.mediaframework.utils.ILog;
import com.yy.videoplayer.utils.i;

/* JADX INFO: loaded from: classes4.dex */
public class e implements i, ILog {

    private static class a {
        private static final e a = null;

        static {
            a = new e();
        }

        static /* synthetic */ e a() {
            return a;
        }
    }

    public e() {
    }

    public static e a() {
        return a.a();
    }

    @Override // com.yy.videoplayer.utils.i, com.yy.mediaframework.utils.ILog
    public void debug(String r3, String r4) {
        ThunderLog.logM(1, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r3, r4);
    }

    @Override // com.yy.videoplayer.utils.i, com.yy.mediaframework.utils.ILog
    public void error(String r3, String r4) {
        ThunderLog.logM(4, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r3, r4);
    }

    @Override // com.yy.mediaframework.utils.ILog
    public void error(String r1, String r2, Throwable r3) {
    }

    @Override // com.yy.videoplayer.utils.i, com.yy.mediaframework.utils.ILog
    public void info(String r3, String r4) {
        ThunderLog.logM(2, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r3, r4);
    }

    @Override // com.yy.mediaframework.utils.ILog
    public void verbose(String r3, String r4) {
        ThunderLog.logM(0, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r3, r4);
    }

    @Override // com.yy.videoplayer.utils.i, com.yy.mediaframework.utils.ILog
    public void warn(String r3, String r4) {
        ThunderLog.logM(3, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r3, r4);
    }
}
