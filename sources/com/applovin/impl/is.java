package com.applovin.impl;

import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
abstract class is {
    private static final String[] a = null;
    private static final String[] b = null;
    private static final String[] c = null;

    static {
        a = new String[]{"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
        b = new String[]{"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
        c = new String[]{"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
    }

    private static ab a(XmlPullParser r11) {
        String[] r0 = c;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L10;
        String r3 = hs.a(r11, r0[r2]);
        if (r3 != null) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        long r7 = Long.parseLong(r3);
        return ab.a(new hf.a("image/jpeg", "Primary", 0, 0), new hf.a("video/mp4", "MotionPhoto", r7, 0));
    L10:
        return ab.h();
    }

    private static ab a(XmlPullParser r13, String r14, String r15) {
        ab.a r0 = ab.f();
        String r1 = r14 + ":Item";
        String r16 = r14 + ":Directory";
    L3:
        r13.next();
        if (hs.c(r13, r1) == false) goto L20;
        String r7 = hs.a(r13, r15 + ":Mime");
        String r8 = hs.a(r13, r15 + ":Semantic");
        String r2 = hs.a(r13, r15 + ":Length");
        String r3 = hs.a(r13, r15 + ":Padding");
        if (r7 == null) goto L18;
        if (r8 == null) goto L18;
        if (r2 == null) goto L12;
        long r9 = Long.parseLong(r2);
    L13:
        if (r3 == null) goto L15;
        long r11 = Long.parseLong(r3);
    L16:
        r0.b(new hf.a(r7, r8, r9, r11));
        goto L20
    L15:
        r11 = 0;
        goto L16
    L12:
        r9 = 0;
    L18:
        return ab.h();
    L20:
        if (hs.b(r13, r16) == false) goto L3;
        return r0.a();
    }

    public static hf a(String r1) {
        return b(r1);
    L4:
        kc.d("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
        return null;
    }

    private static hf b(String r6) {
        XmlPullParser r0 = XmlPullParserFactory.newInstance().newPullParser();
        r0.setInput(new StringReader(r6));
        r0.next();
        if (hs.c(r0, "x:xmpmeta") == false) goto L26;
        long r3 = -9223372036854775807L;
        ab r1 = ab.h();
    L5:
        r0.next();
        if (hs.c(r0, "rdf:Description") == false) goto L12;
        if (b(r0) == false) goto L9;
        r3 = c(r0);
        r1 = a(r0);
    L19:
        if (hs.b(r0, "x:xmpmeta") == false) goto L5;
        if (r1.isEmpty() == false) goto L24;
        return null;
    L24:
        return new hf(r3, r1);
    L9:
        return null;
    L12:
        if (hs.c(r0, "Container:Directory") == false) goto L16;
        String r2 = "Container";
        String r5 = "Item";
    L14:
        r1 = a(r0, r2, r5);
        goto L19
    L16:
        if (hs.c(r0, "GContainer:Directory") == false) goto L19;
        r2 = "GContainer";
        r5 = "GContainerItem";
        goto L14
    L26:
        throw ah.a("Couldn't find xmp metadata", null);
    }

    private static boolean b(XmlPullParser r5) {
        String[] r0 = a;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L11;
        String r4 = hs.a(r5, r0[r3]);
        if (r4 != null) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        if (Integer.parseInt(r4) != 1) goto L14;
        return true;
    L14:
        return false;
    L11:
        return false;
    }

    private static long c(XmlPullParser r7) {
        String[] r0 = b;
        int r1 = r0.length;
        int r2 = 0;
    L4:
        if (r2 >= r1) goto L13;
        String r5 = hs.a(r7, r0[r2]);
        if (r5 != null) goto L7;
        r2 = r2 + 1;
        goto L4
    L7:
        long r3 = Long.parseLong(r5);
        if (r3 != (-1)) goto L11;
        return -9223372036854775807L;
    L11:
        return r3;
    L13:
        return -9223372036854775807L;
    }
}
