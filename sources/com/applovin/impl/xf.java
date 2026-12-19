package com.applovin.impl;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class xf extends yb {
    private final fe n;
    private final Context o;

    public xf(fe r2, Context r3) {
        super(yb.c.f);
        this.n = r2;
        this.o = r3;
        this.c = t();
        this.d = s();
    }

    private SpannedString q() {
        if (this.n.y() == false) goto L14;
        if (TextUtils.isEmpty(this.n.c()) == true) goto L12;
        SpannableStringBuilder r0 = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("ADAPTER  ", -7829368));
        r0.append(StringUtils.createListItemDetailSpannedString(this.n.c(), -16777216));
        if (this.n.z() == false) goto L10;
        r0.append(StringUtils.createListItemDetailSubSpannedString("  LATEST  ", Color.rgb(255, 127, 0)));
        r0.append(StringUtils.createListItemDetailSpannedString(this.n.k(), -16777216));
    L10:
        return new SpannedString(r0);
    L12:
        return StringUtils.createListItemDetailSpannedString("Adapter Found", -16777216);
    L14:
        return StringUtils.createListItemDetailSpannedString("Adapter Missing", -65536);
    }

    private SpannedString s() {
        if (o() == true) goto L6;
        return null;
    L6:
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        r0.append(u());
        r0.append(new SpannableString("\n"));
        r0.append(q());
        if (this.n.q() != fe.a.d) goto L10;
        r0.append(new SpannableString("\n"));
        r0.append(StringUtils.createListItemDetailSpannedString("Invalid Integration", -65536));
    L10:
        return new SpannedString(r0);
    }

    private SpannedString t() {
        if (o() == false) goto L5;
        int r0 = -16777216;
    L7:
        return StringUtils.createSpannedString(this.n.g(), r0, 18, 1);
    L5:
        r0 = -7829368;
        goto L7
    }

    private SpannedString u() {
        if (this.n.C() == false) goto L15;
        if (StringUtils.isValidString(this.n.p()) == false) goto L9;
        SpannableStringBuilder r0 = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("SDK\t\t\t\t\t  ", -7829368));
        r0.append(StringUtils.createListItemDetailSpannedString(this.n.p(), -16777216));
        return new SpannedString(r0);
    L9:
        if (this.n.y() == false) goto L11;
        String r1 = "Retrieving SDK Version...";
    L13:
        return StringUtils.createListItemDetailSpannedString(r1, -16777216);
    L11:
        r1 = "SDK Found";
        goto L13
    L15:
        return StringUtils.createListItemDetailSpannedString("SDK Missing", -65536);
    }

    @Override // com.applovin.impl.yb
    public int d() {
        if (o() == false) goto L6;
        return R.drawable.applovin_ic_disclosure_arrow;
    L6:
        return super.h();
    }

    @Override // com.applovin.impl.yb
    public int e() {
        return r3.a(R.color.applovin_sdk_disclosureButtonColor, this.o);
    }

    @Override // com.applovin.impl.yb
    public int h() {
        int r0 = this.n.h();
        if (r0 > 0) goto L7;
        return R.drawable.applovin_ic_mediation_placeholder;
    L7:
        return r0;
    }

    @Override // com.applovin.impl.yb
    public boolean o() {
        if (this.n.q() == fe.a.b) goto L5;
        return true;
    L5:
        return false;
    }

    public fe r() {
        return this.n;
    }

    public String toString() {
        return "MediatedNetworkListItemViewModel{text=" + this.c + ", detailText=" + this.d + ", network=" + this.n + "}";
    }
}
