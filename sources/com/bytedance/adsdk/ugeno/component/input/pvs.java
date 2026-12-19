package com.bytedance.adsdk.ugeno.component.input;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import com.bytedance.adsdk.ugeno.component.icD;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends icD<EditText> {
    private int BSi;
    private String CjQ;
    private String OyE;
    private float ZsW;
    private int cnN;
    private int ea;
    private int joF;
    private int pvs;
    private String qd;
    private String thO;

    public pvs(Context r1) {
        super(r1);
        this.pvs = 1;
        this.BSi = Integer.MAX_VALUE;
        this.joF = 2;
    }

    private int NB(String r5) {
        switch(r5.hashCode()) {
            case -1034364087: goto L18;
            case 3556653: goto L15;
            case 96619420: goto L12;
            case 106642798: goto L9;
            case 1216985755: goto L6;
            default: goto L20;
        };
    L20:
        byte r6 = -1;
    L21:
        if (r6 == 0) goto L30;
        if (r6 == 1) goto L29;
        if (r6 == 2) goto L28;
        if (r6 == 3) goto L26;
        return 1;
    L26:
        return 32;
    L28:
        return 2;
    L29:
        return 3;
    L30:
        return TJ.FLAG_FORCESSE3;
    L6:
        if (r5.equals("password") == false) goto L20;
        r6 = 0;
        goto L21
    L9:
        if (r5.equals("phone") == false) goto L20;
        r6 = 1;
        goto L21
    L12:
        if (r5.equals("email") == false) goto L20;
        r6 = 3;
        goto L21
    L15:
        if (r5.equals("text") == false) goto L20;
        r6 = 4;
        goto L21
    L18:
        if (r5.equals("number") == false) goto L20;
        r6 = 2;
        goto L21
    }

    private int sUS(String r4) {
        r4.hashCode();
        byte r2 = -1;
        switch(r4.hashCode()) {
            case -1364013995: goto L14;
            case 3317767: goto L10;
            case 108511772: goto L6;
            default: goto L17;
        };
    L17:
        switch(r2) {
            case 0: goto L21;
            case 1: goto L20;
            case 2: goto L19;
            default: goto L25;
        };
    L19:
        return 5;
    L20:
        return 3;
    L21:
        return 17;
    L25:
        return 2;
    L6:
        if (r4.equals("right") == false) goto L17;
        r2 = 2;
        goto L17
    L10:
        if (r4.equals("left") == false) goto L17;
        r2 = 1;
        goto L17
    L14:
        if (r4.equals("center") == false) goto L17;
        r2 = 0;
        goto L17
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        super.icD();
        ((EditText) this.NB).setInputType(this.pvs);
        ((EditText) this.NB).setText(this.thO);
        ((EditText) this.NB).setTextSize(1, this.ZsW);
        ((EditText) this.NB).setTextColor(this.ea);
        ((EditText) this.NB).setLines(this.cnN);
        ((EditText) this.NB).setMaxLines(this.BSi);
        ((EditText) this.NB).setGravity(this.joF);
        ((EditText) this.NB).setHint(this.qd);
    }

    public EditText pvs() {
        UGEditText r0 = new UGEditText(this.icD);
        r0.pvs(this);
        return r0;
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void pvs(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        super.pvs(r3, r4);
        r3.hashCode();
        byte r0 = -1;
        switch(r3.hashCode()) {
            case -1065511464: goto L45;
            case -1063571914: goto L41;
            case -1048634236: goto L37;
            case -1003668786: goto L33;
            case 3202695: goto L29;
            case 3556653: goto L25;
            case 102977279: goto L21;
            case 390232059: goto L17;
            case 1554823821: goto L13;
            case 1706976804: goto L9;
            default: goto L48;
        };
    L48:
        switch(r0) {
            case 0: goto L68;
            case 1: goto L66;
            case 2: goto L64;
            case 3: goto L62;
            case 4: goto L60;
            case 5: goto L58;
            case 6: goto L56;
            case 7: goto L54;
            case 8: goto L52;
            case 9: goto L50;
            default: goto L70;
        };
    L50:
        this.pvs = NB(r4);
        return;
    L52:
        this.OyE = r4;
        return;
    L54:
        this.BSi = Integer.parseInt(r4);
        return;
    L56:
        this.cnN = Integer.parseInt(r4);
        return;
    L58:
        this.thO = r4;
        return;
    L60:
        this.qd = r4;
        return;
    L62:
        this.ZsW = Float.parseFloat(r4);
        return;
    L64:
        this.CjQ = r4;
        return;
    L66:
        this.ea = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r4);
        return;
    L68:
        this.joF = sUS(r4);
        return;
    L70:
        return;
    L9:
        if (r3.equals(RemoteMessageConst.INPUT_TYPE) == false) goto L48;
        r0 = 9;
        goto L48
    L13:
        if (r3.equals("ellipsize") == false) goto L48;
        r0 = 8;
        goto L48
    L17:
        if (r3.equals("maxLines") == false) goto L48;
        r0 = 7;
        goto L48
    L21:
        if (r3.equals("lines") == false) goto L48;
        r0 = 6;
        goto L48
    L25:
        if (r3.equals("text") == false) goto L48;
        r0 = 5;
        goto L48
    L29:
        if (r3.equals("hint") == false) goto L48;
        r0 = 4;
        goto L48
    L33:
        if (r3.equals("textSize") == false) goto L48;
        r0 = 3;
        goto L48
    L37:
        if (r3.equals("textStyle") == false) goto L48;
        r0 = 2;
        goto L48
    L41:
        if (r3.equals("textColor") == false) goto L48;
        r0 = 1;
        goto L48
    L45:
        if (r3.equals("textAlign") == false) goto L48;
        r0 = 0;
        goto L48
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return pvs();
    }
}
