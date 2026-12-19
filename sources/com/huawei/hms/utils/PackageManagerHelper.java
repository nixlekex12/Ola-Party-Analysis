package com.huawei.hms.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.AndroidException;
import com.huawei.hms.support.log.HMSLog;
import java.io.InputStream;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class PackageManagerHelper {
    public final PackageManager a;

    public static final enum PackageStates extends Enum<PackageStates> {
        public static final PackageStates DISABLED = null;
        public static final PackageStates ENABLED = null;
        public static final PackageStates NOT_INSTALLED = null;
        public static final PackageStates SPOOF = null;
        public static final /* synthetic */ PackageStates[] a = null;

        static {
            PackageStates r0 = new PackageStates("ENABLED", 0);
            ENABLED = r0;
            PackageStates r1 = new PackageStates("DISABLED", 1);
            DISABLED = r1;
            PackageStates r3 = new PackageStates("NOT_INSTALLED", 2);
            NOT_INSTALLED = r3;
            PackageStates r5 = new PackageStates("SPOOF", 3);
            SPOOF = r5;
            a = new PackageStates[]{r0, r1, r3, r5};
        }

        public PackageStates(String r1, int r2) {
            super(r1, r2);
        }

        public static PackageStates valueOf(String r1) {
            return (PackageStates) Enum.valueOf(PackageStates.class, r1);
        }

        public static PackageStates[] values() {
            return (PackageStates[]) a.clone();
        }
    }

    public PackageManagerHelper(Context r1) {
        this.a = r1.getPackageManager();
    }

    public final byte[] a(String r6) {
        PackageInfo r7 = this.a.getPackageInfo(r6, 64);     // Catch: RuntimeException -> L11 AndroidException -> L13
        if (r7 == null) goto L15;
        Signature[] r8 = r7.signatures;     // Catch: RuntimeException -> L11 AndroidException -> L13
        if (r8 == null) goto L15;
        if (r8.length <= 0) goto L15;
        return r8[0].toByteArray();
    L15:
        HMSLog.e("PackageManagerHelper", "Failed to get application signature certificate fingerprint.");
        return new byte[0];
    L13:
        e = move-exception;
        HMSLog.e("PackageManagerHelper", "Failed to get application signature certificate fingerprint." + e.getMessage());
    L11:
        e = move-exception;
        HMSLog.e("PackageManagerHelper", "Failed to get application signature certificate fingerprint.", e);
        goto L15
    }

    public String getApplicationName(String r3) {
        return this.a.getApplicationLabel(this.a.getApplicationInfo(r3, TJ.FLAG_FORCESSE3)).toString();
    L4:
        HMSLog.e("PackageManagerHelper", "Failed to get application name for " + r3);
        return null;
    }

    public long getPackageFirstInstallTime(String r5) {
        PackageInfo r6 = this.a.getPackageInfo(r5, TJ.FLAG_FORCESSE3);     // Catch: Throwable -> L7
        if (r6 == null) goto L10;
        return r6.firstInstallTime;
    L10:
        return 0;
    L11:
        return 0;
    }

    public String getPackageSignature(String r2) {
        byte[] r3 = a(r2);
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.length != 0) goto L8;
        return null;
    L8:
        return HEX.encodeHexString(SHA256.digest(r3), true);
    }

    public PackageStates getPackageStates(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        if (this.a.getApplicationInfo(r3, TJ.FLAG_FORCESSE3).enabled == false) goto L11;
        return PackageStates.ENABLED;
    L11:
        return PackageStates.DISABLED;
    L13:
        return PackageStates.NOT_INSTALLED;
    L5:
        return PackageStates.NOT_INSTALLED;
    }

    public int getPackageVersionCode(String r5) {
        PackageInfo r6 = this.a.getPackageInfo(r5, 16);     // Catch: RuntimeException -> L8 AndroidException -> L11
        if (r6 == null) goto L7;
        return r6.versionCode;
    L7:
        return 0;
    L11:
        e = move-exception;
        HMSLog.e("PackageManagerHelper", "get PackageVersionCode failed " + e);
        return 0;
    L8:
        e = move-exception;
        HMSLog.e("PackageManagerHelper", "get PackageVersionCode failed", e);
        return 0;
    }

    public String getPackageVersionName(String r4) {
        PackageInfo r5 = this.a.getPackageInfo(r4, 16);     // Catch: RuntimeException -> L9 AndroidException -> L12
        if (r5 == null) goto L8;
        String r6 = r5.versionName;     // Catch: RuntimeException -> L9 AndroidException -> L12
        if (r6 == null) goto L8;
        return r6;
    L8:
        return "";
    L9:
        e = move-exception;
        HMSLog.e("PackageManagerHelper", "get getPackageVersionName failed", e);
    L11:
        return "";
    }

    public boolean hasProvider(String r5, String r6) {
        PackageInfo r7 = this.a.getPackageInfo(r5, 8);     // Catch: Throwable -> L15
        if (r7 == null) goto L14;
        ProviderInfo[] r8 = r7.providers;     // Catch: Throwable -> L15
        if (r8 == null) goto L14;
        int r1 = r8.length;     // Catch: Throwable -> L15
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L14;
        if (r6.equals(r8[r2].authority) == true) goto L11;
        r2 = r2 + 1;
        goto L8
    L11:
        return true;
    L14:
        return false;
    }

    public boolean isPackageFreshInstall(String r6) {
        PackageInfo r7 = this.a.getPackageInfo(r6, TJ.FLAG_FORCESSE3);     // Catch: Throwable -> L10
        if (r7 == null) goto L13;
        if (r7.firstInstallTime != r7.lastUpdateTime) goto L14;
        return true;
    L14:
        return false;
    L13:
        return false;
    L15:
        return false;
    }

    public boolean verifyPackageArchive(String r4, String r5, String r6) {
        PackageInfo r7 = this.a.getPackageArchiveInfo(r4, 64);
        if (r7 != null) goto L5;
    L23:
        return false;
    L5:
        if (r7.signatures.length <= 0) goto L23;
        if (r5.equals(r7.packageName) == true) goto L9;
        return false;
    L9:
        InputStream r8 = null;
        r8 = IOUtils.toInputStream(r7.signatures[0].toByteArray());     // Catch: Throwable -> L13 CertificateException -> L15 Throwable -> L17
        boolean r9 = r6.equalsIgnoreCase(HEX.encodeHexString(SHA256.digest(CertificateFactory.getInstance("X.509").generateCertificate(r8).getEncoded()), true));     // Catch: Throwable -> L13 CertificateException -> L15 Throwable -> L17
        IOUtils.closeQuietly(r8);
        return r9;
    L13:
        th = move-exception;
        IOUtils.closeQuietly(null);
        throw th;
    L17:
        e = move-exception;
        HMSLog.e("PackageManagerHelper", "Failed to get application signature certificate fingerprint." + e.getMessage());     // Catch: Throwable -> L13
        IOUtils.closeQuietly(r8);
        goto L23
    }
}
