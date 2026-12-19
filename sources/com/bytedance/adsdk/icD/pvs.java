package com.bytedance.adsdk.icD;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.adsdk.lottie.LottieAnimationView;
import com.bytedance.adsdk.ugeno.component.icD;
import com.bytedance.adsdk.ugeno.icD.vG;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends icD<LottieAnimationView> {
    private boolean BSi;
    private boolean CjQ;
    private float OyE;
    private String ZsW;
    private boolean cnN;
    private String ea;
    private float joF;
    protected ImageView.ScaleType pvs;
    private HashMap<String, Bitmap> thO;

    public pvs(Context r1) {
        super(r1);
        this.ZsW = "images";
        this.joF = 1.0f;
        this.pvs = ImageView.ScaleType.FIT_CENTER;
        this.thO = new HashMap();
    }

    static /* synthetic */ JSONObject Jd(pvs r0) {
        return r0.Jd;
    }

    private String NB(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return "";
    L6:
        if (r3.contains("local") == true) goto L9;
        return "";
    L9:
        if (r3.contains("shake_phone") == false) goto L13;
        return "lottie_json/shake_phone.json";
    L13:
        if (r3.contains("swipe_right") == false) goto L16;
        return "lottie_json/swipe_right.json";
    L16:
        return "";
    }

    static /* synthetic */ HashMap NB(pvs r0) {
        return r0.thO;
    }

    static /* synthetic */ JSONObject icD(pvs r0) {
        return r0.Jd;
    }

    static /* synthetic */ JSONObject pvs(pvs r0) {
        return r0.Jd;
    }

    static /* synthetic */ Context sUS(pvs r0) {
        return r0.icD;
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

    static /* synthetic */ JSONObject vG(pvs r0) {
        return r0.Jd;
    }

    static /* synthetic */ View yiw(pvs r0) {
        return r0.NB;
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        super.icD();
        ((LottieAnimationView) this.NB).setProgress(this.OyE);
        if (this.joF > 0.0f) goto L5;
        this.joF = 1.0f;
    L5:
        ((LottieAnimationView) this.NB).setSpeed(this.joF);
        if (this.ea.startsWith("local") == false) goto L8;
        String r0 = NB(this.ea);
        ((LottieAnimationView) this.NB).setAnimation(r0);
        ((LottieAnimationView) this.NB).setImageAssetsFolder(this.ZsW);
    L9:
        ((LottieAnimationView) this.NB).setScaleType(this.pvs);
        ((LottieAnimationView) this.NB).icD(this.BSi);
        ((LottieAnimationView) this.NB).pvs();
        return;
    L8:
        ((LottieAnimationView) this.NB).setAnimationFromUrl(this.ea);
        ((LottieAnimationView) this.NB).setImageAssetDelegate(new AnonymousClass1(this));
        goto L9
    }

    public LottieAnimationView pvs() {
        LottieAnimationView r0 = new LottieAnimationView(this.icD);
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
            case -1877911644: goto L37;
            case -1001078227: goto L33;
            case -878289888: goto L29;
            case -291235277: goto L25;
            case 114148: goto L21;
            case 3327652: goto L17;
            case 109641799: goto L13;
            case 1438608771: goto L9;
            default: goto L40;
        };
    L40:
        switch(r0) {
            case 0: goto L56;
            case 1: goto L54;
            case 2: goto L52;
            case 3: goto L50;
            case 4: goto L48;
            case 5: goto L46;
            case 6: goto L44;
            case 7: goto L42;
            default: goto L58;
        };
    L42:
        this.cnN = vG.pvs(r5, false);
        return;
    L44:
        this.joF = vG.pvs(r5, 1.0f);
        return;
    L46:
        this.BSi = vG.pvs(r5, false);
        return;
    L48:
        this.ea = r5;
        return;
    L50:
        this.CjQ = vG.pvs(r5, false);
        return;
    L52:
        this.ZsW = r5;
        return;
    L54:
        this.OyE = vG.pvs(r5, 0.0f);
        return;
    L56:
        this.pvs = sUS(r5);
        return;
    L58:
        return;
    L9:
        if (r4.equals("autoPlay") == false) goto L40;
        r0 = 7;
        goto L40
    L13:
        if (r4.equals("speed") == false) goto L40;
        r0 = 6;
        goto L40
    L17:
        if (r4.equals("loop") == false) goto L40;
        r0 = 5;
        goto L40
    L21:
        if (r4.equals("src") == false) goto L40;
        r0 = 4;
        goto L40
    L25:
        if (r4.equals("autoReverse") == false) goto L40;
        r0 = 3;
        goto L40
    L29:
        if (r4.equals("imagePath") == false) goto L40;
        r0 = 2;
        goto L40
    L33:
        if (r4.equals("progress") == false) goto L40;
        r0 = 1;
        goto L40
    L37:
        if (r4.equals("scaleType") == false) goto L40;
        r0 = 0;
        goto L40
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return pvs();
    }
}
