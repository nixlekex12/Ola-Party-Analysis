package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import androidx.annotation.WorkerThread;
import com.appsflyer.AFLogger;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@WorkerThread
public final class AFa1cSDK implements AFc1vSDK {

    @NotNull
    private final AFc1ySDK AFKeystoreWrapper;

    public AFa1cSDK() {
    }

    public AFa1cSDK(AFc1ySDK r2) {
        Intrinsics.checkNotNullParameter(r2, "");
        this.AFKeystoreWrapper = r2;
    }

    public static long AFInAppEventParameterName(Context r1, String r2) {
        PackageInfo r3 = r1.getPackageManager().getPackageInfo(r2, 0);     // Catch: PackageManager.NameNotFoundException -> L9
        if (Build.VERSION.SDK_INT < 28) goto L8;
        return androidx.core.content.pm.d.a(r3);
    L8:
        return r3.versionCode;
    L9:
        e = move-exception;
        AFLogger.afErrorLog(e.getMessage(), e);
        return 0;
    }

    private File AFInAppEventParameterName() {
        Context r0 = this.AFKeystoreWrapper.valueOf;
        if (r0 == null) goto L8;
        File r1 = new File(r0.getFilesDir(), "AFExceptionsCache");
        if (r1.exists() == true) goto L7;
        r1.mkdirs();
    L7:
        return r1;
    L8:
        return null;
    }

    public static boolean AFInAppEventType(Context r2, String r3) {
        int r4 = r2.checkPermission(r3, Process.myPid(), Process.myUid());
        StringBuilder r0 = new StringBuilder("is Permission Available: ");
        r0.append(r3);
        r0.append("; res: ");
        r0.append(r4);
        AFLogger.afRDLog(r0.toString());
        if (r4 != 0) goto L6;
        return true;
    L6:
        return false;
    }

    private File afDebugLog() {
        File r0 = AFInAppEventParameterName();
        if (r0 == null) goto L8;
        File r1 = new File(r0, "6.11.2");
        if (r1.exists() == true) goto L7;
        r1.mkdirs();
    L7:
        return r1;
    L8:
        return null;
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    public static String valueOf(PackageManager r3, String r4) throws PackageManager.NameNotFoundException, CertificateException, NoSuchAlgorithmException {
        Signature[] r5 = r3.getPackageInfo(r4, 64).signatures;
        if (r5 != null) goto L6;
        return null;
    L6:
        X509Certificate r6 = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(r5[0].toByteArray()));
        MessageDigest r7 = MessageDigest.getInstance("SHA256");
        r7.update(r6.getEncoded());
        return String.format("%032X", new Object[]{new BigInteger(1, r7.digest())});
    }

