package com.applovin.impl;

import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public abstract class hs {
    public static String a(XmlPullParser r3, String r4) {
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

    public static boolean a(XmlPullParser r1) {
        if (r1.getEventType() != 3) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean b(XmlPullParser r1) {
        if (r1.getEventType() != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean b(XmlPullParser r1, String r2) {
        if (a(r1) == true) goto L5;
    L7:
        return false;
    L5:
        if (r1.getName().equals(r2) == false) goto L7;
        return true;
    }

    public static boolean c(XmlPullParser r1, String r2) {
        if (b(r1) == true) goto L5;
    L7:
        return false;
    L5:
        if (r1.getName().equals(r2) == false) goto L7;
        return true;
    }
}
