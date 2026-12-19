package com.yy.base.utils.restart;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class ProcessPhoenix extends Service {
    public ProcessPhoenix() {
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent r1) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent r3, int r4, int r5) {
        ArrayList r0 = r3.getParcelableArrayListExtra("phoenix_restart_intents");
        startActivities((Intent[]) r0.toArray(new Intent[r0.size()]));
        stopSelf();
        Runtime.getRuntime().exit(0);
        return super.onStartCommand(r3, r4, r5);
    }
}
