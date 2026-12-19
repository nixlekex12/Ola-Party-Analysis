package com.vungle.ads.internal.privacy;

import android.content.Context;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.persistence.b;
import com.vungle.ads.internal.util.o;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a {

    @NotNull
    public static final a INSTANCE = null;

    @Nullable
    private static PrivacyConsent ccpaConsent;

    @NotNull
    private static final AtomicReference<Boolean> coppaStatus = null;

    @NotNull
    private static final AtomicReference<Boolean> disableAdId = null;

    @Nullable
    private static b filePreferences;

    @Nullable
    private static String gdprConsent;

    @Nullable
    private static String gdprConsentMessageVersion;

    @Nullable
    private static String gdprConsentSource;

    @Nullable
    private static Long gdprConsentTimestamp;

    @NotNull
    private static final AtomicBoolean initialized = null;

    static {
        INSTANCE = new a();
        disableAdId = new AtomicReference();
        coppaStatus = new AtomicReference();
        initialized = new AtomicBoolean(false);
    }

    private a() {
    }

    private final void saveCcpaConsent(PrivacyConsent r3) {
        b r0 = filePreferences;
        if (r0 == null) goto L8;
        b r4 = r0.put("ccpa_status", r3.getValue());
        if (r4 == null) goto L9;
        r4.apply();
        return;
    L9:
        return;
    }

    private final void saveCoppaConsent(boolean r3) {
        b r0 = filePreferences;
        if (r0 == null) goto L8;
        b r4 = r0.put("is_coppa", r3);
        if (r4 == null) goto L9;
        r4.apply();
        return;
    L9:
        return;
    }

    private final void saveDisableAdId(boolean r3) {
        b r0 = filePreferences;
        if (r0 == null) goto L8;
        b r4 = r0.put("disable_ad_id", r3);
        if (r4 == null) goto L9;
        r4.apply();
        return;
    L9:
        return;
    }

    private final void saveGdprConsent(String r3, String r4, String r5, long r6) {
        b r0 = filePreferences;
        if (r0 == null) goto L14;
        b r7 = r0.put("gdpr_status", r3);
        if (r7 == null) goto L15;
        b r8 = r7.put("gdpr_source", r4);
        if (r8 == null) goto L16;
        b r9 = r8.put("gdpr_message_version", r5);
        if (r9 == null) goto L17;
        b r10 = r9.put("gdpr_timestamp", r6);
        if (r10 == null) goto L18;
        r10.apply();
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L15:
        return;
    }

    @NotNull
    public final String getCcpaStatus() {
        PrivacyConsent r0 = ccpaConsent;
        if (r0 == null) goto L7;
        String r1 = r0.getValue();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return PrivacyConsent.OPT_IN.getValue();
    }

    @NotNull
    public final String getConsentMessageVersion() {
        String r0 = gdprConsentMessageVersion;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @NotNull
    public final String getConsentSource() {
        String r0 = gdprConsentSource;
        if (r0 != null) goto L6;
        return "no_interaction";
    L6:
        return r0;
    }

    @NotNull
    public final String getConsentStatus() {
        String r0 = gdprConsent;
        if (r0 != null) goto L6;
        return "unknown";
    L6:
        return r0;
    }

    public final long getConsentTimestamp() {
        Long r0 = gdprConsentTimestamp;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.longValue();
    }

    @NotNull
    public final COPPA getCoppaStatus() {
        AtomicReference<Boolean> r0 = coppaStatus;
        if (r0.get() != null) goto L7;
        return COPPA.COPPA_NOTSET;
    L7:
        if (Intrinsics.c(r0.get(), Boolean.TRUE) == false) goto L11;
        return COPPA.COPPA_ENABLED;
    L11:
        if (Intrinsics.c(r0.get(), Boolean.FALSE) == false) goto L15;
        return COPPA.COPPA_DISABLED;
    L15:
        return COPPA.COPPA_NOTSET;
    }

    public final synchronized void init(@NotNull Context r10) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r10, "context");     // Catch: Throwable -> L50
        AtomicBoolean r0 = initialized;     // Catch: Throwable -> L50
        if (r0.get() == false) goto L8;
        o.Companion.w("PrivacyManager", "PrivacyManager already initialized");     // Catch: Throwable -> L50
        monitor-exit(this);
        return;
    L8:
        b r11 = (b) ServiceLocator.Companion.getInstance(r10).getService(b.class);     // Catch: Throwable -> L50
        filePreferences = r11;     // Catch: Throwable -> L50
        AtomicReference<Boolean> r1 = disableAdId;     // Catch: Throwable -> L50
        Boolean r2 = r1.get();     // Catch: Throwable -> L50
        if (r2 == null) goto L11;
        saveDisableAdId(r2.booleanValue());     // Catch: Throwable -> L50
    L14:
        String r3 = gdprConsent;     // Catch: Throwable -> L50
        long r4 = 0;
        if (r3 == null) goto L26;
        String r5 = gdprConsentSource;     // Catch: Throwable -> L50
        if (r5 != null) goto L19;
        r5 = "";
    L19:
        String r6 = r5;
        String r7 = gdprConsentMessageVersion;     // Catch: Throwable -> L50
        if (r7 != null) goto L22;
        r7 = "";
    L22:
        String r8 = r7;
        Long r9 = gdprConsentTimestamp;     // Catch: Throwable -> L50
        if (r9 == null) goto L25;
        r4 = r9.longValue();     // Catch: Throwable -> L50
    L25:
        saveGdprConsent(r3, r6, r8, r4);     // Catch: Throwable -> L50
    L33:
        PrivacyConsent r12 = ccpaConsent;     // Catch: Throwable -> L50
        if (r12 == null) goto L36;
        saveCcpaConsent(r12);     // Catch: Throwable -> L50
    L41:
        AtomicReference<Boolean> r13 = coppaStatus;     // Catch: Throwable -> L50
        Boolean r14 = r13.get();     // Catch: Throwable -> L50
        if (r14 == null) goto L44;
        saveCoppaConsent(r14.booleanValue());     // Catch: Throwable -> L50
    L47:
        r0.set(true);     // Catch: Throwable -> L50
        monitor-exit(this);
        return;
    L44:
        Boolean r15 = r11.getBoolean("is_coppa");     // Catch: Throwable -> L50
        if (r15 == null) goto L47;
        r13.set(Boolean.valueOf(r15.booleanValue()));     // Catch: Throwable -> L50
        goto L47
    L36:
        String r16 = r11.getString("ccpa_status");     // Catch: Throwable -> L50
        PrivacyConsent r17 = PrivacyConsent.OPT_OUT;     // Catch: Throwable -> L50
        if (Intrinsics.c(r17.getValue(), r16) == true) goto L40;
        r17 = PrivacyConsent.OPT_IN;     // Catch: Throwable -> L50
    L40:
        ccpaConsent = r17;     // Catch: Throwable -> L50
        goto L41
    L26:
        String r18 = r11.getString("gdpr_status");     // Catch: Throwable -> L50
        PrivacyConsent r19 = PrivacyConsent.OPT_IN;     // Catch: Throwable -> L50
        if (Intrinsics.c(r18, r19.getValue()) == false) goto L29;
    L28:
        r18 = r19.getValue();     // Catch: Throwable -> L50
    L32:
        gdprConsent = r18;     // Catch: Throwable -> L50
        gdprConsentSource = r11.getString("gdpr_source");     // Catch: Throwable -> L50
        gdprConsentMessageVersion = r11.getString("gdpr_message_version");     // Catch: Throwable -> L50
        gdprConsentTimestamp = Long.valueOf(r11.getLong("gdpr_timestamp", 0));     // Catch: Throwable -> L50
        goto L33
    L29:
        r19 = PrivacyConsent.OPT_OUT;     // Catch: Throwable -> L50
        if (Intrinsics.c(r18, r19.getValue()) == false) goto L32;
    L11:
        Boolean r20 = r11.getBoolean("disable_ad_id");     // Catch: Throwable -> L50
        if (r20 == null) goto L14;
        r1.set(Boolean.valueOf(r20.booleanValue()));     // Catch: Throwable -> L50
    L50:
        th = move-exception;
        throw th;
    }

    public final boolean shouldSendAdIds() {
        Boolean r0 = disableAdId.get();
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.booleanValue() == true) goto L9;
        return true;
    L9:
        return false;
    }

    public final void updateCcpaConsent(@NotNull PrivacyConsent r2) {
        Intrinsics.checkNotNullParameter(r2, "consent");
        ccpaConsent = r2;
        saveCcpaConsent(r2);
    }

    public final void updateCoppaConsent(boolean r3) {
        coppaStatus.set(Boolean.valueOf(r3));
        saveCoppaConsent(r3);
    }

    public final void updateDisableAdId(boolean r3) {
        disableAdId.set(Boolean.valueOf(r3));
        saveDisableAdId(r3);
    }

    public final void updateGdprConsent(@NotNull String r11, @NotNull String r12, @Nullable String r13) {
        Intrinsics.checkNotNullParameter(r11, "consent");
        Intrinsics.checkNotNullParameter(r12, "source");
        gdprConsent = r11;
        gdprConsentSource = r12;
        gdprConsentMessageVersion = r13;
        long r8 = System.currentTimeMillis() / ((long) 1000);
        gdprConsentTimestamp = Long.valueOf(r8);
        String r14 = gdprConsentMessageVersion;
        if (r14 != null) goto L5;
        r14 = "";
    L5:
        saveGdprConsent(r11, r12, r14, r8);
    }
}
