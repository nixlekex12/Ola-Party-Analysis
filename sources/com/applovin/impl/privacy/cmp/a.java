package com.applovin.impl.privacy.cmp;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.k3;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private final k a;
    private final t b;
    private ConsentForm c;

    /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.a$a, reason: collision with other inner class name */
    class C0134a implements ConsentInformation.OnConsentInfoUpdateSuccessListener {
        final /* synthetic */ Activity a;
        final /* synthetic */ d b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.a$a$a, reason: collision with other inner class name */
        class C0135a implements UserMessagingPlatform.OnConsentFormLoadSuccessListener {
            final /* synthetic */ C0134a a;

            C0135a(C0134a r1) {
                this.a = r1;
            }

            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadSuccessListener
            public void onConsentFormLoadSuccess(ConsentForm r3) {
                a.a(this.a.c, "Successfully loaded consent form");
                a.a(this.a.c, r3);
                this.a.b.onFlowLoaded(null);
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.a$a$b */
        class b implements UserMessagingPlatform.OnConsentFormLoadFailureListener {
            final /* synthetic */ C0134a a;

            b(C0134a r1) {
                this.a = r1;
            }

            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadFailureListener
            public void onConsentFormLoadFailure(FormError r4) {
                a.b(this.a.c, "Failed to load with error: " + r4.getMessage());
                C0134a r0 = this.a;
                r0.b.onFlowLoadFailed(a.a(r0.c, r4, "Consent form load failed"));
            }
        }

        C0134a(a r1, Activity r2, d r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateSuccessListener
        public void onConsentInfoUpdateSuccess() {
            ConsentInformation r0 = UserMessagingPlatform.getConsentInformation(this.a);
            boolean r1 = r0.isConsentFormAvailable();
            int r2 = r0.getConsentStatus();
            a.a(this.c, "Loaded parameters consentStatus: " + r2 + ", consentFormAvailable: " + r1);
            if (r1 == true) goto L7;
            a.b(this.c, "Failed to load form.");
            this.b.onFlowLoadFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_UNAVAILABLE, "Consent form unavailable"));
            return;
        L7:
            if (r2 == 2) goto L10;
            a.b(this.c, "Failed to load with consent status: " + r2);
            this.b.onFlowLoadFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_NOT_REQUIRED, "Consent form not required for consent status: " + r2));
            return;
        L10:
            a.a(this.c, "Successfully requested consent info");
            a.a(this.c, "Loading consent form...");
            UserMessagingPlatform.loadConsentForm(this.a, new C0135a(this), new b(this));
        }
    }

    class b implements ConsentInformation.OnConsentInfoUpdateFailureListener {
        final /* synthetic */ d a;
        final /* synthetic */ a b;

        b(a r1, d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateFailureListener
        public void onConsentInfoUpdateFailure(FormError r4) {
            a.b(this.b, "Failed to request consent info with error: " + r4.getMessage());
            this.a.onFlowLoadFailed(a.a(this.b, r4, "Consent info update failed"));
        }
    }

    class c implements ConsentForm.OnConsentFormDismissedListener {
        final /* synthetic */ d a;
        final /* synthetic */ a b;

        c(a r1, d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.google.android.ump.ConsentForm.OnConsentFormDismissedListener
        public void onConsentFormDismissed(FormError r4) {
            if (r4 == null) goto L5;
            a.b(this.b, "Failed to show with error: " + r4.getMessage());
            this.a.onFlowShowFailed(a.a(this.b, r4, "Consent form show failed"));
            return;
        L5:
            a.a(this.b, "Consent form finished showing");
            this.a.onFlowHidden(null);
        }
    }

    public interface d {
        void onFlowHidden(Bundle r1);

        void onFlowLoadFailed(CmpErrorImpl r1);

        void onFlowLoaded(Bundle r1);

        void onFlowShowFailed(CmpErrorImpl r1);
    }

    public a(k r3) {
        this.a = r3;
        this.b = r3.L();
        ConsentInformation r4 = UserMessagingPlatform.getConsentInformation(k.k());
        a("Initializing with SDK Version: " + b() + ", consentStatus: " + r4.getConsentStatus() + ", consentFormAvailable: " + r4.isConsentFormAvailable());
    }

    static /* synthetic */ CmpErrorImpl a(a r0, FormError r1, String r2) {
        return r0.a(r1, r2);
    }

    private CmpErrorImpl a(FormError r4, String r5) {
        AppLovinCmpError.Code r0 = AppLovinCmpError.Code.UNSPECIFIED;
        int r1 = r4.getErrorCode();
        if (r1 != 1) goto L5;
    L12:
        r0 = AppLovinCmpError.Code.FORM_UNAVAILABLE;
    L14:
        return new CmpErrorImpl(r0, r5, r4.getErrorCode(), r4.getMessage());
    L5:
        if (r1 == 2) goto L12;
        if (r1 != 3) goto L9;
        r0 = AppLovinCmpError.Code.INTEGRATION_ERROR;
        goto L14
    L9:
        if (r1 == 4) goto L12;
        goto L12
    }

    static /* synthetic */ ConsentForm a(a r0, ConsentForm r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ void a(a r0, String r1) {
        r0.a(r1);
    }

    private void a(String r3) {
        if (t.a() == false) goto L6;
        this.b.a("GoogleCmpAdapter", r3);
        return;
    }

    static /* synthetic */ void b(a r0, String r1) {
        r0.b(r1);
    }

    private void b(String r3) {
        if (t.a() == false) goto L6;
        this.b.b("GoogleCmpAdapter", r3);
        return;
    }

    public void a() {
        if (this.c == null) goto L6;
        this.c = null;
        return;
    }

    public void a(Activity r4, k3 r5, d r6) {
        ConsentRequestParameters.Builder r0 = new ConsentRequestParameters.Builder();
        if (zp.c(this.a) == true) goto L5;
    L7:
        UserMessagingPlatform.getConsentInformation(r4).requestConsentInfoUpdate(r4, r0.build(), new C0134a(this, r4, r6), new b(this, r6));
        return;
    L5:
        if (r5.a() != AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR) goto L7;
        String r7 = StringUtils.emptyIfNull(this.a.g0().getExtraParameters().get("google_test_device_hashed_id"));
        r0.setConsentDebugSettings(new ConsentDebugSettings.Builder(r4).setForceTesting(true).setDebugGeography(1).addTestDeviceHashedId(r7).build());
        goto L7
    }

    public String b() {
        return null;
    }

    public void b(Activity r2, k3 r3, d r4) {
        if (this.c != null) goto L6;
        b("Failed to show - not ready yet");
        r4.onFlowShowFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_UNAVAILABLE, "Consent form not ready"));
        return;
    L6:
        a("Showing consent form...");
        this.c.show(r2, new c(this, r4));
    }

    public void c() {
        a("Resetting consent information");
        UserMessagingPlatform.getConsentInformation(k.k()).reset();
    }

    public boolean d() {
        return true;
    }

    public boolean e() {
        return true;
    }
}
