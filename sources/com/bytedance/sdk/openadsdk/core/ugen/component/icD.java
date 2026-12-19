package com.bytedance.sdk.openadsdk.core.ugen.component;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.core.widget.GifView;

/* JADX INFO: loaded from: classes2.dex */
public class icD extends com.bytedance.adsdk.ugeno.component.icD<GifView> {
    protected ImageView.ScaleType ea;
    protected String pvs;

    public icD(Context r1) {
        super(r1);
        this.ea = ImageView.ScaleType.FIT_CENTER;
    }

    private ImageView.ScaleType NB(String r4) {
        ImageView.ScaleType r0 = ImageView.ScaleType.FIT_XY;
        r4.hashCode();
        byte r2 = -1;
        switch(r4.hashCode()) {
            case -1364013995: goto L30;
            case -1274298614: goto L26;
            case -522179887: goto L22;
            case -340708175: goto L18;
            case 97441490: goto L14;
            case 520762310: goto L10;
            case 1161480325: goto L6;
            default: goto L33;
        };
    L33:
        switch(r2) {
            case 0: goto L42;
            case 1: goto L48;
            case 2: goto L47;
            case 3: goto L46;
            case 4: goto L45;
            case 5: goto L44;
            case 6: goto L43;
            default: goto L49;
        };
    L49:
        return r0;
    L43:
        return ImageView.ScaleType.CENTER_CROP;
    L44:
        return ImageView.ScaleType.FIT_CENTER;
    L45:
        return ImageView.ScaleType.FIT_XY;
    L46:
        return ImageView.ScaleType.CENTER_INSIDE;
    L47:
        return ImageView.ScaleType.FIT_START;
    L48:
        return ImageView.ScaleType.FIT_END;
    L42:
        return ImageView.ScaleType.CENTER;
    L6:
        if (r4.equals("centerCrop") == false) goto L33;
        r2 = 6;
        goto L33
    L10:
        if (r4.equals("fitCenter") == false) goto L33;
        r2 = 5;
        goto L33
    L14:
        if (r4.equals("fitXY") == false) goto L33;
        r2 = 4;
        goto L33
    L18:
        if (r4.equals("centerInside") == false) goto L33;
        r2 = 3;
        goto L33
    L22:
        if (r4.equals("fitStart") == false) goto L33;
        r2 = 2;
        goto L33
    L26:
        if (r4.equals("fitEnd") == false) goto L33;
        r2 = 1;
        goto L33
    L30:
        if (r4.equals("center") == false) goto L33;
        r2 = 0;
        goto L33
    }

    private void so() {
        if (TextUtils.isEmpty(this.pvs) == false) goto L6;
        return;
    L6:
        if (this.pvs.startsWith("local://") == false) goto L9;
        String r0 = this.pvs.replace("local://", "");
        ((GifView) this.NB).pvs(com.bytedance.adsdk.ugeno.icD.Jd.icD(this.icD, r0), false);
        return;
    L9:
        com.bytedance.adsdk.ugeno.vG.pvs().icD().pvs(this.icD, this.pvs, (ImageView) this.NB);
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        super.icD();
        so();
        ((GifView) this.NB).setScaleType(this.ea);
    }

    public GifView pvs() {
        GifView r0 = new GifView(this.icD);
        this.NB = r0;
        return r0;
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void pvs(String r2, String r3) {
        super.pvs(r2, r3);
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        r2.hashCode();
        if (r2.equals("scaleType") == false) goto L8;
        this.ea = NB(r3);
        return;
    L8:
        if (r2.equals("src") == false) goto L14;
        this.pvs = r3;
        return;
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return pvs();
    }
}
