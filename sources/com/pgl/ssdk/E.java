package com.pgl.ssdk;

import android.content.Context;
import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class E extends G {
    private Context n;

    public E(Context r1, String r2) {
        super(r1, null);
        this.n = r1;
        this.b = F.a() + b();
    }

    @Override // com.pgl.ssdk.G
    public boolean a(int r2, byte[] r3) {
        if (r2 != 200) goto L13;
        if (r3 == null) goto L14;
        if (r3.length <= 0) goto L15;
        ((Integer) com.pgl.ssdk.ces.a.meta(223, null, r3)).intValue();     // Catch: Throwable -> L10
        return true;
    L15:
        return true;
    L16:
        return true;
    L14:
        return true;
    L13:
        return true;
    }

    public String b() {
        String r0 = "?os=0&ver=6.1.0.0.overseas-rc.2&mode=1&app_ver=" + String.valueOf(x.c(this.n));
        StringBuilder r1 = new StringBuilder();
        r1.append(r0);
        r1.append("&region=");
        if (Build.VERSION.SDK_INT < 24) goto L5;
        Locale r2 = androidx.browser.customtabs.g.a(androidx.core.os.e.a(), 0);
    L6:
        r1.append(r2.getLanguage());
        return (r1.toString() + "&did=" + com.pgl.ssdk.ces.c.e()) + "&aid=" + com.pgl.ssdk.ces.c.d();
    L5:
        r2 = Locale.getDefault();
        goto L6
    }
}
