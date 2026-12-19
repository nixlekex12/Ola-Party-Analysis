package com.duowan.sword.downgrade;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import androidx.annotation.MainThread;
import com.duowan.sword.plugin.SwordExecutor;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class d {

    @NotNull
    public static final d a = null;

    @NotNull
    private static final HashMap<String, com.duowan.sword.downgrade.a> b = null;

    @Metadata
    public static final class a implements ComponentCallbacks2 {
        a() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NotNull Configuration r2) {
            Intrinsics.checkNotNullParameter(r2, "newConfig");
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        @SuppressLint({"SwitchIntDef"})
        public void onTrimMemory(int r6) {
            s.f("PerfDowngradeManager", "onTrimMemory level = " + r6, new Object[0]);
            if (r6 != 20) goto L5;
            return;
        L5:
            DowngradeLevel r0 = DowngradeLevel.MODERATE;
            if (r6 == 5) goto L24;
            if (r6 != 10) goto L10;
            r0 = DowngradeLevel.LOW;
            if (t.s == 1) goto L19;
        L26:
            s.f("PerfDowngradeManager", "onTrimMemory downgradeLevel = " + r0 + ", trimMemoryLevel = " + r6, new Object[0]);
            Iterator r1 = d.c().entrySet().iterator();
        L28:
            if (r1.hasNext() == false) goto L30;
            ((com.duowan.sword.downgrade.a) ((Map.Entry) r1.next()).getValue()).b(PerfType.MEMORY, r0, r6);
            goto L28
        L30:
            return;
        L19:
            r0 = DowngradeLevel.CRITICAL;
            goto L26
        L10:
            if (r6 == 15) goto L19;
            if (r6 != 40) goto L14;
        L18:
            r0 = DowngradeLevel.UI_HIDDEN;
            goto L26
        L14:
            if (r6 == 60) goto L18;
            if (r6 == 80) goto L18;
        L24:
            if (t.s != 1) goto L26;
            r0 = DowngradeLevel.LOW;
            goto L26
        }
    }

    static {
        a = new d();
        b = new HashMap();
    }

    private d() {
    }

    public static /* synthetic */ void a(PerfType r0, DowngradeLevel r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(PerfType r0) {
        h(r0);
    }

    public static final /* synthetic */ HashMap c() {
        return b;
    }

    @JvmStatic
    public static final void e(@NotNull final PerfType r3, @NotNull final DowngradeLevel r4) {
        Intrinsics.checkNotNullParameter(r3, "perfType");
        Intrinsics.checkNotNullParameter(r4, "level");
        s.f("PerfDowngradeManager", "onDowngrade perfType = " + r3 + ", level = " + r4, new Object[0]);
        SwordExecutor.a.k(new c(r3, r4));
    }

    private static final void f(PerfType r3, DowngradeLevel r4) {
        Intrinsics.checkNotNullParameter(r3, "$perfType");
        Intrinsics.checkNotNullParameter(r4, "$level");
        Iterator<Map.Entry<String, com.duowan.sword.downgrade.a>> r0 = b.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().b(r3, r4, -1);
        goto L4
    }

    @JvmStatic
    public static final void g(@NotNull final PerfType r3) {
        Intrinsics.checkNotNullParameter(r3, "perfType");
        s.f("PerfDowngradeManager", "onRecover perfType = " + r3, new Object[0]);
        SwordExecutor.a.k(new b(r3));
    }

    private static final void h(PerfType r2) {
        Intrinsics.checkNotNullParameter(r2, "$perfType");
        Iterator<Map.Entry<String, com.duowan.sword.downgrade.a>> r0 = b.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().c(r2);
        goto L4
    }

    @JvmStatic
    @MainThread
    public static final void i(@NotNull String r4, @NotNull com.duowan.sword.downgrade.a r5) {
        Intrinsics.checkNotNullParameter(r4, "key");
        Intrinsics.checkNotNullParameter(r5, "callback");
        s.f("PerfDowngradeManager", "registerDowngradeTask key = " + r4, new Object[0]);
        HashMap<String, com.duowan.sword.downgrade.a> r0 = b;
        if (r0.containsKey(r4) == true) goto L5;
        r0.put(r4, r5);
        return;
    L5:
        s.i("PerfDowngradeManager", "Task with key = " + r4 + " already exists. Skipping registration.", new Object[0]);
    }

    @JvmStatic
    @MainThread
    public static final void j(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "key");
        s.f("PerfDowngradeManager", "unregisterDowngradeTask key = " + r4, new Object[0]);
        HashMap<String, com.duowan.sword.downgrade.a> r0 = b;
        if (r0.containsKey(r4) == false) goto L5;
        r0.remove(r4);
        return;
    L5:
        s.i("PerfDowngradeManager", "Task with key = " + r4 + " does not exist. Skipping unregistration.", new Object[0]);
    }

    public final void d(@NotNull Application r4) {
        Intrinsics.checkNotNullParameter(r4, "app");
        s.f("PerfDowngradeManager", "initialize", new Object[0]);
        r4.registerComponentCallbacks(new a());
    }
}
