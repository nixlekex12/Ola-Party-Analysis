package com.bytedance.adsdk.ugeno.component.text;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends com.bytedance.adsdk.ugeno.component.icD<RichTextView> {
    private int BSi;
    private String CjQ;
    private String OyE;
    private float ZsW;
    private int cnN;
    private int ea;
    private int joF;
    private String pvs;

    public pvs(Context r1) {
        super(r1);
        this.BSi = Integer.MAX_VALUE;
        this.joF = 2;
    }

    private int NB(String r4) {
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
        ((RichTextView) this.NB).setRichText(this.pvs);
        ((RichTextView) this.NB).setTextSize(1, this.ZsW);
        ((RichTextView) this.NB).setTextColor(this.ea);
        ((RichTextView) this.NB).setLines(this.cnN);
        ((RichTextView) this.NB).setMaxLines(this.BSi);
        ((RichTextView) this.NB).setGravity(this.joF);
    }

    public RichTextView pvs() {
        return new RichTextView(this.icD);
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
            case -1065511464: goto L37;
            case -1063571914: goto L33;
            case -1048634236: goto L29;
            case -1003668786: goto L25;
            case 3556653: goto L21;
            case 102977279: goto L17;
            case 390232059: goto L13;
            case 1554823821: goto L9;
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
        this.OyE = r4;
        return;
    L44:
        this.BSi = Integer.parseInt(r4);
        return;
    L46:
        this.cnN = Integer.parseInt(r4);
        return;
    L48:
        this.pvs = r4;
        return;
    L50:
        this.ZsW = Float.parseFloat(r4);
        return;
    L52:
        this.CjQ = r4;
        return;
    L54:
        this.ea = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r4);
        return;
    L56:
        this.joF = NB(r4);
        return;
    L58:
        return;
    L9:
        if (r3.equals("ellipsize") == false) goto L40;
        r0 = 7;
        goto L40
    L13:
        if (r3.equals("maxLines") == false) goto L40;
        r0 = 6;
        goto L40
    L17:
        if (r3.equals("lines") == false) goto L40;
        r0 = 5;
        goto L40
    L21:
        if (r3.equals("text") == false) goto L40;
        r0 = 4;
        goto L40
    L25:
        if (r3.equals("textSize") == false) goto L40;
        r0 = 3;
        goto L40
    L29:
        if (r3.equals("textStyle") == false) goto L40;
        r0 = 2;
        goto L40
    L33:
        if (r3.equals("textColor") == false) goto L40;
        r0 = 1;
        goto L40
    L37:
        if (r3.equals("textAlign") == false) goto L40;
        r0 = 0;
        goto L40
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return pvs();
    }
}
