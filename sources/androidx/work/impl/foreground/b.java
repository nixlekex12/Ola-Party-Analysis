package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.work.e;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.constraints.c;
import androidx.work.impl.constraints.d;
import androidx.work.impl.j;
import androidx.work.impl.model.p;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class b implements c, androidx.work.impl.b {
    static final String l = null;
    private Context a;
    private j b;
    private final androidx.work.impl.utils.taskexecutor.a c;
    final Object d;
    String f;
    final Map<String, e> g;
    final Map<String, p> h;
    final Set<p> i;
    final d j;

    @Nullable
    private InterfaceC0099b k;

    class a implements Runnable {
        final /* synthetic */ WorkDatabase a;
        final /* synthetic */ String b;
        final /* synthetic */ b c;

        a(b r1, WorkDatabase r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            p r0 = this.a.L().n(this.b);
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.b() == false) goto L17;
            Object r1 = this.c.d;
            monitor-enter(r1);
            this.c.h.put(this.b, r0);     // Catch: Throwable -> L11
            this.c.i.add(r0);     // Catch: Throwable -> L11
            b r2 = this.c;     // Catch: Throwable -> L11
            r2.j.d(r2.i);     // Catch: Throwable -> L11
            monitor-exit(r1);     // Catch: Throwable -> L11
            return;
        L11:
            th = move-exception;
            throw th;
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.b$b, reason: collision with other inner class name */
    interface InterfaceC0099b {
        void a(int r1, @NonNull Notification r2);

        void c(int r1, int r2, @NonNull Notification r3);

        void d(int r1);

        void stop();
    }

    static {
        l = androidx.work.j.f("SystemFgDispatcher");
    }

    b(@NonNull Context r3) {
        this.a = r3;
        this.d = new Object();
        j r4 = j.k(r3);
        this.b = r4;
        androidx.work.impl.utils.taskexecutor.a r5 = r4.p();
        this.c = r5;
        this.f = null;
        this.g = new LinkedHashMap();
        this.i = new HashSet();
        this.h = new HashMap();
        this.j = new d(this.a, r5, this);
        this.b.m().d(this);
    }

    @NonNull
    public static Intent b(@NonNull Context r2, @NonNull String r3, @NonNull e r4) {
        Intent r0 = new Intent(r2, SystemForegroundService.class);
        r0.setAction("ACTION_NOTIFY");
        r0.putExtra("KEY_NOTIFICATION_ID", r4.c());
        r0.putExtra("KEY_FOREGROUND_SERVICE_TYPE", r4.a());
        r0.putExtra("KEY_NOTIFICATION", r4.b());
        r0.putExtra("KEY_WORKSPEC_ID", r3);
        return r0;
    }

    @NonNull
    public static Intent d(@NonNull Context r3, @NonNull String r4, @NonNull e r5) {
        Intent r0 = new Intent(r3, SystemForegroundService.class);
        r0.setAction("ACTION_START_FOREGROUND");
        r0.putExtra("KEY_WORKSPEC_ID", r4);
        r0.putExtra("KEY_NOTIFICATION_ID", r5.c());
        r0.putExtra("KEY_FOREGROUND_SERVICE_TYPE", r5.a());
        r0.putExtra("KEY_NOTIFICATION", r5.b());
        r0.putExtra("KEY_WORKSPEC_ID", r4);
        return r0;
    }

    @NonNull
    public static Intent e(@NonNull Context r2) {
        Intent r0 = new Intent(r2, SystemForegroundService.class);
        r0.setAction("ACTION_STOP_FOREGROUND");
        return r0;
    }

    @MainThread
    private void g(@NonNull Intent r6) {
        androidx.work.j.c().d(l, String.format("Stopping foreground work for %s", new Object[]{r6}), new Throwable[0]);
        String r7 = r6.getStringExtra("KEY_WORKSPEC_ID");
        if (r7 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r7) == true) goto L9;
        this.b.f(UUID.fromString(r7));
        return;
    }

    @MainThread
    private void h(@NonNull Intent r10) {
        int r1 = 0;
        int r0 = r10.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int r2 = r10.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String r3 = r10.getStringExtra("KEY_WORKSPEC_ID");
        Notification r11 = (Notification) r10.getParcelableExtra("KEY_NOTIFICATION");
        androidx.work.j.c().a(l, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", new Object[]{Integer.valueOf(r0), r3, Integer.valueOf(r2)}), new Throwable[0]);
        if (r11 != null) goto L5;
        return;
    L5:
        if (this.k == null) goto L23;
        this.g.put(r3, new e(r0, r11, r2));
        if (TextUtils.isEmpty(this.f) == false) goto L9;
        this.f = r3;
        this.k.c(r0, r2, r11);
        return;
    L9:
        this.k.a(r0, r11);
        if (r2 != 0) goto L12;
        return;
    L12:
        if (Build.VERSION.SDK_INT < 29) goto L26;
        Iterator<Map.Entry<String, e>> r12 = this.g.entrySet().iterator();
    L15:
        if (r12.hasNext() == false) goto L17;
        r1 = r1 | r12.next().getValue().a();
        goto L15
    L17:
        e r13 = this.g.get(this.f);
        if (r13 == null) goto L27;
        this.k.c(r13.c(), r1, r13.b());
        return;
    L27:
        return;
    L26:
        return;
    }

    @MainThread
    private void i(@NonNull Intent r6) {
        androidx.work.j.c().d(l, String.format("Started foreground service %s", new Object[]{r6}), new Throwable[0]);
        String r7 = r6.getStringExtra("KEY_WORKSPEC_ID");
        this.c.b(new a(this, this.b.o(), r7));
    }

    @Override // androidx.work.impl.constraints.c
    public void a(@NonNull List<String> r7) {
        if (r7.isEmpty() == true) goto L8;
        Iterator<String> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L10;
        String r0 = r8.next();
        androidx.work.j.c().a(l, String.format("Constraints unmet for WorkSpec %s", new Object[]{r0}), new Throwable[0]);
        this.b.w(r0);
        goto L6
    L10:
        return;
    }

    @Override // androidx.work.impl.b
    @MainThread
    public void c(@NonNull String r8, boolean r9) {
        Object r10 = this.d;
        monitor-enter(r10);
        p r0 = this.h.remove(r8);     // Catch: Throwable -> L27
        if (r0 == null) goto L7;
        boolean r1 = this.i.remove(r0);     // Catch: Throwable -> L27
    L8:
        if (r1 == false) goto L10;
        this.j.d(this.i);     // Catch: Throwable -> L27
    L10:
        monitor-exit(r10);     // Catch: Throwable -> L27
        e r11 = this.g.remove(r8);
        if (r8.equals(this.f) == true) goto L14;
    L22:
        InterfaceC0099b r2 = this.k;
        if (r11 == null) goto L34;
        if (r2 == null) goto L35;
        androidx.work.j.c().a(l, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", new Object[]{Integer.valueOf(r11.c()), r8, Integer.valueOf(r11.a())}), new Throwable[0]);
        r2.d(r11.c());
        return;
    L35:
        return;
    L34:
        return;
    L14:
        if (this.g.size() <= 0) goto L22;
        Iterator<Map.Entry<String, e>> r3 = this.g.entrySet().iterator();
    L16:
        Map.Entry<String, e> r4 = r3.next();
        if (r3.hasNext() == true) goto L16;
        this.f = r4.getKey();
        if (this.k == null) goto L22;
        e r5 = r4.getValue();
        this.k.c(r5.c(), r5.a(), r5.b());
        this.k.d(r5.c());
        goto L22
    L7:
        r1 = false;
    L27:
        th = move-exception;
        throw th;
    }

    @Override // androidx.work.impl.constraints.c
    public void f(@NonNull List<String> r1) {
    }

    @MainThread
    void j(@NonNull Intent r4) {
        androidx.work.j.c().d(l, "Stopping foreground service", new Throwable[0]);
        InterfaceC0099b r5 = this.k;
        if (r5 == null) goto L6;
        r5.stop();
        return;
    }

    @MainThread
    void k() {
        this.k = null;
        Object r0 = this.d;
        monitor-enter(r0);
        this.j.e();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        this.b.m().i(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    void l(@NonNull Intent r3) {
        String r0 = r3.getAction();
        if ("ACTION_START_FOREGROUND".equals(r0) == false) goto L7;
        i(r3);
    L5:
        h(r3);
        return;
    L7:
        if ("ACTION_NOTIFY".equals(r0) == true) goto L5;
        if ("ACTION_CANCEL_WORK".equals(r0) == false) goto L13;
        g(r3);
        return;
    L13:
        if ("ACTION_STOP_FOREGROUND".equals(r0) == false) goto L18;
        j(r3);
        return;
    }

    @MainThread
    void m(@NonNull InterfaceC0099b r4) {
        if (this.k == null) goto L6;
        androidx.work.j.c().b(l, "A callback already exists.", new Throwable[0]);
        return;
    L6:
        this.k = r4;
    }
}
