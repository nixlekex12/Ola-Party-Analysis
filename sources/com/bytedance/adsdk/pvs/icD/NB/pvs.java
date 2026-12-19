package com.bytedance.adsdk.pvs.icD.NB;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    public static boolean Jd(char r1) {
        if ('+' != r1) goto L5;
        return true;
    L5:
        if ('-' != r1) goto L7;
        return true;
    L7:
        if ('*' != r1) goto L9;
        return true;
    L9:
        if ('/' != r1) goto L11;
        return true;
    L11:
        if ('%' != r1) goto L13;
        return true;
    L13:
        if ('=' != r1) goto L15;
        return true;
    L15:
        if ('>' != r1) goto L17;
        return true;
    L17:
        if ('<' != r1) goto L19;
        return true;
    L19:
        if ('!' != r1) goto L21;
        return true;
    L21:
        if ('&' != r1) goto L23;
        return true;
    L23:
        if ('|' != r1) goto L25;
        return true;
    L25:
        if ('?' != r1) goto L27;
        return true;
    L27:
        if (':' == r1) goto L44;
        return false;
    L44:
        return true;
    }

    public static boolean icD(char r1) {
        if (r1 < 'A') goto L7;
        if (r1 > 'Z') goto L7;
        return true;
    L7:
        if (r1 >= 'a') goto L9;
        return false;
    L9:
        if (r1 > 'z') goto L15;
        return true;
    L15:
        return false;
    }

    public static boolean pvs(char r1) {
        if (r1 != ' ') goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean vG(char r1) {
        if (r1 >= '0') goto L5;
        return false;
    L5:
        if (r1 > '9') goto L10;
        return true;
    L10:
        return false;
    }
}
