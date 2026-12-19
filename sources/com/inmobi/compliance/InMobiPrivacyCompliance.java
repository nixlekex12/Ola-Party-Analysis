package com.inmobi.compliance;

import com.inmobi.media.t2;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InMobiPrivacyCompliance {

    @NotNull
    public static final InMobiPrivacyCompliance INSTANCE = null;

    static {
        INSTANCE = new InMobiPrivacyCompliance();
    }

    public InMobiPrivacyCompliance() {
    }

    @JvmStatic
    public static final void setDoNotSell(boolean r2) {
        HashMap<String, String> r0 = t2.b;
        if (r2 == false) goto L5;
        String r3 = "1";
    L6:
        r0.put("do_not_sell", r3);
        return;
    L5:
        r3 = "0";
        goto L6
    }

    @JvmStatic
    public static final void setUSPrivacyString(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "privacyString");
        t2 r1 = t2.a;
        Intrinsics.checkNotNullParameter(r2, "privacyString");
        t2.b.put("us_privacy", r2);
    }
}
