package com.inmobi.commons.core.configs;

import androidx.annotation.WorkerThread;
import com.inmobi.media.y2;
import com.inmobi.media.z2;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Runnable {
    public static final String d = null;

    @NotNull
    public final InterfaceC0561a a;

    @NotNull
    public final y2 b;

    @Nullable
    public final y2 c;

    /* JADX INFO: renamed from: com.inmobi.commons.core.configs.a$a, reason: collision with other inner class name */
    public interface InterfaceC0561a {
        void a(@NotNull z2.b r1);

        void a(@NotNull String r1);
    }

    static {
        d = a.class.getSimpleName();
    }

    public a(@NotNull InterfaceC0561a r2, @NotNull y2 r3, @Nullable y2 r4) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        Intrinsics.checkNotNullParameter(r3, "request");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @WorkerThread
    public final void a() throws InterruptedException {
        int r0 = 0;
        int r1 = 0;
    L3:
        y2 r2 = this.b;
        if (r1 > r2.z) goto L25;
        Intrinsics.checkNotNullParameter(r2, "mRequest");
        z2 r5 = new z2(r2, r2.b());
        Map<String, z2.b> r3 = r5.c;
        if (r5.b() == false) goto L21;
        y2 r4 = this.c;
        if (r4 == null) goto L21;
    L10:
        if (r0 > r4.z) goto L18;
        Intrinsics.checkNotNullParameter(r4, "mRequest");
        z2 r6 = new z2(r4, r4.b());
        Map<String, z2.b> r7 = r6.c;
        if (r6.b() == true) goto L18;
        a(r4, r7);
        if ((!r4.y.isEmpty()) == false) goto L18;
        r0 = r0 + 1;
        if (a(r4, r0, r7) == false) goto L10;
    L18:
        InterfaceC0561a r8 = this.a;
        String r9 = r4.B;
    L19:
        r8.a(r9);
        return;
    L21:
        a(this.b, r3);
        if ((!this.b.y.isEmpty()) == false) goto L25;
        r1 = r1 + 1;
        if (a(this.b, r1, r3) == false) goto L3;
    L25:
        r8 = this.a;
        r9 = this.b.B;
        goto L19
    }

    @WorkerThread
    public final void a(y2 r4, Map<String, z2.b> r5) {
        Iterator<Map.Entry<String, z2.b>> r6 = r5.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L11;
        Map.Entry<String, z2.b> r0 = r6.next();
        z2.b r1 = r0.getValue();
        String r2 = r0.getKey();
        if (r1.c == null) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == true) goto L4;
        this.a.a(r1);
        r4.getClass();
        Intrinsics.checkNotNullParameter(r2, "configType");
        r4.y.remove(r2);
        goto L4
    L8:
        r3 = false;
        goto L9
    }

    public final boolean a(y2 r2, int r3, Map<String, z2.b> r4) throws InterruptedException {
        if (r3 <= r2.z) goto L13;
        Iterator<Map.Entry<String, Config>> r5 = r2.y.entrySet().iterator();
    L6:
        if (r5.hasNext() == false) goto L11;
        z2.b r6 = r4.get(r5.next().getKey());
        if (r6 == null) goto L6;
        this.a.a(r6);
        goto L6
    L11:
        return true;
    L13:
        Thread.sleep(r2.A * 1000);
        return false;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public void run() {
        a();     // Catch: InterruptedException -> L4
        return;
    L4:
        Intrinsics.checkNotNullExpressionValue(d, "TAG");
    }
}
