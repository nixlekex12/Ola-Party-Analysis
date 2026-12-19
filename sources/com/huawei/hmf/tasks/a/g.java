package com.huawei.hmf.tasks.a;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.util.Log;
import com.huawei.hmf.tasks.ExecuteResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Fragment {
    private static final WeakHashMap<Activity, WeakReference<g>> b = null;
    private final List<WeakReference<ExecuteResult<?>>> a;

    static {
        b = new WeakHashMap();
    }

    public g() {
        this.a = new ArrayList();
    }

    private static g a(Activity r4) {
        WeakHashMap<Activity, WeakReference<g>> r0 = b;
        WeakReference<g> r1 = r0.get(r4);
        if (r1 != null) goto L5;
    L7:
        FragmentManager r2 = r4.getFragmentManager();
        g r3 = (g) r2.findFragmentByTag("com.huawei.hmf.tasks.lifecycle_fragment_tag");     // Catch: ClassCastException -> L19
        if (r3 == null) goto L28;
        g r5 = r3;
    L24:
        r0.put(r4, new WeakReference(r5));     // Catch: ClassCastException -> L17
    L23:
        return r5;
    L17:
        e = e;
    L21:
        Log.e("LifecycleCallbackFrg", "found LifecycleCallbackFragment but the type do not match. " + e.getMessage());
        goto L23
    L28:
        r5 = a(r2);     // Catch: ClassCastException -> L12
    L12:
        e = e;
        r5 = r3;
    L19:
        e = e;
        r5 = null;
        goto L21
    L5:
        if (r1.get() == null) goto L7;
        return r1.get();
    }

    private static g a(FragmentManager r3) {
        g r0 = null;
        g r1 = new g();     // Catch: Exception -> L8
        r3.beginTransaction().add(r1, "com.huawei.hmf.tasks.lifecycle_fragment_tag").commitAllowingStateLoss();     // Catch: Exception -> L6
        return r1;
    L6:
        e = e;
        r0 = r1;
    L9:
        Log.e("LifecycleCallbackFrg", "create fragment failed." + e.getMessage());
        return r0;
    L8:
        e = e;
        goto L9
    }

    public static void a(Activity r2, ExecuteResult r3) {
        g r4 = a(r2);
        if (r4 == null) goto L12;
        List<WeakReference<ExecuteResult<?>>> r0 = r4.a;
        monitor-enter(r0);
        r4.a.add(new WeakReference(r3));     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        List<WeakReference<ExecuteResult<?>>> r0 = this.a;
        monitor-enter(r0);
        Iterator<WeakReference<ExecuteResult<?>>> r1 = this.a.iterator();     // Catch: Throwable -> L13
    L6:
        if (r1.hasNext() == false) goto L10;
        ExecuteResult<?> r2 = r1.next().get();     // Catch: Throwable -> L13
        if (r2 == null) goto L6;
        r2.cancel();     // Catch: Throwable -> L13
        goto L6
    L10:
        this.a.clear();     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }
}
