package com.yy.pushsvc.thirdparty;

import com.google.firebase.messaging.FirebaseMessaging;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public class ThirdPartyPushType {

    public static class TokenTypeMask {
        public TokenTypeMask() {
        }
    }

    public ThirdPartyPushType() {
    }

    public static String toChannel(int r1) {
        if (r1 != 0) goto L4;
        return "yypush";
    L4:
        if (r1 != 1) goto L6;
        return "Xiaomi";
    L6:
        if (r1 != 2) goto L8;
        return "HUAWEI";
    L8:
        if (r1 != 32) goto L10;
        return "OPPO";
    L10:
        if (r1 == 128) goto L13;
        return "";
    L13:
        return FirebaseMessaging.INSTANCE_ID_SCOPE;
    }

    public static int toMask(String r5) {
        r5.hashCode();
        switch(r5.hashCode()) {
            case -1675632421: goto L22;
            case -715641286: goto L18;
            case 69424: goto L14;
            case 2432928: goto L10;
            case 2141820391: goto L6;
            default: goto L4;
        };
    L4:
        byte r6 = -1;
    L25:
        switch(r6) {
            case 0: goto L33;
            case 1: goto L32;
            case 2: goto L30;
            case 3: goto L28;
            case 4: goto L27;
            default: goto L26;
        };
    L26:
        return -1;
    L27:
        return 2;
    L28:
        return 32;
    L30:
        return TJ.FLAG_FORCESSE3;
    L32:
        return 0;
    L33:
        return 1;
    L6:
        if (r5.equals("HUAWEI") == false) goto L4;
        r6 = 4;
        goto L25
    L10:
        if (r5.equals("OPPO") == false) goto L4;
        r6 = 3;
        goto L25
    L14:
        if (r5.equals(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L4;
        r6 = 2;
        goto L25
    L18:
        if (r5.equals("yypush") == false) goto L4;
        r6 = 1;
        goto L25
    L22:
        if (r5.equals("Xiaomi") == false) goto L4;
        r6 = 0;
        goto L25
    }
}
