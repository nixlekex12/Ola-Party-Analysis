package com.tp.adx.sdk.util;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class JumpUtils {
    public JumpUtils() {
    }

    public static String getJumpPrivacyUrl(Context r3) {
        Locale r0 = Locale.getDefault();
        if (r0 != null) goto L5;
        return "https://www.tradplusad.com/privacy-policy?lang=en";
    L5:
        String r1 = r0.getLanguage();
        Resources r4 = r3.getResources();
        if (r4 != null) goto L8;
        return "https://www.tradplusad.com/privacy-policy?lang=en";
    L8:
        Configuration r5 = r4.getConfiguration();
        if (r5 != null) goto L11;
        return "https://www.tradplusad.com/privacy-policy?lang=en";
    L11:
        Locale r6 = r5.locale;
        if (r6 == null) goto L17;
        if (r6.getLanguage().trim().isEmpty() == true) goto L17;
        r1 = r6.getLanguage().trim();
    L17:
        if (TextUtils.isEmpty(r1) == false) goto L19;
        return "https://www.tradplusad.com/privacy-policy?lang=zh";
    L19:
        if (r1.contains("zh") == true) goto L23;
        return "https://www.tradplusad.com/privacy-policy?lang=en";
    L23:
        return "https://www.tradplusad.com/privacy-policy?lang=zh";
    }
}
