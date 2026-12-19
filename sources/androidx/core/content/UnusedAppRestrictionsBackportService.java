package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {
    private androidx.core.app.unusedapprestrictions.b.a a;

    class a extends androidx.core.app.unusedapprestrictions.b.a {
        final /* synthetic */ UnusedAppRestrictionsBackportService a;

        a(UnusedAppRestrictionsBackportService r1) {
            this.a = r1;
        }

        @Override // androidx.core.app.unusedapprestrictions.b
        public void K(@Nullable androidx.core.app.unusedapprestrictions.a r2) throws RemoteException {
            if (r2 != null) goto L4;
            return;
        L4:
            l r0 = new l(r2);
            this.a.a(r0);
        }
    }

    public UnusedAppRestrictionsBackportService() {
        this.a = new a(this);
    }

    protected abstract void a(@NonNull l r1);

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent r1) {
        return this.a;
    }
}
