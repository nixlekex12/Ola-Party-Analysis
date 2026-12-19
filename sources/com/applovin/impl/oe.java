package com.applovin.impl;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class oe extends zb implements AppLovinCommunicatorSubscriber, x0.a {
    private List A;
    private List B;
    private List C;
    private List D;
    private com.applovin.impl.sdk.k f;
    private List g;
    private List h;
    private List i;
    private String j;
    private String k;
    private String l;
    private Boolean m;
    private boolean n;
    private final StringBuilder o;
    private final AtomicBoolean p;
    private boolean q;
    private List r;
    private List s;
    private List t;
    private List u;
    private List v;
    private List w;
    private List x;
    private List y;
    private List z;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[x0.b.values().length];
            a = r0;
            r0[x0.b.a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[x0.b.b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[x0.b.c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[x0.b.d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public static final enum b extends Enum {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        public static final b f = null;
        private static final /* synthetic */ b[] g = null;

        static {
            a = new b("AD_UNITS", 0);
            b = new b("SELECT_LIVE_NETWORKS", 1);
            c = new b("SELECT_TEST_MODE_NETWORKS", 2);
            d = new b("INITIALIZATION_AD_UNITS", 3);
            f = new b("COUNT", 4);
            g = a();
        }

        private b(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c, d, f};
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) g.clone();
        }
    }

    private static final enum c extends Enum {
        public static final c a = null;
        public static final c b = null;
        public static final c c = null;
        private static final /* synthetic */ c[] d = null;

        static {
            a = new c("SUCCESS", 0);
            b = new c("WARNING", 1);
            c = new c("ERROR", 2);
            d = a();
        }

        private c(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ c[] a() {
            return new c[]{a, b, c};
        }

        public static c valueOf(String r1) {
            return (c) Enum.valueOf(c.class, r1);
        }

        public static c[] values() {
            return (c[]) d.clone();
        }
    }

    public static final enum d extends Enum {
        public static final d a = null;
        public static final d b = null;
        public static final d c = null;
        public static final d d = null;
        public static final d f = null;
        public static final d g = null;
        public static final d h = null;
        public static final d i = null;
        private static final /* synthetic */ d[] j = null;

        static {
            a = new d("SDK_VERSION", 0);
            b = new d("PLUGIN_VERSION", 1);
            c = new d("AD_REVIEW_VERSION", 2);
            d = new d("CONSENT_FLOW", 3);
            f = new d("GOOGLE_UMP_SDK", 4);
            g = new d("PRIVACY_POLICY_URL", 5);
            h = new d("TERMS_OF_SERVICE_URL", 6);
            i = new d("APP_ADS_TXT", 7);
            j = a();
        }

        private d(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ d[] a() {
            return new d[]{a, b, c, d, f, g, h, i};
        }

        public static d valueOf(String r1) {
            return (d) Enum.valueOf(d.class, r1);
        }

        public static d[] values() {
            return (d[]) j.clone();
        }
    }

    public static final enum e extends Enum {
        public static final e a = null;
        public static final e b = null;
        public static final e c = null;
        public static final e d = null;
        public static final e f = null;
        private static final /* synthetic */ e[] g = null;

        static {
            a = new e("CMP", 0);
            b = new e("NETWORK_CONSENT_STATUSES", 1);
            c = new e("IS_AGE_RESTRICTED_USER", 2);
            d = new e("DO_NOT_SELL", 3);
            f = new e("COUNT", 4);
            g = a();
        }

        private e(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ e[] a() {
            return new e[]{a, b, c, d, f};
        }

        public static e valueOf(String r1) {
            return (e) Enum.valueOf(e.class, r1);
        }

        public static e[] values() {
            return (e[]) g.clone();
        }
    }

    public static final enum f extends Enum {
        public static final f a = null;
        public static final f b = null;
        public static final f c = null;
        public static final f d = null;
        public static final f f = null;
        public static final f g = null;
        public static final f h = null;
        public static final f i = null;
        private static final /* synthetic */ f[] j = null;

        static {
            a = new f("APP_INFO", 0);
            b = new f("MAX", 1);
            c = new f("PRIVACY", 2);
            d = new f("ADS", 3);
            f = new f("INCOMPLETE_NETWORKS", 4);
            g = new f("COMPLETED_NETWORKS", 5);
            h = new f("MISSING_NETWORKS", 6);
            i = new f("COUNT", 7);
            j = a();
        }

        private f(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ f[] a() {
            return new f[]{a, b, c, d, f, g, h, i};
        }

        public static f valueOf(String r1) {
            return (f) Enum.valueOf(f.class, r1);
        }

        public static f[] values() {
            return (f[]) j.clone();
        }
    }

    public oe(Context r2) {
        super(r2);
        this.o = new StringBuilder("");
        this.p = new AtomicBoolean();
        this.q = false;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.t = new ArrayList();
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.D = new ArrayList();
    }

    private c a(x0.b r2) {
        int r3 = a.a[r2.ordinal()];
        if (r3 == 1) goto L15;
        if (r3 == 2) goto L15;
        if (r3 == 3) goto L15;
        if (r3 == 4) goto L13;
        return c.c;
    L13:
        return c.b;
    L15:
        return c.c;
    }

    private yb a(String r4) {
        yb.b r0 = yb.a();
        if (this.f.n0().c() == true) goto L5;
        r0.a(this.a);
    L5:
        StringBuilder r1 = new StringBuilder();
        if (StringUtils.isValidString(r4) == false) goto L8;
        String r2 = "";
    L9:
        r1.append(r2);
        r1.append("Live Network");
        yb.b r3 = r0.d(r1.toString());
        if (this.f.n0().c() == false) goto L13;
        r4 = "Enable";
    L13:
        return r3.c(r4).c(-16776961).a("Ad loads are not supported while Test Mode is enabled. Please restart the app and make sure your GAID has not been enabled for test mode and that you are not on an emulator.").a(true).a();
    L8:
        r2 = "Select ";
        goto L9
    }

    private yb a(String r4, c r5) {
        if (r5 != c.a) goto L7;
        int r6 = R.drawable.applovin_ic_check_mark_bordered;
        int r0 = R.color.applovin_sdk_checkmarkColor;
    L5:
        int r1 = r3.a(r0, this.a);
        return yb.a().d("app-ads.txt").a(r6).b(r1).b("app-ads.txt").a(r4).a(true).a();
    L7:
        if (r5 != c.b) goto L9;
        r6 = R.drawable.applovin_ic_warning;
        r0 = R.color.applovin_sdk_warningColor;
        goto L5
    L9:
        r6 = R.drawable.applovin_ic_x_mark;
        r0 = R.color.applovin_sdk_xmarkColor;
        goto L5
    }

    private yb a(boolean r4) {
        yb.b r0 = yb.a().d("Java 8");
        if (r4 == false) goto L5;
        int r1 = R.drawable.applovin_ic_check_mark_bordered;
    L6:
        yb.b r2 = r0.a(r1);
        if (r4 == false) goto L9;
        int r3 = R.color.applovin_sdk_checkmarkColor;
    L11:
        return r2.b(r3.a(r3, this.a)).b("Upgrade to Java 8").a("For optimal performance, please enable Java 8 support. This will be required in a future SDK release. See: https://developers.applovin.com/en/android/overview/integration").a(!r4).a();
    L9:
        r3 = R.color.applovin_sdk_xmarkColor;
        goto L11
    L5:
        r1 = R.drawable.applovin_ic_x_mark;
        goto L6
    }

    private String a(x0.b r4, String r5, String r6) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        r5 = "app-ads.txt URL";
    L5:
        int r7 = a.a[r4.ordinal()];
        if (r7 != 1) goto L8;
        return "Could not retrieve developer website from the Play Store for this package name. Check back once this app has been published on the Play Store.";
    L8:
        if (r7 != 2) goto L10;
        StringBuilder r8 = new StringBuilder();
        r8.append("Unable to find app-ads.txt file or parse entries of the file at ");
        r8.append(r5);
        String r9 = ".\n\n";
    L16:
        r8.append(r9);
        r8.append("For more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt");
        return r8.toString();
    L10:
        if (r7 != 3) goto L12;
        r8 = new StringBuilder();
        r8.append("Text file at ");
        r8.append(r5);
        r8.append(" is missing the required AppLovin line:\n\n");
        r8.append(r6);
        r9 = "\n\n";
        goto L16
    L12:
        if (r7 == 4) goto L15;
        return "";
    L15:
        r8 = new StringBuilder();
        r8.append("Text file at ");
        r8.append(r5);
        r9 = " is missing some of the suggested lines.\n\n";
        goto L16
    }

    private String a(List r3, boolean r4) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.isEmpty() == true) goto L41;
        if (r4 == false) goto L21;
        Iterator r5 = this.u.iterator();
    L9:
        if (r5.hasNext() == false) goto L14;
        ec r0 = (ec) r5.next();
        if (r3.equals(r0.b()) == false) goto L9;
        return r0.a();
    L14:
        Iterator r6 = this.v.iterator();
    L16:
        if (r6.hasNext() == false) goto L29;
        ec r1 = (ec) r6.next();
        if (r3.equals(r1.b()) == false) goto L16;
        return r1.a();
    L29:
        return lt.a(",", r3);
    L21:
        Iterator r7 = this.w.iterator();
    L23:
        if (r7.hasNext() == false) goto L29;
        fe r2 = (fe) r7.next();
        if (r3.equals(Collections.singletonList(r2.m())) == false) goto L23;
        return r2.g();
    L41:
        return null;
    }

    private List a(String r5, String r6) {
        ArrayList r0 = new ArrayList(3);
        r0.add(yb.a().d("View Ad Units (" + this.g.size() + ")").a(this.a).a(true).a());
        r0.add(a(r5));
        r0.add(b(r6));
        if (this.h.isEmpty() == true) goto L5;
        r0.add(yb.a().d("Selective Init Ad Units (" + this.h.size() + ")").a(this.a).a(true).a());
    L5:
        r0.add(yb.a().d("Test Mode Enabled").c(String.valueOf(this.f.n0().c())).a());
        return r0;
    }

    private List a(List r5) {
        ArrayList r0 = new ArrayList(r5.size());
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r0.add(new xf((fe) r6.next(), this.a));
        goto L4
    L6:
        return r0;
    }

    private void a(yb.b r2, String r3) {
        r2.b("MAX Ad Review").a(r3).a(R.drawable.applovin_ic_x_mark).b(r3.a(R.color.applovin_sdk_xmarkColor, this.a)).a(true);
    }

    private void a(StringBuilder r5, String r6) {
        String r0 = r5.toString();
        if ((r0.length() + r6.length()) < ((Integer) this.f.a(oj.x)).intValue()) goto L5;
        com.applovin.impl.sdk.t.g("MediationDebuggerListAdapter", r0);
        this.o.append(r0);
        r5.setLength(1);
    L5:
        r5.append(r6);
    }

    private yb b(String r4) {
        yb.b r0 = yb.a();
        if (this.f.n0().c() == false) goto L5;
        r0.a(this.a);
    L5:
        StringBuilder r1 = new StringBuilder();
        if (StringUtils.isValidString(r4) == false) goto L8;
        String r2 = "";
    L9:
        r1.append(r2);
        r1.append("Test Mode Network");
        yb.b r3 = r0.d(r1.toString());
        if (this.f.n0().c() == true) goto L13;
        r4 = "Enable";
    L13:
        return r3.c(r4).c(-16776961).a("Please re-launch the app to enable test mode. This will allow the selection of test mode networks.").a(true).a();
    L8:
        r2 = "Select ";
        goto L9
    }

    private yb b(String r2, String r3) {
        yb.b r4 = yb.a().d(r2);
        if (StringUtils.isValidString(r3) == false) goto L5;
        r4.c(r3);
    L7:
        return r4.a();
    L5:
        r4.a(R.drawable.applovin_ic_x_mark);
        r4.b(r3.a(R.color.applovin_sdk_xmarkColor, this.a));
        goto L7
    }

    private void b(List r6) {
        HashSet r0 = new HashSet();
        HashSet r1 = new HashSet();
        Iterator r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L13;
        a0 r2 = ((z) r7.next()).f();
        Iterator r3 = r2.a().iterator();
    L7:
        if (r3.hasNext() == false) goto L9;
        r0.add(((kr) r3.next()).b());
        goto L7
    L9:
        Iterator r4 = r2.e().iterator();
    L11:
        if (r4.hasNext() == false) goto L4;
        r1.add(((kr) r4.next()).b());
        goto L11
    L13:
        this.u = new ArrayList(r0);
        this.v = new ArrayList(r1);
        Collections.sort(this.u);
        Collections.sort(this.v);
    }

    private void c(List r4) {
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L21;
        fe r0 = (fe) r5.next();
        if (r0.E() == true) goto L4;
        if (r0.q() == fe.a.c) goto L19;
        if (r0.q() == fe.a.d) goto L19;
        if (r0.q() == fe.a.f) goto L15;
        if (r0.q() != fe.a.b) goto L4;
        List r1 = this.t;
    L20:
        r1.add(r0);
        goto L4
    L15:
        r1 = this.s;
    L19:
        r1 = this.r;
        goto L20
    }

    private void d(List r4) {
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        fe r0 = (fe) r5.next();
        if (r0.x() != fe.b.i) goto L4;
        this.w.add(r0);
        goto L4
    }

    private List f() {
        boolean r0 = this.f.n0().c();
        List r1 = this.f.n0().b();
        if (r0 == false) goto L7;
        return a(null, a(r1, false));
    L7:
        return a(a(r1, true), null);
    }

    private List i() {
        ArrayList r0 = new ArrayList(7);
        String r1 = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0).versionName;     // Catch: Throwable -> L5
    L6:
        r0.add(yb.a().d("Package Name").c(this.a.getPackageName()).a());
        yb.b r2 = yb.a().d("App Version");
        String r4 = "None";
        if (StringUtils.isValidString(r1) == true) goto L10;
        r1 = "None";
    L10:
        r0.add(r2.c(r1).a());
        r0.add(yb.a().d("OS").c(zp.d()).a());
        yb.b r3 = yb.a().d("Account");
        if (StringUtils.isValidString(this.l) == false) goto L13;
        String r5 = this.l;
    L14:
        r0.add(r3.c(r5).a());
        yb.b r6 = yb.a().d("Mediation Provider");
        if (StringUtils.isValidString(this.f.Q()) == false) goto L17;
        r4 = this.f.Q();
    L17:
        r0.add(r6.c(r4).a());
        r0.add(yb.a().d("OM SDK Version").c(this.f.Y().c()).a());
        r0.add(a(com.applovin.impl.sdk.k.B0()));
        if (this.m == null) goto L20;
        r0.add(yb.a().d("Google Families Policy").c(String.valueOf(this.m)).a());
    L20:
        return r0;
    L13:
        r5 = "None";
    L5:
        r1 = null;
        goto L6
    }

    private yb k() {
        String r0 = this.f.m0().d();
        boolean r1 = StringUtils.isValidString(r0);
        boolean r2 = StringUtils.isValidString(this.f.m0().k());
        yb.b r3 = yb.a(yb.c.f).d("CMP (Consent Management Platform)");
        if (r1 == true) goto L8;
        if (r2 == false) goto L7;
        r0 = ChangedBindAccount.PayPlatform.UNKNOWN;
        goto L8
    L7:
        r0 = "None";
    L8:
        yb.b r4 = r3.c(r0);
        if (this.n == false) goto L26;
        boolean r5 = true;
        r4.a(true);
        if (r2 == false) goto L13;
        r4.a(this.a);
        goto L26
    L13:
        r4.b("TC Data Not Found");
        r4.a("By January 16, 2024, if you use Google AdMob or Google Ad Manager, you must also use a Google-certified CMP. Test your app in EEA and UK regions to ensure that this warning doesn't appear in those regions.\n\nFor more details, see:\nhttps://support.google.com/admob/answer/13554116");
        if (this.f.q().getConsentFlowUserGeography() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR) goto L17;
        r5 = false;
    L17:
        if (r5 == false) goto L19;
        int r6 = R.drawable.applovin_ic_x_mark;
    L20:
        r4.a(r6);
        if (r5 == false) goto L23;
        int r7 = R.color.applovin_sdk_xmarkColor;
    L24:
        r4.b(r3.a(r7, this.a));
        goto L26
    L23:
        r7 = R.color.applovin_sdk_warningColor;
        goto L24
    L19:
        r6 = R.drawable.applovin_ic_warning;
    L26:
        return r4.a();
    }

    private yb l() {
        if (this.f.t().e() != g4.a.c) goto L7;
        yb.b r0 = yb.a().d("MAX Terms and Privacy Policy Flow").a(this.a);
    L6:
        return r0.a(true).a();
    L7:
        r0 = yb.a().d("MAX Terms Flow").a(R.drawable.applovin_ic_x_mark).b(r3.a(R.color.applovin_sdk_xmarkColor, this.a)).b("MAX Terms Flow").a("MAX Terms Flow is deprecated and will be removed in a future SDK version.\n\nFor more details, see:\nhttps://developers.applovin.com/en/android/overview/terms-and-privacy-policy-flow");
        goto L6
    }

    private yb m() {
        boolean r0 = this.f.n().hasSupportedCmp();
        yb.b r1 = yb.a().d("Google UMP SDK");
        if (r0 == false) goto L5;
        int r3 = R.drawable.applovin_ic_check_mark_bordered;
    L6:
        yb.b r2 = r1.a(r3);
        if (r0 == false) goto L9;
        int r4 = R.color.applovin_sdk_checkmarkColor;
    L11:
        return r2.b(r3.a(r4, this.a)).b("Google UMP SDK").a("In order to use MAX Terms and Privacy Policy Flow, you must add the Google User Messaging Platform SDK as a dependency.\n\nFor more details, see:\nhttps://developers.applovin.com/en/android/overview/terms-and-privacy-policy-flow").a(!r0).a();
    L9:
        r4 = R.color.applovin_sdk_xmarkColor;
        goto L11
    L5:
        r3 = R.drawable.applovin_ic_x_mark;
        goto L6
    }

    private List p() {
        ArrayList r0 = new ArrayList(7);
        r0.add(yb.a().d("SDK Version").c(AppLovinSdk.VERSION).a());
        String r1 = (String) this.f.a(oj.U3);
        yb.b r2 = yb.a().d("Plugin Version");
        String r4 = "None";
        if (StringUtils.isValidString(r1) == true) goto L6;
        r1 = "None";
    L6:
        r0.add(r2.c(r1).a());
        yb.b r3 = yb.a().d("Ad Review Version");
        String r5 = v.b();
        if (StringUtils.isValidString(r5) == false) goto L19;
        String r6 = v.a();
        if (StringUtils.isValidString(r6) == true) goto L11;
    L18:
        r3.c(r5);
    L21:
        r0.add(r3.a());
        if (this.f.E0() == false) goto L30;
        Map r7 = zp.a(this.f.g0());
        if (r7 == null) goto L30;
        String r8 = (String) r7.get("UnityVersion");
        if (StringUtils.isValidString(r8) == false) goto L28;
        r4 = r8;
    L28:
        r0.add(b("Unity Version", r4));
    L30:
        if (this.f.t().k() == false) goto L36;
        r0.add(l());
        if (this.f.t().e() != g4.a.c) goto L34;
        yb r9 = m();
    L35:
        r0.add(r9);
        goto L36
    L34:
        r0.add(r());
        r9 = u();
    L36:
        return r0;
    L11:
        if (r6.equals(this.f.d0()) == true) goto L18;
        StringBuilder r10 = new StringBuilder("MAX Ad Review integrated with wrong SDK key. Please check that your ");
        if (this.f.E0() == false) goto L16;
        String r11 = "SDK key is downloaded";
    L17:
        r10.append(r11);
        r10.append(" from the correct account.");
        String r12 = r10.toString();
    L20:
        a(r3, r12);
        goto L21
    L16:
        r11 = "Gradle plugin snippet is integrated";
        goto L17
    L19:
        r12 = "Integrating MAX Ad review is OPTIONAL. This feature gives developers unprecedented transparency into the creatives the users see in their apps.";
        goto L20
    }

    private yb q() {
        return yb.a().d("Network Consent Statuses").a(this.a).a(true).a();
    }

    private yb r() {
        if (this.f.t().h() == null) goto L5;
        boolean r0 = true;
    L6:
        yb.b r2 = yb.a().d("Privacy Policy URL");
        if (r0 == false) goto L9;
        int r3 = R.drawable.applovin_ic_check_mark_bordered;
    L10:
        yb.b r4 = r2.a(r3);
        if (r0 == false) goto L13;
        int r1 = R.color.applovin_sdk_checkmarkColor;
    L15:
        return r4.b(r3.a(r1, this.a)).a(true).a();
    L13:
        r1 = R.color.applovin_sdk_xmarkColor;
        goto L15
    L9:
        r3 = R.drawable.applovin_ic_x_mark;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    private List s() {
        ArrayList r0 = new ArrayList(e.f.ordinal());
        r0.add(k());
        if (StringUtils.isValidString(this.f.m0().k()) == false) goto L5;
        yb r1 = q();
    L6:
        r0.add(r1);
        r0.add(new uh(y3.c(), true, this.a));
        r0.add(new uh(y3.a(), true, this.a));
        return r0;
    L5:
        r1 = new uh(y3.b(), false, this.a);
        goto L6
    }

    private yb u() {
        yb.b r0 = yb.a().d("Terms of Service URL");
        if (this.f.t().i() == null) goto L5;
        r0.a(R.drawable.applovin_ic_check_mark_bordered);
        r0.b(r3.a(R.color.applovin_sdk_checkmarkColor, this.a));
        boolean r1 = true;
    L6:
        r0.a(r1);
        return r0.a();
    L5:
        r0.c("None");
        r1 = false;
        goto L6
    }

    private void y() {
        StringBuilder r0 = new StringBuilder("\n========== MEDIATION DEBUGGER ==========");
        r0.append("\n========== APP INFO ==========");
        r0.append("\nDev Build - " + zp.c(this.f));
        StringBuilder r1 = new StringBuilder();
        r1.append("\nTest Mode - ");
        if (this.f.n0().c() == false) goto L5;
        String r2 = "enabled";
    L6:
        r1.append(r2);
        r0.append(r1.toString());
        if (this.f.y() == null) goto L9;
        StringBuilder r3 = new StringBuilder();
        r3.append("\nTarget SDK - ");
        r3.append(this.f.z().g().g());
    L10:
        r0.append(r3.toString());
        r0.append("\n========== MAX ==========");
        String r4 = AppLovinSdk.VERSION;
        String r5 = (String) this.f.a(oj.U3);
        String r6 = v.b();
        r0.append("\nSDK Version - " + r4);
        StringBuilder r7 = new StringBuilder();
        r7.append("\nPlugin Version - ");
        String r8 = "None";
        if (StringUtils.isValidString(r5) == true) goto L14;
        r5 = "None";
    L14:
        r7.append(r5);
        r0.append(r7.toString());
        StringBuilder r9 = new StringBuilder();
        r9.append("\nAd Review Version - ");
        if (StringUtils.isValidString(r6) == true) goto L18;
        r6 = "Disabled";
    L18:
        r9.append(r6);
        r0.append(r9.toString());
        if (this.f.E0() == false) goto L26;
        Map r10 = zp.a(this.f.g0());
        if (r10 == null) goto L26;
        String r11 = (String) r10.get("UnityVersion");
        StringBuilder r12 = new StringBuilder();
        r12.append("\nUnity Version - ");
        if (StringUtils.isValidString(r11) == false) goto L25;
        r8 = r11;
    L25:
        r12.append(r8);
        r0.append(r12.toString());
    L26:
        r0.append("\n========== PRIVACY ==========");
        r0.append(y3.a(this.a));
        r0.append(this.f.t().g());
        r0.append("\n========== CMP (CONSENT MANAGEMENT PLATFORM) ==========");
        r0.append(this.f.m0().j());
        r0.append("\n========== NETWORK CONSENT STATUSES ==========");
        Iterator r13 = this.f.m0().i().iterator();
    L28:
        if (r13.hasNext() == false) goto L30;
        r0.append(((sn) r13.next()).e());
        goto L28
    L30:
        r0.append("\n========== NETWORKS ==========");
        Iterator r14 = this.s.iterator();
    L32:
        if (r14.hasNext() == false) goto L34;
        a(r0, ((fe) r14.next()).j());
        goto L32
    L34:
        Iterator r15 = this.r.iterator();
    L36:
        if (r15.hasNext() == false) goto L38;
        a(r0, ((fe) r15.next()).j());
        goto L36
    L38:
        r0.append("\n========== AD UNITS ==========");
        Iterator r16 = this.g.iterator();
    L40:
        if (r16.hasNext() == false) goto L42;
        a(r0, ((z) r16.next()).e());
        goto L40
    L42:
        r0.append("\n========== END ==========");
        com.applovin.impl.sdk.t.g("MediationDebuggerListAdapter", r0.toString());
        this.o.append(r0.toString());
        return;
    L9:
        r3 = new StringBuilder();
        r3.append("\nTarget SDK - ");
        r3.append(this.f.x().A().get("target_sdk"));
        goto L10
    L5:
        r2 = "disabled";
        goto L6
    }

    @Override // com.applovin.impl.x0.a
    public void a(v0 r8, String r9) {
        ArrayList r0 = new ArrayList();
        Iterator r1 = this.i.iterator();
    L4:
        if (r1.hasNext() == false) goto L14;
        w0 r2 = (w0) r1.next();
        List r3 = (List) r8.a().get(r2.b());
        if (r3 == null) goto L9;
        if (r3.contains(r2) == true) goto L4;
    L9:
        this.f.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.f.L().b("MediationDebuggerListAdapter", r9 + " is missing a required entry: " + r2.d());
    L12:
        r0.add(r2);
        goto L4
    L14:
        if (r0.isEmpty() == false) goto L16;
        String r10 = "All required entries found at " + r9 + ".";
        c r11 = c.a;
    L27:
        this.y.add(a(r10, r11));
        c();
        return;
    L16:
        Iterator r12 = r0.iterator();
    L18:
        if (r12.hasNext() == false) goto L22;
        w0 r4 = (w0) r12.next();
        if (r4.g() == false) goto L18;
    L23:
        if (r4 == null) goto L25;
        x0.b r13 = x0.b.c;
        String r14 = a(r13, r9, r4.d());
    L26:
        String r6 = r14;
        r11 = a(r13);
        r10 = r6;
        goto L27
    L25:
        r13 = x0.b.d;
        r14 = a(r13, r9, null);
        goto L26
    L22:
        r4 = null;
        goto L23
    }

    @Override // com.applovin.impl.x0.a
    public void a(x0.b r2, String r3) {
        if (r2 != x0.b.a) goto L8;
        this.f.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.f.L().a("MediationDebuggerListAdapter", "Developer URI was not found; app-ads.txt row will not show on the mediation debugger");
        return;
    L10:
        return;
    L8:
        yb r4 = a(a(r2, r3, null), a(r2));
        this.y.add(r4);
        c();
    }

    public void a(List r1, List r2, List r3, List r4, String r5, String r6, String r7, Boolean r8, boolean r9, com.applovin.impl.sdk.k r10) {
        this.f = r10;
        this.g = r2;
        this.h = r3;
        this.i = r4;
        this.j = r5;
        this.k = r6;
        this.l = r7;
        this.m = r8;
        this.n = r9;
        if (r1 != null) goto L5;
    L10:
        AppLovinSdkUtils.runOnUiThread(new k10(this));
        return;
    L5:
        if (this.p.compareAndSet(false, true) == false) goto L10;
        r10.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        r10.L().a("MediationDebuggerListAdapter", "Populating networks...");
    L9:
        r10.m0().a(r1);
        c(r1);
        b(r2);
        d(this.s);
        this.x.addAll(i());
        this.y.addAll(p());
        this.z.addAll(s());
        this.A.addAll(f());
        this.B = a(this.r);
        this.C = a(this.s);
        this.D = a(this.t);
        ArrayList r11 = new ArrayList(3);
        r11.add("privacy_setting_updated");
        r11.add("network_sdk_version_updated");
        r11.add("live_networks_updated");
        r11.add("test_mode_networks_updated");
        AppLovinCommunicator.getInstance(this.a).subscribe(this, r11);
        y();
        goto L10
    }

    @Override // com.applovin.impl.zb
    protected int b() {
        return f.i.ordinal();
    }

    public void b(boolean r1) {
        this.q = r1;
    }

    @Override // com.applovin.impl.zb
    protected List c(int r2) {
        if (r2 != f.a.ordinal()) goto L7;
        return this.x;
    L7:
        if (r2 != f.b.ordinal()) goto L11;
        return this.y;
    L11:
        if (r2 != f.c.ordinal()) goto L15;
        return this.z;
    L15:
        if (r2 != f.d.ordinal()) goto L19;
        return this.A;
    L19:
        if (r2 != f.f.ordinal()) goto L23;
        return this.B;
    L23:
        if (r2 != f.g.ordinal()) goto L27;
        return this.C;
    L27:
        return this.D;
    }

    @Override // com.applovin.impl.zb
    protected int d(int r2) {
        if (r2 != f.a.ordinal()) goto L8;
        List r3 = this.x;
    L6:
        return r3.size();
    L8:
        if (r2 != f.b.ordinal()) goto L11;
        r3 = this.y;
        goto L6
    L11:
        if (r2 != f.c.ordinal()) goto L14;
        r3 = this.z;
        goto L6
    L14:
        if (r2 != f.d.ordinal()) goto L17;
        r3 = this.A;
        goto L6
    L17:
        if (r2 != f.f.ordinal()) goto L20;
        r3 = this.B;
        goto L6
    L20:
        if (r2 != f.g.ordinal()) goto L22;
        r3 = this.C;
        goto L6
    L22:
        r3 = this.D;
        goto L6
    }

    public boolean d() {
        return this.q;
    }

    @Override // com.applovin.impl.zb
    protected yb e(int r2) {
        if (r2 != f.a.ordinal()) goto L7;
        return new bj("APP INFO");
    L7:
        if (r2 != f.b.ordinal()) goto L11;
        return new bj("MAX");
    L11:
        if (r2 != f.c.ordinal()) goto L15;
        return new bj("PRIVACY");
    L15:
        if (r2 != f.d.ordinal()) goto L19;
        return new bj("ADS");
    L19:
        if (r2 != f.f.ordinal()) goto L23;
        return new bj("INCOMPLETE SDK INTEGRATIONS");
    L23:
        if (r2 != f.g.ordinal()) goto L27;
        return new bj("COMPLETED SDK INTEGRATIONS");
    L27:
        return new bj("MISSING SDK INTEGRATIONS");
    }

    public List e() {
        return this.g;
    }

    public String g() {
        return this.k;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "MediationDebuggerListAdapter";
    }

    public String h() {
        return this.j;
    }

    public List j() {
        return this.u;
    }

    public List n() {
        return this.h;
    }

    public String o() {
        return this.o.toString();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage r4) {
        if ("privacy_setting_updated".equals(r4.getTopic()) == false) goto L7;
        this.z = s();
    L5:
        c();
        return;
    L7:
        if ("network_sdk_version_updated".equals(r4.getTopic()) == false) goto L10;
        this.B = a(this.r);
        this.C = a(this.s);
        goto L5
    L10:
        if ("live_networks_updated".equals(r4.getTopic()) == false) goto L14;
        List r5 = a(a(r4.getMessageData().getStringArrayList("live_networks"), true), null);
    L12:
        this.A = r5;
        goto L5
    L14:
        if ("test_mode_networks_updated".equals(r4.getTopic()) == false) goto L17;
        r5 = a(null, a(r4.getMessageData().getStringArrayList("test_mode_networks"), false));
        goto L12
    }

    public com.applovin.impl.sdk.k t() {
        return this.f;
    }

    public String toString() {
        return "MediationDebuggerListAdapter{isInitialized=" + this.p.get() + "}";
    }

    public List v() {
        return this.w;
    }

    public List w() {
        return this.v;
    }

    public boolean x() {
        return this.p.get();
    }
}
