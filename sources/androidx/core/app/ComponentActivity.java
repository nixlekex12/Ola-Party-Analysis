package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RestrictTo;
import androidx.core.os.BuildCompat;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ComponentActivity extends Activity implements androidx.lifecycle.n, androidx.core.view.s.a {
    private androidx.collection.h<Class<? extends a>, a> mExtraDataMap;
    private androidx.lifecycle.o mLifecycleRegistry;

    @RestrictTo
    @Deprecated
    public static class a {
        public a() {
        }
    }

    public ComponentActivity() {
        this.mExtraDataMap = new androidx.collection.h();
        this.mLifecycleRegistry = new androidx.lifecycle.o(this);
    }

    @OptIn
    private static boolean shouldSkipDump(@Nullable String[] r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.length <= 0) goto L48;
        String r5 = r4[0];
        r5.hashCode();
        byte r1 = -1;
        switch(r5.hashCode()) {
            case -645125871: goto L26;
            case 100470631: goto L22;
            case 472614934: goto L18;
            case 1159329357: goto L14;
            case 1455016274: goto L10;
            default: goto L29;
        };
    L29:
        switch(r1) {
            case 0: goto L42;
            case 1: goto L40;
            case 2: goto L40;
            case 3: goto L36;
            case 4: goto L32;
            default: goto L50;
        };
    L50:
        return false;
    L32:
        if (Build.VERSION.SDK_INT < 26) goto L45;
        return true;
    L45:
        return false;
    L36:
        if (Build.VERSION.SDK_INT < 29) goto L46;
        return true;
    L46:
        return false;
    L40:
        return BuildCompat.d();
    L42:
        if (Build.VERSION.SDK_INT < 31) goto L49;
        return true;
    L49:
        return false;
    L10:
        if (r5.equals("--autofill") == false) goto L29;
        r1 = 4;
        goto L29
    L14:
        if (r5.equals("--contentcapture") == false) goto L29;
        r1 = 3;
        goto L29
    L18:
        if (r5.equals("--list-dumpables") == false) goto L29;
        r1 = 2;
        goto L29
    L22:
        if (r5.equals("--dump-dumpable") == false) goto L29;
        r1 = 1;
        goto L29
    L26:
        if (r5.equals("--translation") == false) goto L29;
        r1 = 0;
        goto L29
    L48:
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent r3) {
        View r0 = getWindow().getDecorView();
        if (r0 == null) goto L9;
        if (androidx.core.view.s.d(r0, r3) == false) goto L9;
        return true;
    L9:
        return androidx.core.view.s.e(this, r0, this, r3);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent r2) {
        View r0 = getWindow().getDecorView();
        if (r0 == null) goto L9;
        if (androidx.core.view.s.d(r0, r2) == false) goto L9;
        return true;
    L9:
        return super.dispatchKeyShortcutEvent(r2);
    }

    @RestrictTo
    @Deprecated
    public <T extends a> T getExtraData(Class<T> r2) {
        return (T) this.mExtraDataMap.get(r2);
    }

    @NonNull
    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // android.app.Activity
    @SuppressLint({"RestrictedApi"})
    protected void onCreate(@Nullable Bundle r1) {
        super.onCreate(r1);
        androidx.lifecycle.y.g(this);
    }

    @Override // android.app.Activity
    @CallSuper
    protected void onSaveInstanceState(@NonNull Bundle r3) {
        this.mLifecycleRegistry.j(Lifecycle.State.CREATED);
        super.onSaveInstanceState(r3);
    }

    @RestrictTo
    @Deprecated
    public void putExtraData(a r3) {
        this.mExtraDataMap.put((Class<? extends a>) r3.getClass(), r3);
    }

    protected final boolean shouldDumpInternalState(@Nullable String[] r1) {
        return !shouldSkipDump(r1);
    }

    @Override // androidx.core.view.s.a
    @RestrictTo
    public boolean superDispatchKeyEvent(@NonNull KeyEvent r1) {
        return super.dispatchKeyEvent(r1);
    }
}
