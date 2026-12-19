package com.yy.pushsvc.util;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

/* JADX INFO: loaded from: classes10.dex */
public final class RomUtils {
    private static final String[] ROM_360 = null;
    private static final String[] ROM_COOLPAD = null;
    private static final String[] ROM_GIONEE = null;
    private static final String[] ROM_GOOGLE = null;
    private static final String[] ROM_HTC = null;
    private static final String[] ROM_HUAWEI = null;
    private static final String[] ROM_LEECO = null;
    private static final String[] ROM_LENOVO = null;
    private static final String[] ROM_LG = null;
    private static final String[] ROM_MEIZU = null;
    private static final String[] ROM_MOTOROLA = null;
    private static final String[] ROM_NUBIA = null;
    private static final String[] ROM_ONEPLUS = null;
    private static final String[] ROM_OPPO = null;
    private static final String[] ROM_SAMSUNG = null;
    private static final String[] ROM_SMARTISAN = null;
    private static final String[] ROM_SONY = null;
    private static final String[] ROM_VIVO = null;
    private static final String[] ROM_XIAOMI = null;
    private static final String[] ROM_ZTE = null;
    private static RomInfo bean;

    public static class RomInfo {
        private String name;
        private String version;

        public RomInfo() {
        }

        static /* synthetic */ String access$000(RomInfo r0) {
            return r0.name;
        }

        static /* synthetic */ String access$002(RomInfo r0, String r1) {
            r0.name = r1;
            return r1;
        }

        static /* synthetic */ String access$102(RomInfo r0, String r1) {
            r0.version = r1;
            return r1;
        }

        public String display() {
            return this.name + "_" + this.version;
        }

        public String getName() {
            return this.name;
        }

        public String getVersion() {
            return this.version;
        }

        public String toString() {
            return "RomInfo{name=" + this.name + ", version=" + this.version + "}";
        }
    }

    static {
        ROM_HUAWEI = new String[]{"huawei"};
        ROM_VIVO = new String[]{"vivo"};
        ROM_XIAOMI = new String[]{"xiaomi"};
        ROM_OPPO = new String[]{"oppo"};
        ROM_LEECO = new String[]{"leeco", "letv"};
        ROM_360 = new String[]{"360", "qiku"};
        ROM_ZTE = new String[]{"zte"};
        ROM_ONEPLUS = new String[]{"oneplus"};
        ROM_NUBIA = new String[]{"nubia"};
        ROM_COOLPAD = new String[]{"coolpad", "yulong"};
        ROM_LG = new String[]{"lg", "lge"};
        ROM_GOOGLE = new String[]{"google"};
        ROM_SAMSUNG = new String[]{"samsung"};
        ROM_MEIZU = new String[]{"meizu"};
        ROM_LENOVO = new String[]{"lenovo"};
        ROM_SMARTISAN = new String[]{"smartisan"};
        ROM_HTC = new String[]{"htc"};
        ROM_SONY = new String[]{"sony"};
        ROM_GIONEE = new String[]{"gionee", "amigo"};
        ROM_MOTOROLA = new String[]{"motorola"};
    }

    private RomUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    private static String getBrand() {
        String r0 = Build.BRAND;     // Catch: Throwable -> L6
        if (TextUtils.isEmpty(r0) == true) goto L12;
        return r0.toLowerCase();
    L12:
        return "unknown";
    L6:
        th = move-exception;
        PushLog.inst().log("exception " + th);
        return "unknown";
    }

    private static String getManufacturer() {
        String r0 = Build.MANUFACTURER;     // Catch: Throwable -> L6
        if (TextUtils.isEmpty(r0) == true) goto L12;
        return r0.toLowerCase();
    L12:
        return "unknown";
    L6:
        th = move-exception;
        PushLog.inst().log("exception " + th);
        return "unknown";
    }

