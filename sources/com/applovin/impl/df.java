package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class df {
    private static final ArrayList a = null;
    private static final Pattern b = null;

    static final class a {
        public final int a;
        public final int b;

        public a(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public int a() {
            int r0 = this.b;
            if (r0 != 2) goto L5;
            return 10;
        L5:
            if (r0 != 5) goto L7;
            return 11;
        L7:
            if (r0 != 29) goto L9;
            return 12;
        L9:
            if (r0 != 42) goto L11;
            return 16;
        L11:
            if (r0 != 22) goto L13;
            return 1073741824;
        L13:
            if (r0 == 23) goto L16;
            return 0;
        L16:
            return 15;
        }
    }

    static {
        a = new ArrayList();
        b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");
    }

    public static String a(int r1) {
        if (r1 != 32) goto L5;
        return "video/mp4v-es";
    L5:
        if (r1 != 33) goto L7;
        return "video/avc";
    L7:
        if (r1 != 35) goto L9;
        return "video/hevc";
    L9:
        if (r1 != 64) goto L11;
        return "audio/mp4a-latm";
    L11:
        if (r1 != 163) goto L13;
        return "video/wvc1";
    L13:
        if (r1 != 177) goto L15;
        return "video/x-vnd.on2.vp9";
    L15:
        if (r1 != 165) goto L17;
        return "audio/ac3";
    L17:
        if (r1 == 166) goto L36;
        switch(r1) {
            case 96: goto L26;
            case 97: goto L26;
            case 98: goto L26;
            case 99: goto L26;
            case 100: goto L26;
            case 101: goto L26;
            case 102: goto L52;
            case 103: goto L52;
            case 104: goto L52;
            case 105: goto L24;
            case 106: goto L22;
            case 107: goto L24;
            default: goto L19;
        };
    L19:
        switch(r1) {
            case 169: goto L34;
            case 170: goto L32;
            case 171: goto L32;
            case 172: goto L34;
            case 173: goto L30;
            case 174: goto L28;
            default: goto L20;
        };
    L20:
        return null;
    L28:
        return "audio/ac4";
    L30:
        return "audio/opus";
    L32:
        return "audio/vnd.dts.hd";
    L34:
        return "audio/vnd.dts";
    L22:
        return "video/mpeg";
    L24:
        return "audio/mpeg";
    L26:
        return "video/mpeg2";
    L52:
        return "audio/mp4a-latm";
    L36:
        return "audio/eac3";
    }

    private static String a(String r2) {
        ArrayList r3 = a;
        if (r3.size() > 0) goto L5;
        return null;
    L5:
        b8.a(r3.get(0));
        throw null;
    }

    public static boolean a(String r4, String r5) {
        if (r4 != null) goto L5;
        return false;
    L5:
        byte r1 = -1;
        switch(r4.hashCode()) {
            case -2123537834: goto L49;
            case -432837260: goto L45;
            case -432837259: goto L41;
            case -53558318: goto L37;
            case 187078296: goto L33;
            case 187094639: goto L29;
            case 1504578661: goto L25;
            case 1504619009: goto L21;
            case 1504831518: goto L17;
            case 1903231877: goto L13;
            case 1903589369: goto L9;
            default: goto L52;
        };
    L52:
        switch(r1) {
            case 0: goto L65;
            case 1: goto L65;
            case 2: goto L65;
            case 3: goto L54;
            case 4: goto L65;
            case 5: goto L65;
            case 6: goto L65;
            case 7: goto L65;
            case 8: goto L65;
            case 9: goto L65;
            case 10: goto L65;
            default: goto L53;
        };
    L53:
        return false;
    L54:
        if (r5 != null) goto L56;
        return false;
    L56:
        a r6 = c(r5);
        if (r6 != null) goto L59;
        return false;
    L59:
        int r7 = r6.a();
        if (r7 != 0) goto L62;
        return false;
    L62:
        if (r7 == 16) goto L67;
        return true;
    L67:
        return false;
    L65:
        return true;
    L9:
        if (r4.equals("audio/g711-mlaw") == false) goto L52;
        r1 = 10;
        goto L52
    L13:
        if (r4.equals("audio/g711-alaw") == false) goto L52;
        r1 = 9;
        goto L52
    L17:
        if (r4.equals("audio/mpeg") == false) goto L52;
        r1 = 8;
        goto L52
    L21:
        if (r4.equals("audio/flac") == false) goto L52;
        r1 = 7;
        goto L52
    L25:
        if (r4.equals("audio/eac3") == false) goto L52;
        r1 = 6;
        goto L52
    L29:
        if (r4.equals("audio/raw") == false) goto L52;
        r1 = 5;
        goto L52
    L33:
        if (r4.equals("audio/ac3") == false) goto L52;
        r1 = 4;
        goto L52
    L37:
        if (r4.equals("audio/mp4a-latm") == false) goto L52;
        r1 = 3;
        goto L52
    L41:
        if (r4.equals("audio/mpeg-L2") == false) goto L52;
        r1 = 2;
        goto L52
    L45:
        if (r4.equals("audio/mpeg-L1") == false) goto L52;
        r1 = 1;
        goto L52
    L49:
        if (r4.equals("audio/eac3-joc") == false) goto L52;
        r1 = 0;
        goto L52
    }

    public static int b(String r7, String r8) {
        r7.hashCode();
        byte r6 = -1;
        switch(r7.hashCode()) {
            case -2123537834: goto L38;
            case -1095064472: goto L34;
            case -53558318: goto L30;
            case 187078296: goto L26;
            case 187078297: goto L22;
            case 1504578661: goto L18;
            case 1504831518: goto L14;
            case 1505942594: goto L10;
            case 1556697186: goto L6;
            default: goto L41;
        };
    L41:
        switch(r6) {
            case 0: goto L60;
            case 1: goto L59;
            case 2: goto L52;
            case 3: goto L51;
            case 4: goto L49;
            case 5: goto L48;
            case 6: goto L46;
            case 7: goto L45;
            case 8: goto L43;
            default: goto L42;
        };
    L42:
        return 0;
    L43:
        return 14;
    L45:
        return 8;
    L46:
        return 9;
    L48:
        return 6;
    L49:
        return 17;
    L51:
        return 5;
    L52:
        if (r8 != null) goto L54;
        return 0;
    L54:
        a r9 = c(r8);
        if (r9 != null) goto L58;
        return 0;
    L58:
        return r9.a();
    L59:
        return 7;
    L60:
        return 18;
    L6:
        if (r7.equals("audio/true-hd") == false) goto L41;
        r6 = 8;
        goto L41
    L10:
        if (r7.equals("audio/vnd.dts.hd") == false) goto L41;
        r6 = 7;
        goto L41
    L14:
        if (r7.equals("audio/mpeg") == false) goto L41;
        r6 = 6;
        goto L41
    L18:
        if (r7.equals("audio/eac3") == false) goto L41;
        r6 = 5;
        goto L41
    L22:
        if (r7.equals("audio/ac4") == false) goto L41;
        r6 = 4;
        goto L41
    L26:
        if (r7.equals("audio/ac3") == false) goto L41;
        r6 = 3;
        goto L41
    L30:
        if (r7.equals("audio/mp4a-latm") == false) goto L41;
        r6 = 2;
        goto L41
    L34:
        if (r7.equals("audio/vnd.dts") == false) goto L41;
        r6 = 1;
        goto L41
    L38:
        if (r7.equals("audio/eac3-joc") == false) goto L41;
        r6 = 0;
        goto L41
    }

    public static String b(String r2) {
        String r0 = null;
        if (r2 != null) goto L5;
        return null;
    L5:
        String r3 = Ascii.toLowerCase(r2.trim());
        if (r3.startsWith("avc1") == false) goto L8;
        return "video/avc";
    L8:
        if (r3.startsWith("avc3") == false) goto L11;
        return "video/avc";
    L11:
        if (r3.startsWith("hev1") == false) goto L13;
        return "video/hevc";
    L13:
        if (r3.startsWith("hvc1") == false) goto L16;
        return "video/hevc";
    L16:
        if (r3.startsWith("dvav") == false) goto L18;
        return "video/dolby-vision";
    L18:
        if (r3.startsWith("dva1") == false) goto L20;
        return "video/dolby-vision";
    L20:
        if (r3.startsWith("dvhe") == false) goto L22;
        return "video/dolby-vision";
    L22:
        if (r3.startsWith("dvh1") == false) goto L25;
        return "video/dolby-vision";
    L25:
        if (r3.startsWith("av01") == false) goto L29;
        return "video/av01";
    L29:
        if (r3.startsWith("vp9") == false) goto L31;
        return "video/x-vnd.on2.vp9";
    L31:
        if (r3.startsWith("vp09") == false) goto L34;
        return "video/x-vnd.on2.vp9";
    L34:
        if (r3.startsWith("vp8") == false) goto L36;
        return "video/x-vnd.on2.vp8";
    L36:
        if (r3.startsWith("vp08") == false) goto L39;
        return "video/x-vnd.on2.vp8";
    L39:
        if (r3.startsWith("mp4a") == false) goto L49;
        if (r3.startsWith("mp4a.") == false) goto L45;
        a r4 = c(r3);
        if (r4 == null) goto L45;
        r0 = a(r4.a);
    L45:
        if (r0 != null) goto L143;
        return "audio/mp4a-latm";
    L143:
        return r0;
    L49:
        if (r3.startsWith("mha1") == false) goto L53;
        return "audio/mha1";
    L53:
        if (r3.startsWith("mhm1") == false) goto L57;
        return "audio/mhm1";
    L57:
        if (r3.startsWith("ac-3") == false) goto L59;
        return "audio/ac3";
    L59:
        if (r3.startsWith("dac3") == false) goto L62;
        return "audio/ac3";
    L62:
        if (r3.startsWith("ec-3") == false) goto L64;
        return "audio/eac3";
    L64:
        if (r3.startsWith("dec3") == false) goto L67;
        return "audio/eac3";
    L67:
        if (r3.startsWith("ec+3") == false) goto L71;
        return "audio/eac3-joc";
    L71:
        if (r3.startsWith("ac-4") == false) goto L73;
        return "audio/ac4";
    L73:
        if (r3.startsWith("dac4") == false) goto L76;
        return "audio/ac4";
    L76:
        if (r3.startsWith("dtsc") == false) goto L80;
        return "audio/vnd.dts";
    L80:
        if (r3.startsWith("dtse") == false) goto L84;
        return "audio/vnd.dts.hd;profile=lbr";
    L84:
        if (r3.startsWith("dtsh") == false) goto L86;
        return "audio/vnd.dts.hd";
    L86:
        if (r3.startsWith("dtsl") == false) goto L89;
        return "audio/vnd.dts.hd";
    L89:
        if (r3.startsWith("dtsx") == false) goto L93;
        return "audio/vnd.dts.uhd;profile=p2";
    L93:
        if (r3.startsWith("opus") == false) goto L97;
        return "audio/opus";
    L97:
        if (r3.startsWith("vorbis") == false) goto L101;
        return "audio/vorbis";
    L101:
        if (r3.startsWith("flac") == false) goto L105;
        return "audio/flac";
    L105:
        if (r3.startsWith("stpp") == false) goto L109;
        return "application/ttml+xml";
    L109:
        if (r3.startsWith("wvtt") == false) goto L113;
        return "text/vtt";
    L113:
        if (r3.contains("cea708") == false) goto L117;
        return "application/cea-708";
    L117:
        if (r3.contains("eia608") == false) goto L119;
        return "application/cea-608";
    L119:
        if (r3.contains("cea608") == false) goto L122;
        return "application/cea-608";
    L122:
        return a(r3);
    }

    static a c(String r4) {
        Matcher r5 = b.matcher(r4);
        if (r5.matches() == true) goto L5;
        return null;
    L5:
        String r0 = (String) a1.a(r5.group(1));
        String r6 = r5.group(2);
        int r2 = 0;
        int r1 = Integer.parseInt(r0, 16);     // Catch: NumberFormatException -> L11
        if (r6 == null) goto L10;
        r2 = Integer.parseInt(r6);     // Catch: NumberFormatException -> L11
    L10:
        return new a(r1, r2);
    L11:
        return null;
    }

    private static String d(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r1 = r3.indexOf(47);
        if (r1 != (-1)) goto L9;
        return null;
    L9:
        return r3.substring(0, r1);
    }

    public static int e(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return -1;
    L7:
        if (g(r1) == false) goto L11;
        return 1;
    L11:
        if (i(r1) == false) goto L15;
        return 2;
    L15:
        if (h(r1) == false) goto L19;
        return 3;
    L19:
        if ("application/id3".equals(r1) == false) goto L21;
        return 5;
    L21:
        if ("application/x-emsg".equals(r1) == false) goto L23;
        return 5;
    L23:
        if ("application/x-scte35".equals(r1) == false) goto L26;
        return 5;
    L26:
        if ("application/x-camera-motion".equals(r1) == false) goto L30;
        return 6;
    L30:
        return f(r1);
    }

    private static int f(String r1) {
        ArrayList r2 = a;
        if (r2.size() > 0) goto L6;
        return -1;
    L6:
        b8.a(r2.get(0));
        throw null;
    }

    public static boolean g(String r1) {
        return "audio".equals(d(r1));
    }

    public static boolean h(String r2) {
        if ("text".equals(d(r2)) == false) goto L5;
    L28:
        return true;
    L5:
        if ("application/cea-608".equals(r2) == true) goto L28;
        if ("application/cea-708".equals(r2) == true) goto L28;
        if ("application/x-mp4-cea-608".equals(r2) == true) goto L28;
        if ("application/x-subrip".equals(r2) == true) goto L28;
        if ("application/ttml+xml".equals(r2) == true) goto L28;
        if ("application/x-quicktime-tx3g".equals(r2) == true) goto L28;
        if ("application/x-mp4-vtt".equals(r2) == true) goto L28;
        if ("application/x-rawcc".equals(r2) == true) goto L28;
        if ("application/vobsub".equals(r2) == true) goto L28;
        if ("application/pgs".equals(r2) == true) goto L28;
        if ("application/dvbsubs".equals(r2) == true) goto L28;
        return false;
    }

    public static boolean i(String r1) {
        return "video".equals(d(r1));
    }

    public static String j(String r2) {
        r2.hashCode();
        byte r1 = -1;
        switch(r2.hashCode()) {
            case -1007807498: goto L14;
            case -586683234: goto L10;
            case 187090231: goto L6;
            default: goto L17;
        };
    L17:
        switch(r1) {
            case 0: goto L23;
            case 1: goto L21;
            case 2: goto L19;
            default: goto L18;
        };
    L18:
        return r2;
    L19:
        return "audio/mpeg";
    L21:
        return "audio/wav";
    L23:
        return "audio/flac";
    L6:
        if (r2.equals("audio/mp3") == false) goto L17;
        r1 = 2;
        goto L17
    L10:
        if (r2.equals("audio/x-wav") == false) goto L17;
        r1 = 1;
        goto L17
    L14:
        if (r2.equals("audio/x-flac") == false) goto L17;
        r1 = 0;
        goto L17
    }
}