    static Map<String, String> valueOf(Context r12, Map<String, String> r13, Uri r14) {
        Iterator<String> r1 = r14.getQueryParameterNames().iterator();
    L3:
        byte r3 = 0;
        String r4 = "media_source";
        if (r1.hasNext() == false) goto L56;
        String r2 = r1.next();
        String r6 = r14.getQueryParameter(r2);
        if (r13.containsKey(r2) == true) goto L30;
        int r8 = r2.hashCode();
        if (r8 == (-1420799080)) goto L21;
        if (r8 == 99) goto L18;
        if (r8 == 110987) goto L15;
    L23:
        r3 = -1;
    L24:
        if (r3 == 0) goto L29;
        if (r3 == 1) goto L31;
        if (r3 != 2) goto L30;
        r4 = "agency";
    L31:
        r13.put(r4, r6);
        goto L3
    L29:
        r4 = "campaign";
        goto L31
    L15:
        if (r2.equals("pid") == false) goto L23;
        r3 = 1;
        goto L24
    L18:
        if (r2.equals("c") == false) goto L23;
    L21:
        if (r2.equals("af_prt") == false) goto L23;
        r3 = 2;
    L30:
        r4 = r2;
        goto L31
    L56:
    L36:
        e = move-exception;
        AFLogger.afErrorLog("Could not fetch install time. ", e);
    L39:
        if (r13.containsKey("af_deeplink") == false) goto L44;
        if (r13.containsKey("af_status") == true) goto L44;
        r13.put("af_status", "Non-organic");
    L44:
        if (r13.containsKey("agency") == false) goto L46;
        r13.remove("media_source");
    L46:
        String r15 = r14.getPath();
        if (r15 == null) goto L49;
        r13.put("path", r15);
    L49:
        String r16 = r14.getScheme();
        if (r16 == null) goto L52;
        r13.put("scheme", r16);
    L52:
        String r17 = r14.getHost();
        if (r17 == null) goto L55;
        r13.put("host", r17);
    L55:
        return r13;
    L33:
        if (r13.containsKey("install_time") == true) goto L39;
        SimpleDateFormat r5 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);     // Catch: Exception -> L36
        long r7 = r12.getPackageManager().getPackageInfo(r12.getPackageName(), 0).firstInstallTime;     // Catch: Exception -> L36
        r5.setTimeZone(TimeZone.getTimeZone("UTC"));     // Catch: Exception -> L36
        r13.put("install_time", r5.format(new Date(r7)));     // Catch: Exception -> L36
        goto L39
    }

    public static boolean valueOf() {
        return Build.BRAND.equals("OPPO");
    }

    public static boolean valueOf(Context r1, Intent r2) {
        if (r1.getPackageManager().queryIntentServices(r2, 0).size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static String values(Context r1, String r2) {
        return r1.getPackageManager().getPackageInfo(r2, 0).versionName;
    L4:
        e = move-exception;
        AFLogger.afErrorLog(e.getMessage(), e);
        return "";
    }

    @Override // com.appsflyer.internal.AFc1vSDK
    public final int AFInAppEventType() {
        Iterator<T> r0 = AFKeystoreWrapper().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L6;
        r1 = r1 + ((AFc1xSDK) r0.next()).AFInAppEventType;
        goto L4
    L6:
        return r1;
    }

    @Override // com.appsflyer.internal.AFc1vSDK
    @Nullable
    public final String AFInAppEventType(Throwable r17, String r18) {
        Intrinsics.checkNotNullParameter(r17, "");
        Intrinsics.checkNotNullParameter(r18, "");
        monitor-enter(this);
        File r2 = afDebugLog();     // Catch: Throwable -> L18
        String r3 = null;
        if (r2 != null) goto L21;
    L16:
        monitor-exit(this);
        return r3;
    L21:
        Intrinsics.checkNotNullParameter(r17, "");     // Catch: Exception -> L14 Throwable -> L18
        Intrinsics.checkNotNullParameter(r18, "");     // Catch: Exception -> L14 Throwable -> L18
        StringBuilder r5 = new StringBuilder();     // Catch: Exception -> L14 Throwable -> L18
        Intrinsics.checkNotNullParameter(r17, "");     // Catch: Exception -> L14 Throwable -> L18
        String r6 = r17.getClass().getName();     // Catch: Exception -> L14 Throwable -> L18
        Intrinsics.checkNotNullExpressionValue(r6, "");     // Catch: Exception -> L14 Throwable -> L18
        r5.append(r6);     // Catch: Exception -> L14 Throwable -> L18
        r5.append(": ");     // Catch: Exception -> L14 Throwable -> L18
        r5.append(r18);     // Catch: Exception -> L14 Throwable -> L18
        String r7 = r5.toString();     // Catch: Exception -> L14 Throwable -> L18
        Intrinsics.checkNotNullParameter(r17, "");     // Catch: Exception -> L14 Throwable -> L18
        Intrinsics.checkNotNullParameter(r17, "");     // Catch: Exception -> L14 Throwable -> L18
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L14 Throwable -> L18
        r1.append(r17);     // Catch: Exception -> L14 Throwable -> L18
        r1.append('\n');     // Catch: Exception -> L14 Throwable -> L18
        r1.append(kotlin.collections.r.r0(AFc1qSDK.AFInAppEventParameterName(r17), "\n", null, null, 0, null, AFc1qSDK.AnonymousClass2.AFInAppEventParameterName, 30, null));     // Catch: Exception -> L14 Throwable -> L18
        AFc1xSDK r4 = new AFc1xSDK(r7, AFc1uSDK.AFa1ySDK.AFInAppEventType(r1.toString()), kotlin.e.b(r17), 0, 8, null);     // Catch: Exception -> L14 Throwable -> L18
        String r0 = r4.AFKeystoreWrapper;     // Catch: Exception -> L14 Throwable -> L18
        File r8 = new File(r2, r0);     // Catch: Exception -> L14 Throwable -> L18
        if (r8.exists() == false) goto L12;
        AFc1xSDK r9 = AFc1xSDK.AFa1xSDK.AFInAppEventType(kotlin.io.g.k(r8, null, 1, null));     // Catch: Exception -> L14 Throwable -> L18
        if (r9 == null) goto L12;
        r9.AFInAppEventType++;     // Catch: Exception -> L14 Throwable -> L18
        r4 = r9;
    L12:
        StringBuilder r10 = new StringBuilder("label=");     // Catch: Exception -> L14 Throwable -> L18
        r10.append(AFc1uSDK.AFa1ySDK.values(r4.AFInAppEventParameterName));     // Catch: Exception -> L14 Throwable -> L18
        r10.append("\nhashName=");     // Catch: Exception -> L14 Throwable -> L18
        r10.append(AFc1uSDK.AFa1ySDK.values(r4.AFKeystoreWrapper));     // Catch: Exception -> L14 Throwable -> L18
        r10.append("\nstackTrace=");     // Catch: Exception -> L14 Throwable -> L18
        r10.append(AFc1uSDK.AFa1ySDK.values(r4.values));     // Catch: Exception -> L14 Throwable -> L18
        r10.append("\nc=");     // Catch: Exception -> L14 Throwable -> L18
        r10.append(r4.AFInAppEventType);     // Catch: Exception -> L14 Throwable -> L18
        kotlin.io.g.n(r8, r10.toString(), null, 2, null);     // Catch: Exception -> L14 Throwable -> L18
        r3 = r0;
        goto L16
    L14:
        e = move-exception;
        StringBuilder r11 = new StringBuilder("Could not cache exception\n");     // Catch: Throwable -> L18
        StringBuilder r12 = new StringBuilder(" ");     // Catch: Throwable -> L18
        r12.append(e.getMessage());     // Catch: Throwable -> L18
        String r13 = r12.toString();     // Catch: Throwable -> L18
        Intrinsics.checkNotNullParameter(r13, "");     // Catch: Throwable -> L18
        r11.append("[Exception Manager]: ".concat(String.valueOf(r13)));     // Catch: Throwable -> L18
        AFLogger.afRDLog(r11.toString());     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.internal.AFc1vSDK
    @NotNull
    public final List<AFc1xSDK> AFKeystoreWrapper() {
        monitor-enter(this);
        File r0 = afDebugLog();     // Catch: Throwable -> L21
        List<AFc1xSDK> r1 = null;
        if (r0 != null) goto L26;
    L17:
        if (r1 != null) goto L19;
        r1 = kotlin.collections.r.m();     // Catch: Throwable -> L21
    L19:
        monitor-exit(this);
        return r1;
    L26:
        File[] r2 = r0.listFiles();     // Catch: Throwable -> L15
        if (r2 == null) goto L17;
        Intrinsics.checkNotNullExpressionValue(r2, "");     // Catch: Throwable -> L15
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L15
        int r4 = 0;
        int r5 = r2.length;     // Catch: Throwable -> L15
    L9:
        if (r4 >= r5) goto L14;
        File r6 = r2[r4];     // Catch: Throwable -> L15
        AFc1xSDK.AFa1xSDK r7 = AFc1xSDK.AFa1xSDK;     // Catch: Throwable -> L15
        Intrinsics.checkNotNullExpressionValue(r6, "");     // Catch: Throwable -> L15
        AFc1xSDK r8 = AFc1xSDK.AFa1xSDK.AFInAppEventType(kotlin.io.g.k(r6, null, 1, null));     // Catch: Throwable -> L15
        if (r8 == null) goto L13;
        r3.add(r8);     // Catch: Throwable -> L15
    L13:
        r4 = r4 + 1;
        goto L9
    L14:
        r1 = r3;
    L15:
        th = move-exception;
        StringBuilder r9 = new StringBuilder("Could not get stored exceptions\n ");     // Catch: Throwable -> L21
        r9.append(th.getMessage());     // Catch: Throwable -> L21
        String r10 = r9.toString();     // Catch: Throwable -> L21
        Intrinsics.checkNotNullParameter(r10, "");     // Catch: Throwable -> L21
        AFLogger.afRDLog("[Exception Manager]: ".concat(String.valueOf(r10)));     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.internal.AFc1vSDK
    public final boolean valueOf(String... r15) {
        Intrinsics.checkNotNullParameter(r15, "");
        monitor-enter(this);
        File r0 = AFInAppEventParameterName();     // Catch: Throwable -> L34
        boolean r1 = false;
        if (r0 != null) goto L7;
    L31:
        r1 = true;
    L32:
        monitor-exit(this);
        return r1;
    L7:
        if (r15.length != 0) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L12;
        Intrinsics.checkNotNullParameter("delete all exceptions", "");     // Catch: Throwable -> L34
        AFLogger.afRDLog("[Exception Manager]: ".concat("delete all exceptions"));     // Catch: Throwable -> L34
        r1 = kotlin.io.g.w(r0);     // Catch: Throwable -> L34
        goto L32
    L12:
        StringBuilder r4 = new StringBuilder("delete all exceptions except for: ");     // Catch: Throwable -> L34
        r4.append(kotlin.collections.j.U(r15, ", ", null, null, 0, null, null, 62, null));     // Catch: Throwable -> L34
        String r5 = r4.toString();     // Catch: Throwable -> L34
        Intrinsics.checkNotNullParameter(r5, "");     // Catch: Throwable -> L34
        AFLogger.afRDLog("[Exception Manager]: ".concat(String.valueOf(r5)));     // Catch: Throwable -> L34
        File[] r2 = r0.listFiles();     // Catch: Throwable -> L34
        if (r2 == null) goto L31;
        Intrinsics.checkNotNullExpressionValue(r2, "");     // Catch: Throwable -> L34
        ArrayList r6 = new ArrayList();     // Catch: Throwable -> L34
        int r7 = r2.length;     // Catch: Throwable -> L34
        int r8 = 0;
    L15:
        if (r8 >= r7) goto L20;
        File r9 = r2[r8];     // Catch: Throwable -> L34
        if (kotlin.collections.j.B(r15, r9.getName()) == true) goto L19;
        r6.add(r9);     // Catch: Throwable -> L34
    L19:
        r8 = r8 + 1;     // Catch: Throwable -> L34
        goto L15
    L20:
        ArrayList r16 = new ArrayList(kotlin.collections.r.w(r6, 10));     // Catch: Throwable -> L34
        Iterator r10 = r6.iterator();     // Catch: Throwable -> L34
    L22:
        if (r10.hasNext() == false) goto L24;
        File r11 = (File) r10.next();     // Catch: Throwable -> L34
        Intrinsics.checkNotNullExpressionValue(r11, "");     // Catch: Throwable -> L34
        r16.add(Boolean.valueOf(kotlin.io.g.w(r11)));     // Catch: Throwable -> L34
        goto L22
    L24:
        Set r17 = kotlin.collections.r.Z0(r16);     // Catch: Throwable -> L34
        if (r17.isEmpty() == false) goto L28;
        r17 = s0.c(Boolean.TRUE);     // Catch: Throwable -> L34
    L28:
        if (r17.size() != 1) goto L32;
        if (((Boolean) kotlin.collections.r.g0(r17)).booleanValue() == false) goto L32;
    L9:
        r3 = false;
    L34:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.internal.AFc1vSDK
    public final boolean values() {
        return valueOf(new String[0]);
    }
}
