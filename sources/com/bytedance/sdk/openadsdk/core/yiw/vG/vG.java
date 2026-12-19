package com.bytedance.sdk.openadsdk.core.yiw.vG;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class vG {

    @NonNull
    private final Map<icD, String> icD;

    @NonNull
    private final List<String> pvs;

    public vG(@NonNull List<String> r3) {
        this.pvs = r3;
        HashMap r4 = new HashMap();
        this.icD = r4;
        r4.put(icD.vG, icD());
    }

    @NonNull
    private String icD() {
        return String.format(Locale.US, "%08d", new Object[]{Long.valueOf(Math.round(Math.random() * 1.0E8d))});
    }

    @NonNull
    private String icD(long r11) {
        Locale r0 = Locale.getDefault();
        TimeUnit r2 = TimeUnit.MILLISECONDS;
        return String.format(r0, "%02d:%02d:%02d.%03d", new Object[]{Long.valueOf(r2.toHours(r11)), Long.valueOf(r2.toMinutes(r11) % TimeUnit.HOURS.toMinutes(1)), Long.valueOf(r2.toSeconds(r11) % TimeUnit.MINUTES.toSeconds(1)), Long.valueOf(r11 % 1000)});
    }

    @NonNull
    public vG pvs(@Nullable long r4) {
        if (r4 < 0) goto L7;
        String r5 = icD(r4);
        if (TextUtils.isEmpty(r5) == true) goto L7;
        this.icD.put(icD.icD, r5);
    L7:
        return this;
    }

    @NonNull
    public vG pvs(@Nullable com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs r3) {
        if (r3 == null) goto L4;
        this.icD.put(icD.pvs, r3.pvs());
    L4:
        return this;
    }

    @NonNull
    public vG pvs(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L8;
    L6:
        return this;
    L8:
        r3 = URLEncoder.encode(r3, "UTF-8");     // Catch: Throwable -> L7
    L5:
        this.icD.put(icD.Jd, r3);
        goto L6
    }

    @NonNull
    public List<String> pvs() {
        ArrayList r0 = new ArrayList();
        Iterator<String> r1 = this.pvs.iterator();
    L4:
        if (r1.hasNext() == false) goto L14;
        String r2 = r1.next();
        if (TextUtils.isEmpty(r2) == true) goto L4;
        icD[] r3 = icD.values();
        int r4 = r3.length;
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L13;
        icD r6 = r3[r5];
        String r7 = this.icD.get(r6);
        if (r7 != null) goto L12;
        r7 = "";
    L12:
        r2 = r2.replaceAll("\\[" + r6.name() + "\\]", r7);
        r5 = r5 + 1;
        goto L8
    L13:
        r0.add(r2);
        goto L4
    L14:
        return r0;
    }
}
