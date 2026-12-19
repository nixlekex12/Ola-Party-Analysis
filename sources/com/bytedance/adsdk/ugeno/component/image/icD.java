package com.bytedance.adsdk.ugeno.component.image;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.icD.Jd;
import com.bytedance.adsdk.ugeno.vG;

/* JADX INFO: loaded from: classes.dex */
public class icD extends com.bytedance.adsdk.ugeno.component.icD<RoundImageView> {
    private float BSi;
    private int CjQ;
    protected boolean ZsW;
    protected ImageView.ScaleType ea;
    protected String pvs;

    public icD(Context r1) {
        super(r1);
        this.ea = ImageView.ScaleType.FIT_CENTER;
        this.CjQ = -1;
        this.BSi = -1.0f;
    }

    static /* synthetic */ View Jd(icD r0) {
        return r0.NB;
    }

    static /* synthetic */ Context icD(icD r0) {
        return r0.icD;
    }

    static /* synthetic */ View pvs(icD r0) {
        return r0.NB;
    }

    private ImageView.ScaleType sUS(String r4) {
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
        if (TextUtils.isEmpty(this.pvs) == false) goto L5;
        return;
    L5:
        ((RoundImageView) this.NB).setImageDrawable(null);
        if (this.pvs.startsWith("local://") == false) goto L10;
        String r0 = this.pvs.replace("local://", "");
        ((RoundImageView) this.NB).setImageResource(Jd.icD(this.icD, r0));
        return;
    L10:
        if (this.pvs.startsWith("@") == true) goto L16;
        vG.pvs().icD().pvs(this.icD, this.pvs, this.BSi, new AnonymousClass1(this));
        return;
    L16:
        int r1 = Integer.parseInt(this.pvs.substring(1));     // Catch: Exception -> L15
        ((RoundImageView) this.NB).setImageResource(r1);     // Catch: Exception -> L15
        return;
    }

    static /* synthetic */ Context vG(icD r0) {
        return r0.icD;
    }

    public void NB(String r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        super.icD();
        so();
        ((RoundImageView) this.NB).setScaleType(this.ea);
        ((RoundImageView) this.NB).setBorderColor(this.gSd);
        ((RoundImageView) this.NB).setCornerRadius(this.gA);
        ((RoundImageView) this.NB).setBorderWidth(this.sP);
        int r0 = this.CjQ;
        if (r0 == (-1)) goto L6;
        ((RoundImageView) this.NB).setColorFilter(r0);
        return;
    }

    public RoundImageView pvs() {
        RoundImageView r0 = new RoundImageView(this.icD);
        r0.pvs(this);
        return r0;
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void pvs(String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        super.pvs(r4, r5);
        r4.hashCode();
        byte r0 = -1;
        switch(r4.hashCode()) {
            case -1877911644: goto L25;
            case -878696350: goto L21;
            case -372324943: goto L17;
            case 114148: goto L13;
            case 1327599912: goto L9;
            default: goto L28;
        };
    L28:
        switch(r0) {
            case 0: goto L40;
            case 1: goto L38;
            case 2: goto L42;
            case 3: goto L32;
            case 4: goto L30;
            default: goto L44;
        };
    L30:
        this.CjQ = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r5);
        return;
    L32:
        this.pvs = r5;
        return;
    L38:
        this.BSi = com.bytedance.adsdk.ugeno.icD.vG.pvs(r5, -1.0f);
        return;
    L40:
        this.ea = sUS(r5);
        return;
    L42:
        this.ZsW = Boolean.parseBoolean(r5);     // Catch: NumberFormatException -> L36
        return;
    L36:
        this.ZsW = false;
        return;
    L44:
        return;
    L9:
        if (r4.equals("tintColor") == false) goto L28;
        r0 = 4;
        goto L28
    L13:
        if (r4.equals("src") == false) goto L28;
        r0 = 3;
        goto L28
    L17:
        if (r4.equals("isBgGaussianBlur") == false) goto L28;
        r0 = 2;
        goto L28
    L21:
        if (r4.equals("imageBlur") == false) goto L28;
        r0 = 1;
        goto L28
    L25:
        if (r4.equals("scaleType") == false) goto L28;
        r0 = 0;
        goto L28
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return pvs();
    }
}