    public static RomInfo getRomInfo() {
        RomInfo r0 = bean;
        if (r0 == null) goto L5;
        return r0;
    L5:
        bean = new RomInfo();
        String r1 = getBrand();
        String r2 = getManufacturer();
        String[] r3 = ROM_HUAWEI;
        if (isRightRom(r1, r2, r3) == false) goto L13;
        RomInfo.access$002(bean, r3[0]);
        String r4 = getRomVersion("ro.build.version.emui");
        String[] r5 = r4.split("_");
        if (r5.length <= 1) goto L10;
        RomInfo.access$102(bean, r5[1]);
    L12:
        return bean;
    L10:
        RomInfo.access$102(bean, r4);
        goto L12
    L13:
        String[] r6 = ROM_VIVO;
        if (isRightRom(r1, r2, r6) == false) goto L18;
        RomInfo.access$002(bean, r6[0]);
        RomInfo r7 = bean;
        String r8 = "ro.vivo.os.build.display.id";
    L16:
        RomInfo.access$102(r7, getRomVersion(r8));
        return bean;
    L18:
        String[] r9 = ROM_XIAOMI;
        if (isRightRom(r1, r2, r9) == false) goto L21;
        RomInfo.access$002(bean, r9[0]);
        r7 = bean;
        r8 = "ro.build.version.incremental";
        goto L16
    L21:
        String[] r10 = ROM_OPPO;
        if (isRightRom(r1, r2, r10) == false) goto L24;
        RomInfo.access$002(bean, r10[0]);
        r7 = bean;
        r8 = "ro.build.version.opporom";
        goto L16
    L24:
        String[] r11 = ROM_LEECO;
        if (isRightRom(r1, r2, r11) == false) goto L27;
        RomInfo.access$002(bean, r11[0]);
        r7 = bean;
        r8 = "ro.letv.release.version";
        goto L16
    L27:
        String[] r12 = ROM_360;
        if (isRightRom(r1, r2, r12) == false) goto L30;
        RomInfo.access$002(bean, r12[0]);
        r7 = bean;
        r8 = "ro.build.uiversion";
        goto L16
    L30:
        String[] r13 = ROM_ZTE;
        if (isRightRom(r1, r2, r13) == false) goto L33;
        RomInfo.access$002(bean, r13[0]);
        r7 = bean;
        r8 = "ro.build.MiFavor_version";
        goto L16
    L33:
        String[] r14 = ROM_ONEPLUS;
        if (isRightRom(r1, r2, r14) == false) goto L36;
        RomInfo.access$002(bean, r14[0]);
        r7 = bean;
        r8 = "ro.rom.version";
        goto L16
    L36:
        String[] r15 = ROM_NUBIA;
        if (isRightRom(r1, r2, r15) == false) goto L39;
        RomInfo.access$002(bean, r15[0]);
        r7 = bean;
        r8 = "ro.build.rom.id";
        goto L16
    L39:
        String[] r16 = ROM_COOLPAD;
        if (isRightRom(r1, r2, r16) == false) goto L43;
        RomInfo r17 = bean;
        r2 = r16[0];
    L42:
        RomInfo.access$002(r17, r2);
        r7 = bean;
        r8 = "";
        goto L16
    L43:
        String[] r18 = ROM_LG;
        if (isRightRom(r1, r2, r18) == false) goto L46;
        r17 = bean;
        r2 = r18[0];
        goto L42
    L46:
        String[] r19 = ROM_GOOGLE;
        if (isRightRom(r1, r2, r19) == false) goto L49;
        r17 = bean;
        r2 = r19[0];
        goto L42
    L49:
        String[] r20 = ROM_SAMSUNG;
        if (isRightRom(r1, r2, r20) == false) goto L52;
        r17 = bean;
        r2 = r20[0];
        goto L42
    L52:
        String[] r21 = ROM_MEIZU;
        if (isRightRom(r1, r2, r21) == false) goto L55;
        r17 = bean;
        r2 = r21[0];
        goto L42
    L55:
        String[] r22 = ROM_LENOVO;
        if (isRightRom(r1, r2, r22) == false) goto L58;
        r17 = bean;
        r2 = r22[0];
        goto L42
    L58:
        String[] r23 = ROM_SMARTISAN;
        if (isRightRom(r1, r2, r23) == false) goto L61;
        r17 = bean;
        r2 = r23[0];
        goto L42
    L61:
        String[] r24 = ROM_HTC;
        if (isRightRom(r1, r2, r24) == false) goto L64;
        r17 = bean;
        r2 = r24[0];
        goto L42
    L64:
        String[] r25 = ROM_SONY;
        if (isRightRom(r1, r2, r25) == false) goto L67;
        r17 = bean;
        r2 = r25[0];
        goto L42
    L67:
        String[] r26 = ROM_GIONEE;
        if (isRightRom(r1, r2, r26) == false) goto L70;
        r17 = bean;
        r2 = r26[0];
        goto L42
    L70:
        String[] r27 = ROM_MOTOROLA;
        if (isRightRom(r1, r2, r27) == false) goto L73;
        r17 = bean;
        r2 = r27[0];
        goto L42
    L73:
        r17 = bean;
        goto L42
    }

