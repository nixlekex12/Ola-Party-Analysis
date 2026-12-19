package com.vungle.ads;

import com.vungle.ads.internal.privacy.PrivacyConsent;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class c1 {

    @NotNull
    public static final c1 INSTANCE = null;

    static {
        INSTANCE = new c1();
    }

    private c1() {
    }

    @JvmStatic
    @NotNull
    public static final String getCCPAStatus() {
        return com.vungle.ads.internal.privacy.a.INSTANCE.getCcpaStatus();
    }

    @JvmStatic
    @NotNull
    public static final String getCOPPAStatus() {
        return com.vungle.ads.internal.privacy.a.INSTANCE.getCoppaStatus().name();
    }

    @JvmStatic
    @NotNull
    public static final String getGDPRMessageVersion() {
        return com.vungle.ads.internal.privacy.a.INSTANCE.getConsentMessageVersion();
    }

    @JvmStatic
    @NotNull
    public static final String getGDPRSource() {
        return com.vungle.ads.internal.privacy.a.INSTANCE.getConsentSource();
    }

    @JvmStatic
    @NotNull
    public static final String getGDPRStatus() {
        return com.vungle.ads.internal.privacy.a.INSTANCE.getConsentStatus();
    }

    @JvmStatic
    public static final long getGDPRTimestamp() {
        return com.vungle.ads.internal.privacy.a.INSTANCE.getConsentTimestamp();
    }

    @JvmStatic
    public static final void setCCPAStatus(boolean r1) {
        if (r1 == false) goto L4;
        PrivacyConsent r2 = PrivacyConsent.OPT_IN;
    L5:
        com.vungle.ads.internal.privacy.a.INSTANCE.updateCcpaConsent(r2);
        return;
    L4:
        r2 = PrivacyConsent.OPT_OUT;
        goto L5
    }

    @JvmStatic
    public static final void setCOPPAStatus(boolean r1) {
        com.vungle.ads.internal.privacy.a.INSTANCE.updateCoppaConsent(r1);
    }

    @JvmStatic
    public static final void setGDPRStatus(boolean r2, @Nullable String r3) {
        if (r2 == false) goto L4;
        PrivacyConsent r4 = PrivacyConsent.OPT_IN;
    L5:
        String r5 = r4.getValue();
        com.vungle.ads.internal.privacy.a.INSTANCE.updateGdprConsent(r5, "publisher", r3);
        return;
    L4:
        r4 = PrivacyConsent.OPT_OUT;
        goto L5
    }
}
