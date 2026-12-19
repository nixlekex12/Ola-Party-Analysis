package com.thunder.livesdk.video;

import android.os.Build;
import com.thunder.livesdk.helper.ThunderNative;
import com.thunder.livesdk.log.ThunderLog;
import com.yy.videoplayer.decoder.HardDecodeDirectRenderConfig;
import com.yy.videoplayer.decoder.YYVideoLibMgr;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderVideoConfig {
    private static Support b;
    private static Support c;
    private static boolean d;
    private static boolean e;
    private static final Object f = null;
    private HardDecodeDirectRenderConfig a;

    private static final enum Support extends Enum<Support> {
        private static final /* synthetic */ Support[] $VALUES = null;
        public static final Support SUPPORTED = null;
        public static final Support UNCERTAIN = null;
        public static final Support UNSUPPORTED = null;

        static {
            Support r0 = new Support("SUPPORTED", 0);
            SUPPORTED = r0;
            Support r1 = new Support("UNSUPPORTED", 1);
            UNSUPPORTED = r1;
            Support r3 = new Support("UNCERTAIN", 2);
            UNCERTAIN = r3;
            $VALUES = new Support[]{r0, r1, r3};
        }

        private Support(String r1, int r2) {
            super(r1, r2);
        }

        public static Support valueOf(String r1) {
            return (Support) Enum.valueOf(Support.class, r1);
        }

        public static Support[] values() {
            return (Support[]) $VALUES.clone();
        }
    }

    static /* synthetic */ class a {
    }

    private class b implements Runnable {
        final /* synthetic */ ThunderVideoConfig a;

        private b(ThunderVideoConfig r1) {
            this.a = r1;
        }

        /* synthetic */ b(ThunderVideoConfig r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderVideoConfig.c(ThunderVideoConfig.d(this.a));     // Catch: Exception -> L11
            Thread.sleep(500);     // Catch: Exception -> L7
        L9:
            Integer r1 = Integer.valueOf(ThunderNative.getHardDecodeDirectRenderConfig());     // Catch: Exception -> L11
            YYVideoLibMgr.instance().setConfig(0, r1);     // Catch: Exception -> L11
            ThunderLog.release("yvideo-Java", "load finish - build version:" + Build.VERSION.SDK_INT + ", h264HwDecoderSupport:" + ThunderVideoConfig.e().name() + ", h265HwDecoderSupport:" + ThunderVideoConfig.f().name() + ", isRooted:" + ThunderVideoConfig.b() + ", isWindowSurfaceSupported:" + ThunderVideoConfig.g() + ", getHardDecodeDirectRenderConfig:" + r1);     // Catch: Exception -> L11
            return;
        L7:
            e = move-exception;
            ThunderLog.error("yvideo-Java", "Exception:" + e.toString());     // Catch: Exception -> L11
        L11:
            e = move-exception;
            ThunderLog.error("yvideo-Java", "load error:" + e.getMessage());
        }
    }

    static {
        Support r0 = Support.SUPPORTED;
        b = r0;
        c = r0;
        f = new Object();
    }

    public ThunderVideoConfig() {
        this.a = new HardDecodeDirectRenderConfig();
    }

    static /* synthetic */ boolean b() {
        return d;
    }

    static /* synthetic */ boolean c(boolean r0) {
        d = r0;
        return r0;
    }

    static /* synthetic */ boolean d(ThunderVideoConfig r0) {
        return r0.j();
    }

    static /* synthetic */ Support e() {
        return b;
    }

    static /* synthetic */ Support f() {
        return c;
    }

    static /* synthetic */ boolean g() {
        return e;
    }

    public static boolean h() {
        return d;
    }

    private boolean i(boolean r6) {
        Process r1 = null;
        if (r6 == false) goto L5;
        String r7 = "/system/bin/su";
    L33:
        r1 = Runtime.getRuntime().exec("ls -l " + r7);     // Catch: Throwable -> L19 IOException -> L21
        String r8 = new BufferedReader(new InputStreamReader(r1.getInputStream())).readLine();     // Catch: Throwable -> L19 IOException -> L21
        if (ThunderLog.isInfoValid() == false) goto L9;
        ThunderLog.info("yvideo-Java", "testFileExecutable " + r8);     // Catch: Throwable -> L19 IOException -> L21
    L9:
        if (r8 != null) goto L11;
    L26:
        r1.destroy();
        return false;
    L11:
        if (r8.length() < 4) goto L26;
        char r9 = r8.charAt(3);     // Catch: Throwable -> L19 IOException -> L21
    L14:
        if (r9 != 's') goto L16;
    L17:
        r1.destroy();
        return true;
    L16:
        if (r9 != 'x') goto L26;
    L21:
        e = move-exception;
        if (ThunderLog.isInfoValid() == false) goto L25;
        ThunderLog.info("yvideo-Java", "testFileExecutable failed:" + e.getMessage());     // Catch: Throwable -> L19
    L25:
        if (r1 != null) goto L26;
        return false;
    L5:
        r7 = "/system/xbin/su";
    L19:
        th = move-exception;
        if (r1 == null) goto L31;
        r1.destroy();
    L31:
        throw th;
    }

    private boolean j() {
        boolean r2 = false;
        if (new File("/system/bin/su").exists() == false) goto L8;
        if (i(true) == false) goto L8;
    L11:
        r2 = true;
    L8:
        if (new File("/system/xbin/su").exists() == false) goto L14;
        if (i(false) == true) goto L11;
    L14:
        if (ThunderLog.isInfoValid() == false) goto L16;
        ThunderLog.info("yvideo-Java", "testRooted: " + r2);
    L16:
        return r2;
    }

    void a() {
        com.yy.base.taskexecutor.hook.f.h(new com.yy.base.taskexecutor.hook.f(new b(this, null), "YY_LoadVideoConfig_Thread", "\u200bcom.thunder.livesdk.video.ThunderVideoConfig", "com.thunder.livesdk.video.ThunderVideoConfig#AsyncLoad"), "\u200bcom.thunder.livesdk.video.ThunderVideoConfig").start();
    }
}
