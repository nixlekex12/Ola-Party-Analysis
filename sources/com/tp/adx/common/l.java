package com.tp.adx.common;

import com.tp.adx.sdk.util.InnerLog;

/* JADX INFO: loaded from: classes4.dex */
public class l implements q {
    public final /* synthetic */ m.a a;

    public l(m r1, m.a r2) {
        this.a = r2;
    }

    @Override // com.tp.adx.common.q
    public void a(String r3) {
        InnerLog.i("tradplus", "oaid errMsg = " + r3);
    }

    @Override // com.tp.adx.common.q
    public void a(String r3, boolean r4) {
        InnerLog.i("tradplus", "oaid = " + r3 + " isOaidTrackLimited = " + r4);
        m.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(r3, r4);
        return;
    }
}
