package com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs;

import android.content.Context;
import android.text.TextUtils;
import android.util.Xml;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class NB extends com.bytedance.sdk.openadsdk.core.yiw.pvs.icD {
    public static final String yiw = null;

    static class pvs {
        String Jd;
        final List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> NB;
        com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs icD;
        String pvs;
        final List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> sUS;
        com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD vG;
        float yiw;

        public pvs() {
            this.NB = new ArrayList();
            this.sUS = new ArrayList();
            this.yiw = Float.MIN_VALUE;
        }

        public pvs(String r2, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r3, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD r4) {
            this.NB = new ArrayList();
            this.sUS = new ArrayList();
            this.yiw = Float.MIN_VALUE;
            pvs(r2, r3, r4);
        }

        public void icD(String r3) {
            this.sUS.add(new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r3).pvs());
        }

        public void pvs(String r3) {
            this.NB.add(new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r3).pvs());
        }

        public void pvs(String r1, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r2, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD r3) {
            this.pvs = r1;
            this.icD = r2;
            this.vG = r3;
        }
    }

    static {
    }

    public NB(Context r1, int r2, int r3) {
        super(r1, r2, r3);
    }

    private static List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> Jd(String r1) {
        return pvs(r1, false);
    }

    public static int icD(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L8;
        return Integer.MIN_VALUE;
    L8:
        return Integer.parseInt(r2);
    L7:
        return Integer.MIN_VALUE;
    }

    private com.bytedance.sdk.openadsdk.core.yiw.pvs icD(XmlPullParser r17, List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r18) throws XmlPullParserException, IOException {
        if (this.pvs < 5) goto L6;
        pvs(r17);
        return null;
    L6:
        com.bytedance.sdk.openadsdk.core.yiw.Jd r3 = new com.bytedance.sdk.openadsdk.core.yiw.Jd(null);
        String r6 = null;
        com.bytedance.sdk.openadsdk.core.yiw.vG r7 = null;
    L8:
        if (r17.getEventType() == 3) goto L10;
    L19:
        r17.next();
        byte r11 = 2;
        if (r17.getEventType() != 2) goto L8;
        String r8 = r17.getName();
        r8.hashCode();
        switch(r8.hashCode()) {
            case -587420703: goto L44;
            case 67232232: goto L40;
            case 611554000: goto L37;
            case 1150879268: goto L33;
            case 2107600959: goto L29;
            case 2114088489: goto L25;
            default: goto L23;
        };
    L23:
        r11 = -1;
    L47:
        switch(r11) {
            case 0: goto L54;
            case 1: goto L53;
            case 2: goto L52;
            case 3: goto L51;
            case 4: goto L50;
            case 5: goto L49;
            default: goto L8;
        };
    L49:
        r3.pvs(pvs(r17, r8));
        goto L8
    L50:
        r3.yiw(pvs(r17, "ClickTracking"));
        goto L8
    L51:
        r7 = com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs.pvs.pvs(this.icD, r17);
        goto L8
    L52:
        vG.pvs(r17, r3);
        goto L8
    L53:
        r18.add(new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(icD(r17, "Error")).pvs());
        goto L8
    L54:
        String r4 = icD(icD(r17, "VASTAdTagURI"), r18);
        if (TextUtils.isEmpty(r4) == true) goto L56;
        r6 = r4;
        goto L8
    L56:
        pvs(r17, "Wrapper", 3);
        this.NB = -2;
        return null;
    L25:
        if (r8.equals("Impression") == false) goto L23;
        r11 = 5;
        goto L47
    L29:
        if (r8.equals("ClickTracking") == false) goto L23;
        r11 = 4;
        goto L47
    L33:
        if (r8.equals("CompanionAds") == false) goto L23;
        r11 = 3;
        goto L47
    L37:
        if (r8.equals("TrackingEvents") == true) goto L47;
    L40:
        if (r8.equals("Error") == false) goto L23;
        r11 = 1;
        goto L47
    L44:
        if (r8.equals("VASTAdTagURI") == false) goto L23;
        r11 = 0;
        goto L47
    L10:
        if ("Wrapper".equals(r17.getName()) == false) goto L19;
        com.bytedance.sdk.openadsdk.core.yiw.pvs r1 = pvs(r6, r18);
        if (r1 != null) goto L15;
    L18:
        return r1;
    L15:
        if (r1.vG() != null) goto L17;
        r1.pvs(r7);
    L17:
        r1.pvs().pvs(r3);
        goto L18
    }

    public static String icD(XmlPullParser r3, String r4) throws IOException, XmlPullParserException {
        String r0 = yiw;
        r3.require(2, r0, r4);
        if (r3.next() != 4) goto L5;
        String r1 = r3.getText().trim();
        r3.nextTag();
    L6:
        r3.require(3, r0, r4);
        return r1;
    L5:
        r1 = "";
        goto L6
    }

    private com.bytedance.sdk.openadsdk.core.yiw.pvs pvs(XmlPullParser r14, List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r15) throws IOException, XmlPullParserException {
        r14.require(2, yiw, "VAST");
        boolean r3 = false;
        String r4 = null;
    L4:
        if (r14.next() == 1) goto L38;
        if (r14.getEventType() != 2) goto L4;
        String r5 = r14.getName();
        if ("Error".equals(r5) == true) goto L9;
        if ("Ad".equals(r5) == true) goto L13;
        pvs(r14);
        goto L4
    L13:
        if (pvs(r14.getAttributeValue(yiw, "sequence")) == true) goto L15;
        pvs(r14);
    L36:
        r3 = true;
    L15:
        if (r14.next() != 3) goto L19;
        if ("Ad".equals(r14.getName()) == true) goto L36;
    L19:
        if (r14.getEventType() != 2) goto L15;
        String r6 = r14.getName();
        if ("InLine".equals(r6) == true) goto L22;
        if ("Wrapper".equals(r6) == true) goto L31;
        pvs(r14);
        goto L15
    L31:
        com.bytedance.sdk.openadsdk.core.yiw.pvs r7 = icD(r14, r15);
        if (r7 == null) goto L15;
        return r7;
    L22:
        com.bytedance.sdk.openadsdk.core.yiw.pvs r8 = icD.pvs(this.icD, r14, r15, this.vG, this.Jd);
        if (r8 == null) goto L15;
        if (TextUtils.isEmpty(r8.yiw()) == false) goto L28;
        this.NB = -6;
        return null;
    L28:
        return r8;
    L9:
        r4 = icD(r14, r5);
        goto L4
    L38:
        if (r3 == true) goto L41;
        this.NB = -4;
        vG(r4);
    L41:
        if (this.NB != 0) goto L43;
        this.NB = -5;
    L43:
        return null;
    }

    private static List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> pvs(String r1, boolean r2) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return new ArrayList();
    L7:
        return Collections.singletonList(new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r1).pvs(r2).pvs());
    }

    public static List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> pvs(XmlPullParser r0, String r1) throws IOException, XmlPullParserException {
        return Jd(icD(r0, r1));
    }

    private void pvs(com.bytedance.sdk.openadsdk.core.yiw.pvs r3) {
        if (this.sUS != null) goto L5;
        this.sUS = new com.bytedance.sdk.openadsdk.core.yiw.pvs.icD.pvs();
    L5:
        com.bytedance.sdk.openadsdk.core.yiw.pvs.icD.pvs r0 = this.sUS;
        r0.pvs = this.NB;
        r0.icD = this.pvs;
        if (r3 != null) goto L8;
        return;
    L8:
        if (r3.pvs().icD.size() > 0) goto L10;
        boolean r4 = true;
    L11:
        r0.vG = r4;
        return;
    L10:
        r4 = false;
        goto L11
    }

    public static void pvs(XmlPullParser r4) throws XmlPullParserException, IOException {
        if (r4.getEventType() != 2) goto L15;
        int r0 = 1;
    L5:
        if (r0 == 0) goto L13;
        int r2 = r4.next();
        if (r2 != 2) goto L9;
        r0 = r0 + 1;
        goto L5
    L9:
        if (r2 != 3) goto L5;
        r0 = r0 - 1;
        goto L5
    L13:
        return;
    L15:
        throw new IllegalStateException();
    }

    public static void pvs(XmlPullParser r2, String r3, int r4) throws XmlPullParserException, IOException {
    L3:
        if (r2.getEventType() == 1) goto L9;
        if (r3.equals(r2.getName()) == false) goto L8;
        if (r2.getEventType() != r4) goto L8;
        return;
    L8:
        r2.next();
        goto L3
    }

    private void vG(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        List r6 = Collections.singletonList(new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r5).pvs());
        if (this.pvs <= 0) goto L8;
        com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs r0 = com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs.Jd;
    L9:
        com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(r6, r0, -1, null), null);
        return;
    L8:
        r0 = com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs.yiw;
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.core.yiw.pvs.icD
    public com.bytedance.sdk.openadsdk.core.yiw.pvs pvs(String r6, List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r7) {
        this.NB = 0;
        ByteArrayInputStream r3 = null;
        if (this.icD != null) goto L8;
        int r8 = -1;
    L5:
        this.NB = r8;
        return null;
    L8:
        if (TextUtils.isEmpty(r6) == false) goto L40;
        r8 = -2;
        goto L5
    L40:
        ByteArrayInputStream r2 = new ByteArrayInputStream(r6.getBytes("UTF-8"));     // Catch: Throwable -> L14 Exception -> L16
        XmlPullParser r9 = Xml.newPullParser();     // Catch: Exception -> L28 Throwable -> L22
        r9.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);     // Catch: Exception -> L28 Throwable -> L22
        r9.setInput(r2, "UTF-8");     // Catch: Exception -> L28 Throwable -> L22
        r9.nextTag();     // Catch: Exception -> L28 Throwable -> L22
        com.bytedance.sdk.openadsdk.core.yiw.pvs r10 = pvs(r9, r7);     // Catch: Exception -> L28 Throwable -> L22
        pvs(r10);     // Catch: Exception -> L28 Throwable -> L22
        r2.close();     // Catch: IOException -> L27
    L13:
        return r10;
    L22:
        th = th;
        r3 = r2;
    L24:
        if (r3 != null) goto L38;
    L26:
        throw th;
    L38:
        r3.close();     // Catch: IOException -> L30
    L18:
        this.NB = -3;     // Catch: Throwable -> L22
        pvs(null);     // Catch: Throwable -> L22
        if (r2 != null) goto L31;
    L21:
        return null;
    L31:
        r2.close();     // Catch: IOException -> L29
        goto L21
    L16:
        r2 = null;
    L14:
        th = th;
        goto L24
    }
}
