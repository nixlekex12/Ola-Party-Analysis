package com.vungle.ads.internal.privacy;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum PrivacyConsent extends Enum<PrivacyConsent> {
    private static final /* synthetic */ PrivacyConsent[] $VALUES = null;
    public static final PrivacyConsent OPT_IN = null;
    public static final PrivacyConsent OPT_OUT = null;

    @NotNull
    private final String value;

    private static final /* synthetic */ PrivacyConsent[] $values() {
        return new PrivacyConsent[]{OPT_IN, OPT_OUT};
    }

    static {
        OPT_IN = new PrivacyConsent("OPT_IN", 0, "opted_in");
        OPT_OUT = new PrivacyConsent("OPT_OUT", 1, "opted_out");
        $VALUES = $values();
    }

    private PrivacyConsent(String r1, int r2, String r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PrivacyConsent valueOf(String r1) {
        return (PrivacyConsent) Enum.valueOf(PrivacyConsent.class, r1);
    }

    public static PrivacyConsent[] values() {
        return (PrivacyConsent[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
