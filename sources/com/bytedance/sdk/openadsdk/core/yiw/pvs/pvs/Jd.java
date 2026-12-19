package com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.yiw.Wyp;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {
    public static Set<Wyp> pvs(XmlPullParser r15) throws XmlPullParserException, IOException {
        if (r15 == null) goto L4;
        HashSet r0 = new HashSet();
    L7:
        if (r15.next() == 3) goto L50;
        if (r15.getEventType() != 2) goto L7;
        if ("Verification".equals(r15.getName()) == true) goto L12;
        NB.pvs(r15);
        goto L7
    L12:
        String r1 = r15.getAttributeValue(NB.yiw, "vendor");
        String r5 = null;
        String r6 = null;
        String r7 = null;
    L14:
        if (r15.getEventType() == 3) goto L16;
    L23:
        r15.next();
        if (r15.getEventType() != 2) goto L14;
        String r8 = r15.getName();
        r8.hashCode();
        byte r10 = -1;
        switch(r8.hashCode()) {
            case 1335132887: goto L37;
            case 1561251035: goto L33;
            case 1749252741: goto L29;
            default: goto L40;
        };
    L40:
        switch(r10) {
            case 0: goto L47;
            case 1: goto L44;
            case 2: goto L42;
            default: goto L14;
        };
    L42:
        r6 = NB.icD(r15, "VerificationParameters");
        goto L14
    L44:
        if ("omid".equals(r15.getAttributeValue(NB.yiw, "apiFramework")) == false) goto L14;
        r5 = NB.icD(r15, "JavaScriptResource");
        goto L14
    L47:
        if ("verificationNotExecuted".equals(r15.getAttributeValue(NB.yiw, "event")) == false) goto L14;
        r7 = NB.icD(r15, "Tracking");
        goto L14
    L29:
        if (r8.equals("VerificationParameters") == false) goto L40;
        r10 = 2;
        goto L40
    L33:
        if (r8.equals("JavaScriptResource") == false) goto L40;
        r10 = 1;
        goto L40
    L37:
        if (r8.equals("Tracking") == false) goto L40;
        r10 = 0;
        goto L40
    L16:
        if ("Verification".equals(r15.getName()) == false) goto L23;
        if (TextUtils.isEmpty(r5) == true) goto L7;
        Wyp r2 = Wyp.pvs("omid", r5, r1, r6, r7);
        if (r2 == null) goto L7;
        r0.add(r2);
        goto L7
    L50:
        return r0;
    L4:
        return new HashSet();
    }
}