    private static String getRomVersion(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L5;
        String r6 = getSystemProperty(r5);
    L7:
        if (TextUtils.isEmpty(r6) == false) goto L9;
    L20:
        String r0 = Build.DISPLAY;     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r0) == true) goto L17;
        r6 = r0.toLowerCase();     // Catch: Throwable -> L14
    L17:
        if (TextUtils.isEmpty(r6) == false) goto L19;
        return "unknown";
    L19:
        return r6;
    L14:
        th = move-exception;
        PushLog.inst().log("exception " + th);
        goto L17
    L9:
        if (r6.equals("unknown") == false) goto L17;
    L5:
        r6 = "";
        goto L7
    }

    private static String getSystemProperty(String r3) {
        String r0 = getSystemPropertyByShell(r3);
        if (TextUtils.isEmpty(r0) == true) goto L5;
        return r0;
    L5:
        String r1 = getSystemPropertyByStream(r3);
        if (TextUtils.isEmpty(r1) == true) goto L9;
        return r1;
    L9:
        if (Build.VERSION.SDK_INT < 28) goto L11;
        return r1;
    L11:
        return getSystemPropertyByReflect(r3);
    }

    private static String getSystemPropertyByReflect(String r8) {
        Class<?> r2 = Class.forName("android.os.SystemProperties");     // Catch: Exception -> L5
        return (String) r2.getMethod("get", new Class[]{String.class, String.class}).invoke(r2, new Object[]{r8, ""});
    L5:
        e = move-exception;
        PushLog.inst().log("exception " + e);
        return "";
    }

    private static String getSystemPropertyByShell(String r3) {
        String r4 = AppPackageUtil.getSystemProperty(r3);     // Catch: Exception -> L5
        if (r4 == null) goto L11;
        return r4;
    L11:
        return "";
    L5:
        e = move-exception;
        PushLog.inst().log("exception " + e);
        return "";
    }

    private static String getSystemPropertyByStream(String r6) {
        Properties r1 = new Properties();     // Catch: Exception -> L5
        r1.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));     // Catch: Exception -> L5
        return r1.getProperty(r6, "");
    L5:
        e = move-exception;
        PushLog.inst().log("exception " + e);
        return "";
    }

    public static boolean is360() {
        return ROM_360[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isCoolpad() {
        return ROM_COOLPAD[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isGionee() {
        return ROM_GIONEE[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isGoogle() {
        return ROM_GOOGLE[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isHtc() {
        return ROM_HTC[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isHuawei() {
        return ROM_HUAWEI[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isLeeco() {
        return ROM_LEECO[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isLenovo() {
        return ROM_LENOVO[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isLg() {
        return ROM_LG[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isMeizu() {
        return ROM_MEIZU[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isMotorola() {
        return ROM_MOTOROLA[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isNubia() {
        return ROM_NUBIA[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isOneplus() {
        return ROM_ONEPLUS[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isOppo() {
        return ROM_OPPO[0].equals(RomInfo.access$000(getRomInfo()));
    }

    private static boolean isRightRom(String r5, String r6, String... r7) {
        int r0 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L12;
        String r3 = r7[r2];
        if (r5.contains(r3) == true) goto L10;
        if (r6.contains(r3) == true) goto L16;
        r2 = r2 + 1;
        goto L3
    L16:
        return true;
    L10:
        return true;
    L12:
        return false;
    }

    public static boolean isSamsung() {
        return ROM_SAMSUNG[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isSmartisan() {
        return ROM_SMARTISAN[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isSony() {
        return ROM_SONY[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isVivo() {
        return ROM_VIVO[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isXiaomi() {
        return ROM_XIAOMI[0].equals(RomInfo.access$000(getRomInfo()));
    }

    public static boolean isZte() {
        return ROM_ZTE[0].equals(RomInfo.access$000(getRomInfo()));
    }
}
