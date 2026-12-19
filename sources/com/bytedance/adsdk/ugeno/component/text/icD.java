package com.bytedance.adsdk.ugeno.component.text;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.icD.vG;

/* JADX INFO: loaded from: classes.dex */
public class icD extends com.bytedance.adsdk.ugeno.component.icD<TextView> {
    private int BSi;
    private float Ca;
    private int CjQ;
    private int Cwg;
    private int OyE;
    private float ZsW;
    private float cGU;
    private int cnN;
    private int ea;
    private int joF;
    private float neB;
    private String pvs;
    private float qd;
    private float rW;
    private TextUtils.TruncateAt thO;

    public icD(Context r1) {
        super(r1);
        this.BSi = Integer.MAX_VALUE;
        this.OyE = 2;
        this.qd = -1.0f;
        this.rW = -1.0f;
    }

    private int Mxy(String r3) {
        r3.hashCode();
        byte r1 = -1;
        switch(r3.hashCode()) {
            case -1026963764: goto L14;
            case -972521773: goto L10;
            case 3387192: goto L6;
            default: goto L18;
        };
    L6:
        if (r3.equals("none") == false) goto L18;
        r1 = 2;
        goto L18
    L10:
        if (r3.equals("strikethrough") == false) goto L18;
        r1 = 1;
        goto L18
    L14:
        if (r3.equals("underline") == false) goto L18;
        r1 = 0;
    L18:
        switch(r1) {
            case 0: goto L21;
            case 1: goto L20;
            case 2: goto L23;
            default: goto L23;
        };
    L20:
        return 16;
    L21:
        return 8;
    L23:
        return Integer.MAX_VALUE;
    }

    private TextUtils.TruncateAt sUS(String r3) {
        r3.hashCode();
        byte r1 = -1;
        switch(r3.hashCode()) {
            case -1364013995: goto L14;
            case 100571: goto L10;
            case 109757538: goto L6;
            default: goto L17;
        };
    L17:
        switch(r1) {
            case 0: goto L22;
            case 1: goto L21;
            case 2: goto L19;
            default: goto L18;
        };
    L18:
        TextUtils.TruncateAt r4 = null;
    L20:
        this.thO = r4;
        return this.thO;
    L19:
        r4 = TextUtils.TruncateAt.START;
        goto L20
    L21:
        r4 = TextUtils.TruncateAt.END;
        goto L20
    L22:
        r4 = TextUtils.TruncateAt.MIDDLE;
        goto L20
    L6:
        if (r3.equals("start") == false) goto L17;
        r1 = 2;
        goto L17
    L10:
        if (r3.equals("end") == false) goto L17;
        r1 = 1;
        goto L17
    L14:
        if (r3.equals("center") == false) goto L17;
        r1 = 0;
        goto L17
    }

