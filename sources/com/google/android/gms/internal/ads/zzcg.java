package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcg {
    public static final /* synthetic */ int zza = 0;
    private static final ArrayList zzb = null;
    private static final Pattern zzc = null;

    static {
        zzb = new ArrayList();
        zzc = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");
    }

    public static int zza(String r7, @Nullable String r8) {
        switch(r7.hashCode()) {
            case -2123537834: goto L39;
            case -1365340241: goto L36;
            case -1095064472: goto L33;
            case -53558318: goto L30;
            case 187078296: goto L27;
            case 187078297: goto L24;
            case 550520934: goto L21;
            case 1504578661: goto L18;
            case 1504831518: goto L15;
            case 1504891608: goto L12;
            case 1505942594: goto L9;
            case 1556697186: goto L6;
            default: goto L41;
        };
    L41:
        byte r9 = -1;
    L42:
        switch(r9) {
            case 0: goto L65;
            case 1: goto L58;
            case 2: goto L57;
            case 3: goto L56;
            case 4: goto L54;
            case 5: goto L52;
            case 6: goto L51;
            case 7: goto L50;
            case 8: goto L50;
            case 9: goto L48;
            case 10: goto L46;
            case 11: goto L44;
            default: goto L43;
        };
    L43:
        return 0;
    L44:
        return 20;
    L46:
        return 14;
    L48:
        return 30;
    L50:
        return 8;
    L51:
        return 7;
    L52:
        return 17;
    L54:
        return 18;
    L56:
        return 6;
    L57:
        return 5;
    L58:
        if (r8 != null) goto L60;
        return 0;
    L60:
        zzcf r10 = zzc(r8);
        if (r10 != null) goto L64;
        return 0;
    L64:
        return r10.zza();
    L65:
        return 9;
    L6:
        if (r7.equals("audio/true-hd") == false) goto L41;
        r9 = 10;
        goto L42
    L9:
        if (r7.equals("audio/vnd.dts.hd") == false) goto L41;
        r9 = 7;
        goto L42
    L12:
        if (r7.equals("audio/opus") == false) goto L41;
        r9 = 11;
        goto L42
    L15:
        if (r7.equals("audio/mpeg") == false) goto L41;
        r9 = 0;
        goto L42
    L18:
        if (r7.equals("audio/eac3") == false) goto L41;
        r9 = 3;
        goto L42
    L21:
        if (r7.equals("audio/vnd.dts.uhd;profile=p2") == false) goto L41;
        r9 = 9;
        goto L42
    L24:
        if (r7.equals("audio/ac4") == false) goto L41;
        r9 = 5;
        goto L42
    L27:
        if (r7.equals("audio/ac3") == false) goto L41;
        r9 = 2;
        goto L42
    L30:
        if (r7.equals("audio/mp4a-latm") == false) goto L41;
        r9 = 1;
        goto L42
    L33:
        if (r7.equals("audio/vnd.dts") == false) goto L41;
        r9 = 6;
        goto L42
    L36:
        if (r7.equals("audio/vnd.dts.hd;profile=lbr") == false) goto L41;
        r9 = 8;
        goto L42
    L39:
        if (r7.equals("audio/eac3-joc") == false) goto L41;
        r9 = 4;
        goto L42
    }

    public static int zzb(@Nullable String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        return -1;
    L6:
        if (zzg(r5) == false) goto L10;
        return 1;
    L10:
        if (zzh(r5) == false) goto L12;
        return 2;
    L12:
        if ("text".equals(zzi(r5)) == false) goto L14;
        return 3;
    L14:
        if ("application/x-media3-cues".equals(r5) == false) goto L16;
        return 3;
    L16:
        if ("application/cea-608".equals(r5) == false) goto L18;
        return 3;
    L18:
        if ("application/cea-708".equals(r5) == false) goto L20;
        return 3;
    L20:
        if ("application/x-mp4-cea-608".equals(r5) == false) goto L22;
        return 3;
    L22:
        if ("application/x-subrip".equals(r5) == false) goto L24;
        return 3;
    L24:
        if ("application/ttml+xml".equals(r5) == false) goto L26;
        return 3;
    L26:
        if ("application/x-quicktime-tx3g".equals(r5) == false) goto L28;
        return 3;
    L28:
        if ("application/x-mp4-vtt".equals(r5) == false) goto L30;
        return 3;
    L30:
        if ("application/x-rawcc".equals(r5) == false) goto L32;
        return 3;
    L32:
        if ("application/vobsub".equals(r5) == false) goto L34;
        return 3;
    L34:
        if ("application/pgs".equals(r5) == false) goto L36;
        return 3;
    L36:
        if ("application/dvbsubs".equals(r5) == false) goto L39;
        return 3;
    L39:
        if ("image".equals(zzi(r5)) == false) goto L41;
        return 4;
    L41:
        if ("application/x-image-uri".equals(r5) == false) goto L44;
        return 4;
    L44:
        if ("application/id3".equals(r5) == false) goto L46;
        return 5;
    L46:
        if ("application/x-emsg".equals(r5) == false) goto L48;
        return 5;
    L48:
        if ("application/x-scte35".equals(r5) == false) goto L51;
        return 5;
    L51:
        if ("application/x-camera-motion".equals(r5) == true) goto L59;
        int r0 = zzb.size();
        int r3 = 0;
    L53:
        if (r3 >= r0) goto L71;
        String r4 = ((zzce) zzb.get(r3)).zza;
        if (r5.equals(null) == true) goto L56;
        r3 = r3 + 1;
        goto L53
    L56:
        return 0;
    L71:
        return -1;
    L59:
        return 6;
    }

    @Nullable
    @VisibleForTesting
    static zzcf zzc(String r2) {
        Matcher r3 = zzc.matcher(r2);
        if (r3.matches() == false) goto L13;
        String r0 = r3.group(1);
        r0.getClass();
        String r4 = r3.group(2);
        int r1 = Integer.parseInt(r0, 16);     // Catch: NumberFormatException -> L15
        if (r4 == null) goto L10;
        int r5 = Integer.parseInt(r4);     // Catch: NumberFormatException -> L15
    L12:
        return new zzcf(r1, r5);
    L10:
        r5 = 0;
    L18:
        return null;
    L13:
        return null;
    }

    @Nullable
    public static String zzd(int r1) {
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
        if (r1 != 221) goto L17;
        return "audio/vorbis";
    L17:
        if (r1 != 165) goto L19;
        return "audio/ac3";
    L19:
        if (r1 == 166) goto L38;
        switch(r1) {
            case 96: goto L36;
            case 97: goto L36;
            case 98: goto L36;
            case 99: goto L36;
            case 100: goto L36;
            case 101: goto L36;
            case 102: goto L56;
            case 103: goto L56;
            case 104: goto L56;
            case 105: goto L34;
            case 106: goto L32;
            case 107: goto L34;
            default: goto L21;
        };
    L21:
        switch(r1) {
            case 169: goto L30;
            case 170: goto L28;
            case 171: goto L28;
            case 172: goto L30;
            case 173: goto L26;
            case 174: goto L24;
            default: goto L22;
        };
    L22:
        return null;
    L24:
        return "audio/ac4";
    L26:
        return "audio/opus";
    L28:
        return "audio/vnd.dts.hd";
    L30:
        return "audio/vnd.dts";
    L32:
        return "video/mpeg";
    L34:
        return "audio/mpeg";
    L36:
        return "video/mpeg2";
    L56:
        return "audio/mp4a-latm";
    L38:
        return "audio/eac3";
    }

    public static String zze(String r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        String r7 = zzfxm.zza(r6);
        switch(r7.hashCode()) {
            case -1007807498: goto L24;
            case -979095690: goto L21;
            case -586683234: goto L18;
            case -432836268: goto L15;
            case -432836267: goto L12;
            case 187090231: goto L9;
            default: goto L26;
        };
    L26:
        byte r0 = -1;
    L27:
        if (r0 == 0) goto L44;
        if (r0 == 1) goto L42;
        if (r0 == 2) goto L40;
        if (r0 == 3) goto L38;
        if (r0 == 4) goto L36;
        if (r0 == 5) goto L34;
        return r7;
    L34:
        return "audio/mpeg-L2";
    L36:
        return "audio/mpeg-L1";
    L38:
        return "application/x-mpegURL";
    L40:
        return "audio/wav";
    L42:
        return "audio/mpeg";
    L44:
        return "audio/flac";
    L9:
        if (r7.equals("audio/mp3") == false) goto L26;
        r0 = 1;
        goto L27
    L12:
        if (r7.equals("audio/mpeg-l2") == false) goto L26;
        r0 = 5;
        goto L27
    L15:
        if (r7.equals("audio/mpeg-l1") == false) goto L26;
        r0 = 4;
        goto L27
    L18:
        if (r7.equals("audio/x-wav") == false) goto L26;
        r0 = 2;
        goto L27
    L21:
        if (r7.equals("application/x-mpegurl") == false) goto L26;
        r0 = 3;
        goto L27
    L24:
        if (r7.equals("audio/x-flac") == false) goto L26;
        r0 = 0;
        goto L27
    }

    public static boolean zzf(@Nullable String r3, @Nullable String r4) {
        if (r3 != null) goto L6;
        return false;
    L6:
        switch(r3.hashCode()) {
            case -2123537834: goto L39;
            case -432837260: goto L36;
            case -432837259: goto L33;
            case -53558318: goto L30;
            case 187078296: goto L27;
            case 187094639: goto L24;
            case 1504578661: goto L21;
            case 1504619009: goto L18;
            case 1504831518: goto L15;
            case 1903231877: goto L12;
            case 1903589369: goto L9;
            default: goto L41;
        };
    L41:
        byte r5 = -1;
    L42:
        switch(r5) {
            case 0: goto L55;
            case 1: goto L55;
            case 2: goto L55;
            case 3: goto L55;
            case 4: goto L55;
            case 5: goto L55;
            case 6: goto L55;
            case 7: goto L55;
            case 8: goto L55;
            case 9: goto L55;
            case 10: goto L44;
            default: goto L43;
        };
    L43:
        return false;
    L44:
        if (r4 != null) goto L46;
        return false;
    L46:
        zzcf r6 = zzc(r4);
        if (r6 != null) goto L49;
        return false;
    L49:
        int r7 = r6.zza();
        if (r7 != 0) goto L52;
    L54:
        return false;
    L52:
        if (r7 == 16) goto L54;
        return true;
    L55:
        return true;
    L9:
        if (r3.equals("audio/g711-mlaw") == false) goto L41;
        r5 = 5;
        goto L42
    L12:
        if (r3.equals("audio/g711-alaw") == false) goto L41;
        r5 = 4;
        goto L42
    L15:
        if (r3.equals("audio/mpeg") == false) goto L41;
        r5 = 0;
        goto L42
    L18:
        if (r3.equals("audio/flac") == false) goto L41;
        r5 = 6;
        goto L42
    L21:
        if (r3.equals("audio/eac3") == false) goto L41;
        r5 = 8;
        goto L42
    L24:
        if (r3.equals("audio/raw") == false) goto L41;
        r5 = 3;
        goto L42
    L27:
        if (r3.equals("audio/ac3") == false) goto L41;
        r5 = 7;
        goto L42
    L30:
        if (r3.equals("audio/mp4a-latm") == false) goto L41;
        r5 = 10;
        goto L42
    L33:
        if (r3.equals("audio/mpeg-L2") == false) goto L41;
        r5 = 2;
        goto L42
    L36:
        if (r3.equals("audio/mpeg-L1") == false) goto L41;
        r5 = 1;
        goto L42
    L39:
        if (r3.equals("audio/eac3-joc") == false) goto L41;
        r5 = 9;
        goto L42
    }

    public static boolean zzg(@Nullable String r1) {
        return "audio".equals(zzi(r1));
    }

    public static boolean zzh(@Nullable String r1) {
        return "video".equals(zzi(r1));
    }

    @Nullable
    private static String zzi(@Nullable String r2) {
        if (r2 == null) goto L10;
        int r0 = r2.indexOf(47);
        if (r0 != (-1)) goto L7;
        return null;
    L7:
        return r2.substring(0, r0);
    L10:
        return null;
    }
}
