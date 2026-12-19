package com.facebook.ads.redexgen.X;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class IG {
    public static String A00(XmlPullParser r3, String r4) {
        int r2 = r3.getAttributeCount();
        int i = 0;
    L3:
        if (i >= r2) goto L9;
        if (r3.getAttributeName(i).equals(r4) == true) goto L7;
        i = i + 1;
        goto L3
    L7:
        return r3.getAttributeValue(i);
    L9:
        return null;
    }

    public static boolean A01(XmlPullParser r1) throws XmlPullParserException {
        if (r1.getEventType() != 3) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A02(XmlPullParser r1) throws XmlPullParserException {
        if (r1.getEventType() != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A03(XmlPullParser r1, String r2) throws XmlPullParserException {
        if (A01(r1) == true) goto L5;
    L8:
        return false;
    L5:
        if (r1.getName().equals(r2) == false) goto L8;
        return true;
    }

    public static boolean A04(XmlPullParser r1, String r2) throws XmlPullParserException {
        if (A02(r1) == true) goto L5;
    L8:
        return false;
    L5:
        if (r1.getName().equals(r2) == false) goto L8;
        return true;
    }
}
