package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultsXmlParser {
    public DefaultsXmlParser() {
    }

    public static Map<String, String> getDefaultsFromXml(Context r9, int r10) {
        HashMap r1 = new HashMap();
        Resources r11 = r9.getResources();     // Catch: Throwable -> L44 XmlPullParserException -> L46
        if (r11 != null) goto L7;
        Log.e("FirebaseRemoteConfig", "Could not find the resources of the current context while trying to set defaults from an XML.");     // Catch: Throwable -> L44 XmlPullParserException -> L46
        return r1;
    L7:
        XmlResourceParser r12 = r11.getXml(r10);     // Catch: Throwable -> L44 XmlPullParserException -> L46
        int r13 = r12.getEventType();     // Catch: Throwable -> L44 XmlPullParserException -> L46
        String r3 = null;
        String r4 = null;
        String r5 = null;
    L9:
        if (r13 == 1) goto L48;
        if (r13 != 2) goto L14;
        r3 = r12.getName();     // Catch: Throwable -> L44 XmlPullParserException -> L46
    L42:
        r13 = r12.next();     // Catch: Throwable -> L44 XmlPullParserException -> L46
        goto L9
    L14:
        if (r13 != 3) goto L24;
        if (r12.getName().equals("entry") == false) goto L22;
        if (r4 == null) goto L20;
        if (r5 == null) goto L20;
        r1.put(r4, r5);     // Catch: Throwable -> L44 XmlPullParserException -> L46
    L21:
        r4 = null;
        r5 = null;
    L20:
        Log.w("FirebaseRemoteConfig", "An entry in the defaults XML has an invalid key and/or value tag.");     // Catch: Throwable -> L44 XmlPullParserException -> L46
    L22:
        r3 = null;
        goto L42
    L24:
        if (r13 != 4) goto L42;
        if (r3 == null) goto L42;
        byte r14 = -1;
        int r7 = r3.hashCode();     // Catch: Throwable -> L44 XmlPullParserException -> L46
        if (r7 == 106079) goto L35;
        if (r7 == 111972721) goto L32;
    L37:
        if (r14 == 0) goto L41;
        if (r14 == 1) goto L40;
        Log.w("FirebaseRemoteConfig", "Encountered an unexpected tag while parsing the defaults XML.");     // Catch: Throwable -> L44 XmlPullParserException -> L46
        goto L42
    L40:
        r5 = r12.getText();     // Catch: Throwable -> L44 XmlPullParserException -> L46
        goto L42
    L41:
        r4 = r12.getText();     // Catch: Throwable -> L44 XmlPullParserException -> L46
        goto L42
    L32:
        if (r3.equals("value") == false) goto L37;
        r14 = 1;
        goto L37
    L35:
        if (r3.equals("key") == false) goto L37;
        r14 = 0;
    L48:
        return r1;
    L44:
        e = move-exception;
        Log.e("FirebaseRemoteConfig", "Encountered an error while parsing the defaults XML file.", e);
        goto L48
    }
}
