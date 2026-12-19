package com.bytedance.sdk.component.yiw.Jd;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private icD icD;
    private pvs pvs;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.yiw.Jd.vG$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public interface icD {
    }

    public static final enum pvs extends Enum<pvs> {
        public static final pvs Jd = null;
        private static final /* synthetic */ pvs[] NB = null;
        public static final pvs icD = null;
        public static final pvs pvs = null;
        public static final pvs vG = null;

        static {
            pvs r0 = new pvs("DEBUG", 0);
            pvs = r0;
            pvs r1 = new pvs("INFO", 1);
            icD = r1;
            pvs r3 = new pvs("ERROR", 2);
            vG = r3;
            pvs r5 = new pvs("OFF", 3);
            Jd = r5;
            NB = new pvs[]{r0, r1, r3, r5};
        }

        private pvs(String r1, int r2) {
            super(r1, r2);
        }

        public static pvs valueOf(String r1) {
            return (pvs) Enum.valueOf(pvs.class, r1);
        }

        public static pvs[] values() {
            return (pvs[]) NB.clone();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.yiw.Jd.vG$vG, reason: collision with other inner class name */
    private static class C0223vG {
        private static final vG pvs = null;

        static {
            pvs = new vG(null);
        }

        static /* synthetic */ vG pvs() {
            return pvs;
        }
    }

    private vG() {
        this.pvs = pvs.Jd;
        this.icD = new com.bytedance.sdk.component.yiw.Jd.icD();
    }

    /* synthetic */ vG(AnonymousClass1 r1) {
        this();
    }

    public static void pvs(pvs r2) {
        monitor-enter(vG.class);
        C0223vG.pvs().pvs = r2;     // Catch: Throwable -> L7
        monitor-exit(vG.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
