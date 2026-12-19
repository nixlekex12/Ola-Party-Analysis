package com.huawei.hms.common.internal;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
import android.util.SparseArray;
import com.huawei.hms.api.HuaweiApiClient;

/* JADX INFO: loaded from: classes4.dex */
public class AutoLifecycleFragment extends Fragment {
    private final SparseArray<a> a;
    private boolean b;

    private static class a {
        public final HuaweiApiClient a;

        public a(int r1, HuaweiApiClient r2) {
            this.a = r2;
        }

        public void a() {
            this.a.disconnect();
        }
    }

    public AutoLifecycleFragment() {
        this.a = new SparseArray();
    }

    public static AutoLifecycleFragment getInstance(Activity r3) {
        Preconditions.checkMainThread("Must be called on the main thread");
        AutoLifecycleFragment r1 = (AutoLifecycleFragment) r3.getFragmentManager().findFragmentByTag("HmsAutoLifecycleFrag");     // Catch: ClassCastException -> L7
        FragmentManager r4 = r3.getFragmentManager();     // Catch: ClassCastException -> L7
        if (r1 != null) goto L12;
        AutoLifecycleFragment r2 = new AutoLifecycleFragment();     // Catch: ClassCastException -> L7
        r4.beginTransaction().add(r2, "HmsAutoLifecycleFrag").commitAllowingStateLoss();     // Catch: ClassCastException -> L7
        r4.executePendingTransactions();     // Catch: ClassCastException -> L7
        return r2;
    L12:
        return r1;
    L7:
        e = move-exception;
        throw new IllegalStateException("Fragment with tag HmsAutoLifecycleFrag is not a AutoLifecycleFragment", e);
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle r1) {
        super.onCreate(r1);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.b = true;
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L6;
        this.a.valueAt(r0).a.connect(null);
        r0 = r0 + 1;
        goto L4
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        int r0 = 0;
        this.b = false;
    L4:
        if (r0 >= this.a.size()) goto L6;
        this.a.valueAt(r0).a.disconnect();
        r0 = r0 + 1;
        goto L4
    }

    public void startAutoMange(int r4, HuaweiApiClient r5) {
        Preconditions.checkNotNull(r5, "HuaweiApiClient instance cannot be null");
        if (this.a.indexOfKey(r4) >= 0) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkState(r0, "Already managing a HuaweiApiClient with this clientId: " + r4);
        this.a.put(r4, new a(r4, r5));
        if (this.b == false) goto L10;
        r5.connect(null);
        return;
    L10:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void stopAutoManage(int r3) {
        a r0 = this.a.get(r3);
        this.a.remove(r3);
        if (r0 == null) goto L6;
        r0.a();
        return;
    }
}
