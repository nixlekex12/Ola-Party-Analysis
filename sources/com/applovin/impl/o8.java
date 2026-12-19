package com.applovin.impl;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class o8 {
    public static int a(Uri r6) {
        String r7 = r6.getLastPathSegment();
        if (r7 != null) goto L6;
        return -1;
    L6:
        if (r7.endsWith(".ac3") == false) goto L8;
        return 0;
    L8:
        if (r7.endsWith(".ec3") == false) goto L11;
        return 0;
    L11:
        if (r7.endsWith(".ac4") == false) goto L15;
        return 1;
    L15:
        if (r7.endsWith(".adts") == false) goto L17;
        return 2;
    L17:
        if (r7.endsWith(".aac") == false) goto L20;
        return 2;
    L20:
        if (r7.endsWith(".amr") == false) goto L24;
        return 3;
    L24:
        if (r7.endsWith(".flac") == false) goto L27;
        return 4;
    L27:
        if (r7.endsWith(".flv") == false) goto L30;
        return 5;
    L30:
        if (r7.startsWith(".mk", r7.length() - 4) == false) goto L32;
        return 6;
    L32:
        if (r7.endsWith(".webm") == false) goto L35;
        return 6;
    L35:
        if (r7.endsWith(".mp3") == false) goto L39;
        return 7;
    L39:
        if (r7.endsWith(".mp4") == false) goto L41;
        return 8;
    L41:
        if (r7.startsWith(".m4", r7.length() - 4) == false) goto L43;
        return 8;
    L43:
        if (r7.startsWith(".mp4", r7.length() - 5) == false) goto L45;
        return 8;
    L45:
        if (r7.startsWith(".cmf", r7.length() - 5) == false) goto L48;
        return 8;
    L48:
        if (r7.startsWith(".og", r7.length() - 4) == false) goto L50;
        return 9;
    L50:
        if (r7.endsWith(".opus") == false) goto L53;
        return 9;
    L53:
        if (r7.endsWith(".ps") == false) goto L55;
        return 10;
    L55:
        if (r7.endsWith(".mpeg") == false) goto L57;
        return 10;
    L57:
        if (r7.endsWith(".mpg") == false) goto L59;
        return 10;
    L59:
        if (r7.endsWith(".m2p") == false) goto L62;
        return 10;
    L62:
        if (r7.endsWith(".ts") == false) goto L64;
        return 11;
    L64:
        if (r7.startsWith(".ts", r7.length() - 4) == false) goto L67;
        return 11;
    L67:
        if (r7.endsWith(".wav") == false) goto L69;
        return 12;
    L69:
        if (r7.endsWith(".wave") == false) goto L72;
        return 12;
    L72:
        if (r7.endsWith(".vtt") == false) goto L74;
        return 13;
    L74:
        if (r7.endsWith(".webvtt") == false) goto L77;
        return 13;
    L77:
        if (r7.endsWith(".jpg") == false) goto L79;
        return 14;
    L79:
        if (r7.endsWith(".jpeg") == true) goto L102;
        return -1;
    L102:
        return 14;
    }

    public static int a(String r17) {
        if (r17 != null) goto L5;
        return -1;
    L5:
        String r1 = df.j(r17);
        r1.hashCode();
        switch(r1.hashCode()) {
            case -2123537834: goto L101;
            case -1662384011: goto L97;
            case -1662384007: goto L93;
            case -1662095187: goto L89;
            case -1606874997: goto L85;
            case -1487394660: goto L81;
            case -1248337486: goto L77;
            case -1004728940: goto L73;
            case -387023398: goto L69;
            case -43467528: goto L65;
            case 13915911: goto L61;
            case 187078296: goto L57;
            case 187078297: goto L53;
            case 187078669: goto L49;
            case 187090232: goto L45;
            case 187091926: goto L41;
            case 187099443: goto L37;
            case 1331848029: goto L33;
            case 1503095341: goto L29;
            case 1504578661: goto L25;
            case 1504619009: goto L21;
            case 1504831518: goto L17;
            case 1505118770: goto L13;
            case 2039520277: goto L9;
            default: goto L7;
        };
    L7:
        byte r2 = -1;
    L104:
        switch(r2) {
            case 0: goto L119;
            case 1: goto L118;
            case 2: goto L117;
            case 3: goto L116;
            case 4: goto L115;
            case 5: goto L114;
            case 6: goto L113;
            case 7: goto L112;
            case 8: goto L116;
            case 9: goto L116;
            case 10: goto L111;
            case 11: goto L119;
            case 12: goto L110;
            case 13: goto L115;
            case 14: goto L113;
            case 15: goto L109;
            case 16: goto L108;
            case 17: goto L113;
            case 18: goto L115;
            case 19: goto L119;
            case 20: goto L107;
            case 21: goto L106;
            case 22: goto L116;
            case 23: goto L116;
            default: goto L105;
        };
    L105:
        return -1;
    L106:
        return 7;
    L107:
        return 4;
    L108:
        return 12;
    L109:
        return 9;
    L110:
        return 1;
    L111:
        return 5;
    L112:
        return 13;
    L113:
        return 8;
    L114:
        return 14;
    L115:
        return 3;
    L116:
        return 6;
    L117:
        return 11;
    L118:
        return 10;
    L119:
        return 0;
    L9:
        if (r1.equals("video/x-matroska") == false) goto L7;
        r2 = 23;
        goto L104
    L13:
        if (r1.equals("audio/webm") == false) goto L7;
        r2 = 22;
        goto L104
    L17:
        if (r1.equals("audio/mpeg") == false) goto L7;
        r2 = 21;
        goto L104
    L21:
        if (r1.equals("audio/flac") == false) goto L7;
        r2 = 20;
        goto L104
    L25:
        if (r1.equals("audio/eac3") == false) goto L7;
        r2 = 19;
        goto L104
    L29:
        if (r1.equals("audio/3gpp") == false) goto L7;
        r2 = 18;
        goto L104
    L33:
        if (r1.equals("video/mp4") == false) goto L7;
        r2 = 17;
        goto L104
    L37:
        if (r1.equals("audio/wav") == false) goto L7;
        r2 = 16;
        goto L104
    L41:
        if (r1.equals("audio/ogg") == false) goto L7;
        r2 = 15;
        goto L104
    L45:
        if (r1.equals("audio/mp4") == false) goto L7;
        r2 = 14;
        goto L104
    L49:
        if (r1.equals("audio/amr") == false) goto L7;
        r2 = 13;
        goto L104
    L53:
        if (r1.equals("audio/ac4") == false) goto L7;
        r2 = 12;
        goto L104
    L57:
        if (r1.equals("audio/ac3") == false) goto L7;
        r2 = 11;
        goto L104
    L61:
        if (r1.equals("video/x-flv") == false) goto L7;
        r2 = 10;
        goto L104
    L65:
        if (r1.equals("application/webm") == false) goto L7;
        r2 = 9;
        goto L104
    L69:
        if (r1.equals("audio/x-matroska") == false) goto L7;
        r2 = 8;
        goto L104
    L73:
        if (r1.equals("text/vtt") == false) goto L7;
        r2 = 7;
        goto L104
    L77:
        if (r1.equals("application/mp4") == false) goto L7;
        r2 = 6;
        goto L104
    L81:
        if (r1.equals("image/jpeg") == false) goto L7;
        r2 = 5;
        goto L104
    L85:
        if (r1.equals("audio/amr-wb") == false) goto L7;
        r2 = 4;
        goto L104
    L89:
        if (r1.equals("video/webm") == false) goto L7;
        r2 = 3;
        goto L104
    L93:
        if (r1.equals("video/mp2t") == false) goto L7;
        r2 = 2;
        goto L104
    L97:
        if (r1.equals("video/mp2p") == false) goto L7;
        r2 = 1;
        goto L104
    L101:
        if (r1.equals("audio/eac3-joc") == false) goto L7;
        r2 = 0;
        goto L104
    }

    public static int a(Map r1) {
        List r2 = (List) r1.get("Content-Type");
        if (r2 != null) goto L5;
    L8:
        String r3 = null;
    L10:
        return a(r3);
    L5:
        if (r2.isEmpty() == true) goto L8;
        r3 = (String) r2.get(0);
        goto L10
    }
}
