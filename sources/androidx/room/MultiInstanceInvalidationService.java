package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalRoomApi
public class MultiInstanceInvalidationService extends Service {
    int a;
    final HashMap<Integer, String> b;
    final RemoteCallbackList<r> c;
    private final s.a d;

    class a extends RemoteCallbackList<r> {
        final /* synthetic */ MultiInstanceInvalidationService a;

        a(MultiInstanceInvalidationService r1) {
            this.a = r1;
        }

        public void a(r r1, Object r2) {
            this.a.b.remove(Integer.valueOf(((Integer) r2).intValue()));
        }

        @Override // android.os.RemoteCallbackList
        public /* bridge */ /* synthetic */ void onCallbackDied(IInterface r1, Object r2) {
            a((r) r1, r2);
        }
    }

    class b extends s.a {
        final /* synthetic */ MultiInstanceInvalidationService a;

        b(MultiInstanceInvalidationService r1) {
            this.a = r1;
        }

        @Override // androidx.room.s
        public void G(int r8, String[] r9) {
            RemoteCallbackList<r> r0 = this.a.c;
            monitor-enter(r0);
            String r1 = this.a.b.get(Integer.valueOf(r8));     // Catch: Throwable -> L28
            if (r1 != null) goto L9;
            Log.w("ROOM", "Remote invalidation client ID not registered");     // Catch: Throwable -> L28
            monitor-exit(r0);     // Catch: Throwable -> L28
            return;
        L9:
            int r2 = this.a.c.beginBroadcast();     // Catch: Throwable -> L28
            int r3 = 0;
        L11:
            if (r3 >= r2) goto L25;
            int r4 = ((Integer) this.a.c.getBroadcastCookie(r3)).intValue();     // Catch: Throwable -> L22
            String r5 = this.a.b.get(Integer.valueOf(r4));     // Catch: Throwable -> L22
            if (r8 == r4) goto L21;
            if (r1.equals(r5) == false) goto L21;
            ((r) this.a.c.getBroadcastItem(r3)).f(r9);     // Catch: RemoteException -> L19 Throwable -> L22
        L19:
            e = move-exception;
            Log.w("ROOM", "Error invoking a remote callback", e);     // Catch: Throwable -> L22
        L21:
            r3 = r3 + 1;
            goto L11
        L22:
            th = move-exception;
            this.a.c.finishBroadcast();     // Catch: Throwable -> L28
            throw th;     // Catch: Throwable -> L28
        L25:
            this.a.c.finishBroadcast();     // Catch: Throwable -> L28
            monitor-exit(r0);     // Catch: Throwable -> L28
            return;
        L28:
            th = move-exception;
            throw th;
        }

        @Override // androidx.room.s
        public int J(r r6, String r7) {
            if (r7 != null) goto L5;
            return 0;
        L5:
            RemoteCallbackList<r> r1 = this.a.c;
            monitor-enter(r1);
            MultiInstanceInvalidationService r2 = this.a;     // Catch: Throwable -> L15
            int r3 = r2.a + 1;     // Catch: Throwable -> L15
            r2.a = r3;     // Catch: Throwable -> L15
            if (r2.c.register(r6, Integer.valueOf(r3)) == false) goto L12;
            this.a.b.put(Integer.valueOf(r3), r7);     // Catch: Throwable -> L15
            monitor-exit(r1);     // Catch: Throwable -> L15
            return r3;
        L12:
            this.a.a--;     // Catch: Throwable -> L15
            monitor-exit(r1);     // Catch: Throwable -> L15
            return 0;
        L15:
            th = move-exception;
            throw th;
        }

        @Override // androidx.room.s
        public void X(r r3, int r4) {
            RemoteCallbackList<r> r0 = this.a.c;
            monitor-enter(r0);
            this.a.c.unregister(r3);     // Catch: Throwable -> L7
            this.a.b.remove(Integer.valueOf(r4));     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    public MultiInstanceInvalidationService() {
        this.b = new HashMap();
        this.c = new a(this);
        this.d = new b(this);
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@NonNull Intent r1) {
        return this.d;
    }
}
