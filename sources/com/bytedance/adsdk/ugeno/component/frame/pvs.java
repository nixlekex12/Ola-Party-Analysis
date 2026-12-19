package com.bytedance.adsdk.ugeno.component.frame;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends com.bytedance.adsdk.ugeno.component.pvs<UGFrameLayout> {
    private UGFrameLayout ea;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.component.frame.pvs$pvs, reason: collision with other inner class name */
    public static class C0196pvs extends com.bytedance.adsdk.ugeno.component.pvs.C0197pvs {
        protected int Mxy;

        public C0196pvs() {
            this.Mxy = -1;
        }

        private int icD(String r6) {
            r6.hashCode();
            switch(r6.hashCode()) {
                case -1383228885: goto L30;
                case -1364013995: goto L26;
                case -348726240: goto L22;
                case 115029: goto L18;
                case 3317767: goto L14;
                case 108511772: goto L10;
                case 1063616078: goto L6;
                default: goto L4;
            };
        L4:
            byte r7 = -1;
        L33:
            switch(r7) {
                case 0: goto L40;
                case 1: goto L39;
                case 2: goto L38;
                case 3: goto L37;
                case 4: goto L36;
                case 5: goto L42;
                case 6: goto L35;
                default: goto L34;
            };
        L34:
            return -1;
        L35:
            return 1;
        L36:
            return 3;
        L37:
            return 48;
        L38:
            return 16;
        L39:
            return 17;
        L40:
            return 80;
        L42:
            return 5;
        L6:
            if (r6.equals("center_horizontal") == false) goto L4;
            r7 = 6;
            goto L33
        L10:
            if (r6.equals("right") == false) goto L4;
            r7 = 5;
            goto L33
        L14:
            if (r6.equals("left") == false) goto L4;
            r7 = 4;
            goto L33
        L18:
            if (r6.equals("top") == false) goto L4;
            r7 = 3;
            goto L33
        L22:
            if (r6.equals("center_vertical") == false) goto L4;
            r7 = 2;
            goto L33
        L26:
            if (r6.equals("center") == false) goto L4;
            r7 = 1;
            goto L33
        L30:
            if (r6.equals("bottom") == false) goto L4;
            r7 = 0;
            goto L33
        }

        private int pvs(String r5) {
            if (TextUtils.isEmpty(r5) == false) goto L5;
            return -1;
        L5:
            String[] r6 = r5.split("\\|");
            if (r6 != null) goto L8;
        L14:
            return -1;
        L8:
            if (r6.length <= 0) goto L14;
            int r0 = r6.length;
            int r1 = 0;
            int r2 = 0;
        L11:
            if (r1 >= r0) goto L13;
            r2 = r2 | icD(r6[r1]);
            r1 = r1 + 1;
            goto L11
        L13:
            return r2;
        }

        public FrameLayout.LayoutParams icD() {
            FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams((int) this.pvs, (int) this.icD);
            r0.leftMargin = (int) this.Jd;
            r0.rightMargin = (int) this.NB;
            r0.topMargin = (int) this.sUS;
            r0.bottomMargin = (int) this.yiw;
            r0.gravity = this.Mxy;
            return r0;
        }

        @Override // com.bytedance.adsdk.ugeno.component.pvs.C0197pvs
        public /* synthetic */ ViewGroup.LayoutParams pvs() {
            return icD();
        }

        @Override // com.bytedance.adsdk.ugeno.component.pvs.C0197pvs
        public void pvs(Context r2, String r3, String r4) {
            if (TextUtils.isEmpty(r3) == false) goto L5;
            return;
        L5:
            super.pvs(r2, r3, r4);
            if (TextUtils.equals(r3, "layoutGravity") == false) goto L9;
            this.Mxy = pvs(r4);
            return;
        }
    }

    public pvs(Context r1) {
        super(r1);
    }

    public UGFrameLayout cR() {
        UGFrameLayout r0 = new UGFrameLayout(this.icD);
        this.ea = r0;
        r0.pvs(this);
        return this.ea;
    }

    @Override // com.bytedance.adsdk.ugeno.component.pvs, com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        this.ea.setEventMap(this.sq);
        super.icD();
    }

    @Override // com.bytedance.adsdk.ugeno.component.pvs
    public com.bytedance.adsdk.ugeno.component.pvs.C0197pvs so() {
        return new C0196pvs();
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return cR();
    }
}
