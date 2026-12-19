package com.ycloud.mediarecord.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class SysUtil {
    private static final String[] CPU_archs = null;
    private static String errorMsg;
    private static boolean isCompatible;
    private static MachineSpecs machineSpecs;

    /* JADX INFO: renamed from: com.ycloud.mediarecord.utils.SysUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class ElfData {
        String attArch;
        boolean attFpu;
        int eMachine;
        int eShnum;
        int eShoff;
        boolean is64bits;
        ByteOrder order;
        int shOffset;
        int shSize;

        private ElfData() {
        }

        /* synthetic */ ElfData(AnonymousClass1 r1) {
            this();
        }
    }

    public static class MachineSpecs {
        public float bogoMIPS;
        public float frequency;
        public boolean hasArmV6;
        public boolean hasArmV7;
        public boolean hasFpu;
        public boolean hasMips;
        public boolean hasNeon;
        public boolean hasX86;
        public boolean is64bits;
        public int processors;

        public MachineSpecs() {
        }
    }

    static {
        CPU_archs = new String[]{"*Pre-v4", "*v4", "*v4T", "v5T", "v5TE", "v5TEJ", "v6", "v6KZ", "v6T2", "v6K", "v7", "*v6-M", "*v6S-M", "*v7E-M", "*v8"};
    }

    public SysUtil() {
    }

    public static String getErrorMsg() {
        return errorMsg;
    }

    public static MachineSpecs getMachineSpecs() {
        return machineSpecs;
    }

    private static String getString(ByteBuffer r2) {
        StringBuilder r0 = new StringBuilder(r2.limit());
    L4:
        if (r2.remaining() <= 0) goto L10;
        char r1 = (char) r2.get();
        if (r1 == 0) goto L10;
        r0.append(r1);
    L10:
        return r0.toString();
    }

    private static int getUleb128(ByteBuffer r3) {
        int r0 = 0;
    L3:
        byte r1 = r3.get();
        r0 = (r0 << 7) | (r1 & 127);
        if ((r1 & 128) > 0) goto L3;
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public static boolean hasCompatibleCPU(Context r21) {
        if (errorMsg != null) goto L194;
        if (isCompatible == true) goto L194;
        File r0 = searchLibrary(r21);
        if (r0 != null) goto L10;
        return true;
    L10:
        ElfData r2 = readLib(r0);
        if (r2 != null) goto L14;
        Log.e("VLC/LibVLC/Util", "WARNING: Unable to read libvlcjni.so; cannot check device ABI!");
        Log.e("VLC/LibVLC/Util", "WARNING: Cannot guarantee correct ABI for this build (may crash)!");
        return true;
    L14:
        String r4 = Build.CPU_ABI;
        String r1 = (String) Build.class.getDeclaredField("CPU_ABI2").get(null);     // Catch: Exception -> L17
    L19:
        int r6 = r2.eMachine;
        if (r6 != 3) goto L22;
    L25:
        ?? r7 = 1;
    L27:
        if (r6 != 40) goto L29;
    L32:
        boolean r10 = true;
    L34:
        if (r6 != 8) goto L36;
        boolean r8 = true;
    L37:
        boolean r11 = r2.is64bits;
        StringBuilder r12 = new StringBuilder();
        r12.append("machine = ");
        if (r10 == false) goto L40;
        String r14 = "arm";
    L43:
        r12.append(r14);
        r12.append(", ");
        if (r11 == false) goto L46;
        String r15 = "64bits";
    L47:
        r12.append(r15);
        Log.i("VLC/LibVLC/Util", r12.toString());
        Log.i("VLC/LibVLC/Util", "arch = " + r2.attArch);
        Log.i("VLC/LibVLC/Util", "fpu = " + r2.attFpu);
        if (r4.equals("x86") == false) goto L50;
    L80:
        boolean r3 = false;
        boolean r5 = false;
        boolean r13 = false;
        boolean r16 = true;
    L81:
        boolean r17 = false;
    L200:
        FileReader r18 = new FileReader("/proc/cpuinfo");     // Catch: IOException -> L190
        BufferedReader r9 = new BufferedReader(r18);     // Catch: IOException -> L190
        float r19 = -1.0f;
        float r20 = -1.0f;
        boolean r22 = false;
        boolean r23 = false;
        int r110 = 0;
    L83:
        String r24 = r9.readLine();     // Catch: IOException -> L190
        if (r24 == null) goto L136;
        if (r13 == true) goto L89;
        BufferedReader r111 = r9;
        if (r24.contains("AArch64") == false) goto L90;
        r5 = true;
        r13 = true;
    L90:
        if (r13 == false) goto L92;
    L94:
        if (r13 == true) goto L100;
        if (r5 == true) goto L100;
        if (r24.contains("ARMv6") == false) goto L100;
        r5 = true;
    L100:
        if (r24.contains("clflush size") == false) goto L103;
        r16 = true;
    L103:
        if (r24.contains("GenuineIntel") == false) goto L106;
        r16 = true;
    L106:
        if (r24.contains("microsecond timers") == false) goto L108;
        r23 = true;
    L108:
        if (r3 == false) goto L110;
    L114:
        if (r22 == true) goto L123;
        if (r24.contains("vfp") == false) goto L118;
    L121:
        r22 = true;
        goto L123
    L118:
        if (r24.contains("Features") == false) goto L123;
        if (r24.contains("fp") == true) goto L121;
    L123:
        if (r24.startsWith("processor") == false) goto L126;
        r110 = r110 + 1;     // Catch: IOException -> L190
    L126:
        if (r20 >= 0.0f) goto L134;
        boolean r25 = r3;
        if (r24.toLowerCase(Locale.ENGLISH).contains("bogomips") == false) goto L135;
        r20 = Float.parseFloat(r24.split(":")[1].trim());     // Catch: NumberFormatException -> L133 IOException -> L190
    L133:
        r20 = -1.0f;
    L135:
        r9 = r111;
        r3 = r25;
        goto L83
    L134:
        r25 = r3;
        goto L135
    L110:
        if (r24.contains("neon") == false) goto L112;
    L113:
        r3 = true;
        goto L114
    L112:
        if (r24.contains("asimd") == false) goto L114;
    L92:
        if (r24.contains("ARMv7") == false) goto L94;
        r5 = true;
        r13 = true;
        goto L94
    L89:
        r111 = r9;
        goto L90
    L136:
        r18.close();     // Catch: IOException -> L190
        if (r110 != 0) goto L139;
        int r26 = 1;
    L140:
        if (r7 == 0) goto L146;
        if (r16 == true) goto L146;
        String r27 = "x86 build on non-x86 device";
    L143:
        errorMsg = r27;
        boolean r28 = false;
    L144:
        isCompatible = r28;
        return r28;
    L146:
        r28 = false;
        if (r10 == false) goto L151;
        if (r16 == false) goto L151;
        String r29 = "ARM build on x86 device";
    L150:
        errorMsg = r29;
    L151:
        if (r8 == false) goto L154;
        if (r23 == true) goto L154;
        r29 = "MIPS build on non-MIPS device";
    L154:
        if (r10 == false) goto L158;
        if (r23 == false) goto L158;
        r29 = "ARM build on MIPS device";
    L158:
        if (r2.eMachine != 40) goto L165;
        if (r2.attArch.startsWith("v7") == false) goto L165;
        if (r13 == true) goto L165;
        errorMsg = "ARMv7 build on non-ARMv7 device";
        isCompatible = false;
        return false;
    L165:
        if (r2.eMachine == 40) goto L167;
        r28 = false;
    L175:
        if (r11 == false) goto L196;
        if (r17 == true) goto L196;
        errorMsg = "64bits build on 32bits device";
        isCompatible = r28;
    L196:
        FileReader r30 = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");     // Catch: IOException -> L186
        String r31 = "";
        r31 = new BufferedReader(r30).readLine();     // Catch: NumberFormatException -> L181 IOException -> L186
        r19 = Float.parseFloat(r31) / 1000.0f;
        r7 = "VLC/LibVLC/Util";
    L184:
        r30.close();     // Catch: IOException -> L195
    L188:
        errorMsg = null;
        isCompatible = true;
        MachineSpecs r32 = new MachineSpecs();
        machineSpecs = r32;
        r32.hasArmV6 = r5;
        r32.hasArmV7 = r13;
        r32.hasFpu = r22;
        r32.hasMips = r23;
        r32.hasNeon = r3;
        r32.hasX86 = r16;
        r32.is64bits = r17;
        r32.bogoMIPS = r20;
        r32.processors = r26;
        r32.frequency = r19;
        return true;
    L182:
        String r33 = "VLC/LibVLC/Util";
        Log.w(r33, "Could not parse maximum CPU frequency!");     // Catch: IOException -> L195
        Log.w(r33, "Failed to parse: " + r31);     // Catch: IOException -> L195
        r7 = r33;
    L187:
        Log.w(r7, "Could not find maximum CPU frequency!");
    L186:
        r7 = "VLC/LibVLC/Util";
        goto L187
    L167:
        if (r2.attArch.startsWith("v6") == false) goto L170;
        if (r5 == true) goto L170;
        r27 = "ARMv6 build on non-ARMv6 device";
    L170:
        r28 = false;
        if (r2.attFpu == false) goto L175;
        if (r22 == true) goto L175;
        r29 = "FPU-enabled build on non-FPU device";
        goto L150
    L139:
        r26 = r110;
    L190:
        e = move-exception;
        e.printStackTrace();
        errorMsg = "IOException whilst reading cpuinfo flags";
        isCompatible = false;
        return false;
    L50:
        if (r1.equals("x86") == true) goto L80;
        if (r4.equals("x86_64") == false) goto L55;
    L78:
        r3 = false;
        r5 = false;
        r13 = false;
        r16 = true;
    L79:
        r17 = true;
        goto L200
    L55:
        if (r1.equals("x86_64") == true) goto L78;
        if (r4.equals("armeabi-v7a") == false) goto L60;
    L76:
        r3 = false;
        r5 = true;
        r13 = true;
    L77:
        r16 = false;
        goto L81
    L60:
        if (r1.equals("armeabi-v7a") == true) goto L76;
        if (r4.equals("armeabi") == false) goto L65;
    L74:
        r3 = false;
        r5 = true;
    L75:
        r13 = false;
        goto L77
    L65:
        if (r1.equals("armeabi") == true) goto L74;
        if (r4.equals("arm64-v8a") == false) goto L70;
    L73:
        r3 = true;
        r5 = true;
        r13 = true;
        r16 = false;
        goto L79
    L70:
        if (r1.equals("arm64-v8a") == true) goto L73;
        r3 = false;
        r5 = false;
        goto L75
    L46:
        r15 = "32bits";
        goto L47
    L40:
        if (r7 == 0) goto L42;
        r14 = "x86";
        goto L43
    L42:
        r14 = "mips";
        goto L43
    L36:
        r8 = false;
        goto L37
    L29:
        if (r6 == 183) goto L32;
        r10 = false;
        goto L34
    L22:
        if (r6 == 62) goto L25;
        r7 = 0;
    L17:
        e = move-exception;
        e.printStackTrace();
        r1 = "none";
    L194:
        return isCompatible;
    }

    public static boolean isFroyoOrLater() {
        return true;
    }

    public static boolean isGingerbreadOrLater() {
        return true;
    }

    public static boolean isHoneycombOrLater() {
        return true;
    }

    public static boolean isICSOrLater() {
        return true;
    }

    public static boolean isJellyBeanMR1OrLater() {
        return true;
    }

    public static boolean isJellyBeanMR2OrLater() {
        return true;
    }

    public static boolean isJellyBeanOrLater() {
        return true;
    }

    public static boolean isKitKatOrLater() {
        return true;
    }

    public static boolean isLolliPopOrLater() {
        return false;
    }

    private static boolean readArmAttributes(RandomAccessFile r7, ElfData r8) throws IOException {
        byte[] r0 = new byte[r8.shSize];
        r7.seek(r8.shOffset);
        r7.readFully(r0);
        ByteBuffer r9 = ByteBuffer.wrap(r0);
        r9.order(r8.order);
        if (r9.get() == 65) goto L7;
        return false;
    L7:
        if (r9.remaining() <= 0) goto L35;
        int r1 = r9.position();
        int r2 = r9.getInt();
        if (getString(r9).equals("aeabi") == false) goto L7;
    L11:
        if (r9.position() >= (r1 + r2)) goto L35;
        int r3 = r9.position();
        byte r4 = r9.get();
        int r5 = r9.getInt();
        if (r4 != 1) goto L14;
    L16:
        if (r9.position() >= (r3 + r5)) goto L11;
        int r6 = getUleb128(r9);
        if (r6 == 6) goto L19;
        if (r6 == 27) goto L22;
        int r10 = r6 % TJ.FLAG_FORCESSE3;
        if (r10 == 4) goto L34;
        if (r10 == 5) goto L34;
        if (r10 == 32) goto L34;
        if (r10 <= 32) goto L33;
        if ((r10 & 1) != 0) goto L34;
    L33:
        getUleb128(r9);
    L34:
        getString(r9);
        goto L16
    L22:
        getUleb128(r9);
        r8.attFpu = true;
        goto L16
    L19:
        r8.attArch = CPU_archs[getUleb128(r9)];
        goto L16
    L14:
        r9.position(r3 + r5);
    L35:
        return true;
    }

    private static boolean readHeader(RandomAccessFile r5, ElfData r6) throws IOException {
        byte[] r0 = new byte[52];
        r5.readFully(r0);
        boolean r7 = false;
        if (r0[0] == 127) goto L5;
    L22:
        Log.e("VLC/LibVLC/Util", "ELF header invalid");
        return false;
    L5:
        if (r0[1] != 69) goto L22;
        if (r0[2] != 76) goto L22;
        if (r0[3] != 70) goto L22;
        byte r3 = r0[4];
        if (r3 == 1) goto L14;
        if (r3 != 2) goto L22;
    L14:
        if (r3 != 2) goto L16;
        r7 = true;
    L16:
        r6.is64bits = r7;
        if (r0[5] != 1) goto L19;
        ByteOrder r8 = ByteOrder.LITTLE_ENDIAN;
    L20:
        r6.order = r8;
        ByteBuffer r9 = ByteBuffer.wrap(r0);
        r9.order(r6.order);
        r6.eMachine = r9.getShort(18);
        r6.eShoff = r9.getInt(32);
        r6.eShnum = r9.getShort(48);
        return true;
    L19:
        r8 = ByteOrder.BIG_ENDIAN;
        goto L20
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00a5: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:81:0x00a5 */
    private static ElfData readLib(File r6) {
        RandomAccessFile r1 = null;
        Object[] r2 = 0;
        RandomAccessFile r3 = new RandomAccessFile(r6, "r");     // Catch: Throwable -> L63 IOException -> L65 FileNotFoundException -> L71
        ElfData r4 = new ElfData(r2 == true ? 1 : 0);     // Catch: IOException -> L59 FileNotFoundException -> L61 Throwable -> L80
        if (readHeader(r3, r4) == false) goto L88;
        int r5 = r4.eMachine;     // Catch: IOException -> L59 FileNotFoundException -> L61 Throwable -> L80
        if (r5 != 3) goto L15;
    L104:
        r3.close();     // Catch: IOException -> L56
    L58:
        return r4;
    L56:
        e = move-exception;
        e.printStackTrace();
        goto L58
    L15:
        if (r5 == 8) goto L104;
        if (r5 != 40) goto L19;
        r3.close();     // Catch: IOException -> L59 FileNotFoundException -> L61 Throwable -> L80
        RandomAccessFile r7 = new RandomAccessFile(r6, "r");     // Catch: IOException -> L59 FileNotFoundException -> L61 Throwable -> L80
    L52:
        e = e;
        r3 = r7;
    L73:
        e.printStackTrace();     // Catch: Throwable -> L80
        if (r3 == null) goto L79;
        r3.close();     // Catch: IOException -> L77
    L101:
    L79:
        return null;
    L50:
        e = e;
        r3 = r7;
    L67:
        e.printStackTrace();     // Catch: Throwable -> L80
        if (r3 == null) goto L79;
        r3.close();     // Catch: IOException -> L77
    L48:
        th = th;
        r1 = r7;
    L82:
        if (r1 != null) goto L93;
    L87:
        throw th;
    L93:
        r1.close();     // Catch: IOException -> L85
    L85:
        e = move-exception;
        e.printStackTrace();
        goto L87
    L29:
        if (readSection(r7, r4) == false) goto L97;
        r7.close();     // Catch: Throwable -> L48 IOException -> L50 FileNotFoundException -> L52
        r3 = new RandomAccessFile(r6, "r");     // Catch: Throwable -> L48 IOException -> L50 FileNotFoundException -> L52
        if (readArmAttributes(r3, r4) == false) goto L99;
        r3.close();     // Catch: IOException -> L45
    L47:
        return r4;
    L45:
        e = move-exception;
        e.printStackTrace();
        goto L47
    L99:
        r3.close();     // Catch: IOException -> L40
    L42:
        return null;
    L40:
        e = move-exception;
        e.printStackTrace();
        goto L42
    L97:
        r7.close();     // Catch: IOException -> L32
    L34:
        return null;
    L32:
        e = move-exception;
        e.printStackTrace();
        goto L34
    L19:
        if (r5 == 62) goto L104;
        if (r5 == 183) goto L104;
        r3.close();     // Catch: IOException -> L24
    L26:
        return null;
    L24:
        e = move-exception;
        e.printStackTrace();
        goto L26
    L88:
        r3.close();     // Catch: IOException -> L8
    L10:
        return null;
    L8:
        e = move-exception;
        e.printStackTrace();
    L61:
        e = e;
    L59:
        e = e;
        goto L67
    L80:
        th = th;
        r1 = r2;
    L71:
        e = e;
        r3 = null;
    L65:
        e = e;
        r3 = null;
    L63:
        th = th;
    L77:
        e = move-exception;
        e.printStackTrace();
        goto L79
    }

    private static boolean readSection(RandomAccessFile r6, ElfData r7) throws IOException {
        byte[] r0 = new byte[40];
        r6.seek(r7.eShoff);
        int r2 = 0;
    L4:
        if (r2 >= r7.eShnum) goto L10;
        r6.readFully(r0);
        ByteBuffer r3 = ByteBuffer.wrap(r0);
        r3.order(r7.order);
        if (r3.getInt(4) == 1879048195) goto L8;
        r2 = r2 + 1;
        goto L4
    L8:
        r7.shOffset = r3.getInt(16);
        r7.shSize = r3.getInt(20);
        return true;
    L10:
        return false;
    }

    private static File searchLibrary(Context r7) {
        ApplicationInfo r8 = r7.getApplicationInfo();
        int r2 = 0;
        if ((r8.flags & 1) == 0) goto L5;
        String[] r9 = System.getProperty("java.library.path").split(":");
    L11:
        if (r9 != null) goto L15;
        String r10 = "can't find library path";
    L13:
        Log.e("VLC/LibVLC/Util", r10);
        return null;
    L15:
        int r3 = r9.length;
    L16:
        if (r2 >= r3) goto L23;
        File r5 = new File(r9[r2], "libvlcjni.so");
        if (r5.exists() == false) goto L22;
        if (r5.canRead() == false) goto L22;
        return r5;
    L22:
        r2 = r2 + 1;
        goto L16
    L23:
        r10 = "WARNING: Can't find shared library";
        goto L13
    L5:
        String[] r0 = new String[1];
        if (isGingerbreadOrLater() == false) goto L8;
        r0[0] = r8.nativeLibraryDir;
    L9:
        r9 = r0;
        goto L11
    L8:
        r0[0] = r8.dataDir + "/lib";
        goto L9
    }

    public static File uriToFile(String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return new File(Uri.decode(r3).replace("file://", ""));
    }

    public static String uriToFileName(String r0) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return uriToFile(r0).getName();
    }
}
