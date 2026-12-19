package com.google.android.play.core.splitinstall;

import android.util.Log;
import androidx.annotation.Nullable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
final class zzbg {
    @Nullable
    static final zzk zza(XmlPullParser r5, zzi r6) {
    L45:
    L38:
        e = move-exception;
        Log.e("SplitInstall", "Error while parsing splits.xml", e);
        return null;
    L3:
        if (r5.next() == 1) goto L36;
        if (r5.getEventType() != 2) goto L45;
        if (r5.getName().equals("splits") == false) goto L8;
    L10:
        if (r5.next() == 3) goto L45;
        if (r5.getEventType() != 2) goto L10;
        if (r5.getName().equals("module") == false) goto L35;
        String r0 = zzb("name", r5, r6);     // Catch: Throwable -> L38 IOException -> L40 XmlPullParserException -> L42
        if (r0 == null) goto L35;
    L18:
        if (r5.next() == 3) goto L10;
        if (r5.getEventType() != 2) goto L18;
        if (r5.getName().equals("language") == false) goto L23;
    L25:
        if (r5.next() == 3) goto L18;
        if (r5.getEventType() != 2) goto L25;
        if (r5.getName().equals("entry") == true) goto L30;
        zzc(r5, r6);     // Catch: Throwable -> L38 IOException -> L40 XmlPullParserException -> L42
        goto L25
    L30:
        String r3 = zzb("key", r5, r6);     // Catch: Throwable -> L38 IOException -> L40 XmlPullParserException -> L42
        String r4 = zzb("split", r5, r6);     // Catch: Throwable -> L38 IOException -> L40 XmlPullParserException -> L42
        zzc(r5, r6);     // Catch: Throwable -> L38 IOException -> L40 XmlPullParserException -> L42
        if (r3 == null) goto L25;
        if (r4 == null) goto L25;
        r6.zza(r0, r3, r4);     // Catch: Throwable -> L38 IOException -> L40 XmlPullParserException -> L42
        goto L25
    L23:
        zzc(r5, r6);     // Catch: Throwable -> L38 IOException -> L40 XmlPullParserException -> L42
    L35:
        zzc(r5, r6);     // Catch: Throwable -> L38 IOException -> L40 XmlPullParserException -> L42
        goto L10
    L8:
        zzc(r5, r6);     // Catch: Throwable -> L38 IOException -> L40 XmlPullParserException -> L42
        goto L45
    L36:
        return r6.zzb();
    }

    @Nullable
    private static final String zzb(String r1, XmlPullParser r2, zzi r3) {
        int r4 = 0;
    L4:
        if (r4 >= r2.getAttributeCount()) goto L10;
        if (r2.getAttributeName(r4).equals(r1) == true) goto L8;
        r4 = r4 + 1;
        goto L4
    L8:
        return r2.getAttributeValue(r4);
    L10:
        return null;
    }

    private static final void zzc(XmlPullParser r2, zzi r3) throws IOException, XmlPullParserException {
        int r4 = 1;
    L3:
        if (r4 == 0) goto L11;
        int r0 = r2.next();
        if (r0 != 2) goto L7;
        r4 = r4 + 1;
        goto L3
    L7:
        if (r0 != 3) goto L3;
        r4 = r4 - 1;
        goto L3
    }
}
