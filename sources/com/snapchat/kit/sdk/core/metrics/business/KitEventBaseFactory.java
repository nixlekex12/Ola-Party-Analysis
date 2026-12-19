package com.snapchat.kit.sdk.core.metrics.business;

import com.snapchat.kit.sdk.core.metrics.model.KitEventBase;
import com.snapchat.kit.sdk.core.metrics.model.KitType;
import java.util.Locale;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes4.dex */
public class KitEventBaseFactory {
    private final String a;
    private String b;

    @Inject
    KitEventBaseFactory(@Named String r2) {
        this.b = "";
        this.a = r2;
    }

    private static String a() {
        Locale r0 = Locale.getDefault();
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.toString();
    }

    public KitEventBase createKitEventBase(KitType r3, String r4) {
        return new KitEventBase.Builder().kit_variant(r3).kit_variant_version(r4).oauth_client_id(this.a).kit_user_agent(com.snapchat.kit.sdk.core.networking.b.a).locale(a()).kit_client_timestamp_millis(Long.valueOf(System.currentTimeMillis())).build();
    }

    public KitEventBase createLoginKitEventBase() {
        return createKitEventBase(KitType.LOGIN_KIT, this.b);
    }

    public void setLoginKitVersion(String r1) {
        this.b = r1;
    }
}
