package com.bytedance.sdk.openadsdk.core.yiw.vG;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.utils.Pj;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    public static Set<String> icD;
    public static final Set<String> pvs = null;

    public static final enum icD extends Enum<icD> {
        private static final /* synthetic */ icD[] Jd = null;
        public static final icD icD = null;
        public static final icD pvs = null;
        public static final icD vG = null;

        static {
            icD r0 = new icD("HTML_RESOURCE", 0);
            pvs = r0;
            icD r1 = new icD("STATIC_RESOURCE", 1);
            icD = r1;
            icD r3 = new icD("IFRAME_RESOURCE", 2);
            vG = r3;
            Jd = new icD[]{r0, r1, r3};
        }

        private icD(String r1, int r2) {
            super(r1, r2);
        }

        public static icD valueOf(String r1) {
            return (icD) Enum.valueOf(icD.class, r1);
        }

        public static icD[] values() {
            return (icD[]) Jd.clone();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.yiw.vG.pvs$pvs, reason: collision with other inner class name */
    public static final enum EnumC0253pvs extends Enum<EnumC0253pvs> {
        private static final /* synthetic */ EnumC0253pvs[] Jd = null;
        public static final EnumC0253pvs icD = null;
        public static final EnumC0253pvs pvs = null;
        public static final EnumC0253pvs vG = null;

        static {
            EnumC0253pvs r0 = new EnumC0253pvs("NONE", 0);
            pvs = r0;
            EnumC0253pvs r1 = new EnumC0253pvs("IMAGE", 1);
            icD = r1;
            EnumC0253pvs r3 = new EnumC0253pvs("JAVASCRIPT", 2);
            vG = r3;
            Jd = new EnumC0253pvs[]{r0, r1, r3};
        }

        private EnumC0253pvs(String r1, int r2) {
            super(r1, r2);
        }

        public static EnumC0253pvs valueOf(String r1) {
            return (EnumC0253pvs) Enum.valueOf(EnumC0253pvs.class, r1);
        }

        public static EnumC0253pvs[] values() {
            return (EnumC0253pvs[]) Jd.clone();
        }
    }

    static {
        pvs = new AnonymousClass1();
        icD = new AnonymousClass2();
    }

    @NonNull
    public static Point pvs(Context r6, int r7, int r8, icD r9) {
        if (r6 != null) goto L4;
        r6 = mnm.pvs();
    L4:
        Point r0 = new Point(r7, r8);
        Display r1 = ((WindowManager) r6.getSystemService("window")).getDefaultDisplay();
        int r2 = r1.getWidth();
        int r3 = r1.getHeight();
        int r10 = Pj.icD(r6, r7);
        int r11 = Pj.icD(r6, r8);
        if (r10 > r2) goto L8;
        if (r11 > r3) goto L8;
        return r0;
    L8:
        Point r4 = new Point();
        if (icD.pvs != r9) goto L12;
        r4.x = Math.min(r2, r10);
        int r12 = Math.min(r3, r11);
    L11:
        r4.y = r12;
    L16:
        int r13 = r4.x;
        if (r13 >= 0) goto L19;
    L23:
        return r0;
    L19:
        if (r4.y < 0) goto L23;
        r4.x = Pj.vG(r6, r13);
        r4.y = Pj.vG(r6, r4.y);
        return r4;
    L12:
        float r14 = r10;
        float r15 = r14 / r2;
        float r16 = r11;
        float r5 = r16 / r3;
        if (r15 < r5) goto L15;
        r4.x = r2;
        r12 = (int) (r16 / r15);
        goto L11
    L15:
        r4.x = (int) (r14 / r5);
        r4.y = r3;
        goto L16
    }
}
