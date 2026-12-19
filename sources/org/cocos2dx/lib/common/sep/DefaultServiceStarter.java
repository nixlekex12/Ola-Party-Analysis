package org.cocos2dx.lib.common.sep;

import android.app.Activity;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicInteger;
import org.cocos2dx.lib.common.sep.open.IServiceConnection;
import org.cocos2dx.lib.common.sep.open.IServiceStarter;
import org.cocos2dx.lib.common.sep.open.ServiceInfoWrapper;
import org.cocos2dx.lib.common.sep.service.BaseYYRtGameService;
import org.cocos2dx.lib.common.sep.service.YYRtGameService1;
import org.cocos2dx.lib.common.sep.service.YYRtGameService2;
import org.cocos2dx.lib.common.sep.service.YYRtGameService3;
import org.cocos2dx.lib.common.sep.service.YYRtGameService4;
import org.cocos2dx.lib.common.sep.service.YYRtGameService5;

/* JADX INFO: loaded from: classes12.dex */
public class DefaultServiceStarter implements IServiceStarter {
    private final AtomicInteger mIdGenerator;

    public DefaultServiceStarter() {
        this.mIdGenerator = new AtomicInteger(0);
    }

    private <T extends BaseYYRtGameService> ServiceInfoWrapper<T> getServicesById(int r3) {
        int r4 = r3 % 5;
        if (r4 != 1) goto L5;
        Class r0 = YYRtGameService1.class;
    L16:
        return new ServiceInfoWrapper(r0, r4);
    L5:
        if (r4 != 2) goto L7;
        r0 = YYRtGameService2.class;
        goto L16
    L7:
        if (r4 != 3) goto L9;
        r0 = YYRtGameService3.class;
        goto L16
    L9:
        if (r4 == 4) goto L11;
        r0 = YYRtGameService5.class;
        goto L16
    L11:
        r0 = YYRtGameService4.class;
        goto L16
    }

    @Override // org.cocos2dx.lib.common.sep.open.IServiceStarter
    public int bindGameService(Activity r4, IServiceConnection r5, Bundle r6) {
        int r0 = this.mIdGenerator.incrementAndGet();
        Intent r2 = new Intent(r4, getServicesById(r0).serviceClazz);
        if (r6 == null) goto L5;
        r2.putExtras(r6);
    L5:
        r4.bindService(r2, r5, 1);
        return r0;
    }

    @Override // org.cocos2dx.lib.common.sep.open.IServiceStarter
    public void onServiceDisconnect(Activity r1, ServiceConnection r2, int r3) {
        r1.unbindService(r2);     // Catch: Exception -> L4
        return;
    }

    @Override // org.cocos2dx.lib.common.sep.open.IServiceStarter
    public void unbindGameService(Activity r1, ServiceConnection r2) {
        r1.unbindService(r2);     // Catch: Exception -> L4
        return;
    }
}
