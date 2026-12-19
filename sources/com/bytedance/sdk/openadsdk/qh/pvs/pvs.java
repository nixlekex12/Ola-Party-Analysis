package com.bytedance.sdk.openadsdk.qh.pvs;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.NB.qh;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.sUS.Jd;
import com.bytedance.sdk.openadsdk.utils.Pj;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.qh.pvs.pvs$pvs, reason: collision with other inner class name */
    public interface InterfaceC0258pvs {
        void pvs(int r1, String r2, Throwable r3);

        void pvs(String r1, icD r2);
    }

    public pvs() {
    }

    private int pvs(qh r2) {
        Map<String, String> r3 = r2.Jd();
        if (r3 == null) goto L10;
        Object r4 = r3.get("image_size");
        if (r4 != null) goto L7;
        return 0;
    L7:
        if ((r4 instanceof Integer) == true) goto L9;
        return 0;
    L9:
        return ((Integer) r4).intValue();
    L10:
        return 0;
    }

    protected void pvs(int r1, String r2, Throwable r3, InterfaceC0258pvs r4) {
        if (r4 == null) goto L5;
        r4.pvs(r1, r2, r3);
        return;
    }

    protected void pvs(qh r5, InterfaceC0258pvs r6) {
        if (r6 == null) goto L16;
        Object r0 = r5.icD();
        int r1 = pvs(r5);
        if ((r0 instanceof byte[]) == false) goto L8;
        String r7 = r5.pvs();
        icD r2 = new icD((byte[]) r0, r1);
    L6:
        r6.pvs(r7, r2);
        return;
    L8:
        Bitmap r3 = null;
        if ((r0 instanceof Bitmap) == true) goto L11;
        r6.pvs(0, "not bitmap or gif result!", null);
        return;
    L11:
        if ((r5.vG() instanceof Bitmap) == false) goto L13;
        r3 = (Bitmap) r5.vG();
    L13:
        r7 = r5.pvs();
        r2 = new icD((Bitmap) r0, r3, r1);
        goto L6
    }

    public void pvs(com.bytedance.sdk.openadsdk.qh.pvs r3, final InterfaceC0258pvs r4, int r5, int r6, ImageView.ScaleType r7, String r8, final int r9, cR r10) {
        Jd.pvs(r3.pvs).pvs(r3.icD).pvs(r5).icD(r6).NB(Pj.Jd(mnm.pvs())).Jd(Pj.vG(mnm.pvs())).icD(r8).pvs(Bitmap.Config.RGB_565).pvs(r7).pvs(!TextUtils.isEmpty(r8)).pvs(new AnonymousClass2(this, r9)).pvs(new com.bytedance.sdk.openadsdk.sUS.icD(r10, r3.pvs, new AnonymousClass1(this, r4)));
    }
}
