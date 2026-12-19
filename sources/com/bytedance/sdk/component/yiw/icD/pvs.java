package com.bytedance.sdk.component.yiw.icD;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.icD.pvs.Ju;
import com.bytedance.sdk.component.icD.pvs.bNS;
import com.bytedance.sdk.component.icD.pvs.qh;
import com.bytedance.sdk.component.icD.pvs.sUS;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.unification.sdk.InitializationStatus;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends vG {
    public File icD;
    public File pvs;

    public pvs(qh r1) {
        super(r1);
    }

    private static boolean NB(Map<String, String> r4) {
        if (TextUtils.equals(r4.get("Accept-Ranges"), "bytes") == false) goto L6;
        return true;
    L6:
        if (TextUtils.equals(r4.get("accept-ranges"), "bytes") == false) goto L8;
        return true;
    L8:
        String r0 = r4.get("Content-Range");
        if (TextUtils.isEmpty(r0) == false) goto L11;
        r0 = r4.get("content-range");
    L11:
        if (r0 != null) goto L13;
        return false;
    L13:
        if (r0.startsWith("bytes") == false) goto L17;
        return true;
    L17:
        return false;
    }

    static /* synthetic */ boolean icD(Map r0) {
        return NB(r0);
    }

    static /* synthetic */ long pvs(Map r2) {
        return sUS(r2);
    }

    static /* synthetic */ void pvs(pvs r0) {
        r0.vG();
    }

    private static long sUS(Map<String, String> r3) {
        String r0 = "content-length";
        if (r3.containsKey("content-length") == false) goto L5;
    L4:
        String r4 = r3.get(r0);
    L10:
        if (TextUtils.isEmpty(r4) == false) goto L12;
        return 0;
    L12:
        if (r4 == null) goto L18;
        return Long.valueOf(r4).longValue();
    L19:
        return 0;
    L18:
        return 0;
    L5:
        r0 = "Content-Length";
        if (r3.containsKey("Content-Length") == true) goto L4;
        r4 = null;
        goto L10
    }

    private void vG() {
        this.pvs.delete();     // Catch: Throwable -> L5
    L9:
        this.icD.delete();     // Catch: Throwable -> L6
        return;
    }

    static /* synthetic */ boolean vG(Map r0) {
        return yiw(r0);
    }

    private static boolean yiw(Map<String, String> r1) {
        return TextUtils.equals(r1.get("Content-Encoding"), "gzip");
    }

    public com.bytedance.sdk.component.yiw.icD pvs() {
        File r0 = this.pvs;
        if (r0 != null) goto L5;
    L134:
        return null;
    L5:
        if (this.icD == null) goto L134;
        long r3 = 0;
        if (r0.exists() == true) goto L10;
    L13:
        long r5 = this.icD.length();
        if (r5 >= 0) goto L16;
        r5 = 0;
    L16:
        Ju.pvs r1 = new Ju.pvs();
        r1.pvs(icD());
        icD("Range", "bytes=" + r5 + "-");
        if (TextUtils.isEmpty(this.so) == false) goto L150;
        String r2 = "execute: Url is Empty";
    L19:
        Log.e("DownloadExecutor", r2);
        return null;
    L150:
        r1.icD(this.so);     // Catch: IllegalArgumentException -> L133
        pvs(r1);
        bNS r4 = this.vG.pvs(r1.pvs().icD()).pvs();     // Catch: IOException -> L130
        if (r4 != null) goto L26;
        return null;
    L26:
        if (r4.Jd() == false) goto L186;
        HashMap r7 = new HashMap();     // Catch: IOException -> L130
        sUS r9 = r4.yiw();     // Catch: IOException -> L130
        if (r9 == null) goto L33;
        int r10 = 0;
    L31:
        if (r10 >= r9.pvs()) goto L33;
        r7.put(r9.pvs(r10), r9.icD(r10));     // Catch: IOException -> L130
        r10 = r10 + 1;     // Catch: IOException -> L130
    L33:
        com.bytedance.sdk.component.yiw.icD r14 = new com.bytedance.sdk.component.yiw.icD(r4.Jd(), r4.vG(), r4.NB(), r7, null, r4.icD(), r4.pvs());     // Catch: IOException -> L130
        long r11 = r4.sUS().pvs();     // Catch: IOException -> L130
        if (r11 > 0) goto L36;
        r11 = sUS(r7);     // Catch: IOException -> L130
    L36:
        long r12 = this.icD.length();     // Catch: IOException -> L130
        boolean r13 = NB(r7);     // Catch: IOException -> L130
        int r15 = -1;
        if (r13 == false) goto L46;
        r11 = r11 + r12;     // Catch: IOException -> L130
        String r16 = (String) r7.get("Content-Range");     // Catch: IOException -> L130
        if (TextUtils.isEmpty(r16) == false) goto L41;
    L44:
        r3 = 0;
        goto L46
    L41:
        if (TextUtils.indexOf(r16, "bytes " + r12 + "-" + (r11 - 1)) != (-1)) goto L44;
        Objects.toString(this.icD);     // Catch: IOException -> L130
        vG();     // Catch: IOException -> L130
        return null;
    L46:
        if (r11 > r3) goto L48;
    L56:
        com.bytedance.sdk.component.yiw.icD r6 = r14;
        RandomAccessFile r8 = new RandomAccessFile(this.icD, "rw");     // Catch: Throwable -> L62
        if (r13 == false) goto L60;
        r8.seek(r5);     // Catch: Throwable -> L145
        long r17 = r5;
    L157:
        InputStream r18 = r4.sUS().vG();     // Catch: Throwable -> L115
    L114:
        InputStream r19 = r18;
    L116:
        if (r13 == false) goto L166;
    L125:
        if (r19 == null) goto L152;
        r19.close();     // Catch: Throwable -> L141
    L152:
        r8.close();     // Catch: Throwable -> L142
        return null;
    L184:
        return null;
    L166:
        vG();     // Catch: Throwable -> L119
    L119:
        th = move-exception;
        if (r19 == null) goto L175;
        r19.close();     // Catch: Throwable -> L143
    L175:
        r8.close();     // Catch: Throwable -> L144
        throw th;     // Catch: IOException -> L130
    L181:
        throw th;     // Catch: IOException -> L130
    L66:
        if (yiw(r7) == true) goto L68;
    L70:
        byte[] r20 = new byte[16384];     // Catch: Throwable -> L114
        int r110 = 0;
        long r111 = 0;
    L71:
        int r21 = r18.read(r20, r110, 16384 - r110);     // Catch: Throwable -> L114
        if (r21 == r15) goto L84;
        r110 = r110 + r21;     // Catch: Throwable -> L114
        com.bytedance.sdk.component.yiw.icD r22 = r6;
        r111 = r111 + ((long) r21);     // Catch: Throwable -> L114
        if ((r111 % 16384) != 0) goto L76;
    L79:
        boolean r23 = true;
    L80:
        if (r23 == false) goto L83;
        r8.seek(r17);     // Catch: Throwable -> L114
        r8.write(r20, 0, r110);     // Catch: Throwable -> L114
        r17 = r17 + ((long) r110);     // Catch: Throwable -> L114
        r110 = 0;
    L83:
        r6 = r22;
        r15 = -1;
        goto L71
    L76:
        if (r111 == (r11 - r5)) goto L79;
        r23 = false;
        goto L80
    L84:
        com.bytedance.sdk.component.yiw.icD r24 = r6;
        if (r21 == 0) goto L88;
        r8.seek(r17);     // Catch: Throwable -> L114
        r8.write(r20, 0, r110);     // Catch: Throwable -> L114
    L88:
        if (r13 == true) goto L90;
    L91:
        r11 = this.icD.length();     // Catch: Throwable -> L114
    L93:
        if (r11 <= 0) goto L109;
        if (this.icD.exists() == false) goto L109;
        if (this.icD.length() != r11) goto L109;
        if (this.icD.renameTo(this.pvs) == false) goto L168;
        r24.pvs(this.pvs);     // Catch: Throwable -> L114
        r18.close();     // Catch: Throwable -> L135
    L161:
        r8.close();     // Catch: Throwable -> L136
    L103:
        return r24;
    L168:
        r18.close();     // Catch: Throwable -> L137
    L171:
        r8.close();     // Catch: Throwable -> L138
        return null;
    L182:
        return null;
    L109:
        int r25 = (this.icD.length() > r11 ? 1 : (this.icD.length() == r11 ? 0 : -1));
        r18.close();     // Catch: Throwable -> L139
    L154:
        r8.close();     // Catch: Throwable -> L140
        return null;
    L183:
        return null;
    L90:
        if (r5 != 0) goto L93;
    L68:
        if ((r18 instanceof GZIPInputStream) == true) goto L70;
        r18 = new GZIPInputStream(r18);     // Catch: Throwable -> L114
    L115:
        r19 = null;
        goto L116
    L60:
        r8.setLength(0);     // Catch: Throwable -> L145
    L63:
        r17 = 0;
    L62:
        r8 = null;
        goto L63
    L48:
        if (this.icD.exists() == false) goto L56;
        if (this.icD.length() != r11) goto L56;
        if (this.icD.renameTo(this.pvs) == false) goto L55;
        r14.pvs(this.pvs);     // Catch: IOException -> L130
        return r14;
    L55:
        return null;
    L186:
        return null;
    L130:
        vG();
        return null;
    L133:
        r2 = "execute: Url is not a valid HTTP or HTTPS URL";
        goto L19
    L10:
        if (this.pvs.length() == 0) goto L13;
        long r112 = System.currentTimeMillis();
        com.bytedance.sdk.component.yiw.icD r26 = new com.bytedance.sdk.component.yiw.icD(true, CrashConfig.DEFAULT_MAX_NO_OF_LINES, InitializationStatus.SUCCESS, null, null, r112, r112);
        r26.pvs(this.pvs);
        return r26;
    }

    public void pvs(final com.bytedance.sdk.component.yiw.pvs.pvs r14) {
        File r0 = this.pvs;
        if (r0 != null) goto L5;
    L32:
        if (r14 == null) goto L37;
        r14.pvs(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
        return;
    L37:
        return;
    L5:
        if (this.icD == null) goto L32;
        final long r1 = 0;
        if (r0.exists() == true) goto L10;
    L14:
        long r3 = this.icD.length();
        if (r3 < 0) goto L18;
        r1 = r3;
    L18:
        Ju.pvs r2 = new Ju.pvs();
        r2.pvs(icD());
        icD("Range", "bytes=" + r1 + "-");
        if (TextUtils.isEmpty(this.so) == false) goto L35;
        r14.pvs(this, new IOException("Url is Empty"));
        return;
    L35:
        r2.icD(this.so);     // Catch: IllegalArgumentException -> L30
        if (TextUtils.isEmpty(this.NB) == true) goto L25;
        r2.pvs(this.NB);     // Catch: IllegalArgumentException -> L30
    L25:
        int r4 = this.sUS;     // Catch: IllegalArgumentException -> L30
        if (r4 <= 0) goto L28;
        r2.pvs(r4);     // Catch: IllegalArgumentException -> L30
    L28:
        pvs(r2);
        this.vG.pvs(r2.pvs().icD()).pvs(new AnonymousClass1(this, r14, r1));
        return;
    L30:
        r14.pvs(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        return;
    L10:
        if (this.pvs.length() == 0) goto L14;
        if (r14 == null) goto L14;
        long r11 = System.currentTimeMillis();
        com.bytedance.sdk.component.yiw.icD r5 = new com.bytedance.sdk.component.yiw.icD(true, CrashConfig.DEFAULT_MAX_NO_OF_LINES, InitializationStatus.SUCCESS, null, null, r11, r11);
        r5.pvs(this.pvs);
        r14.pvs(this, r5);
    }

    public void pvs(String r3, String r4) {
        File r0 = new File(r3);
        if (r0.isFile() == false) goto L6;
        r0.delete();
    L6:
        if (r0.exists() == true) goto L8;
        r0.mkdirs();
    L8:
        this.pvs = new File(r3, r4);
        this.icD = new File(r3, r4 + ".temp");
    }
}
