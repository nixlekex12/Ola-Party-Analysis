package org.chromium.base;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Locale;
import org.chromium.base.annotations.CalledByNative;

/* JADX INFO: loaded from: classes10.dex */
public class LocaleUtils {
    private LocaleUtils() {
    }

    public static String a(String r2) {
        r2.hashCode();
        byte r1 = -1;
        switch(r2.hashCode()) {
            case 3365: goto L22;
            case 3374: goto L18;
            case 3391: goto L14;
            case 3405: goto L10;
            case 3704: goto L6;
            default: goto L25;
        };
    L25:
        switch(r1) {
            case 0: goto L35;
            case 1: goto L33;
            case 2: goto L31;
            case 3: goto L29;
            case 4: goto L27;
            default: goto L26;
        };
    L26:
        return r2;
    L27:
        return "fil";
    L29:
        return "jv";
    L31:
        return "yi";
    L33:
        return "he";
    L35:
        return "id";
    L6:
        if (r2.equals("tl") == false) goto L25;
        r1 = 4;
        goto L25
    L10:
        if (r2.equals("jw") == false) goto L25;
        r1 = 3;
        goto L25
    L14:
        if (r2.equals("ji") == false) goto L25;
        r1 = 2;
        goto L25
    L18:
        if (r2.equals("iw") == false) goto L25;
        r1 = 1;
        goto L25
    L22:
        if (r2.equals("in") == false) goto L25;
        r1 = 0;
        goto L25
    }

    @TargetApi(21)
    @VisibleForTesting
    public static Locale b(Locale r2) {
        String r0 = r2.getLanguage();
        String r1 = a(r0);
        if (r1.equals(r0) == false) goto L6;
        return r2;
    L6:
        return new Locale.Builder().setLocale(r2).setLanguage(r1).build();
    }

    public static String c(Locale r3) {
        String r0 = a(r3.getLanguage());
        String r1 = r3.getCountry();
        if (r0.equals("no") == false) goto L11;
        if (r1.equals("NO") == false) goto L11;
        if (r3.getVariant().equals("NY") == false) goto L11;
        return "nn-NO";
    L11:
        if (r1.isEmpty() == false) goto L14;
        return r0;
    L14:
        return r0 + "-" + r1;
    }

    @TargetApi(24)
    public static String d(LocaleList r3) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= androidx.browser.customtabs.f.a(r3)) goto L7;
        r0.add(c(b(androidx.browser.customtabs.g.a(r3, r1))));
        r1 = r1 + 1;
        goto L4
    L7:
        return TextUtils.join(",", r0);
    }

    @CalledByNative
    private static String getDefaultCountryCode() {
        b r0 = b.a();
        if (r0.c("default-country-code") == false) goto L6;
        return r0.b("default-country-code");
    L6:
        return Locale.getDefault().getCountry();
    }

    @CalledByNative
    public static String getDefaultLocaleListString() {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return d(androidx.core.os.e.a());
    L7:
        return getDefaultLocaleString();
    }

    @CalledByNative
    public static String getDefaultLocaleString() {
        return c(Locale.getDefault());
    }
}
