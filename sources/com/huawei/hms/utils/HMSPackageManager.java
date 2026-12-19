package com.huawei.hms.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.common.PackageConstants;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.log.HMSLog;
import com.yy.base.taskexecutor.hook.f;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class HMSPackageManager {
    public static HMSPackageManager l;
    public static final Object m = null;
    public static final Object n = null;
    public static final Object o = null;
    public final Context a;
    public final PackageManagerHelper b;
    public String c;
    public String d;
    public int e;
    public String f;
    public String g;
    public String h;
    public int i;
    public int j;
    public long k;

    public class a implements Runnable {
        public final /* synthetic */ HMSPackageManager a;

        public a(HMSPackageManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            HMSLog.i("HMSPackageManager", "enter asyncOnceCheckMDMState");
            Iterator<ResolveInfo> r1 = HMSPackageManager.a(this.a).getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), TJ.FLAG_FORCESSE3).iterator();
        L4:
            if (r1.hasNext() == false) goto L8;
            if ("com.huawei.hwid".equals(r1.next().serviceInfo.applicationInfo.packageName) == false) goto L4;
            HMSPackageManager.b(this.a);
            goto L4
        L8:
            HMSLog.i("HMSPackageManager", "quit asyncOnceCheckMDMState");
        }
    }

    public static class b implements Comparable<b> {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public Long f;

        public b(String r1, String r2, String r3, String r4, String r5, long r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = Long.valueOf(r6);
        }

        public static /* synthetic */ String b(b r0) {
            return r0.a;
        }

        public static /* synthetic */ String c(b r0) {
            return r0.b;
        }

        public static /* synthetic */ String d(b r0) {
            return r0.c;
        }

        public static /* synthetic */ String e(b r0) {
            return r0.d;
        }

        public static /* synthetic */ Long f(b r0) {
            return r0.f;
        }

        public int a(b r3) {
            if (TextUtils.equals(this.e, r3.e) == false) goto L7;
            return this.f.compareTo(r3.f);
        L7:
            return this.e.compareTo(r3.e);
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(b r1) {
            return a(r1);
        }
    }

    static {
        m = new Object();
        n = new Object();
        o = new Object();
    }

    public HMSPackageManager(Context r2) {
        this.a = r2;
        this.b = new PackageManagerHelper(r2);
    }

    public static /* synthetic */ Context a(HMSPackageManager r0) {
        return r0.a;
    }

    public static String a(int r2) {
        if (r2 != 1) goto L7;
        return "SPOOFED";
    L7:
        if (r2 != 2) goto L11;
        return "SUCCESS";
    L11:
        if (r2 != 3) goto L14;
        return "UNCHECKED";
    L14:
        HMSLog.e("HMSPackageManager", "invalid checkMDM state: " + r2);
        return "";
    }

    public static /* synthetic */ int b(HMSPackageManager r0) {
        return r0.c();
    }

    public static HMSPackageManager getInstance(Context r2) {
        Object r0 = m;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (l == null) goto L7;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return l;
    L7:
        if (r2.getApplicationContext() == null) goto L10;
        HMSPackageManager r1 = new HMSPackageManager(r2.getApplicationContext());     // Catch: Throwable -> L15
    L9:
        l = r1;     // Catch: Throwable -> L15
        l.j();     // Catch: Throwable -> L15
        l.a();     // Catch: Throwable -> L15
        goto L12
    L10:
        r1 = new HMSPackageManager(r2);     // Catch: Throwable -> L15
        goto L9
    }

    public final String a(Bundle r2, String r3) {
        if (r2.containsKey(r3) == true) goto L7;
        HMSLog.e("HMSPackageManager", "no " + r3 + " in metaData");
        return null;
    L7:
        return r2.getString(r3);
    }

    public final String a(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return null;
    L5:
        int r0 = r4.indexOf("priority=");
        if (r0 != (-1)) goto L9;
        HMSLog.e("HMSPackageManager", "get indexOfIdentifier -1");
        return null;
    L9:
        int r1 = r4.indexOf(",", r0);
        if (r1 != (-1)) goto L13;
        r1 = r4.length();
    L13:
        return r4.substring(r0, r1);
    }

    public final void a() {
        f.h(new f(new a(this), "Thread-asyncOnceCheckMDMState", "\u200bcom.huawei.hms.utils.HMSPackageManager", "com.huawei.hms.utils.HMSPackageManager#a"), "\u200bcom.huawei.hms.utils.HMSPackageManager").start();
    }

    public final boolean a(String r5, String r6, String r7) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
    L25:
        String r8 = "args is invalid";
    L10:
        HMSLog.e("HMSPackageManager", r8);
        return false;
    L5:
        if (TextUtils.isEmpty(r7) == true) goto L25;
        List<X509Certificate> r9 = com.huawei.hms.device.a.b(r7);
        if (r9.size() != 0) goto L13;
        r8 = "certChain is empty";
        goto L10
    L13:
        if (com.huawei.hms.device.a.a(com.huawei.hms.device.a.a(this.a), r9) == true) goto L15;
        r8 = "failed to verify cert chain";
        goto L10
    L15:
        X509Certificate r10 = r9.get(r9.size() - 1);
        if (com.huawei.hms.device.a.a(r10, "Huawei CBG HMS") == true) goto L19;
        r8 = "CN is invalid";
        goto L10
    L19:
        if (com.huawei.hms.device.a.b(r10, "Huawei CBG Cloud Security Signer") == true) goto L22;
        r8 = "OU is invalid";
        goto L10
    L22:
        if (com.huawei.hms.device.a.a(r10, r5, r6) == true) goto L24;
        r8 = "signature is invalid: " + r5;
        goto L10
    L24:
        return true;
    }

    public final void b(String r2) {
        String r3 = a(r2);
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        r3.substring(9);
    }

    public final boolean b() {
        String r0 = ReadApkFileUtil.getHmsPath(this.a);
        if (r0 != null) goto L8;
        String r1 = "hmsPath is null!";
    L5:
        HMSLog.i("HMSPackageManager", r1);
        return false;
    L8:
        if (ReadApkFileUtil.isCertFound(r0) == true) goto L11;
        r1 = "NO huawer.cer in HMS!";
        goto L5
    L11:
        if (ReadApkFileUtil.checkSignature() == true) goto L14;
        r1 = "checkSignature fail!";
        goto L5
    L14:
        if (ReadApkFileUtil.verifyApkHash(r0) == true) goto L16;
        r1 = "verifyApkHash fail!";
        goto L5
    L16:
        return true;
    }

    public final int c() {
        Object r0 = o;
        monitor-enter(r0);
        HMSLog.i("HMSPackageManager", "enter checkHmsIsSpoof");     // Catch: Throwable -> L26
        long r1 = this.b.getPackageFirstInstallTime("com.huawei.hwid");     // Catch: Throwable -> L26
        int r5 = 1;
        if (this.j != 3) goto L8;
    L11:
        boolean r2 = true;
    L12:
        if (r2 == true) goto L18;
        HMSLog.i("HMSPackageManager", "quit checkHmsIsSpoof cached state: " + a(this.j));     // Catch: Throwable -> L26
        int r3 = this.j;     // Catch: Throwable -> L26
        monitor-exit(r0);     // Catch: Throwable -> L26
        return r3;
    L18:
        if (b() == false) goto L20;
        r5 = 2;
    L20:
        this.j = r5;     // Catch: Throwable -> L26
        this.k = this.b.getPackageFirstInstallTime("com.huawei.hwid");     // Catch: Throwable -> L26
        HMSLog.i("HMSPackageManager", "quit checkHmsIsSpoof state: " + a(this.j));     // Catch: Throwable -> L26
        monitor-exit(r0);     // Catch: Throwable -> L26
        return this.j;
    L8:
        if (this.k != r1) goto L11;
        r2 = false;
    L26:
        th = move-exception;
        throw th;
    }

    public final void d() {
        Object r0 = n;
        monitor-enter(r0);
        this.f = null;     // Catch: Throwable -> L8
        this.g = null;     // Catch: Throwable -> L8
        this.h = null;     // Catch: Throwable -> L8
        this.i = 0;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void e() {
        Object r0 = n;
        monitor-enter(r0);
        this.c = null;     // Catch: Throwable -> L8
        this.d = null;     // Catch: Throwable -> L8
        this.e = 0;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final Pair<String, String> f() {
        List<ResolveInfo> r0 = this.a.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), TJ.FLAG_FORCESSE3);
        if (r0.size() != 0) goto L5;
        return null;
    L5:
        Iterator<ResolveInfo> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L24;
        ServiceInfo r2 = r1.next().serviceInfo;
        String r3 = r2.applicationInfo.packageName;
        Bundle r4 = r2.metaData;
        if (r4 != null) goto L14;
        StringBuilder r5 = new StringBuilder();
        r5.append("skip package ");
        r5.append(r3);
        String r6 = " for metadata is null";
    L11:
        r5.append(r6);
        String r7 = r5.toString();
    L12:
        HMSLog.e("HMSPackageManager", r7);
        goto L7
    L14:
        if (r4.containsKey("hms_app_signer") == true) goto L17;
        r5 = new StringBuilder();
        r5.append("skip package ");
        r5.append(r3);
        r6 = " for no signer";
        goto L11
    L17:
        if (r4.containsKey("hms_app_cert_chain") == true) goto L19;
        r5 = new StringBuilder();
        r5.append("skip package ");
        r5.append(r3);
        r6 = " for no cert chain";
        goto L11
    L19:
        String r8 = this.b.getPackageSignature(r3);
        if (a(r3 + ContainerUtils.FIELD_DELIMITER + r8, r4.getString("hms_app_signer"), r4.getString("hms_app_cert_chain")) == true) goto L23;
        r7 = "checkSigner failed";
        goto L12
    L23:
        return new Pair(r3, r8);
    L24:
        return null;
    }

    public final Pair<String, String> g() {
        Pair<String, String> r0 = f();
        if (r0 == null) goto L6;
        HMSLog.i("HMSPackageManager", "aidlService pkgName: " + ((String) r0.first));
        this.h = "com.huawei.hms.core.aidlservice";
        return r0;
    L6:
        ArrayList<b> r1 = h();
        if (r1 != null) goto L10;
        HMSLog.e("HMSPackageManager", "PackagePriorityInfo list is null");
        return null;
    L10:
        Iterator<b> r2 = r1.iterator();
    L12:
        if (r2.hasNext() == false) goto L17;
        b r3 = r2.next();
        String r4 = b.b(r3);
        String r5 = b.c(r3);
        String r6 = b.d(r3);
        String r7 = b.e(r3);
        String r8 = this.b.getPackageSignature(r4);
        if (a(r4 + ContainerUtils.FIELD_DELIMITER + r8 + ContainerUtils.FIELD_DELIMITER + r5, r6, r7) == false) goto L12;
        HMSLog.i("HMSPackageManager", "result: " + r4 + ", " + r5 + ", " + b.f(r3));
        this.h = PackageConstants.GENERAL_SERVICES_ACTION;
        b(r5);
        return new Pair(r4, r8);
    L17:
        return null;
    }

    public String getHMSFingerprint() {
        String r0 = this.d;
        if (r0 != null) goto L6;
        return "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05";
    L6:
        return r0;
    }

    public String getHMSPackageName() {
        HMSLog.i("HMSPackageManager", "Enter getHMSPackageName");
        refresh();
        String r1 = this.c;
        if (r1 == null) goto L10;
        PackageManagerHelper.PackageStates r2 = this.b.getPackageStates(r1);
        if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(r2) == false) goto L7;
        HMSLog.i("HMSPackageManager", "The package name is not installed and needs to be refreshed again");
        i();
    L7:
        String r0 = this.c;
        if (r0 == null) goto L10;
        return r0;
    L10:
        PackageManagerHelper.PackageStates r3 = this.b.getPackageStates("com.huawei.hwid");
        if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(r3) == true) goto L13;
        "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05".equalsIgnoreCase(this.b.getPackageSignature("com.huawei.hwid"));
    L13:
        return "com.huawei.hwid";
    }

    public String getHMSPackageNameForMultiService() {
        HMSLog.i("HMSPackageManager", "Enter getHMSPackageNameForMultiService");
        refreshForMultiService();
        String r1 = this.f;
        if (r1 == null) goto L10;
        PackageManagerHelper.PackageStates r2 = this.b.getPackageStates(r1);
        if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(r2) == false) goto L7;
        HMSLog.i("HMSPackageManager", "The package name is not installed and needs to be refreshed again");
        j();
    L7:
        String r0 = this.f;
        if (r0 == null) goto L12;
        return r0;
    L12:
        return "com.huawei.hwid";
    L10:
        return "com.huawei.hwid";
    }

    public PackageManagerHelper.PackageStates getHMSPackageStates() {
        Object r0 = m;
        monitor-enter(r0);
        refresh();     // Catch: Throwable -> L30
        PackageManagerHelper.PackageStates r1 = this.b.getPackageStates(this.c);     // Catch: Throwable -> L30
        PackageManagerHelper.PackageStates r2 = PackageManagerHelper.PackageStates.NOT_INSTALLED;     // Catch: Throwable -> L30
        if (r1 != r2) goto L10;
        e();     // Catch: Throwable -> L30
        monitor-exit(r0);     // Catch: Throwable -> L30
        return r2;
    L10:
        boolean r4 = false;
        if ("com.huawei.hwid".equals(this.c) == true) goto L13;
    L15:
        boolean r3 = false;
    L16:
        if (r3 == false) goto L21;
        PackageManagerHelper.PackageStates r5 = PackageManagerHelper.PackageStates.SPOOF;     // Catch: Throwable -> L30
        monitor-exit(r0);     // Catch: Throwable -> L30
        return r5;
    L21:
        if (r1 == PackageManagerHelper.PackageStates.ENABLED) goto L23;
    L25:
        if (r4 == false) goto L28;
        monitor-exit(r0);     // Catch: Throwable -> L30
        return r2;
    L28:
        monitor-exit(r0);     // Catch: Throwable -> L30
        return r1;
    L23:
        if (this.d.equals(this.b.getPackageSignature(this.c)) == true) goto L25;
        r4 = true;
        goto L25
    L13:
        if (c() != 1) goto L15;
        r3 = true;
    L30:
        th = move-exception;
        throw th;
    }

    public PackageManagerHelper.PackageStates getHMSPackageStatesForMultiService() {
        Object r0 = m;
        monitor-enter(r0);
        refreshForMultiService();     // Catch: Throwable -> L30
        PackageManagerHelper.PackageStates r1 = this.b.getPackageStates(this.f);     // Catch: Throwable -> L30
        PackageManagerHelper.PackageStates r2 = PackageManagerHelper.PackageStates.NOT_INSTALLED;     // Catch: Throwable -> L30
        if (r1 != r2) goto L10;
        d();     // Catch: Throwable -> L30
        monitor-exit(r0);     // Catch: Throwable -> L30
        return r2;
    L10:
        boolean r4 = false;
        if ("com.huawei.hwid".equals(this.f) == true) goto L13;
    L15:
        boolean r3 = false;
    L16:
        if (r3 == false) goto L21;
        PackageManagerHelper.PackageStates r5 = PackageManagerHelper.PackageStates.SPOOF;     // Catch: Throwable -> L30
        monitor-exit(r0);     // Catch: Throwable -> L30
        return r5;
    L21:
        if (r1 == PackageManagerHelper.PackageStates.ENABLED) goto L23;
    L25:
        if (r4 == false) goto L28;
        monitor-exit(r0);     // Catch: Throwable -> L30
        return r2;
    L28:
        monitor-exit(r0);     // Catch: Throwable -> L30
        return r1;
    L23:
        if (this.g.equals(this.b.getPackageSignature(this.f)) == true) goto L25;
        r4 = true;
        goto L25
    L13:
        if (c() != 1) goto L15;
        r3 = true;
    L30:
        th = move-exception;
        throw th;
    }

    public int getHmsMultiServiceVersion() {
        return this.b.getPackageVersionCode(getHMSPackageNameForMultiService());
    }

    public int getHmsVersionCode() {
        return this.b.getPackageVersionCode(getHMSPackageName());
    }

    public String getInnerServiceAction() {
        return PackageConstants.INTERNAL_SERVICES_ACTION;
    }

    public String getServiceAction() {
        if (TextUtils.isEmpty(this.h) == false) goto L5;
        return "com.huawei.hms.core.aidlservice";
    L5:
        return this.h;
    }

    public final ArrayList<b> h() {
        List<ResolveInfo> r0 = this.a.getPackageManager().queryIntentServices(new Intent(PackageConstants.GENERAL_SERVICES_ACTION), TJ.FLAG_FORCESSE3);
        if (r0 != null) goto L5;
    L26:
        HMSLog.e("HMSPackageManager", "resolveInfoList is null or empty");
        return null;
    L5:
        if (r0.isEmpty() == true) goto L26;
        ArrayList<b> r2 = new ArrayList();
        Iterator<ResolveInfo> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L24;
        ResolveInfo r3 = r1.next();
        String r6 = r3.serviceInfo.applicationInfo.packageName;
        long r11 = this.b.getPackageFirstInstallTime(r6);
        Bundle r4 = r3.serviceInfo.metaData;
        if (r4 == null) goto L12;
        String r7 = a(r4, "hms_app_checker_config");
        String r10 = a(r7);
        if (TextUtils.isEmpty(r10) == true) goto L15;
        String r8 = a(r4, "hms_app_signer_v2");
        if (TextUtils.isEmpty(r8) == true) goto L19;
        String r9 = a(r4, "hms_app_cert_chain");
        if (TextUtils.isEmpty(r9) == true) goto L22;
        HMSLog.i("HMSPackageManager", "add: " + r6 + ", " + r7 + ", " + r11);
        r2.add(new b(r6, r7, r8, r9, r10, r11));
        goto L9
    L22:
        String r5 = "get certChain fail.";
    L16:
        HMSLog.i("HMSPackageManager", r5);
        goto L9
    L19:
        r5 = "get signerV2 fail.";
        goto L16
    L15:
        r5 = "get priority fail. hmsCheckerCfg: " + r7;
        goto L16
    L12:
        HMSLog.e("HMSPackageManager", "package " + r6 + " get metaData is null");
        goto L9
    L24:
        Collections.sort(r2);
        return r2;
    }

    public boolean hmsVerHigherThan(int r4) {
        if (this.e < r4) goto L5;
        return true;
    L5:
        if (k() == false) goto L12;
        int r0 = this.b.getPackageVersionCode(getHMSPackageName());
        this.e = r0;
        if (r0 >= r4) goto L13;
        return false;
    L13:
        return true;
    L12:
        return true;
    }

    public final void i() {
        Object r0 = n;
        monitor-enter(r0);
        Pair<String, String> r1 = f();     // Catch: Throwable -> L14
        if (r1 != null) goto L9;
        HMSLog.e("HMSPackageManager", "<initHmsPackageInfo> Failed to find HMS apk");     // Catch: Throwable -> L14
        e();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L9:
        this.c = (String) r1.first;     // Catch: Throwable -> L14
        this.d = (String) r1.second;     // Catch: Throwable -> L14
        this.e = this.b.getPackageVersionCode(getHMSPackageName());     // Catch: Throwable -> L14
        HMSLog.i("HMSPackageManager", "<initHmsPackageInfo> Succeed to find HMS apk: " + this.c + " version: " + this.e);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public boolean isApkNeedUpdate(int r4) {
        int r0 = getHmsVersionCode();
        HMSLog.i("HMSPackageManager", "current versionCode:" + r0 + ", target version requirements: " + r4);
        if (r0 >= r4) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isApkUpdateNecessary(int r4) {
        int r0 = getHmsVersionCode();
        HMSLog.i("HMSPackageManager", "current versionCode:" + r0 + ", minimum version requirements: " + r4);
        if (k() == false) goto L6;
        if (r0 >= r4) goto L6;
        return true;
    L6:
        return false;
    }

    public final void j() {
        Object r0 = n;
        monitor-enter(r0);
        Pair<String, String> r1 = g();     // Catch: Throwable -> L14
        if (r1 != null) goto L9;
        HMSLog.e("HMSPackageManager", "<initHmsPackageInfoForMultiService> Failed to find HMS apk");     // Catch: Throwable -> L14
        d();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L9:
        this.f = (String) r1.first;     // Catch: Throwable -> L14
        this.g = (String) r1.second;     // Catch: Throwable -> L14
        this.i = this.b.getPackageVersionCode(getHMSPackageNameForMultiService());     // Catch: Throwable -> L14
        HMSLog.i("HMSPackageManager", "<initHmsPackageInfoForMultiService> Succeed to find HMS apk: " + this.f + " version: " + this.i);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public final boolean k() {
        PackageManager r1 = this.a.getPackageManager();
        if (r1 != null) goto L30;
        HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to get 'PackageManager' instance.");
        return true;
    L30:
    L28:
        HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.");
    L29:
        return true;
    L26:
        e = move-exception;
        HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.", e);
        goto L29
    L7:
        if (TextUtils.isEmpty(this.h) == false) goto L9;
    L14:
        ApplicationInfo r2 = r1.getPackageInfo(getHMSPackageName(), TJ.FLAG_FORCESSE3).applicationInfo;     // Catch: RuntimeException -> L26 PackageManager.NameNotFoundException -> L28
        if (r2 == null) goto L29;
        Bundle r3 = r2.metaData;     // Catch: RuntimeException -> L26 PackageManager.NameNotFoundException -> L28
        if (r3 == null) goto L29;
        if (r3.containsKey("com.huawei.hms.kit.api_level:hmscore") == false) goto L29;
        if (getHmsVersionCode() < 50000000) goto L23;
    L24:
        HMSLog.i("HMSPackageManager", "MinApkVersion is disabled.");     // Catch: RuntimeException -> L26 PackageManager.NameNotFoundException -> L28
        return false;
    L23:
        if (getHmsVersionCode() > 19999999) goto L29;
    L9:
        if (this.h.equals(PackageConstants.GENERAL_SERVICES_ACTION) == false) goto L11;
    L12:
        HMSLog.i("HMSPackageManager", "action = " + this.h + " exist");     // Catch: RuntimeException -> L26 PackageManager.NameNotFoundException -> L28
        return false;
    L11:
        if (this.h.equals(PackageConstants.INTERNAL_SERVICES_ACTION) == false) goto L14;
        goto L12
    }

    public void refresh() {
        if (TextUtils.isEmpty(this.c) == false) goto L5;
    L6:
        i();
        return;
    L5:
        if (TextUtils.isEmpty(this.d) == true) goto L6;
    }

    public void refreshForMultiService() {
        if (TextUtils.isEmpty(this.f) == false) goto L5;
    L6:
        j();
        return;
    L5:
        if (TextUtils.isEmpty(this.g) == true) goto L6;
    }

    public void resetMultiServiceState() {
        d();
    }
}
