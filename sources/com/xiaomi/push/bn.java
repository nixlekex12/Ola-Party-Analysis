package com.xiaomi.push;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes4.dex */
public class bn {
    private XmlPullParser a;

    bn() {
        XmlPullParser r0 = XmlPullParserFactory.newInstance().newPullParser();     // Catch: XmlPullParserException -> L5
        this.a = r0;     // Catch: XmlPullParserException -> L5
        r0.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);     // Catch: XmlPullParserException -> L5
        return;
    }

    cj a(byte[] r4, bt r5) {
        this.a.setInput(new InputStreamReader(new ByteArrayInputStream(r4)));
        this.a.next();
        int r6 = this.a.getEventType();
        String r0 = this.a.getName();
        if (r6 == 2) goto L5;
        return null;
    L5:
        if (r0.equals(CrashHianalyticsData.MESSAGE) == false) goto L9;
        return cr.a(this.a);
    L9:
        if (r0.equals("iq") == false) goto L13;
        return cr.a(this.a, r5);
    L13:
        if (r0.equals("presence") == false) goto L17;
        return cr.m436a(this.a);
    L17:
        if (this.a.getName().equals("stream") == false) goto L20;
        return null;
    L20:
        if (this.a.getName().equals("error") == true) goto L27;
        if (this.a.getName().equals("warning") == false) goto L24;
        this.a.next();
        String r7 = this.a.getName();
        String r8 = "multi-login";
    L25:
        r7.equals(r8);
        return null;
    L24:
        r7 = this.a.getName();
        r8 = "bind";
        goto L25
    L27:
        throw new cd(cr.m437a(this.a));
    }
}
