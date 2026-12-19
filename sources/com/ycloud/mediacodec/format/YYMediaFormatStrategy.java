package com.ycloud.mediacodec.format;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ycloud.mediacodec.VideoEncoderConfig;
import com.ycloud.mediacodec.VideoEncoderType;
import com.ycloud.toolbox.log.c;
import java.io.IOException;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public class YYMediaFormatStrategy {
    private static final String TAG = "YYMediaFormatStrategy";

    static {
    }

    public YYMediaFormatStrategy() {
    }

    public static MediaFormat getVideoFormatForEncoder(VideoEncoderConfig r12, String r13) {
        MediaCodec r0 = null;
        c.l(TAG, "[Encoder][procedure] encoder init, configure： " + r12.toString());     // Catch: Throwable -> L67 IOException -> L69
        MediaFormat r1 = MediaFormat.createVideoFormat(r13, r12.getEncodeWidth(), r12.getEncodeHeight());     // Catch: Throwable -> L67 IOException -> L69
        r0 = MediaCodec.createEncoderByType(r13);     // Catch: IOException -> L65 Throwable -> L67
        MediaCodecInfo.CodecProfileLevel[] r2 = r0.getCodecInfo().getCapabilitiesForType(r13).profileLevels;     // Catch: IOException -> L65 Throwable -> L67
        if (r13.equals("video/hevc") == false) goto L15;
        int r14 = r2.length;     // Catch: IOException -> L65 Throwable -> L67
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
    L7:
        if (r5 >= r14) goto L43;
        MediaCodecInfo.CodecProfileLevel r8 = r2[r5];     // Catch: IOException -> L65 Throwable -> L67
        int r9 = r8.profile;     // Catch: IOException -> L65 Throwable -> L67
        if (r6 != r9) goto L13;
        int r10 = r8.level;     // Catch: IOException -> L65 Throwable -> L67
        if (r7 > r10) goto L13;
        r7 = r10;
        r6 = r9;
    L13:
        r5 = r5 + 1;     // Catch: IOException -> L65 Throwable -> L67
    L43:
        r1.setInteger("color-format", 2130708361);     // Catch: IOException -> L65 Throwable -> L67
        r1.setInteger("bitrate", r12.mBitRate);     // Catch: IOException -> L65 Throwable -> L67
        r1.setInteger("frame-rate", r12.mFrameRate);     // Catch: IOException -> L65 Throwable -> L67
        int r15 = r12.mGopSize;     // Catch: IOException -> L65 Throwable -> L67
        if (r15 == 0) goto L47;
    L49:
        r1.setInteger("i-frame-interval", r15);     // Catch: IOException -> L65 Throwable -> L67
    L50:
        r1.setInteger("bitrate-mode", r12.mBitRateModel);     // Catch: IOException -> L65 Throwable -> L67
        c.l(TAG, "[Encoder]MediaCodec params:" + r12.mEncodeParameter);     // Catch: IOException -> L65 Throwable -> L67
    L61:
        e = move-exception;
        c.l(TAG, "[Encoder]MediaCodec parse error:" + e);     // Catch: IOException -> L65 Throwable -> L67
    L63:
        String r16 = r1.toString();     // Catch: IOException -> L65 Throwable -> L67
        c.l(TAG, "[Encoder]before configure, MediaCodec format-----:" + r16);     // Catch: IOException -> L65 Throwable -> L67
    L64:
        r0.release();
    L74:
        return r1;
    L52:
        if (r12.encodeParameterEmpty() == true) goto L63;
        String[] r17 = r12.mEncodeParameter.split(":");     // Catch: Exception -> L61 Throwable -> L67
        int r3 = 0;
    L54:
        if (r3 >= r17.length) goto L63;
        String r11 = TAG;     // Catch: Exception -> L61 Throwable -> L67
        c.l(r11, "[Encoder]MediaCodec parse:" + r17[r3]);     // Catch: Exception -> L61 Throwable -> L67
        String[] r18 = r17[r3].split(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L61 Throwable -> L67
        if (r18.length != 2) goto L59;
        c.l(r11, "[Encoder]MediaCodec param item: name " + r18[0] + ", value " + r18[1]);     // Catch: Exception -> L61 Throwable -> L67
        setEncoderParams(r1, r18[0], r18[1]);     // Catch: Exception -> L61 Throwable -> L67
    L60:
        r3 = r3 + 1;
        goto L54
    L59:
        c.l(r11, "[Encoder]MediaCodec invalid param item:" + Arrays.toString(r18));     // Catch: Exception -> L61 Throwable -> L67
        goto L60
    L47:
        if (Build.VERSION.SDK_INT < 23) goto L49;
        r1.setInteger("i-frame-interval", 1);     // Catch: IOException -> L65 Throwable -> L67
        goto L50
    L15:
        if (r12.mLowDelay == true) goto L43;
        if (r12.mEncodeType != VideoEncoderType.HARD_ENCODER_H264) goto L43;
        int r19 = r2.length;     // Catch: IOException -> L65 Throwable -> L67
        int r20 = 0;
        int r21 = 0;
        int r22 = 0;
        int r23 = 0;
    L19:
        if (r20 >= r19) goto L35;
        MediaCodecInfo.CodecProfileLevel r24 = r2[r20];     // Catch: IOException -> L65 Throwable -> L67
        int r110 = r24.profile;     // Catch: IOException -> L65 Throwable -> L67
        if (r110 > 64) goto L28;
        if (r21 >= r110) goto L24;
        r23 = r24.level;     // Catch: IOException -> L65 Throwable -> L67
        r21 = r110;
        goto L28
    L24:
        if (r21 != r110) goto L28;
        int r111 = r24.level;     // Catch: IOException -> L65 Throwable -> L67
        if (r23 >= r111) goto L28;
        r21 = r110;
        r23 = r111;
    L28:
        if (r110 != 1) goto L32;
        int r25 = r24.level;     // Catch: IOException -> L65 Throwable -> L67
        if (r22 >= r25) goto L32;
        r22 = r25;
    L32:
        r20 = r20 + 1;     // Catch: IOException -> L65 Throwable -> L67
        goto L19
    L35:
        if (r12.mEnableProfile == false) goto L40;
        if (r21 <= 0) goto L40;
        if (r23 <= 8192) goto L39;
        r23 = Segment.SIZE;
    L39:
        r1.setInteger("profile", r21);     // Catch: IOException -> L65 Throwable -> L67
        c.l(TAG, "mediaFormat.level:" + r23);     // Catch: IOException -> L65 Throwable -> L67
        r1.setInteger("level", r23);     // Catch: IOException -> L65 Throwable -> L67
    L40:
        if (r22 <= 8192) goto L42;
        r22 = Segment.SIZE;
    L42:
        r1.setInteger("profile", 1);     // Catch: IOException -> L65 Throwable -> L67
        c.l(TAG, "mediaFormat.Baseline level:" + r22);     // Catch: IOException -> L65 Throwable -> L67
        r1.setInteger("level", r22);     // Catch: IOException -> L65 Throwable -> L67
    L65:
        e = e;
    L71:
        e.printStackTrace();     // Catch: Throwable -> L67
        if (r0 == null) goto L74;
    L67:
        th = move-exception;
        if (r0 == null) goto L77;
        r0.release();
    L77:
        throw th;
    L69:
        e = e;
        r1 = null;
        goto L71
    }

    public static void setEncoderParams(MediaFormat r19, String r20, String r21) {
        r20.hashCode();
        byte r17 = -1;
        switch(r20.hashCode()) {
            case -1228625131: goto L54;
            case -1196879385: goto L50;
            case -1165461084: goto L46;
            case -1086653437: goto L42;
            case -807066101: goto L38;
            case -541084162: goto L34;
            case -309425751: goto L30;
            case -271617982: goto L26;
            case -108059053: goto L22;
            case 102865796: goto L18;
            case 113126854: goto L14;
            case 376309611: goto L10;
            case 1570203800: goto L6;
            default: goto L4;
        };
    L4:
        byte r3 = -1;
    L58:
        switch(r3) {
            case 0: goto L122;
            case 1: goto L121;
            case 2: goto L120;
            case 3: goto L119;
            case 4: goto L109;
            case 5: goto L108;
            case 6: goto L67;
            case 7: goto L66;
            case 8: goto L65;
            case 9: goto L64;
            case 10: goto L62;
            case 11: goto L61;
            case 12: goto L60;
            default: goto L59;
        };
    L59:
        String r0 = TAG;
        String r1 = "unsupported params:" + r20;
    L63:
        c.l(r0, r1);
        return;
    L60:
        c.l(TAG, "[Encoder]MediaCodec set repeat-previous-frame-after: " + r21);
        r19.setInteger("repeat-previous-frame-after", Integer.parseInt(r21));
        return;
    L61:
        c.l(TAG, "[Encoder]MediaCodec set i-frame-interval: " + r21);
        int r2 = Integer.parseInt(r21);
        String r4 = "i-frame-interval";
    L123:
        r19.setInteger(r4, r2);
        return;
    L62:
        r0 = TAG;
        r1 = "[Encoder]MediaCodec set width: " + r21;
        goto L63
    L64:
        c.l(TAG, "[Encoder]MediaCodec set level: " + r21);
        r19.setInteger("level", Integer.parseInt(r21));
        return;
    L65:
        c.l(TAG, "[Encoder]MediaCodec set color-range: " + r21);
        r19.setInteger("color-range", Integer.parseInt(r21));
        return;
    L66:
        c.l(TAG, "[Encoder]MediaCodec set i-frame-interval: " + r21);
        r19.setInteger("intra-refresh-period", Integer.parseInt(r21));
        return;
    L67:
        String r5 = r21.toLowerCase();
        r5.hashCode();
        switch(r5.hashCode()) {
            case -1820889799: goto L95;
            case -1720785339: goto L91;
            case -1217395903: goto L87;
            case 3202466: goto L83;
            case 3343801: goto L79;
            case 915435666: goto L75;
            case 915435730: goto L71;
            default: goto L98;
        };
    L98:
        switch(r17) {
            case 0: goto L107;
            case 1: goto L105;
            case 2: goto L104;
            case 3: goto L103;
            case 4: goto L102;
            case 5: goto L101;
            case 6: goto L100;
            default: goto L99;
        };
    L99:
        r0 = TAG;
        r1 = "[Encoder]MediaCodec set profile: error keyword";
        goto L63
    L100:
        c.l(TAG, "[Encoder]MediaCodec set profile: High444");
        int r6 = 64;
    L106:
        r19.setInteger("profile", r6);
        return;
    L101:
        c.l(TAG, "[Encoder]MediaCodec set profile: High422");
        r6 = 32;
        goto L106
    L102:
        c.l(TAG, "[Encoder]MediaCodec set profile: Main");
        r6 = 2;
        goto L106
    L103:
        c.l(TAG, "[Encoder]MediaCodec set profile: High");
        r6 = 8;
        goto L106
    L104:
        c.l(TAG, "[Encoder]MediaCodec set profile: High10");
        r19.setInteger("profile", 16);
        return;
    L105:
        c.l(TAG, "[Encoder]MediaCodec set profile: Baseline");
        r6 = 1;
        goto L106
    L107:
        c.l(TAG, "[Encoder]MediaCodec set profile: Extended");
        r6 = 4;
        goto L106
    L71:
        if (r5.equals("high444") == false) goto L98;
        r17 = 6;
        goto L98
    L75:
        if (r5.equals("high422") == false) goto L98;
        r17 = 5;
        goto L98
    L79:
        if (r5.equals("main") == false) goto L98;
        r17 = 4;
        goto L98
    L83:
        if (r5.equals("high") == false) goto L98;
        r17 = 3;
        goto L98
    L87:
        if (r5.equals("high10") == false) goto L98;
        r17 = 2;
        goto L98
    L91:
        if (r5.equals("baseline") == false) goto L98;
        r17 = 1;
        goto L98
    L95:
        if (r5.equals("extended") == false) goto L98;
        r17 = 0;
        goto L98
    L108:
        c.l(TAG, "[Encoder]MediaCodec set complexity: " + r21);
        r19.setInteger("complexity", Integer.parseInt(r21));
        return;
    L109:
        int r7 = r19.getInteger("width");
        int r8 = r19.getInteger("height");
        if (Integer.parseInt(r21) != 1) goto L133;
        if (r7 <= 0) goto L134;
        if (r8 <= 0) goto L135;
        int r9 = r7 / 16;
        if ((r7 % 16) <= 0) goto L116;
        r19.setInteger("width", (r9 * 16) + 16);
    L116:
        int r10 = r8 / 16;
        if ((r8 % 16) <= 0) goto L136;
        r2 = (r10 * 16) + 16;
        r4 = "height";
        goto L123
    L136:
        return;
    L135:
        return;
    L134:
        return;
    L133:
        return;
    L119:
        c.l(TAG, "[Encoder]MediaCodec set bitrate-mode: " + r21);
        r19.setInteger("bitrate-mode", Integer.parseInt(r21));
        return;
    L120:
        c.l(TAG, "[Encoder]MediaCodec set priority: " + r21);
        r19.setInteger(RemoteMessageConst.Notification.PRIORITY, Integer.parseInt(r21));
        return;
    L121:
        c.l(TAG, "[Encoder]MediaCodec set color-standard: " + r21);
        r19.setInteger("color-standard", Integer.parseInt(r21));
        return;
    L122:
        c.l(TAG, "[Encoder]MediaCodec set color-transfer: " + r21);
        r2 = Integer.parseInt(r21);
        r4 = "color-transfer";
        goto L123
    L6:
        if (r20.equals("repeat-previous-frame-after") == false) goto L4;
        r3 = 12;
        goto L58
    L10:
        if (r20.equals("gop_duration") == false) goto L4;
        r3 = 11;
        goto L58
    L14:
        if (r20.equals("width") == false) goto L4;
        r3 = 10;
        goto L58
    L18:
        if (r20.equals("level") == false) goto L4;
        r3 = 9;
        goto L58
    L22:
        if (r20.equals("color-range") == false) goto L4;
        r3 = 8;
        goto L58
    L26:
        if (r20.equals("intra-refresh-period") == false) goto L4;
        r3 = 7;
        goto L58
    L30:
        if (r20.equals("profile") == false) goto L4;
        r3 = 6;
        goto L58
    L34:
        if (r20.equals("complexity") == false) goto L4;
        r3 = 5;
        goto L58
    L38:
        if (r20.equals("pack_16") == false) goto L4;
        r3 = 4;
        goto L58
    L42:
        if (r20.equals("bitrate-mode") == false) goto L4;
        r3 = 3;
        goto L58
    L46:
        if (r20.equals(RemoteMessageConst.Notification.PRIORITY) == false) goto L4;
        r3 = 2;
        goto L58
    L50:
        if (r20.equals("color-standard") == false) goto L4;
        r3 = 1;
        goto L58
    L54:
        if (r20.equals("color-transfer") == false) goto L4;
        r3 = 0;
        goto L58
    }
}
