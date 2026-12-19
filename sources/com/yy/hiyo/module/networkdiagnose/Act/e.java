package com.yy.hiyo.module.networkdiagnose.Act;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.live.party.R;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes8.dex */
public class e implements b {
    public e() {
    }

    @Override // com.yy.hiyo.module.networkdiagnose.Act.b
    public String a() {
        return x0.k(R.string.checking_network_need_wifi_auth);
    }

    @Override // com.yy.hiyo.module.networkdiagnose.Act.b
    public void b(Activity r4) {
        r4.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://clients3.google.com/generate_204")));
    }
}
