package com.applovin.impl;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {
    private static boolean a = true;
    private static final Object b = null;
    private static final Collection c = null;
    private static boolean d;
    private static a e;

    public static class a {
        private boolean a;
        private String b;
        private EnumC0125a c;

        /* JADX INFO: renamed from: com.applovin.impl.l0$a$a, reason: collision with other inner class name */
        public static final enum EnumC0125a extends Enum {
            public static final EnumC0125a b = null;
            public static final EnumC0125a c = null;
            public static final EnumC0125a d = null;
            private static final /* synthetic */ EnumC0125a[] f = null;
            private final String a;

            static {
                b = new EnumC0125a("NOT_SET", 0, "dnt_not_set");
                c = new EnumC0125a("ON", 1, "dnt_on");
                d = new EnumC0125a("OFF", 2, "dnt_off");
                f = a();
            }

            private EnumC0125a(String r1, int r2, String r3) {
                super(r1, r2);
                this.a = r3;
            }

            private static /* synthetic */ EnumC0125a[] a() {
                return new EnumC0125a[]{b, c, d};
            }

            public static EnumC0125a valueOf(String r1) {
                return (EnumC0125a) Enum.valueOf(EnumC0125a.class, r1);
            }

            public static EnumC0125a[] values() {
                return (EnumC0125a[]) f.clone();
            }

            public String b() {
                return this.a;
            }
        }

        public a() {
            this.b = "";
            this.c = EnumC0125a.b;
        }

        public String a() {
            return this.b;
        }

        public void a(EnumC0125a r1) {
            this.c = r1;
        }

        public void a(String r1) {
            this.b = r1;
        }

        public void a(boolean r1) {
            this.a = r1;
        }

        protected boolean a(Object r1) {
            return r1 instanceof a;
        }

        public EnumC0125a b() {
            return this.c;
        }

        public boolean c() {
            return this.a;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (r6.a(this) == true) goto L12;
            return false;
        L12:
            if (c() == r6.c()) goto L14;
            return false;
        L14:
            String r1 = a();
            String r3 = r6.a();
            if (r1 != null) goto L19;
            if (r3 != null) goto L20;
        L21:
            EnumC0125a r2 = b();
            EnumC0125a r7 = r6.b();
            if (r2 != null) goto L26;
            if (r7 != null) goto L27;
        L28:
            return true;
        L27:
            return false;
        L26:
            if (r2.equals(r7) == true) goto L28;
        L20:
            return false;
        L19:
            if (r1.equals(r3) == true) goto L21;
            goto L20
        }

        public int hashCode() {
            if (c() == false) goto L5;
            int r0 = 79;
        L6:
            String r1 = a();
            int r2 = (r0 + 59) * 59;
            int r3 = 43;
            if (r1 != null) goto L9;
            int r4 = 43;
        L10:
            int r5 = r2 + r4;
            EnumC0125a r6 = b();
            int r7 = r5 * 59;
            if (r6 == null) goto L15;
            r3 = r6.hashCode();
        L15:
            return r7 + r3;
        L9:
            r4 = r1.hashCode();
            goto L10
        L5:
            r0 = 97;
            goto L6
        }

        public String toString() {
            return "AdvertisingInfoCollector.AdvertisingIdInformation(adTrackingLimited=" + c() + ", advertisingId=" + a() + ", dntCode=" + b() + ")";
        }
    }

    static {
        b = new Object();
        c = new HashSet();
        d = false;
        e = null;
    }

    private static a a(Context r5) {
        zp.a();
        Object r0 = b;
        monitor-enter(r0);
    L38:
        th = move-exception;
        throw th;
    L5:
        if (d == false) goto L9;
        a r6 = e;     // Catch: Throwable -> L38
        monitor-exit(r0);     // Catch: Throwable -> L38
        return r6;
    L9:
        Collection r1 = c;     // Catch: Throwable -> L38
        boolean r2 = r1.isEmpty();     // Catch: Throwable -> L38
        CountDownLatch r3 = new CountDownLatch(1);     // Catch: Throwable -> L38
        r1.add(r3);     // Catch: Throwable -> L38
        monitor-exit(r0);     // Catch: Throwable -> L38
        if (r2 == false) goto L45;
        a r7 = c(r5);
        monitor-enter(r0);
        d = true;     // Catch: Throwable -> L20
        e = r7;     // Catch: Throwable -> L20
        HashSet r8 = new HashSet(r1);     // Catch: Throwable -> L20
        r1.clear();     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        Iterator r9 = r8.iterator();
    L18:
        if (r9.hasNext() == false) goto L45;
        ((CountDownLatch) r9.next()).countDown();
    L20:
        th = move-exception;
        throw th;
    L45:
    L28:
        e = move-exception;
        com.applovin.impl.sdk.t.c("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", e);
    L30:
        Object r10 = b;
        monitor-enter(r10);
        a r4 = e;     // Catch: Throwable -> L35
        monitor-exit(r10);     // Catch: Throwable -> L35
        return r4;
    L35:
        th = move-exception;
        throw th;
    L25:
        if (r3.await(60, TimeUnit.SECONDS) == true) goto L30;
        com.applovin.impl.sdk.t.h("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }: collection timeout");     // Catch: InterruptedException -> L28
        goto L30
    }

    public static boolean a() {
        return zp.a("com.google.android.gms.ads.identifier.AdvertisingIdClient");
    }

    public static a b(Context r0) {
        return a(r0);
    }

    private static a c(Context r1) {
        a r0 = collectGoogleAdvertisingInfo(r1);
        if (r0 != null) goto L5;
        r0 = collectFireOSAdvertisingInfo(r1);
    L5:
        if (r0 == null) goto L7;
        return r0;
    L7:
        return new a();
    }

    @Nullable
    private static a collectFireOSAdvertisingInfo(Context r4) {
        if (a == true) goto L21;
    L19:
        a = false;
        return null;
    L21:
        ContentResolver r5 = r4.getContentResolver();     // Catch: Throwable -> L14 Settings.SettingNotFoundException -> L16
        a r1 = new a();     // Catch: Throwable -> L14 Settings.SettingNotFoundException -> L16
        r1.a(StringUtils.emptyIfNull(Settings.Secure.getString(r5, "advertising_id")));     // Catch: Throwable -> L14 Settings.SettingNotFoundException -> L16
        if (Settings.Secure.getInt(r5, "limit_ad_tracking") == 0) goto L7;
        boolean r6 = true;
    L8:
        r1.a(r6);     // Catch: Throwable -> L14 Settings.SettingNotFoundException -> L16
        if (r6 == false) goto L11;
        a.EnumC0125a r7 = a.EnumC0125a.c;     // Catch: Throwable -> L14 Settings.SettingNotFoundException -> L16
    L12:
        r1.a(r7);     // Catch: Throwable -> L14 Settings.SettingNotFoundException -> L16
        return r1;
    L11:
        r7 = a.EnumC0125a.d;     // Catch: Throwable -> L14 Settings.SettingNotFoundException -> L16
        goto L12
    L7:
        r6 = false;
    L16:
        e = e;
        String r2 = "Unable to determine if Fire OS limited ad tracking is turned on";
    L18:
        com.applovin.impl.sdk.t.c("DataCollector", r2, e);
    L14:
        e = th;
        r2 = "Unable to collect Fire OS IDFA";
        goto L18
    }

    @Nullable
    private static a collectGoogleAdvertisingInfo(Context r5) {
        zp.a();
        if (a() == false) goto L15;
        a r0 = new a();     // Catch: Throwable -> L10
        AdvertisingIdClient.Info r3 = AdvertisingIdClient.getAdvertisingIdInfo(r5);     // Catch: Throwable -> L10
        boolean r4 = r3.isLimitAdTrackingEnabled();     // Catch: Throwable -> L10
        r0.a(r4);     // Catch: Throwable -> L10
        if (r4 == false) goto L7;
        a.EnumC0125a r6 = a.EnumC0125a.c;     // Catch: Throwable -> L10
    L8:
        r0.a(r6);     // Catch: Throwable -> L10
        r0.a(r3.getId());     // Catch: Throwable -> L10
        return r0;
    L7:
        r6 = a.EnumC0125a.d;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (AppLovinSdkUtils.isFireOS(r5) == true) goto L21;
        com.applovin.impl.sdk.t.c("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", th);
        return null;
    L21:
        return null;
    L15:
        if (AppLovinSdkUtils.isFireOS(r5) == true) goto L23;
        com.applovin.impl.sdk.t.h("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }");
        return null;
    L23:
        return null;
    }
}
