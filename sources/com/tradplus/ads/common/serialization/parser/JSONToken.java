package com.tradplus.ads.common.serialization.parser;

import com.yy.appbase.unifyconfig.config.ChangedBindAccount;

/* JADX INFO: loaded from: classes4.dex */
public class JSONToken {
    public JSONToken() {
    }

    public static String name(int r0) {
        switch(r0) {
            case 1: goto L55;
            case 2: goto L53;
            case 3: goto L51;
            case 4: goto L49;
            case 5: goto L47;
            case 6: goto L45;
            case 7: goto L43;
            case 8: goto L41;
            case 9: goto L39;
            case 10: goto L37;
            case 11: goto L35;
            case 12: goto L33;
            case 13: goto L31;
            case 14: goto L29;
            case 15: goto L27;
            case 16: goto L25;
            case 17: goto L23;
            case 18: goto L21;
            case 19: goto L19;
            case 20: goto L17;
            case 21: goto L15;
            case 22: goto L13;
            case 23: goto L11;
            case 24: goto L9;
            case 25: goto L7;
            case 26: goto L5;
            default: goto L3;
        };
    L3:
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L5:
        return "hex";
    L7:
        return ".";
    L9:
        return ";";
    L11:
        return "undefined";
    L13:
        return "TreeSet";
    L15:
        return "Set";
    L17:
        return "EOF";
    L19:
        return "fieldName";
    L21:
        return "ident";
    L23:
        return ":";
    L25:
        return ",";
    L27:
        return "]";
    L29:
        return "[";
    L31:
        return "}";
    L33:
        return "{";
    L35:
        return ")";
    L37:
        return "(";
    L39:
        return "new";
    L41:
        return "null";
    L43:
        return "false";
    L45:
        return "true";
    L47:
        return "iso8601";
    L49:
        return "string";
    L51:
        return "float";
    L53:
        return "int";
    L55:
        return "error";
    }
}
