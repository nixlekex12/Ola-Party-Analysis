package com.huawei.hms.hatool;

import com.huawei.hms.android.HwBuildEx;
import com.huawei.secure.android.common.encrypt.hash.PBKDF2;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.File;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class c0 {
    public String a;

    public c0() {
        this.a = b.i().getFilesDir().getPath();
    }

    public static boolean b(File r6) {
        int r0 = 0;
        if (r6 != null) goto L5;
    L27:
        return false;
    L5:
        if (r6.exists() == false) goto L27;
        if (r6.isDirectory() == false) goto L27;
        File[] r1 = r6.listFiles();
        if (r1 == null) goto L27;
        if (r1.length == 0) goto L27;
        int r2 = r1.length;
    L15:
        if (r0 >= r2) goto L26;
        File r3 = r1[r0];
        if (r3.isFile() == false) goto L22;
        if (r3.delete() == true) goto L24;
        y.c("hmsSdk", "delete file failed : " + r3.getName());
    L24:
        r0 = r0 + 1;
        goto L15
    L22:
        if (r3.isDirectory() == false) goto L24;
        b(r3);
        goto L24
    L26:
        return r6.delete();
    }

    public static boolean d() {
        return b(new File(b.i().getFilesDir().getPath() + "/hms"));
    }

    public String a() {
        String r0 = c();
        if (b() == false) goto L5;
        y.c("hmsSdk", "refresh components");
        String r6 = EncryptUtil.generateSecureRandomStr(TJ.FLAG_FORCESSE3);
        a("aprpap", r6);
        String r5 = EncryptUtil.generateSecureRandomStr(TJ.FLAG_FORCESSE3);
        a("febdoc", r5);
        String r4 = EncryptUtil.generateSecureRandomStr(TJ.FLAG_FORCESSE3);
        a("marfil", r4);
        String r1 = EncryptUtil.generateSecureRandomStr(TJ.FLAG_FORCESSE3);
        a("maywnj", r1);
        g0.b(b.i(), "Privacy_MY", "assemblyFlash", System.currentTimeMillis());
    L7:
        return HexUtil.byteArray2HexStr(PBKDF2.pbkdf2(a(r6, r5, r4, r0), HexUtil.hexStr2ByteArray(r1), HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 16));
    L5:
        r6 = b("aprpap");
        r5 = b("febdoc");
        r4 = b("marfil");
        r1 = b("maywnj");
        goto L7
    }

    public final String a(String r4) {
        return this.a + "/hms/component/".replace("component", r4);
    }

    public final void a(String r6, String r7) {
        File r0 = new File(a(r6));
        File r1 = new File(a(r6), "hianalytics_" + r6);
        if (r0.exists() == true) goto L8;
        if (r0.mkdirs() == false) goto L8;
        y.c("hmsSdk", "file directory is mkdirs");
    L8:
        if (a(r1) == false) goto L10;
        t0.a(r1, r7);
        return;
    L10:
        y.f("hmsSdk", "refreshComponent():file is not found,and file is create failed");
    }

    public final boolean a(File r2) {
        if (r2.exists() == false) goto L10;
        return true;
    L10:
        return r2.createNewFile();
    L8:
        y.f("hmsSdk", "create new file error!");
        return false;
    }

    public final char[] a(String r6, String r7, String r8, String r9) {
        byte[] r10 = HexUtil.hexStr2ByteArray(r6);
        byte[] r11 = HexUtil.hexStr2ByteArray(r7);
        byte[] r12 = HexUtil.hexStr2ByteArray(r8);
        byte[] r13 = HexUtil.hexStr2ByteArray(r9);
        int r0 = r10.length;
        if (r0 <= r11.length) goto L6;
        r0 = r11.length;
    L6:
        if (r0 <= r12.length) goto L9;
        r0 = r12.length;
    L9:
        if (r0 <= r13.length) goto L11;
        r0 = r13.length;
    L11:
        char[] r1 = new char[r0];
        int r2 = 0;
    L12:
        if (r2 >= r0) goto L14;
        r1[r2] = (char) (((r10[r2] ^ r11[r2]) ^ r12[r2]) ^ r13[r2]);
        r2 = r2 + 1;
        goto L12
    L14:
        return r1;
    }

    public final String b(String r5) {
        File r0 = new File(a(r5), "hianalytics_" + r5);
        if (a(r0) == true) goto L5;
        String r6 = EncryptUtil.generateSecureRandomStr(TJ.FLAG_FORCESSE3);
        t0.a(r0, r6);
        return r6;
    L5:
        return t0.a(r0);
    }

    public final boolean b() {
        long r0 = g0.a(b.i(), "Privacy_MY", "assemblyFlash", -1);
        if ((-1) != r0) goto L7;
        y.c("hmsSdk", "First init components");
        return true;
    L7:
        if ((System.currentTimeMillis() - r0) > 31536000000L) goto L11;
        return false;
    L11:
        return true;
    }

    public final String c() {
        return "f6040d0e807aaec325ecf44823765544e92905158169f694b282bf17388632cf95a83bae7d2d235c1f039b0df1dcca5fda619b6f7f459f2ff8d70ddb7b601592fe29fcae58c028f319b3b12495e67aa5390942a997a8cb572c8030b2df5c2b622608bea02b0c3e5d4dff3f72c9e3204049a45c0760cd3604af8d57f0e0c693cc";
    }
}
