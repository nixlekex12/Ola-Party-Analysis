package tv.athena.util;

import android.os.Build;
import android.text.TextUtils;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @NotNull
    public static final String c() {
        tv.athena.util.pref.a r0 = tv.athena.util.pref.a.d.a();
        if (r0 == null) goto L5;
        String r1 = r0.b("COUNTRY_CHOSE");
    L7:
        if (r1 != null) goto L9;
    L12:
        boolean r2 = true;
    L14:
        if (r2 == false) goto L16;
    L19:
        Locale r3 = Locale.getDefault();
        Intrinsics.d(r3, "Locale.getDefault()");
        r1 = r3.getCountry();
        Intrinsics.d(r1, "Locale.getDefault().country");
    L20:
        tv.athena.util.log.b.b("DeviceUtils", "getSystemCountry country=" + r1, new Object[0]);
        return r1;
    L16:
        if (TextUtils.equals("SYSTEM", r1) == true) goto L19;
        if (r1 == null) goto L19;
    L9:
        if (r1.length() == 0) goto L12;
        r2 = false;
        goto L14
    L5:
        r1 = null;
        goto L7
    }

    @NotNull
    public static final String d() {
        Locale r0 = Locale.getDefault();
        Intrinsics.d(r0, "Locale.getDefault()");
        String r1 = r0.getLanguage();
        Intrinsics.d(r1, "Locale.getDefault().language");
        return r1;
    }

    @NotNull
    public static final String e() {
        String r0 = Build.VERSION.RELEASE;
        Intrinsics.d(r0, "Build.VERSION.RELEASE");
        return r0;
    }

    @NotNull
    public final String a() {
        String r0 = Build.MANUFACTURER;
        Intrinsics.d(r0, "Build.MANUFACTURER");
        return r0;
    }

    @NotNull
    public final String b() {
        String r0 = Build.MODEL;
        if (r0 == null) goto L32;
        int r2 = r0.length() - 1;
        int r5 = 0;
        boolean r6 = false;
    L5:
        if (r5 > r2) goto L21;
        if (r6 == true) goto L8;
        int r7 = r5;
    L10:
        if (r0.charAt(r7) > ' ') goto L12;
        boolean r8 = true;
    L13:
        if (r6 == false) goto L14;
        if (r8 == false) goto L21;
        r2 = r2 - 1;
        goto L5
    L14:
        if (r8 == false) goto L15;
        r5 = r5 + 1;
        goto L5
    L15:
        r6 = true;
        goto L5
    L12:
        r8 = false;
        goto L13
    L8:
        r7 = r2;
    L21:
        return new Regex("\\s*").replace(r0.subSequence(r5, r2 + 1).toString(), "");
    L32:
        return "";
    }
}
