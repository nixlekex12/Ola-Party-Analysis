package com.yy.appbase.permission.checker;

import android.content.Context;
import android.net.sip.SipManager;
import android.net.sip.SipProfile;

/* JADX INFO: loaded from: classes5.dex */
class q implements k {
    private Context a;

    q(Context r1) {
        this.a = r1;
    }

    @Override // com.yy.appbase.permission.checker.k
    public boolean a() throws Throwable {
        if (SipManager.isApiSupported(this.a) == true) goto L5;
        return true;
    L5:
        SipManager r0 = SipManager.newInstance(this.a);
        if (r0 != null) goto L8;
        return true;
    L8:
        SipProfile.Builder r2 = new SipProfile.Builder("Permission", "127.0.0.1");
        r2.setPassword("password");
        SipProfile r3 = r2.build();
        r0.open(r3);
        r0.close(r3.getUriString());
        return true;
    }
}
