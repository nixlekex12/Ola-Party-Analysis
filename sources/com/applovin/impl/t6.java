package com.applovin.impl;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class t6 extends yb {
    private final u6 n;
    private final Context o;

    public t6(u6 r2, Context r3) {
        super(yb.c.f);
        this.n = r2;
        this.o = r3;
        this.c = r();
        this.d = q();
    }

    private SpannedString q() {
        return new SpannedString("Displayed " + zp.a(this.n.b(), true));
    }

    private SpannedString r() {
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        r0.append(this.n.c());
        r0.append(" - ");
        r0.append(this.n.d());
        return new SpannedString(r0);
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
    public boolean o() {
        return true;
    }
}
