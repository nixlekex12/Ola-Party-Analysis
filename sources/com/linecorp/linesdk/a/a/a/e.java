package com.linecorp.linesdk.a.a.a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Locale;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
final class e {

    @Nullable
    private final PackageInfo a;

    @NonNull
    private final String b;

    @Nullable
    private String c;

    e(@NonNull Context r1, @NonNull String r2) {
        this.a = a(r1);
        this.b = r2;
    }

    @Nullable
    private static PackageInfo a(@NonNull Context r2) {
        return r2.getPackageManager().getPackageInfo(r2.getPackageName(), TJ.FLAG_FORCESSE3);
    L5:
        throw null;
    }

    @NonNull
    public final String b() {
        String r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        PackageInfo r1 = this.a;
        String r2 = "UNK";
        if (r1 != null) goto L8;
        String r3 = "UNK";
    L9:
        if (r1 == null) goto L12;
        r2 = r1.versionName;
    L12:
        Locale r4 = Locale.getDefault();
        String r5 = r3 + "/" + r2 + " ChannelSDK/" + this.b + " (Linux; U; Android " + Build.VERSION.RELEASE + "; " + r4.getLanguage() + "-" + r4.getCountry() + "; " + Build.MODEL + " Build/" + Build.ID + ")";
        this.c = r5;
        return r5;
    L8:
        r3 = r1.packageName;
        goto L9
    }
}
