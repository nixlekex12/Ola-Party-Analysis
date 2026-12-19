package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.l;
import androidx.lifecycle.n;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
final class Recreator implements l {
    private final b a;

    static final class a implements SavedStateRegistry.b {
        final Set<String> a;

        a(SavedStateRegistry r2) {
            this.a = new HashSet();
            r2.d("androidx.savedstate.Restarter", this);
        }

        @Override // androidx.savedstate.SavedStateRegistry.b
        @NonNull
        public Bundle a() {
            Bundle r0 = new Bundle();
            r0.putStringArrayList("classes_to_restore", new ArrayList(this.a));
            return r0;
        }

        void b(String r2) {
            this.a.add(r2);
        }
    }

    Recreator(b r1) {
        this.a = r1;
    }

    private void a(String r5) {
        Class<? extends U> r0 = Class.forName(r5, false, Recreator.class.getClassLoader()).asSubclass(SavedStateRegistry.a.class);     // Catch: ClassNotFoundException -> L14
        Constructor r1 = r0.getDeclaredConstructor(new Class[0]);     // Catch: NoSuchMethodException -> L11
        r1.setAccessible(true);
        ((SavedStateRegistry.a) r1.newInstance(new Object[0])).a(this.a);
        return;
    L8:
        e = move-exception;
        throw new RuntimeException("Failed to instantiate " + r5, e);
    L11:
        e = move-exception;
        throw new IllegalStateException("Class" + r0.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
    L14:
        e = move-exception;
        throw new RuntimeException("Class " + r5 + " wasn't found", e);
    }

    @Override // androidx.lifecycle.l
    public void onStateChanged(n r2, Lifecycle.Event r3) {
        if (r3 != Lifecycle.Event.ON_CREATE) goto L17;
        r2.getLifecycle().c(this);
        Bundle r4 = this.a.getSavedStateRegistry().a("androidx.savedstate.Restarter");
        if (r4 != null) goto L7;
        return;
    L7:
        ArrayList<String> r5 = r4.getStringArrayList("classes_to_restore");
        if (r5 == null) goto L15;
        Iterator<String> r6 = r5.iterator();
    L11:
        if (r6.hasNext() == false) goto L13;
        a(r6.next());
        goto L11
    L13:
        return;
    L15:
        throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
    L17:
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
