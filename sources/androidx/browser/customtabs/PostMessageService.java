package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class PostMessageService extends Service {
    private android.support.customtabs.d.a a;

    class a extends android.support.customtabs.d.a {
        final /* synthetic */ PostMessageService a;

        a(PostMessageService r1) {
            this.a = r1;
        }

        @Override // android.support.customtabs.d
        public void M(@NonNull android.support.customtabs.a r1, @NonNull String r2, @Nullable Bundle r3) throws RemoteException {
            r1.T(r2, r3);
        }

        @Override // android.support.customtabs.d
        public void j(@NonNull android.support.customtabs.a r1, @Nullable Bundle r2) throws RemoteException {
            r1.U(r2);
        }
    }

    public PostMessageService() {
        this.a = new a(this);
    }

    @Override // android.app.Service
    @NonNull
    public IBinder onBind(@Nullable Intent r1) {
        return this.a;
    }
}