    private int so(String r4) {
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

    private int yiw(String r6) {
        int r0 = r6.hashCode();
        if (r0 == (-1178781136)) goto L16;
        if (r0 == (-1039745817)) goto L13;
        if (r0 == 3029637) goto L10;
    L18:
        byte r7 = -1;
    L19:
        if (r7 == 0) goto L23;
        if (r7 != 1) goto L26;
        return 2;
    L26:
        return 0;
    L23:
        return 1;
    L10:
        if (r6.equals("bold") == false) goto L18;
        r7 = 0;
        goto L19
    L13:
        if (r6.equals("normal") == false) goto L18;
        r7 = 2;
        goto L19
    L16:
        if (r6.equals("italic") == false) goto L18;
        r7 = 1;
        goto L19
    }

    public void NB(String r2) {
        this.pvs = r2;
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return;
    L6:
        if (TextUtils.equals("null", r2) == false) goto L8;
        this.pvs = "";
    L8:
        ((TextView) this.NB).setText(this.pvs);
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        super.icD();
        if (TextUtils.equals("null", this.pvs) == false) goto L5;
        this.pvs = "";
    L5:
        NB(this.pvs);
        ((TextView) this.NB).setTextSize(1, this.ZsW);
        ((TextView) this.NB).setTextColor(this.ea);
        ((TextView) this.NB).setLines(this.cnN);
        ((TextView) this.NB).setMaxLines(this.BSi);
        ((TextView) this.NB).setGravity(this.OyE);
        ((TextView) this.NB).setIncludeFontPadding(false);
        vG(this.joF);
        pvs(this.thO);
        ((TextView) this.NB).setTypeface(Typeface.DEFAULT, this.CjQ);
        if (Build.VERSION.SDK_INT < 28) goto L10;
        float r0 = this.qd;
        if (r0 < 0.0f) goto L10;
        ((TextView) this.NB).setLineSpacing(0.0f, r0);
    L10:
        ((TextView) this.NB).setShadowLayer(this.Ca, this.neB, this.cGU, this.Cwg);
    }

    public TextView pvs() {
        UGTextView r0 = new UGTextView(this.icD);
        r0.pvs(this);
        return r0;
    }

    public void pvs(TextUtils.TruncateAt r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        ((TextView) this.NB).setEllipsize(r2);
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
            case -1621067310: goto L65;
            case -1589741021: goto L61;
            case -1065511464: goto L57;
            case -1063571914: goto L53;
            case -1048634236: goto L49;
            case -1003668786: goto L45;
            case -879295043: goto L41;
            case -756368940: goto L37;
            case -756368939: goto L33;
            case -734428249: goto L29;
            case -515807685: goto L25;
            case 3556653: goto L21;
            case 102977279: goto L17;
            case 390232059: goto L13;
            case 1554823821: goto L9;
            default: goto L69;
        };
    L9:
        if (r4.equals("ellipsize") == false) goto L69;
        r0 = 14;
        goto L69
    L13:
        if (r4.equals("maxLines") == false) goto L69;
        r0 = 13;
        goto L69
    L17:
        if (r4.equals("lines") == false) goto L69;
        r0 = 12;
        goto L69
    L21:
        if (r4.equals("text") == false) goto L69;
        r0 = 11;
        goto L69
    L25:
        if (r4.equals("lineHeight") == false) goto L69;
        r0 = 10;
        goto L69
    L29:
        if (r4.equals("fontWeight") == false) goto L69;
        r0 = 9;
        goto L69
    L33:
        if (r4.equals("shadowDy") == false) goto L69;
        r0 = 8;
        goto L69
    L37:
        if (r4.equals("shadowDx") == false) goto L69;
        r0 = 7;
        goto L69
    L41:
        if (r4.equals("textDecoration") == false) goto L69;
        r0 = 6;
        goto L69
    L45:
        if (r4.equals("textSize") == false) goto L69;
        r0 = 5;
        goto L69
    L49:
        if (r4.equals("textStyle") == false) goto L69;
        r0 = 4;
        goto L69
    L53:
        if (r4.equals("textColor") == false) goto L69;
        r0 = 3;
        goto L69
    L57:
        if (r4.equals("textAlign") == false) goto L69;
        r0 = 2;
        goto L69
    L61:
        if (r4.equals("shadowColor") == false) goto L69;
        r0 = 1;
        goto L69
    L65:
        if (r4.equals("shadowRadius") == false) goto L69;
        r0 = 0;
    L69:
        switch(r0) {
            case 0: goto L99;
            case 1: goto L97;
            case 2: goto L95;
            case 3: goto L93;
            case 4: goto L91;
            case 5: goto L89;
            case 6: goto L87;
            case 7: goto L85;
            case 8: goto L83;
            case 9: goto L81;
            case 10: goto L79;
            case 11: goto L77;
            case 12: goto L75;
            case 13: goto L73;
            case 14: goto L71;
            default: goto L101;
        };
    L71:
        this.thO = sUS(r5);
        return;
    L73:
        this.BSi = Integer.parseInt(r5);
        return;
    L75:
        this.cnN = vG.pvs(r5, 0);
        return;
    L77:
        this.pvs = r5;
        return;
    L79:
        this.qd = vG.pvs(r5, 1.0f);
        return;
    L81:
        this.rW = vG.pvs(r5, -1.0f);
        return;
    L83:
        this.cGU = vG.pvs(r5, 0.0f);
        return;
    L85:
        this.neB = vG.pvs(r5, 0.0f);
        return;
    L87:
        this.joF = Mxy(r5);
        return;
    L89:
        this.ZsW = vG.pvs(r5, 0.0f);
        return;
    L91:
        this.CjQ = yiw(r5);
        return;
    L93:
        this.ea = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r5);
        return;
    L95:
        this.OyE = so(r5);
        return;
    L97:
        this.Cwg = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r5);
        return;
    L99:
        this.Ca = vG.pvs(r5, 0.0f);
        return;
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return pvs();
    }

    public void vG(int r2) {
        this.joF = r2;
        if (r2 != Integer.MAX_VALUE) goto L5;
        return;
    L5:
        ((TextView) this.NB).setPaintFlags(r2);
    }
}
