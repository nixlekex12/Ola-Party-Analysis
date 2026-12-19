package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import androidx.appcompat.app.d;
import androidx.browser.customtabs.f;
import androidx.browser.customtabs.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbs {
    private final Context zza;

    public zzbs(Context r1) {
        this.zza = r1;
    }

    private static String zzb(Locale r2) {
        String r0 = r2.getLanguage();
        if (r2.getCountry().isEmpty() == false) goto L5;
        String r3 = "";
    L7:
        return String.valueOf(r0).concat(r3);
    L5:
        r3 = "_".concat(String.valueOf(r2.getCountry()));
        goto L7
    }

    public final List zza() {
        Configuration r0 = this.zza.getResources().getConfiguration();
        if (Build.VERSION.SDK_INT < 24) goto L10;
        LocaleList r1 = d.a(r0);
        ArrayList r2 = new ArrayList(f.a(r1));
        int r3 = 0;
    L6:
        if (r3 >= f.a(r1)) goto L8;
        r2.add(zzb(g.a(r1, r3)));
        r3 = r3 + 1;
        goto L6
    L8:
        return r2;
    L10:
        return Collections.singletonList(zzb(r0.locale));
    }
}
