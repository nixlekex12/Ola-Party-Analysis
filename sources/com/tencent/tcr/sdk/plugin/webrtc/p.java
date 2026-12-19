package com.tencent.tcr.sdk.plugin.webrtc;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class p implements com.tencent.tcr.sdk.plugin.utils.d.a<String> {
    public final /* synthetic */ String a;

    public p(l r1, String r2) {
        this.a = r2;
    }

    @Override // com.tencent.tcr.sdk.plugin.utils.d.a
    public boolean a(String r4) {
        String r5 = r4;
        if (Pattern.matches(".*[|].*A", r5) == true) goto L5;
    L7:
        return false;
    L5:
        if (r5.split("[|]")[1].equals(this.a + "A") == false) goto L7;
        return true;
    }
}
