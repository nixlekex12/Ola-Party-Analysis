package com.xiaomi.push.service;

import com.xiaomi.push.cp;
import com.xiaomi.push.cq;
import com.xiaomi.push.cu;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes4.dex */
public class k implements cp {
    public k() {
    }

    public static com.xiaomi.push.cg a(XmlPullParser r10) {
        if (r10.getEventType() == 2) goto L5;
        return null;
    L5:
        String r4 = r10.getName();
        String r5 = r10.getNamespace();
        if (r10.getAttributeCount() <= 0) goto L12;
        String[] r0 = new String[r10.getAttributeCount()];
        String[] r3 = new String[r10.getAttributeCount()];
        int r6 = 0;
    L9:
        if (r6 >= r10.getAttributeCount()) goto L11;
        r0[r6] = r10.getAttributeName(r6);
        r3[r6] = cu.b(r10.getAttributeValue(r6));
        r6 = r6 + 1;
        goto L9
    L11:
        String[] r7 = r0;
        String r8 = null;
        ArrayList r9 = null;
        String[] r11 = r3;
    L13:
        int r1 = r10.next();
        if (r1 == 3) goto L25;
        if (r1 == 4) goto L17;
        if (r1 != 2) goto L13;
        if (r9 != null) goto L21;
        r9 = new ArrayList();
    L21:
        com.xiaomi.push.cg r2 = a(r10);
        if (r2 == null) goto L13;
        r9.add(r2);
        goto L13
    L17:
        r8 = r10.getText().trim();
        goto L13
    L25:
        return new com.xiaomi.push.cg(r4, r5, r7, r11, r8, r9);
    L12:
        r7 = null;
        r11 = null;
        r8 = null;
        r9 = null;
        goto L13
    }

    public void a() {
        cq.a().a("all", "xm:chat", this);
    }

    public com.xiaomi.push.cg b(XmlPullParser r4) {
        int r0 = r4.getEventType();
    L4:
        if (r0 == 1) goto L7;
        if (r0 == 2) goto L7;
        r0 = r4.next();
    L7:
        if (r0 == 2) goto L9;
        return null;
    L9:
        return a(r4);
    }
}
