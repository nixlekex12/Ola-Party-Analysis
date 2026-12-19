package com.bytedance.adsdk.pvs.icD.Jd;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final enum vG extends Enum<vG> implements NB {
    public static final vG IP = null;
    public static final vG Jd = null;
    public static final vG Ju = null;
    public static final vG Mxy = null;
    public static final vG NB = null;
    public static final vG Wyp = null;
    public static final vG bNS = null;
    public static final vG icD = null;
    public static final vG kj = null;
    private static final Map<String, vG> mnm = null;
    public static final vG pvs = null;
    public static final vG qh = null;
    public static final vG sUS = null;
    public static final vG so = null;
    private static final /* synthetic */ vG[] uc = null;
    private static final Set<vG> vA = null;
    public static final vG vG = null;
    public static final vG yiw = null;
    private final String cR;
    private final int zM;

    static {
        vG r0 = new vG("QUESTION", 0, "?", 0);
        pvs = r0;
        vG r1 = new vG("COLON", 1, ":", 0);
        icD = r1;
        vG r3 = new vG("DOUBLE_AMP", 2, "&&", 1);
        vG = r3;
        vG r5 = new vG("DOUBLE_BAR", 3, "||", 1);
        Jd = r5;
        vG r7 = new vG("EQ", 4, "==", 2);
        NB = r7;
        vG r9 = new vG("GT", 5, ">", 2);
        sUS = r9;
        vG r11 = new vG("LT", 6, "<", 2);
        yiw = r11;
        vG r13 = new vG("LT_EQ", 7, "<=", 2);
        so = r13;
        vG r12 = new vG("GT_EQ", 8, ">=", 2);
        Mxy = r12;
        vG r4 = new vG("NOT_EQ", 9, "!=", 2);
        Wyp = r4;
        vG r2 = new vG("PLUS", 10, "+", 3);
        qh = r2;
        vG r6 = new vG("MINUS", 11, "-", 3);
        kj = r6;
        vG r10 = new vG("MULTI", 12, "*", 4);
        Ju = r10;
        vG r8 = new vG("DIVISION", 13, "/", 4);
        IP = r8;
        vG r14 = new vG("MOD", 14, "%", 4);
        bNS = r14;
        uc = new vG[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r4, r2, r6, r10, r8, r14};
        mnm = new HashMap(TJ.FLAG_FORCESSE3);
        vA = new HashSet();
        vG[] r15 = values();
        int r16 = r15.length;
        int r17 = 0;
    L3:
        if (r17 >= r16) goto L5;
        vG r18 = r15[r17];
        mnm.put(r18.pvs(), r18);
        vA.add(r18);
        r17 = r17 + 1;
        goto L3
    }

    private vG(String r1, int r2, String r3, int r4) {
        super(r1, r2);
        this.cR = r3;
        this.zM = r4;
    }

    public static vG pvs(String r1) {
        return mnm.get(r1);
    }

    public static boolean pvs(NB r0) {
        return r0 instanceof vG;
    }

    public static vG valueOf(String r1) {
        return (vG) Enum.valueOf(vG.class, r1);
    }

    public static vG[] values() {
        return (vG[]) uc.clone();
    }

    public int icD() {
        return this.zM;
    }

    public String pvs() {
        return this.cR;
    }
}
