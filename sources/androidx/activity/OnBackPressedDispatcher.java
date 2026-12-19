package androidx.activity;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.l;
import androidx.lifecycle.n;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    @Nullable
    private final Runnable a;
    final ArrayDeque<b> b;

    private class LifecycleOnBackPressedCancellable implements l, androidx.activity.a {
        private final Lifecycle a;
        private final b b;

        @Nullable
        private androidx.activity.a c;
        final /* synthetic */ OnBackPressedDispatcher d;

        LifecycleOnBackPressedCancellable(@NonNull OnBackPressedDispatcher r1, @NonNull Lifecycle r2, b r3) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            r2.a(this);
        }

        @Override // androidx.activity.a
        public void cancel() {
            this.a.c(this);
            this.b.removeCancellable(this);
            androidx.activity.a r0 = this.c;
            if (r0 == null) goto L6;
            r0.cancel();
            this.c = null;
            return;
        }

        @Override // androidx.lifecycle.l
        public void onStateChanged(@NonNull n r1, @NonNull Lifecycle.Event r2) {
            if (r2 != Lifecycle.Event.ON_START) goto L6;
            this.c = this.d.b(this.b);
            return;
        L6:
            if (r2 != Lifecycle.Event.ON_STOP) goto L11;
            androidx.activity.a r3 = this.c;
            if (r3 == null) goto L15;
            r3.cancel();
            return;
        L15:
            return;
        L11:
            if (r2 != Lifecycle.Event.ON_DESTROY) goto L17;
            cancel();
            return;
        }
    }

    private class a implements androidx.activity.a {
        private final b a;
        final /* synthetic */ OnBackPressedDispatcher b;

        a(OnBackPressedDispatcher r1, b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.activity.a
        public void cancel() {
            this.b.b.remove(this.a);
            this.a.removeCancellable(this);
        }
    }

    public OnBackPressedDispatcher(@Nullable Runnable r2) {
        this.b = new ArrayDeque();
        this.a = r2;
    }

    @SuppressLint({"LambdaLast"})
    @MainThread
    public void a(@NonNull n r3, @NonNull b r4) {
        Lifecycle r5 = r3.getLifecycle();
        if (r5.b() != Lifecycle.State.DESTROYED) goto L5;
        return;
    L5:
        r4.addCancellable(new LifecycleOnBackPressedCancellable(this, r5, r4));
    }

    @NonNull
    @MainThread
    androidx.activity.a b(@NonNull b r2) {
        this.b.add(r2);
        a r0 = new a(this, r2);
        r2.addCancellable(r0);
        return r0;
    }

    @MainThread
    public void c() {
        Iterator<b> r0 = this.b.descendingIterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        b r1 = r0.next();
        if (r1.isEnabled() == false) goto L4;
        r1.handleOnBackPressed();
        return;
    L9:
        Runnable r2 = this.a;
        if (r2 == null) goto L16;
        r2.run();
        return;
    }
}
