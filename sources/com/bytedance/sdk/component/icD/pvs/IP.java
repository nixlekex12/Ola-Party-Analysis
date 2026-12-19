package com.bytedance.sdk.component.icD.pvs;

/* JADX INFO: loaded from: classes.dex */
public class IP {
    public String Jd;
    public byte[] NB;
    public pvs sUS;
    public Mxy vG;

    public static final enum pvs extends Enum<pvs> {
        public static final pvs icD = null;
        public static final pvs pvs = null;
        private static final /* synthetic */ pvs[] vG = null;

        static {
            pvs r0 = new pvs("STRING_TYPE", 0);
            pvs = r0;
            pvs r1 = new pvs("BYTE_ARRAY_TYPE", 1);
            icD = r1;
            vG = new pvs[]{r0, r1};
        }

        private pvs(String r1, int r2) {
            super(r1, r2);
        }

        public static pvs valueOf(String r1) {
            return (pvs) Enum.valueOf(pvs.class, r1);
        }

        public static pvs[] values() {
            return (pvs[]) vG.clone();
        }
    }

    public IP() {
    }

    public IP(Mxy r1, String r2, pvs r3) {
        this.vG = r1;
        this.Jd = r2;
        this.sUS = r3;
    }

    public IP(Mxy r1, byte[] r2, pvs r3) {
        this.vG = r1;
        this.NB = r2;
        this.sUS = r3;
    }

    public static IP pvs(Mxy r2, String r3) {
        return new IP(r2, r3, pvs.pvs);
    }

    public static IP pvs(Mxy r2, byte[] r3) {
        return new IP(r2, r3, pvs.icD);
    }

    public String pvs() {
        return this.Jd;
    }
}
