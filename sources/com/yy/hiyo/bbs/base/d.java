package com.yy.hiyo.bbs.base;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    @NotNull
    public final String a(int r2) {
        if (r2 != 1) goto L5;
        return "12";
    L5:
        if (r2 != 2) goto L7;
        return "1";
    L7:
        if (r2 != 3) goto L9;
        return "2";
    L9:
        if (r2 != 4) goto L11;
        return "3";
    L11:
        if (r2 != 8) goto L13;
        return "22";
    L13:
        if (r2 != 9) goto L15;
        return "8";
    L15:
        if (r2 != 21) goto L17;
        return "26";
    L17:
        if (r2 != 27) goto L19;
        return "27";
    L19:
        if (r2 == 28) goto L30;
        switch(r2) {
            case 12: goto L29;
            case 13: goto L28;
            case 14: goto L27;
            case 15: goto L26;
            case 16: goto L25;
            case 17: goto L24;
            case 18: goto L23;
            case 19: goto L22;
            default: goto L21;
        };
    L21:
        return "";
    L22:
        return "25";
    L23:
        return "23";
    L24:
        return "13";
    L25:
        return "11";
    L26:
        return "9";
    L27:
        return "7";
    L28:
        return "4";
    L29:
        return "5";
    L30:
        return "28";
    }

    @NotNull
    public final String b(int r4) {
        switch(r4) {
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L22;
            case 4: goto L42;
            case 5: goto L20;
            case 6: goto L19;
            case 7: goto L39;
            case 8: goto L26;
            case 9: goto L17;
            case 10: goto L42;
            case 11: goto L4;
            case 12: goto L4;
            case 13: goto L16;
            case 14: goto L26;
            case 15: goto L4;
            case 16: goto L4;
            case 17: goto L4;
            case 18: goto L4;
            case 19: goto L15;
            case 20: goto L14;
            case 21: goto L13;
            case 22: goto L12;
            case 23: goto L11;
            case 24: goto L10;
            case 25: goto L9;
            case 26: goto L4;
            case 27: goto L4;
            case 28: goto L4;
            case 29: goto L8;
            case 30: goto L7;
            case 31: goto L39;
            case 32: goto L6;
            default: goto L4;
        };
    L4:
        com.yy.base.logger.m.e("BBSReportUtils", new IllegalArgumentException("page " + r4 + " 没有对应的pgSource字段，请补充"));
        return "";
    L6:
        return "31";
    L7:
        return "30";
    L8:
        return "29";
    L9:
        return "15";
    L10:
        return "27";
    L11:
        return "23";
    L12:
        return "22";
    L13:
        return "21";
    L14:
        return "20";
    L15:
        return "19";
    L16:
        return "13";
    L17:
        return "7";
    L19:
        return "6";
    L20:
        return "26";
    L22:
        return "2";
    L23:
        return "1";
    L24:
        return "5";
    L26:
        return "14";
    L39:
        return "24";
    L42:
        return "3";
    }
}
