package androidx.core.view.accessibility;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class k {

    @Nullable
    private final Object a;

    @RequiresApi
    static class a extends AccessibilityNodeProvider {
        final k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int r2) {
            j r3 = this.a.b(r2);
            if (r3 != null) goto L7;
            return null;
        L7:
            return r3.I0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String r4, int r5) {
            List<j> r6 = this.a.c(r4, r5);
            if (r6 != null) goto L6;
            return null;
        L6:
            ArrayList r7 = new ArrayList();
            int r0 = r6.size();
            int r1 = 0;
        L7:
            if (r1 >= r0) goto L9;
            r7.add(r6.get(r1).I0());
            r1 = r1 + 1;
            goto L7
        L9:
            return r7;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int r2, int r3, Bundle r4) {
            return this.a.f(r2, r3, r4);
        }
    }

    @RequiresApi
    static class b extends a {
        b(k r1) {
            super(r1);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int r2) {
            j r3 = this.a.d(r2);
            if (r3 != null) goto L7;
            return null;
        L7:
            return r3.I0();
        }
    }

    @RequiresApi
    static class c extends b {
        c(k r1) {
            super(r1);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int r2, AccessibilityNodeInfo r3, String r4, Bundle r5) {
            this.a.a(r2, j.J0(r3), r4, r5);
        }
    }

    public k() {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Object r0 = new c(this);
    L5:
        this.a = r0;
        return;
    L6:
        r0 = new b(this);
        goto L5
    }

    public k(@Nullable Object r1) {
        this.a = r1;
    }

    public void a(int r1, @NonNull j r2, @NonNull String r3, @Nullable Bundle r4) {
    }

    @Nullable
    public j b(int r1) {
        return null;
    }

    @Nullable
    public List<j> c(@NonNull String r1, int r2) {
        return null;
    }

    @Nullable
    public j d(int r1) {
        return null;
    }

    @Nullable
    public Object e() {
        return this.a;
    }

    public boolean f(int r1, int r2, @Nullable Bundle r3) {
        return false;
    }
}
