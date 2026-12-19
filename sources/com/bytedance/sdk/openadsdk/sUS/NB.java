package com.bytedance.sdk.openadsdk.sUS;

import com.bytedance.sdk.component.NB.Mxy;
import com.bytedance.sdk.component.NB.uc;

/* JADX INFO: loaded from: classes2.dex */
public class NB implements uc {
    private static int pvs;
    private boolean Jd;
    private final String NB;
    private long icD;
    private long vG;

    static {
    }

    public NB() {
        pvs++;
        this.NB = "image_request_" + pvs;
    }

    private String vG(String r5, Mxy r6) {
        if (r5 == null) goto L82;
        byte r0 = -1;
        switch(r5.hashCode()) {
            case -1867169789: goto L47;
            case -1584526165: goto L43;
            case -1442758754: goto L39;
            case -1428113824: goto L35;
            case -1335717394: goto L31;
            case -1281977283: goto L27;
            case -1076854124: goto L23;
            case 1017400004: goto L19;
            case 1478448621: goto L15;
            case 1718821013: goto L11;
            case 2067979407: goto L7;
            default: goto L50;
        };
    L50:
        switch(r0) {
            case 0: goto L81;
            case 1: goto L79;
            case 2: goto L77;
            case 3: goto L75;
            case 4: goto L74;
            case 5: goto L63;
            case 6: goto L60;
            case 7: goto L58;
            case 8: goto L56;
            case 9: goto L55;
            case 10: goto L52;
            default: goto L82;
        };
    L52:
        return "cache policy";
    L56:
        return "net request";
    L58:
        return "memory cache";
    L60:
        return "duplicate request";
    L74:
        return "decode";
    L75:
        return "disk cache";
    L77:
        return "image type：";
    L79:
        return "raw cache";
    L81:
        return "success";
    L55:
        return "generate key:" + r6.NB();
    L63:
        if ((r6 instanceof com.bytedance.sdk.component.NB.vG.vG) == false) goto L72;
        com.bytedance.sdk.component.NB.vG.pvs r7 = ((com.bytedance.sdk.component.NB.vG.vG) r6).cR();
        if (r7 == null) goto L83;
        Throwable r8 = r7.vG();
        StringBuilder r1 = new StringBuilder("fail：code:");
        r1.append(r7.pvs());
        r1.append(", msg:");
        r1.append(r7.icD());
        r1.append(", exception:");
        if (r8 == null) goto L69;
        String r9 = r8.getMessage();
    L70:
        r1.append(r9);
        return r1.toString();
    L69:
        r9 = "null \r\n";
        goto L70
    L83:
        return "fail";
    L72:
        return "fail";
    L7:
        if (r5.equals("cache_policy") == false) goto L50;
        r0 = 10;
        goto L50
    L11:
        if (r5.equals("generate_key") == false) goto L50;
        r0 = 9;
        goto L50
    L15:
        if (r5.equals("net_request") == false) goto L50;
        r0 = 8;
        goto L50
    L19:
        if (r5.equals("memory_cache") == false) goto L50;
        r0 = 7;
        goto L50
    L23:
        if (r5.equals("check_duplicate") == false) goto L50;
        r0 = 6;
        goto L50
    L27:
        if (r5.equals("failed") == false) goto L50;
        r0 = 5;
        goto L50
    L31:
        if (r5.equals("decode") == false) goto L50;
        r0 = 4;
        goto L50
    L35:
        if (r5.equals("disk_cache") == false) goto L50;
        r0 = 3;
        goto L50
    L39:
        if (r5.equals("image_type") == false) goto L50;
        r0 = 2;
        goto L50
    L43:
        if (r5.equals("raw_cache") == false) goto L50;
        r0 = 1;
        goto L50
    L47:
        if (r5.equals("success") == false) goto L50;
        r0 = 0;
    L82:
        return r5;
    }

    @Override // com.bytedance.sdk.component.NB.uc
    public void icD(String r5, Mxy r6) {
        this.vG += System.currentTimeMillis() - this.icD;
        vG(r5, r6);
    }

    @Override // com.bytedance.sdk.component.NB.uc
    public void pvs(String r3, Mxy r4) {
        if (this.Jd == true) goto L5;
        r4.pvs();
        r4.icD();
        r4.vG();
        this.Jd = true;
    L5:
        this.icD = System.currentTimeMillis();
        vG(r3, r4);
    }
}
