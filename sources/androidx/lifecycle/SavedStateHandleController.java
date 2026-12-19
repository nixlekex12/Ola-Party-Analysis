package androidx.lifecycle;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.savedstate.SavedStateRegistry;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class SavedStateHandleController implements l {
    private final String a;
    private boolean b;
    private final z c;

    static final class a implements SavedStateRegistry.a {
        a() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.a
        public void a(@NonNull androidx.savedstate.b r6) {
            if ((r6 instanceof i0) == false) goto L13;
            h0 r0 = ((i0) r6).getViewModelStore();
            SavedStateRegistry r1 = r6.getSavedStateRegistry();
            Iterator<String> r2 = r0.c().iterator();
        L6:
            if (r2.hasNext() == false) goto L9;
            SavedStateHandleController.a(r0.b(r2.next()), r1, r6.getLifecycle());
            goto L6
        L9:
            if (r0.c().isEmpty() == true) goto L15;
            r1.e(a.class);
            return;
        L15:
            return;
        L13:
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
        }
    }

    SavedStateHandleController(String r1, z r2) {
        this.a = r1;
        this.c = r2;
    }

    static void a(d0 r1, SavedStateRegistry r2, Lifecycle r3) {
        SavedStateHandleController r4 = (SavedStateHandleController) r1.getTag("androidx.lifecycle.savedstate.vm.tag");
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.e() == true) goto L9;
        r4.b(r2, r3);
        f(r2, r3);
        return;
    }

    static SavedStateHandleController c(SavedStateRegistry r1, Lifecycle r2, String r3, Bundle r4) {
        SavedStateHandleController r0 = new SavedStateHandleController(r3, z.a(r1.a(r3), r4));
        r0.b(r1, r2);
        f(r1, r2);
        return r0;
    }

    private static void f(final SavedStateRegistry r2, final Lifecycle r3) {
        Lifecycle.State r0 = r3.b();
        if (r0 != Lifecycle.State.INITIALIZED) goto L5;
    L8:
        r2.e(a.class);
        return;
    L5:
        if (r0.isAtLeast(Lifecycle.State.STARTED) == true) goto L8;
        r3.a(new AnonymousClass1(r3, r2));
    }

    void b(SavedStateRegistry r2, Lifecycle r3) {
        if (this.b == true) goto L7;
        this.b = true;
        r3.a(this);
        r2.d(this.a, this.c.b());
        return;
    L7:
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    z d() {
        return this.c;
    }

    boolean e() {
        return this.b;
    }

    @Override // androidx.lifecycle.l
    public void onStateChanged(@NonNull n r2, @NonNull Lifecycle.Event r3) {
        if (r3 != Lifecycle.Event.ON_DESTROY) goto L6;
        this.b = false;
        r2.getLifecycle().c(this);
        return;
    }
}
