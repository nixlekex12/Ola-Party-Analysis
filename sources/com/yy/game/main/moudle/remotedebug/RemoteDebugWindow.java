package com.yy.game.main.moudle.remotedebug;

import android.content.Context;
import com.google.android.gms.location.LocationRequest;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;

/* JADX INFO: loaded from: classes5.dex */
public class RemoteDebugWindow extends DefaultWindow {
    private f a;

    public RemoteDebugWindow(Context r3, g0 r4) {
        super(r3, r4, "远程调试");
        getBaseLayer().setBackgroundColor(-1);
        this.a = new f(r3, r4);
        getBaseLayer().addView(this.a);
        setWindowType(LocationRequest.PRIORITY_LOW_POWER);
    }

    public f getEnvSettingPager() {
        return this.a;
    }

    public void uc(String r2) {
        this.a.Fc(r2);
    }
}
