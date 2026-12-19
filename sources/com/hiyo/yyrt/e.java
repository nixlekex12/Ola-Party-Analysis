package com.hiyo.yyrt;

import android.app.Activity;
import android.content.ServiceConnection;
import android.os.Bundle;
import com.hiyo.sepservice.service.GameServiceManager;
import com.hiyo.sepservice.service.IGameServiceConnection;
import com.hiyo.sepservice.service.ILauncherStageListener;
import com.hiyo.sepservice.stat.SubprocessStat;
import org.cocos2dx.lib.common.sep.open.IServiceConnection;
import org.cocos2dx.lib.common.sep.open.IServiceStarter;
import org.cocos2dx.lib.common.sep.open.SepServiceManager;

/* JADX INFO: loaded from: classes4.dex */
public class e implements IServiceStarter {
    private final c a;

    class a implements IGameServiceConnection {
        final /* synthetic */ IServiceConnection a;
        final /* synthetic */ e b;

        a(e r1, IServiceConnection r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void a(ILauncherStageListener r0) {
            b(r0);
        }

        private static /* synthetic */ void b(ILauncherStageListener r0) {
            if (r0 == null) goto L5;
            r0.onDestroy();
            return;
        }

        @Override // com.hiyo.sepservice.service.IGameServiceConnection
        public String getGameId() {
            return this.a.getGameId();
        }

        @Override // com.hiyo.sepservice.service.IGameServiceConnection
        public ServiceConnection getRealConnection() {
            return this.a;
        }

        @Override // com.hiyo.sepservice.service.IGameServiceConnection
        public SubprocessStat getSubProcessStat() {
            return null;
        }

        @Override // com.hiyo.sepservice.service.IGameServiceConnection
        public void setLauncherStageListener(final ILauncherStageListener r3) {
            this.a.addLauncherEventCallback(new d(r3));
        }
    }

    public e() {
        this.a = new c();
    }

    public static void a() {
        SepServiceManager.getInstance().setGameServiceProvider(new e());
    }

    @Override // org.cocos2dx.lib.common.sep.open.IServiceStarter
    public int bindGameService(Activity r3, IServiceConnection r4, Bundle r5) {
        a r0 = new a(this, r4);
        if (r5 != null) goto L6;
        r5 = new Bundle();
    L6:
        r5.putInt("mPId", com.hiyo.sepservice.a.a());
        return GameServiceManager.a.q(r3, r0, this.a, r5);
    }

    @Override // org.cocos2dx.lib.common.sep.open.IServiceStarter
    public void onServiceDisconnect(Activity r1, ServiceConnection r2, int r3) {
        unbindGameService(r1, r2);     // Catch: Exception -> L5
    L3:
        GameServiceManager.a.k(Integer.valueOf(r3));
    }

    @Override // org.cocos2dx.lib.common.sep.open.IServiceStarter
    public void unbindGameService(Activity r3, ServiceConnection r4) {
        GameServiceManager.a.s(r3, r4, -1);
    }
}
