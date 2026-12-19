package com.applovin.impl;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ListView;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class pp extends ne {
    private com.applovin.impl.sdk.k a;
    private zb b;

    class a extends zb {
        final /* synthetic */ pp f;

        a(pp r1, Context r2) {
            this.f = r1;
            super(r2);
        }

        @Override // com.applovin.impl.zb
        protected int b() {
            return d.values().length;
        }

        @Override // com.applovin.impl.zb
        protected List c(int r2) {
            if (r2 != d.a.ordinal()) goto L7;
            return pp.a(this.f);
        L7:
            return pp.b(this.f);
        }

        @Override // com.applovin.impl.zb
        protected int d(int r2) {
            if (r2 != d.a.ordinal()) goto L7;
            return e.values().length;
        L7:
            return c.values().length;
        }

        @Override // com.applovin.impl.zb
        protected yb e(int r2) {
            if (r2 != d.a.ordinal()) goto L7;
            return new bj("SETTINGS");
        L7:
            return new bj("GDPR APPLICABILITY");
        }
    }

    class b implements zb.a {
        final /* synthetic */ com.applovin.impl.sdk.k a;
        final /* synthetic */ pp b;

        b(pp r1, com.applovin.impl.sdk.k r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.zb.a
        public void a(hb r2, yb r3) {
            if (r2.b() == d.a.ordinal()) goto L5;
            return;
        L5:
            if (r2.a() != e.a.ordinal()) goto L12;
            if (this.a.t().h() == null) goto L10;
            Uri r4 = this.a.t().h();
        L9:
            up.a(r4, com.applovin.impl.sdk.k.k(), this.a);
            return;
        L10:
            zp.a("Missing Privacy Policy URL", "You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL", this.b);
            return;
        L12:
            if (r2.a() == e.b.ordinal()) goto L14;
            return;
        L14:
            if (this.a.t().i() == null) goto L20;
            r4 = this.a.t().i();
            goto L9
        }
    }

    private static final enum c extends Enum {
        public static final c a = null;
        public static final c b = null;
        public static final c c = null;
        private static final /* synthetic */ c[] d = null;

        static {
            a = new c("DESCRIPTION", 0);
            b = new c("CONSENT_FLOW_GEOGRAPHY", 1);
            c = new c("DEBUG_USER_GEOGRAPHY", 2);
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

    private static final enum d extends Enum {
        public static final d a = null;
        public static final d b = null;
        private static final /* synthetic */ d[] c = null;

        static {
            a = new d("SETTINGS", 0);
            b = new d("GDPR_APPLICABILITY", 1);
            c = a();
        }

        private d(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ d[] a() {
            return new d[]{a, b};
        }

        public static d valueOf(String r1) {
            return (d) Enum.valueOf(d.class, r1);
        }

        public static d[] values() {
            return (d[]) c.clone();
        }
    }

    private static final enum e extends Enum {
        public static final e a = null;
        public static final e b = null;
        private static final /* synthetic */ e[] c = null;

        static {
            a = new e("PRIVACY_POLICY_URL", 0);
            b = new e("TERMS_OF_SERVICE_URL", 1);
            c = a();
        }

        private e(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ e[] a() {
            return new e[]{a, b};
        }

        public static e valueOf(String r1) {
            return (e) Enum.valueOf(e.class, r1);
        }

        public static e[] values() {
            return (e[]) c.clone();
        }
    }

    public pp() {
    }

    private yb a(AppLovinSdkConfiguration.ConsentFlowUserGeography r3, boolean r4) {
        yb.b r0 = yb.a().d("Consent Flow Geography");
        if (r3 != AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR) goto L6;
        String r5 = "GDPR";
    L10:
        return r0.c(r5).b(r4).a();
    L6:
        if (r3 != AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER) goto L8;
        r5 = "Other";
        goto L10
    L8:
        r5 = ChangedBindAccount.PayPlatform.UNKNOWN;
        goto L10
    }

    private List a() {
        ArrayList r0 = new ArrayList(c.values().length);
        AppLovinSdkConfiguration.ConsentFlowUserGeography r1 = this.a.q().getConsentFlowUserGeography();
        AppLovinSdkConfiguration.ConsentFlowUserGeography r2 = this.a.t().f();
        if (zp.c(this.a) == true) goto L5;
    L7:
        boolean r3 = false;
    L8:
        r0.add(yb.a().d("AppLovin determines whether the user is located in a GDPR region. If the user is in a GDPR region, the MAX SDK presents Google UMP.\n\nYou can test the flow on debug mode by overriding the region check by setting the debug user geography.").a());
        r0.add(a(r1, !r3));
        r0.add(b(r2, r3));
        return r0;
    L5:
        if (r2 == AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN) goto L7;
        r3 = true;
        goto L8
    }

    static /* synthetic */ List a(pp r0) {
        return r0.c();
    }

    private yb b() {
        if (this.a.t().h() == null) goto L5;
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
        return r4.b(r3.a(r1, this)).a(true).a();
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

    private yb b(AppLovinSdkConfiguration.ConsentFlowUserGeography r3, boolean r4) {
        yb.b r0 = yb.a().d("Debug User Geography");
        if (r3 != AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR) goto L6;
        String r5 = "GDPR";
    L10:
        return r0.c(r5).b(r4).a();
    L6:
        if (r3 != AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER) goto L8;
        r5 = "Other";
        goto L10
    L8:
        r5 = "None";
        goto L10
    }

    static /* synthetic */ List b(pp r0) {
        return r0.a();
    }

    private List c() {
        ArrayList r0 = new ArrayList(e.values().length);
        r0.add(b());
        r0.add(d());
        return r0;
    }

    private yb d() {
        yb.b r0 = yb.a().d("Terms of Service URL");
        if (this.a.t().i() == null) goto L5;
        r0.a(R.drawable.applovin_ic_check_mark_bordered);
        r0.b(r3.a(R.color.applovin_sdk_checkmarkColor, this));
        boolean r1 = true;
    L6:
        r0.a(r1);
        return r0.a();
    L5:
        r0.c("None");
        r1 = false;
        goto L6
    }

    @Override // com.applovin.impl.ne
    protected com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(com.applovin.impl.sdk.k r3) {
        this.a = r3;
        a r0 = new a(this, this);
        this.b = r0;
        r0.a(new b(this, r3));
        this.b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle("MAX Terms and Privacy Policy Flow");
        ((ListView) findViewById(R.id.listView)).setAdapter(this.b);
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        zb r0 = this.b;
        if (r0 == null) goto L6;
        r0.a(null);
        return;
    }
}
