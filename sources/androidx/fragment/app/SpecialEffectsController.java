package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class SpecialEffectsController {
    private final ViewGroup a;
    final ArrayList<Operation> b;
    final ArrayList<Operation> c;
    boolean d;
    boolean e;

    static class Operation {

        @NonNull
        private State a;

        @NonNull
        private LifecycleImpact b;

        @NonNull
        private final Fragment c;

        @NonNull
        private final List<Runnable> d;

        @NonNull
        private final HashSet<androidx.core.os.a> e;
        private boolean f;
        private boolean g;

        static final enum LifecycleImpact extends Enum<LifecycleImpact> {
            private static final /* synthetic */ LifecycleImpact[] $VALUES = null;
            public static final LifecycleImpact ADDING = null;
            public static final LifecycleImpact NONE = null;
            public static final LifecycleImpact REMOVING = null;

            static {
                LifecycleImpact r0 = new LifecycleImpact("NONE", 0);
                NONE = r0;
                LifecycleImpact r1 = new LifecycleImpact("ADDING", 1);
                ADDING = r1;
                LifecycleImpact r3 = new LifecycleImpact("REMOVING", 2);
                REMOVING = r3;
                $VALUES = new LifecycleImpact[]{r0, r1, r3};
            }

            private LifecycleImpact(String r1, int r2) {
                super(r1, r2);
            }

            public static LifecycleImpact valueOf(String r1) {
                return (LifecycleImpact) Enum.valueOf(LifecycleImpact.class, r1);
            }

            public static LifecycleImpact[] values() {
                return (LifecycleImpact[]) $VALUES.clone();
            }
        }

        static final enum State extends Enum<State> {
            private static final /* synthetic */ State[] $VALUES = null;
            public static final State GONE = null;
            public static final State INVISIBLE = null;
            public static final State REMOVED = null;
            public static final State VISIBLE = null;

            static {
                State r0 = new State("REMOVED", 0);
                REMOVED = r0;
                State r1 = new State("VISIBLE", 1);
                VISIBLE = r1;
                State r3 = new State("GONE", 2);
                GONE = r3;
                State r5 = new State("INVISIBLE", 3);
                INVISIBLE = r5;
                $VALUES = new State[]{r0, r1, r3, r5};
            }

            private State(String r1, int r2) {
                super(r1, r2);
            }

            @NonNull
            static State from(int r3) {
                if (r3 == 0) goto L14;
                if (r3 == 4) goto L12;
                if (r3 != 8) goto L10;
                return GONE;
            L10:
                throw new IllegalArgumentException("Unknown visibility " + r3);
            L12:
                return INVISIBLE;
            L14:
                return VISIBLE;
            }

            @NonNull
            static State from(@NonNull View r2) {
                if (r2.getAlpha() != 0.0f) goto L9;
                if (r2.getVisibility() != 0) goto L9;
                return INVISIBLE;
            L9:
                return from(r2.getVisibility());
            }

            public static State valueOf(String r1) {
                return (State) Enum.valueOf(State.class, r1);
            }

            public static State[] values() {
                return (State[]) $VALUES.clone();
            }

            void applyState(@NonNull View r4) {
                int r0 = c.a[ordinal()];
                if (r0 == 1) goto L14;
                if (r0 != 2) goto L6;
                FragmentManager.isLoggingEnabled(2);
                int r1 = 0;
            L13:
                r4.setVisibility(r1);
                return;
            L6:
                if (r0 != 3) goto L8;
                FragmentManager.isLoggingEnabled(2);
                r1 = 8;
                goto L13
            L8:
                if (r0 != 4) goto L21;
                FragmentManager.isLoggingEnabled(2);
                r4.setVisibility(4);
                return;
            L21:
                return;
            L14:
                ViewGroup r2 = (ViewGroup) r4.getParent();
                if (r2 == null) goto L20;
                FragmentManager.isLoggingEnabled(2);
                r2.removeView(r4);
                return;
            }
        }

        class a implements androidx.core.os.a.b {
            final /* synthetic */ Operation a;

            a(Operation r1) {
                this.a = r1;
            }

            @Override // androidx.core.os.a.b
            public void onCancel() {
                this.a.b();
            }
        }

        Operation(@NonNull State r2, @NonNull LifecycleImpact r3, @NonNull Fragment r4, @NonNull androidx.core.os.a r5) {
            this.d = new ArrayList();
            this.e = new HashSet();
            this.f = false;
            this.g = false;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            r5.d(new a(this));
        }

        final void a(@NonNull Runnable r2) {
            this.d.add(r2);
        }

        final void b() {
            if (h() == false) goto L5;
            return;
        L5:
            this.f = true;
            if (this.e.isEmpty() == false) goto L8;
            c();
            return;
        L8:
            Iterator r0 = new ArrayList(this.e).iterator();
        L10:
            if (r0.hasNext() == false) goto L14;
            ((androidx.core.os.a) r0.next()).a();
            goto L10
        }

        @CallSuper
        public void c() {
            if (this.g == false) goto L5;
            return;
        L5:
            FragmentManager.isLoggingEnabled(2);
            this.g = true;
            Iterator<Runnable> r0 = this.d.iterator();
        L7:
            if (r0.hasNext() == false) goto L9;
            r0.next().run();
            goto L7
        }

        public final void d(@NonNull androidx.core.os.a r2) {
            if (this.e.remove(r2) == true) goto L5;
            return;
        L5:
            if (this.e.isEmpty() == false) goto L9;
            c();
            return;
        }

        @NonNull
        public State e() {
            return this.a;
        }

        @NonNull
        public final Fragment f() {
            return this.c;
        }

        @NonNull
        LifecycleImpact g() {
            return this.b;
        }

        final boolean h() {
            return this.f;
        }

        final boolean i() {
            return this.g;
        }

        public final void j(@NonNull androidx.core.os.a r2) {
            l();
            this.e.add(r2);
        }

        final void k(@NonNull State r3, @NonNull LifecycleImpact r4) {
            int r5 = c.b[r4.ordinal()];
            if (r5 == 1) goto L14;
            if (r5 != 2) goto L6;
            FragmentManager.isLoggingEnabled(2);
            this.a = State.REMOVED;
            LifecycleImpact r6 = LifecycleImpact.REMOVING;
        L12:
            this.b = r6;
            return;
        L6:
            if (r5 == 3) goto L9;
            return;
        L9:
            if (this.a == State.REMOVED) goto L16;
            FragmentManager.isLoggingEnabled(2);
            this.a = r3;
            return;
        L16:
            return;
        L14:
            if (this.a != State.REMOVED) goto L19;
            FragmentManager.isLoggingEnabled(2);
            this.a = State.VISIBLE;
            r6 = LifecycleImpact.ADDING;
            goto L12
        }

        void l() {
        }

        @NonNull
        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.a + "} {mLifecycleImpact = " + this.b + "} {mFragment = " + this.c + "}";
        }
    }

    class a implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ SpecialEffectsController b;

        a(SpecialEffectsController r1, d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.b.contains(this.a) == false) goto L6;
            this.a.e().applyState(this.a.f().mView);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ SpecialEffectsController b;

        b(SpecialEffectsController r1, d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.b.remove(this.a);
            this.b.c.remove(this.a);
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a = null;
        static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[Operation.LifecycleImpact.values().length];
            b = r0;
            r0[Operation.LifecycleImpact.ADDING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
        L23:
            b[Operation.LifecycleImpact.REMOVING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
        L27:
            b[Operation.LifecycleImpact.NONE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L16
        L8:
            int[] r3 = new int[Operation.State.values().length];
            a = r3;
            r3[Operation.State.REMOVED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
        L33:
            a[Operation.State.VISIBLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
        L21:
            a[Operation.State.GONE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L19
        L25:
            a[Operation.State.INVISIBLE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L20
            return;
        }
    }

    private static class d extends Operation {

        @NonNull
        private final p h;

        d(@NonNull Operation.State r2, @NonNull Operation.LifecycleImpact r3, @NonNull p r4, @NonNull androidx.core.os.a r5) {
            super(r2, r3, r4.k(), r5);
            this.h = r4;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public void c() {
            super.c();
            this.h.m();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        void l() {
            if (g() != Operation.LifecycleImpact.ADDING) goto L17;
            Fragment r0 = this.h.k();
            View r1 = r0.mView.findFocus();
            if (r1 == null) goto L7;
            r0.setFocusedView(r1);
            FragmentManager.isLoggingEnabled(2);
        L7:
            View r2 = f().requireView();
            if (r2.getParent() != null) goto L11;
            this.h.b();
            r2.setAlpha(0.0f);
        L11:
            if (r2.getAlpha() == 0.0f) goto L13;
        L15:
            r2.setAlpha(r0.getPostOnViewCreatedAlpha());
            return;
        L13:
            if (r2.getVisibility() != 0) goto L15;
            r2.setVisibility(4);
            goto L15
        }
    }

    SpecialEffectsController(@NonNull ViewGroup r2) {
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = false;
        this.e = false;
        this.a = r2;
    }

    private void a(@NonNull Operation.State r4, @NonNull Operation.LifecycleImpact r5, @NonNull p r6) {
        ArrayList<Operation> r0 = this.b;
        monitor-enter(r0);
        androidx.core.os.a r1 = new androidx.core.os.a();     // Catch: Throwable -> L12
        Operation r2 = h(r6.k());     // Catch: Throwable -> L12
        if (r2 == null) goto L9;
        r2.k(r4, r5);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L9:
        d r3 = new d(r4, r5, r6, r1);     // Catch: Throwable -> L12
        this.b.add(r3);     // Catch: Throwable -> L12
        r3.a(new a(this, r3));     // Catch: Throwable -> L12
        r3.a(new b(this, r3));     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Nullable
    private Operation h(@NonNull Fragment r4) {
        Iterator<Operation> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        Operation r1 = r0.next();
        if (r1.f().equals(r4) == false) goto L4;
        if (r1.h() == true) goto L4;
        return r1;
    L10:
        return null;
    }

    @Nullable
    private Operation i(@NonNull Fragment r4) {
        Iterator<Operation> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        Operation r1 = r0.next();
        if (r1.f().equals(r4) == false) goto L4;
        if (r1.h() == true) goto L4;
        return r1;
    L10:
        return null;
    }

    @NonNull
    static SpecialEffectsController n(@NonNull ViewGroup r0, @NonNull FragmentManager r1) {
        return o(r0, r1.getSpecialEffectsControllerFactory());
    }

    @NonNull
    static SpecialEffectsController o(@NonNull ViewGroup r3, @NonNull y r4) {
        Object r1 = r3.getTag(R.id.special_effects_controller_view_tag);
        if ((r1 instanceof SpecialEffectsController) == true) goto L5;
        SpecialEffectsController r5 = r4.a(r3);
        r3.setTag(R.id.special_effects_controller_view_tag, r5);
        return r5;
    L5:
        return (SpecialEffectsController) r1;
    }

    private void q() {
        Iterator<Operation> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Operation r1 = r0.next();
        if (r1.g() != Operation.LifecycleImpact.ADDING) goto L4;
        r1.k(Operation.State.from(r1.f().requireView().getVisibility()), Operation.LifecycleImpact.NONE);
        goto L4
    }

    void b(@NonNull Operation.State r2, @NonNull p r3) {
        FragmentManager.isLoggingEnabled(2);
        a(r2, Operation.LifecycleImpact.ADDING, r3);
    }

    void c(@NonNull p r3) {
        FragmentManager.isLoggingEnabled(2);
        a(Operation.State.GONE, Operation.LifecycleImpact.NONE, r3);
    }

    void d(@NonNull p r3) {
        FragmentManager.isLoggingEnabled(2);
        a(Operation.State.REMOVED, Operation.LifecycleImpact.REMOVING, r3);
    }

    void e(@NonNull p r3) {
        FragmentManager.isLoggingEnabled(2);
        a(Operation.State.VISIBLE, Operation.LifecycleImpact.NONE, r3);
    }

    abstract void f(@NonNull List<Operation> r1, boolean r2);

    void g() {
        if (this.e == false) goto L6;
        return;
    L6:
        if (ViewCompat.a0(this.a) == true) goto L9;
        j();
        this.d = false;
        return;
    L9:
        ArrayList<Operation> r0 = this.b;
        monitor-enter(r0);
    L26:
        th = move-exception;
        throw th;
    L12:
        if (this.b.isEmpty() == true) goto L24;
        ArrayList r2 = new ArrayList(this.c);     // Catch: Throwable -> L26
        this.c.clear();     // Catch: Throwable -> L26
        Iterator r3 = r2.iterator();     // Catch: Throwable -> L26
    L15:
        if (r3.hasNext() == false) goto L19;
        Operation r4 = (Operation) r3.next();     // Catch: Throwable -> L26
        FragmentManager.isLoggingEnabled(2);     // Catch: Throwable -> L26
        r4.b();     // Catch: Throwable -> L26
        if (r4.i() == true) goto L15;
        this.c.add(r4);     // Catch: Throwable -> L26
        goto L15
    L19:
        q();     // Catch: Throwable -> L26
        ArrayList r5 = new ArrayList(this.b);     // Catch: Throwable -> L26
        this.b.clear();     // Catch: Throwable -> L26
        this.c.addAll(r5);     // Catch: Throwable -> L26
        Iterator r6 = r5.iterator();     // Catch: Throwable -> L26
    L21:
        if (r6.hasNext() == false) goto L23;
        ((Operation) r6.next()).l();     // Catch: Throwable -> L26
        goto L21
    L23:
        f(r5, this.d);     // Catch: Throwable -> L26
        this.d = false;     // Catch: Throwable -> L26
    L24:
        monitor-exit(r0);     // Catch: Throwable -> L26
    }

    void j() {
        boolean r0 = ViewCompat.a0(this.a);
        ArrayList<Operation> r1 = this.b;
        monitor-enter(r1);
        q();     // Catch: Throwable -> L32
        Iterator<Operation> r2 = this.b.iterator();     // Catch: Throwable -> L32
    L6:
        if (r2.hasNext() == false) goto L8;
        r2.next().l();     // Catch: Throwable -> L32
        goto L6
    L8:
        Iterator r3 = new ArrayList(this.c).iterator();     // Catch: Throwable -> L32
    L10:
        if (r3.hasNext() == false) goto L19;
        Operation r4 = (Operation) r3.next();     // Catch: Throwable -> L32
        if (FragmentManager.isLoggingEnabled(2) == false) goto L18;
        StringBuilder r5 = new StringBuilder();     // Catch: Throwable -> L32
        r5.append("SpecialEffectsController: ");     // Catch: Throwable -> L32
        if (r0 == false) goto L16;
        String r6 = "";
    L17:
        r5.append(r6);     // Catch: Throwable -> L32
        r5.append("Cancelling running operation ");     // Catch: Throwable -> L32
        r5.append(r4);     // Catch: Throwable -> L32
        Log.v("FragmentManager", r5.toString());     // Catch: Throwable -> L32
        goto L18
    L16:
        r6 = "Container " + this.a + " is not attached to window. ";     // Catch: Throwable -> L32
    L18:
        r4.b();     // Catch: Throwable -> L32
        goto L10
    L19:
        Iterator r7 = new ArrayList(this.b).iterator();     // Catch: Throwable -> L32
    L21:
        if (r7.hasNext() == false) goto L30;
        Operation r8 = (Operation) r7.next();     // Catch: Throwable -> L32
        if (FragmentManager.isLoggingEnabled(2) == false) goto L29;
        StringBuilder r9 = new StringBuilder();     // Catch: Throwable -> L32
        r9.append("SpecialEffectsController: ");     // Catch: Throwable -> L32
        if (r0 == false) goto L27;
        String r10 = "";
    L28:
        r9.append(r10);     // Catch: Throwable -> L32
        r9.append("Cancelling pending operation ");     // Catch: Throwable -> L32
        r9.append(r8);     // Catch: Throwable -> L32
        Log.v("FragmentManager", r9.toString());     // Catch: Throwable -> L32
        goto L29
    L27:
        r10 = "Container " + this.a + " is not attached to window. ";     // Catch: Throwable -> L32
    L29:
        r8.b();     // Catch: Throwable -> L32
        goto L21
    L30:
        monitor-exit(r1);     // Catch: Throwable -> L32
        return;
    L32:
        th = move-exception;
        throw th;
    }

    void k() {
        if (this.e == false) goto L6;
        this.e = false;
        g();
        return;
    }

    @Nullable
    Operation.LifecycleImpact l(@NonNull p r3) {
        Operation r0 = h(r3.k());
        if (r0 == null) goto L5;
        Operation.LifecycleImpact r1 = r0.g();
    L6:
        Operation r4 = i(r3.k());
        if (r4 == null) goto L13;
        if (r1 == null) goto L12;
        if (r1 != Operation.LifecycleImpact.NONE) goto L13;
    L12:
        return r4.g();
    L13:
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    @NonNull
    public ViewGroup m() {
        return this.a;
    }

    void p() {
        ArrayList<Operation> r0 = this.b;
        monitor-enter(r0);
        q();     // Catch: Throwable -> L13
        this.e = false;     // Catch: Throwable -> L13
        int r1 = this.b.size() - 1;     // Catch: Throwable -> L13
    L5:
        if (r1 < 0) goto L11;
        Operation r2 = this.b.get(r1);     // Catch: Throwable -> L13
        Operation.State r3 = Operation.State.from(r2.f().mView);     // Catch: Throwable -> L13
        Operation.State r4 = r2.e();     // Catch: Throwable -> L13
        Operation.State r5 = Operation.State.VISIBLE;     // Catch: Throwable -> L13
        if (r4 != r5) goto L10;
        if (r3 == r5) goto L10;
        this.e = r2.f().isPostponed();     // Catch: Throwable -> L13
    L10:
        r1 = r1 - 1;     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    void r(boolean r1) {
        this.d = r1;
    }
}
