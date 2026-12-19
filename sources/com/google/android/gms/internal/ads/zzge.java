package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzge {
    @Nullable
    public static String zza(XmlPullParser r3, String r4) {
        int r0 = r3.getAttributeCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        if (r3.getAttributeName(r1).equals(r4) == true) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return r3.getAttributeValue(r1);
    L9:
        return null;
    }

    public static boolean zzb(XmlPullParser r2, String r3) throws XmlPullParserException {
        if (r2.getEventType() == 3) goto L5;
        return false;
    L5:
        if (r2.getName().equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean zzc(XmlPullParser r2, String r3) throws XmlPullParserException {
        if (r2.getEventType() == 2) goto L5;
        return false;
    L5:
        if (r2.getName().equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }
}
