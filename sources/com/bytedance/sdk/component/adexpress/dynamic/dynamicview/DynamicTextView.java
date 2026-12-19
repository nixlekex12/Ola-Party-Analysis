package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.dynamic.Jd.qh;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.adexpress.widget.AnimationText;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.uc;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class DynamicTextView extends DynamicBaseWidgetImp {
    public DynamicTextView(Context r7, DynamicRootView r8, so r9) {
        super(r7, r8, r9);
        this.so += 6;
        if (this.kj.qD() == false) goto L5;
        AnimationText r10 = new AnimationText(r7, this.kj.yiw(), this.kj.NB(), 1, this.kj.so());
        this.bNS = r10;
        r10.setMaxLines(1);
    L6:
        this.bNS.setTag(Integer.valueOf(getClickArea()));
        addView(this.bNS, getWidgetLayoutParams());
        return;
    L5:
        TextView r11 = new TextView(r7);
        this.bNS = r11;
        r11.setIncludeFontPadding(false);
        goto L6
    }

    private void Wyp() {
        if (TextUtils.equals(this.Ju.Wyp().icD(), "source") == false) goto L5;
    L8:
        int[] r0 = qh.icD(this.kj.sUS(), this.kj.NB(), true);
        int r3 = (int) yiw.pvs(getContext(), this.kj.icD());
        int r5 = (int) yiw.pvs(getContext(), this.kj.vG());
        int r6 = (int) yiw.pvs(getContext(), this.kj.Jd());
        int r7 = (int) yiw.pvs(getContext(), this.kj.pvs());
        int r8 = Math.min(r3, r7);
        if (TextUtils.equals(this.Ju.Wyp().icD(), "source") == false) goto L16;
        int r1 = ((this.so - ((int) yiw.pvs(getContext(), this.kj.NB()))) - r3) - r7;
        if (r1 <= 1) goto L16;
        if (r1 > (r8 * 2)) goto L16;
        int r2 = r1 / 2;
        this.bNS.setPadding(r5, r3 - r2, r6, r7 - (r1 - r2));
        return;
    L16:
        int r4 = (((r0[1] + r3) + r7) - this.so) - 2;
        if (r4 > 1) goto L20;
        return;
    L20:
        if (r4 > (r8 * 2)) goto L23;
        int r9 = r4 / 2;
        this.bNS.setPadding(r5, r3 - r9, r6, r7 - (r4 - r9));
    L38:
        if (TextUtils.equals(this.Ju.Wyp().icD(), "fillButton") == false) goto L41;
        this.bNS.setTextAlignment(2);
        ((TextView) this.bNS).setGravity(17);
        return;
    L41:
        return;
    L23:
        if (r4 > (r3 + r7)) goto L29;
        View r10 = this.bNS;
        if (r3 <= r7) goto L27;
        int r11 = r3 - (r4 - r8);
        int r12 = r7 - r8;
    L28:
        r10.setPadding(r5, r11, r6, r12);
        goto L38
    L27:
        r11 = r3 - r8;
        r12 = r7 - (r4 - r8);
        goto L28
    L29:
        final int r13 = (r4 - r3) - r7;
        this.bNS.setPadding(r5, 0, r6, 0);
        float r14 = 1.0f;
        if (r13 > (((int) yiw.pvs(getContext(), 1.0f)) + 1)) goto L34;
        TextView r15 = (TextView) this.bNS;
        float r16 = this.kj.NB();
    L32:
        r15.setTextSize(r16 - r14);
        goto L38
    L34:
        if (r13 > ((((int) yiw.pvs(getContext(), 1.0f)) + 1) * 2)) goto L36;
        r15 = (TextView) this.bNS;
        r16 = this.kj.NB();
        r14 = 2.0f;
        goto L32
    L36:
        post(new AnonymousClass1(this, r13));
        goto L38
    L5:
        if (TextUtils.equals(this.Ju.Wyp().icD(), "title") == true) goto L8;
        if (TextUtils.equals(this.Ju.Wyp().icD(), "text_star") == false) goto L38;
        goto L8
    }

    private boolean pvs() {
        DynamicRootView r0 = this.IP;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getRenderRequest() != null) goto L7;
        return false;
    L7:
        if (this.IP.getRenderRequest().Wyp() == 4) goto L13;
        return true;
    L13:
        return false;
    }

    private void qh() {
        if ((this.bNS instanceof AnimationText) == true) goto L5;
        return;
    L5:
        String r0 = getText();
        ArrayList r1 = new ArrayList();
        JSONArray r2 = new JSONArray(r0);     // Catch: JSONException -> L11
        int r3 = 0;
    L8:
        if (r3 >= r2.length()) goto L12;
        r1.add(r2.optString(r3));     // Catch: JSONException -> L11
        r3 = r3 + 1;
    L12:
        ((AnimationText) this.bNS).setMaxLines(1);
        ((AnimationText) this.bNS).setTextColor(this.kj.yiw());
        ((AnimationText) this.bNS).setTextSize(this.kj.NB());
        ((AnimationText) this.bNS).setAnimationText(r1);
        ((AnimationText) this.bNS).setAnimationType(this.kj.OhP());
        ((AnimationText) this.bNS).setAnimationDuration(this.kj.od() * 1000);
        ((AnimationText) this.bNS).pvs();
        return;
    L11:
        r1.add(r0);
        goto L12
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        if (TextUtils.isEmpty(getText()) == false) goto L7;
        this.bNS.setVisibility(4);
        return true;
    L7:
        if (this.kj.qD() == false) goto L10;
        qh();
        return true;
    L10:
        ((TextView) this.bNS).setText(this.kj.sUS());
        ((TextView) this.bNS).setTextDirection(5);
        this.bNS.setTextAlignment(this.kj.so());
        ((TextView) this.bNS).setTextColor(this.kj.yiw());
        ((TextView) this.bNS).setTextSize(this.kj.NB());
        if (this.kj.OT() == true) goto L14;
        ((TextView) this.bNS).setMaxLines(1);
        ((TextView) this.bNS).setGravity(17);
    L13:
        ((TextView) this.bNS).setEllipsize(TextUtils.TruncateAt.END);
    L17:
        so r0 = this.Ju;
        if (r0 != null) goto L20;
    L87:
        return true;
    L20:
        if (r0.Wyp() == null) goto L87;
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L37;
        if (pvs() == false) goto L37;
        if (TextUtils.equals(this.Ju.Wyp().icD(), "text_star") == false) goto L29;
    L34:
        setVisibility(8);
        return true;
    L29:
        if (TextUtils.equals(this.Ju.Wyp().icD(), "score-count") == true) goto L34;
        if (TextUtils.equals(this.Ju.Wyp().icD(), "score-count-type-1") == true) goto L34;
        if (TextUtils.equals(this.Ju.Wyp().icD(), "score-count-type-2") == true) goto L34;
    L37:
        if (TextUtils.equals(this.Ju.Wyp().icD(), "score-count") == false) goto L39;
    L89:
        int r1 = Integer.parseInt(getText());     // Catch: NumberFormatException -> L72 Exception -> L88
    L73:
        if (r1 >= 0) goto L80;
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L78;
        setVisibility(8);     // Catch: Exception -> L88
        return true;
    L78:
        this.bNS.setVisibility(0);     // Catch: Exception -> L88
    L80:
        if (TextUtils.equals(this.Ju.Wyp().icD(), "score-count-type-2") == false) goto L83;
        ((TextView) this.bNS).setText(String.format(new DecimalFormat("(###,###,###)").format(r1), new Object[]{Integer.valueOf(r1)}));     // Catch: Exception -> L88
        ((TextView) this.bNS).setGravity(17);     // Catch: Exception -> L88
        return true;
    L83:
        pvs((TextView) this.bNS, r1, getContext(), "tt_comment_num");     // Catch: Exception -> L88
    L72:
        r1 = -1;
    L84:
        this.bNS.setTextAlignment(this.kj.so());
        ((TextView) this.bNS).setGravity(this.kj.Mxy());
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L87;
        Wyp();
        goto L87
    L39:
        if (TextUtils.equals(this.Ju.Wyp().icD(), "score-count-type-2") == true) goto L89;
        if (TextUtils.equals(this.Ju.Wyp().icD(), "text_star") == false) goto L59;
        double r2 = -1.0d;
        r2 = Double.parseDouble(getText());     // Catch: Exception -> L46
    L49:
        if (r2 < 0.0d) goto L53;
        if (r2 > 5.0d) goto L53;
    L57:
        ((TextView) this.bNS).setIncludeFontPadding(false);
        TextView r3 = (TextView) this.bNS;
        String r4 = String.format("%.1f", new Object[]{Double.valueOf(r2)});
    L61:
        r3.setText(r4);
    L53:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L56;
        setVisibility(8);
        return true;
    L56:
        this.bNS.setVisibility(0);
    L46:
        e = move-exception;
        Ju.pvs("DynamicStarView applyNativeStyle", e.toString());
        goto L49
    L59:
        if (TextUtils.equals("privacy-detail", this.Ju.Wyp().icD()) == false) goto L63;
        r3 = (TextView) this.bNS;
        r4 = "Permission list | Privacy policy";
        goto L61
    L63:
        if (TextUtils.equals(this.Ju.Wyp().icD(), "development-name") == false) goto L67;
        r3 = (TextView) this.bNS;
        StringBuilder r5 = new StringBuilder();
        Context r6 = com.bytedance.sdk.component.adexpress.Jd.pvs();
        String r7 = "tt_text_privacy_development";
    L65:
        r5.append(uc.pvs(r6, r7));
        r5.append(getText());
        r4 = r5.toString();
        goto L61
    L67:
        if (TextUtils.equals(this.Ju.Wyp().icD(), "app-version") == false) goto L69;
        r3 = (TextView) this.bNS;
        r5 = new StringBuilder();
        r6 = com.bytedance.sdk.component.adexpress.Jd.pvs();
        r7 = "tt_text_privacy_app_version";
        goto L65
    L69:
        r3 = (TextView) this.bNS;
        r4 = getText();
        goto L61
    L14:
        int r8 = this.kj.ny();
        if (r8 <= 0) goto L17;
        ((TextView) this.bNS).setLines(r8);
        goto L13
    }

    public String getText() {
        String r0 = this.kj.sUS();
        if (TextUtils.isEmpty(r0) == false) goto L15;
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == true) goto L10;
        if (TextUtils.equals(this.Ju.Wyp().icD(), "text_star") == false) goto L10;
        r0 = "5";
    L10:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == true) goto L15;
        if (TextUtils.equals(this.Ju.Wyp().icD(), "score-count") == false) goto L15;
        r0 = "6870";
    L15:
        if (TextUtils.equals(this.Ju.Wyp().icD(), "title") == true) goto L19;
        if (TextUtils.equals(this.Ju.Wyp().icD(), "subtitle") == true) goto L19;
        return r0;
    L19:
        return r0.replace("\n", "");
    }

    public void pvs(TextView r3, int r4, Context r5, String r6) {
        r3.setText("(" + String.format(uc.pvs(r5, r6), new Object[]{Integer.valueOf(r4)}) + ")");
        if (r4 != (-1)) goto L6;
        r3.setVisibility(8);
        return;
    }
}
