package com.yy.hiyo.applicationroute;

import android.app.Application;
import android.util.Log;
import com.yy.base.utils.d1;
import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.hiyo.home.base.startup.StartUpBridgeHelper;
import com.yy.yylite.commonbase.crash.CrashSdk;

/* JADX INFO: loaded from: classes5.dex */
public class k implements com.yy.base.env.i {
    public k() {
    }

    @Override // com.yy.base.env.i
    public void a(Application r1, int r2) {
    }

    public String b(Application r1) {
        return "com.live.party:pushservice";
    }

    @Override // com.yy.base.env.i
    public void d(Application r4) {
        Log.e("vanda", "PushApplication attachBaseContext");
        com.yy.base.g.b = r4;
        CrashSdk.INSTANCE.crashHandlerProcessInit(r4, "HagoParty-android", HiidoSDK.o().k(r4));
        com.yy.hiyo.crashprotect.d.e();
    }

    @Override // com.yy.base.env.i
    public void e(Application r2) {
        d1.s(r2);
        StartUpBridgeHelper.a.b().onPushAppInit(r2);
    }
}
