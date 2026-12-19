package androidx.localbroadcastmanager.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final Object f = null;
    private static a g;
    private final Context a;
    private final HashMap<BroadcastReceiver, ArrayList<c>> b;
    private final HashMap<String, ArrayList<c>> c;
    private final ArrayList<b> d;
    private final Handler e;

    /* JADX INFO: renamed from: androidx.localbroadcastmanager.content.a$a, reason: collision with other inner class name */
    class HandlerC0072a extends Handler {
        final /* synthetic */ a a;

        HandlerC0072a(a r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            if (r3.what == 1) goto L5;
            super.handleMessage(r3);
            return;
        L5:
            this.a.a();
        }
    }

    private static final class b {
        final Intent a;
        final ArrayList<c> b;

        b(Intent r1, ArrayList<c> r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private static final class c {
        final IntentFilter a;
        final BroadcastReceiver b;
        boolean c;
        boolean d;

        c(IntentFilter r1, BroadcastReceiver r2) {
            this.a = r1;
            this.b = r2;
        }

        public String toString() {
            StringBuilder r0 = new StringBuilder(TJ.FLAG_FORCESSE3);
            r0.append("Receiver{");
            r0.append(this.b);
            r0.append(" filter=");
            r0.append(this.a);
            if (this.d == false) goto L5;
            r0.append(" DEAD");
        L5:
            r0.append("}");
            return r0.toString();
        }
    }

    static {
        f = new Object();
    }

    private a(Context r2) {
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new ArrayList();
        this.a = r2;
        this.e = new HandlerC0072a(this, r2.getMainLooper());
    }

    @NonNull
    public static a b(@NonNull Context r2) {
        Object r0 = f;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (g != null) goto L7;
        g = new a(r2.getApplicationContext());     // Catch: Throwable -> L10
    L7:
        a r3 = g;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r3;
    }

    void a() {
    L2:
        HashMap<BroadcastReceiver, ArrayList<c>> r0 = this.b;
        monitor-enter(r0);
        int r1 = this.d.size();     // Catch: Throwable -> L19
        if (r1 <= 0) goto L6;
        b[] r2 = new b[r1];     // Catch: Throwable -> L19
        this.d.toArray(r2);     // Catch: Throwable -> L19
        this.d.clear();     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        int r3 = 0;
    L11:
        if (r3 >= r1) goto L2;
        b r4 = r2[r3];
        int r5 = r4.b.size();
        int r6 = 0;
    L13:
        if (r6 >= r5) goto L18;
        c r7 = r4.b.get(r6);
        if (r7.d == true) goto L17;
        r7.b.onReceive(this.a, r4.a);
    L17:
        r6 = r6 + 1;
        goto L13
    L18:
        r3 = r3 + 1;
        goto L11
    L6:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        throw th;
    }

    public void c(@NonNull BroadcastReceiver r7, @NonNull IntentFilter r8) {
        HashMap<BroadcastReceiver, ArrayList<c>> r0 = this.b;
        monitor-enter(r0);
        c r1 = new c(r8, r7);     // Catch: Throwable -> L16
        ArrayList<c> r2 = this.b.get(r7);     // Catch: Throwable -> L16
        if (r2 != null) goto L7;
        r2 = new ArrayList(1);     // Catch: Throwable -> L16
        this.b.put(r7, r2);     // Catch: Throwable -> L16
    L7:
        r2.add(r1);     // Catch: Throwable -> L16
        int r9 = 0;
    L9:
        if (r9 >= r8.countActions()) goto L14;
        String r3 = r8.getAction(r9);     // Catch: Throwable -> L16
        ArrayList<c> r4 = this.c.get(r3);     // Catch: Throwable -> L16
        if (r4 != null) goto L13;
        r4 = new ArrayList(1);     // Catch: Throwable -> L16
        this.c.put(r3, r4);     // Catch: Throwable -> L16
    L13:
        r4.add(r1);     // Catch: Throwable -> L16
        r9 = r9 + 1;     // Catch: Throwable -> L16
        goto L9
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public boolean d(@NonNull Intent r23) {
        HashMap<BroadcastReceiver, ArrayList<c>> r2 = this.b;
        monitor-enter(r2);
        String r10 = r23.getAction();     // Catch: Throwable -> L38
        String r11 = r23.resolveTypeIfNeeded(this.a.getContentResolver());     // Catch: Throwable -> L38
        Uri r12 = r23.getData();     // Catch: Throwable -> L38
        String r13 = r23.getScheme();     // Catch: Throwable -> L38
        Set<String> r14 = r23.getCategories();     // Catch: Throwable -> L38
        if ((r23.getFlags() & 8) != 0) goto L8;
    L8:
        ArrayList<c> r8 = this.c.get(r23.getAction());     // Catch: Throwable -> L38
        if (r8 == null) goto L35;
        ArrayList r7 = null;
        int r6 = 0;
    L12:
        if (r6 >= r8.size()) goto L24;
        c r5 = r8.get(r6);     // Catch: Throwable -> L38
        if (r5.c == false) goto L16;
        int r18 = r6;
        ArrayList<c> r20 = r8;
        String r19 = r10;
        String r21 = r11;
        ArrayList r15 = r7;
    L22:
        r7 = r15;
    L23:
        r6 = r18 + 1;     // Catch: Throwable -> L38
        r10 = r19;
        r8 = r20;
        r11 = r21;
        goto L12
    L16:
        r18 = r6;
        r19 = r10;
        r15 = r7;
        r20 = r8;
        r21 = r11;
        if (r5.a.match(r10, r11, r13, r12, r14, "LocalBroadcastManager") < 0) goto L22;
        if (r15 != null) goto L20;
        r7 = new ArrayList();     // Catch: Throwable -> L38
    L21:
        r7.add(r5);     // Catch: Throwable -> L38
        r5.c = true;     // Catch: Throwable -> L38
        goto L23
    L20:
        r7 = r15;
        goto L21
    L24:
        ArrayList r16 = r7;
        if (r16 == null) goto L35;
        int r3 = 0;
    L28:
        if (r3 >= r16.size()) goto L30;
        ((c) r16.get(r3)).c = false;     // Catch: Throwable -> L38
        r3 = r3 + 1;     // Catch: Throwable -> L38
        goto L28
    L30:
        this.d.add(new b(r23, r16));     // Catch: Throwable -> L38
        if (this.e.hasMessages(1) == true) goto L33;
        this.e.sendEmptyMessage(1);     // Catch: Throwable -> L38
    L33:
        monitor-exit(r2);     // Catch: Throwable -> L38
        return true;
    L35:
        monitor-exit(r2);     // Catch: Throwable -> L38
        return false;
    L38:
        th = move-exception;
        throw th;
    }

    public void e(@NonNull BroadcastReceiver r12) {
        HashMap<BroadcastReceiver, ArrayList<c>> r0 = this.b;
        monitor-enter(r0);
        ArrayList<c> r1 = this.b.remove(r12);     // Catch: Throwable -> L28
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L28
        return;
    L8:
        int r2 = r1.size() - 1;     // Catch: Throwable -> L28
    L9:
        if (r2 < 0) goto L26;
        c r4 = r1.get(r2);     // Catch: Throwable -> L28
        r4.d = true;     // Catch: Throwable -> L28
        int r5 = 0;
    L12:
        if (r5 >= r4.a.countActions()) goto L25;
        String r6 = r4.a.getAction(r5);     // Catch: Throwable -> L28
        ArrayList<c> r7 = this.c.get(r6);     // Catch: Throwable -> L28
        if (r7 == null) goto L24;
        int r8 = r7.size() - 1;     // Catch: Throwable -> L28
    L16:
        if (r8 < 0) goto L22;
        c r9 = r7.get(r8);     // Catch: Throwable -> L28
        if (r9.b != r12) goto L20;
        r9.d = true;     // Catch: Throwable -> L28
        r7.remove(r8);     // Catch: Throwable -> L28
    L20:
        r8 = r8 - 1;     // Catch: Throwable -> L28
        goto L16
    L22:
        if (r7.size() > 0) goto L24;
        this.c.remove(r6);     // Catch: Throwable -> L28
    L24:
        r5 = r5 + 1;     // Catch: Throwable -> L28
        goto L12
    L25:
        r2 = r2 - 1;     // Catch: Throwable -> L28
        goto L9
    L26:
        monitor-exit(r0);     // Catch: Throwable -> L28
        return;
    L28:
        th = move-exception;
        throw th;
    }
}
