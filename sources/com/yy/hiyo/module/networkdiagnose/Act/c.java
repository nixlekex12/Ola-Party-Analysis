package com.yy.hiyo.module.networkdiagnose.Act;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import com.live.party.R;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes8.dex */
public class c implements b {
    public c() {
    }

    @Override // com.yy.hiyo.module.networkdiagnose.Act.b
    public String a() {
        return x0.k(R.string.check_network_open_wifi_switch_tips);
    }

    @Override // com.yy.hiyo.module.networkdiagnose.Act.b
    public void b(Activity r5) {
        Intent r0 = new Intent();
        r0.setComponent(new ComponentName("com.android.settings", "com.android.settings.wifi.WifiSettings"));
        r5.startActivity(r0);
    }
}
