package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.f;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.l;
import androidx.lifecycle.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityResultRegistry {
    private Random a;
    private final Map<Integer, String> b;
    final Map<String, Integer> c;
    private final Map<String, d> d;
    ArrayList<String> e;
    final transient Map<String, c<?>> f;
    final Map<String, Object> g;
    final Bundle h;

    /* JADX INFO: Add missing generic type declarations: [I] */
    class a<I> extends androidx.activity.result.b<I> {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ androidx.activity.result.contract.a c;
        final /* synthetic */ ActivityResultRegistry d;

        a(ActivityResultRegistry r1, String r2, int r3, androidx.activity.result.contract.a r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // androidx.activity.result.b
        @NonNull
        public androidx.activity.result.contract.a<I, ?> a() {
            return this.c;
        }

        @Override // androidx.activity.result.b
        public void c(I r4, @Nullable f r5) {
            this.d.e.add(this.a);
            Integer r0 = this.d.c.get(this.a);
            ActivityResultRegistry r1 = this.d;
            if (r0 == null) goto L5;
            int r2 = r0.intValue();
        L6:
            r1.f(r2, this.c, r4, r5);
            return;
        L5:
            r2 = this.b;
            goto L6
        }

        @Override // androidx.activity.result.b
        public void d() {
            this.d.l(this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    class b<I> extends androidx.activity.result.b<I> {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ androidx.activity.result.contract.a c;
        final /* synthetic */ ActivityResultRegistry d;

        b(ActivityResultRegistry r1, String r2, int r3, androidx.activity.result.contract.a r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // androidx.activity.result.b
        @NonNull
        public androidx.activity.result.contract.a<I, ?> a() {
            return this.c;
        }

        @Override // androidx.activity.result.b
        public void c(I r4, @Nullable f r5) {
            this.d.e.add(this.a);
            Integer r0 = this.d.c.get(this.a);
            ActivityResultRegistry r1 = this.d;
            if (r0 == null) goto L5;
            int r2 = r0.intValue();
        L6:
            r1.f(r2, this.c, r4, r5);
            return;
        L5:
            r2 = this.b;
            goto L6
        }

        @Override // androidx.activity.result.b
        public void d() {
            this.d.l(this.a);
        }
    }

    private static class c<O> {
        final androidx.activity.result.a<O> a;
        final androidx.activity.result.contract.a<?, O> b;

        c(androidx.activity.result.a<O> r1, androidx.activity.result.contract.a<?, O> r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private static class d {
        final Lifecycle a;
        private final ArrayList<l> b;

        d(@NonNull Lifecycle r1) {
            this.a = r1;
            this.b = new ArrayList();
        }

        void a(@NonNull l r2) {
            this.a.a(r2);
            this.b.add(r2);
        }

        void b() {
            Iterator<l> r0 = this.b.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            l r1 = r0.next();
            this.a.c(r1);
            goto L4
        L6:
            this.b.clear();
        }
    }

    public ActivityResultRegistry() {
        this.a = new Random();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new HashMap();
        this.g = new HashMap();
        this.h = new Bundle();
    }

    private void a(int r3, String r4) {
        this.b.put(Integer.valueOf(r3), r4);
        this.c.put(r4, Integer.valueOf(r3));
    }

    private <O> void d(String r2, int r3, @Nullable Intent r4, @Nullable c<O> r5) {
        if (r5 == null) goto L6;
        androidx.activity.result.a<O> r0 = r5.a;
        if (r0 == null) goto L6;
        r0.a(r5.b.c(r3, r4));
        return;
    L6:
        this.g.remove(r2);
        this.h.putParcelable(r2, new ActivityResult(r3, r4));
    }

    private int e() {
        int r0 = this.a.nextInt(2147418112);
    L3:
        int r1 = r0 + 65536;
        if (this.b.containsKey(Integer.valueOf(r1)) == false) goto L6;
        r0 = this.a.nextInt(2147418112);
        goto L3
    L6:
        return r1;
    }

    private int k(String r2) {
        Integer r0 = this.c.get(r2);
        if (r0 != null) goto L5;
        int r1 = e();
        a(r1, r2);
        return r1;
    L5:
        return r0.intValue();
    }

    @MainThread
    public final boolean b(int r2, int r3, @Nullable Intent r4) {
        String r5 = this.b.get(Integer.valueOf(r2));
        if (r5 != null) goto L6;
        return false;
    L6:
        this.e.remove(r5);
        d(r5, r3, r4, this.f.get(r5));
        return true;
    }

    @MainThread
    public final <O> boolean c(int r2, @SuppressLint({"UnknownNullness"}) O r3) {
        String r4 = this.b.get(Integer.valueOf(r2));
        if (r4 != null) goto L6;
        return false;
    L6:
        this.e.remove(r4);
        c<?> r0 = this.f.get(r4);
        if (r0 == null) goto L12;
        androidx.activity.result.a<?> r1 = r0.a;
        if (r1 == null) goto L12;
        r1.a(r3);
        return true;
    L12:
        this.h.remove(r4);
        this.g.put(r4, r3);
        return true;
    }

    @MainThread
    public abstract <I, O> void f(int r1, @NonNull androidx.activity.result.contract.a<I, O> r2, @SuppressLint({"UnknownNullness"}) I r3, @Nullable f r4);

    public final void g(@Nullable Bundle r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        ArrayList<Integer> r0 = r6.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> r1 = r6.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (r1 == null) goto L17;
        if (r0 == null) goto L22;
        this.e = r6.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.a = (Random) r6.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
        this.h.putAll(r6.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        int r7 = 0;
    L10:
        if (r7 >= r1.size()) goto L23;
        String r2 = r1.get(r7);
        if (this.c.containsKey(r2) == false) goto L16;
        Integer r3 = this.c.remove(r2);
        if (this.h.containsKey(r2) == true) goto L16;
        this.b.remove(r3);
    L16:
        a(r0.get(r7).intValue(), r1.get(r7));
        r7 = r7 + 1;
        goto L10
    L23:
        return;
    L22:
        return;
    }

    public final void h(@NonNull Bundle r3) {
        r3.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList(this.c.values()));
        r3.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList(this.c.keySet()));
        r3.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList(this.e));
        r3.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.h.clone());
        r3.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public final <I, O> androidx.activity.result.b<I> i(@NonNull String r4, @NonNull androidx.activity.result.contract.a<I, O> r5, @NonNull androidx.activity.result.a<O> r6) {
        int r0 = k(r4);
        this.f.put(r4, new c(r6, r5));
        if (this.g.containsKey(r4) == false) goto L5;
        Object r1 = this.g.get(r4);
        this.g.remove(r4);
        r6.a(r1);
    L5:
        ActivityResult r2 = (ActivityResult) this.h.getParcelable(r4);
        if (r2 == null) goto L9;
        this.h.remove(r4);
        r6.a(r5.c(r2.getResultCode(), r2.getData()));
    L9:
        return new b(this, r4, r0, r5);
    }

    @NonNull
    public final <I, O> androidx.activity.result.b<I> j(@NonNull final String r4, @NonNull n r5, @NonNull final androidx.activity.result.contract.a<I, O> r6, @NonNull final androidx.activity.result.a<O> r7) {
        Lifecycle r0 = r5.getLifecycle();
        if (r0.b().isAtLeast(Lifecycle.State.STARTED) == true) goto L10;
        int r8 = k(r4);
        d r1 = this.d.get(r4);
        if (r1 != null) goto L7;
        r1 = new d(r0);
    L7:
        r1.a(new AnonymousClass1(this, r4, r7, r6));
        this.d.put(r4, r1);
        return new a(this, r4, r8, r6);
    L10:
        throw new IllegalStateException("LifecycleOwner " + r5 + " is attempting to register while current state is " + r0.b() + ". LifecycleOwners must call register before they are STARTED.");
    }

    @MainThread
    final void l(@NonNull String r6) {
        if (this.e.contains(r6) == true) goto L7;
        Integer r0 = this.c.remove(r6);
        if (r0 == null) goto L7;
        this.b.remove(r0);
    L7:
        this.f.remove(r6);
        if (this.g.containsKey(r6) == false) goto L11;
        Log.w("ActivityResultRegistry", "Dropping pending result for request " + r6 + ": " + this.g.get(r6));
        this.g.remove(r6);
    L11:
        if (this.h.containsKey(r6) == false) goto L13;
        Log.w("ActivityResultRegistry", "Dropping pending result for request " + r6 + ": " + this.h.getParcelable(r6));
        this.h.remove(r6);
    L13:
        d r1 = this.d.get(r6);
        if (r1 == null) goto L17;
        r1.b();
        this.d.remove(r6);
        return;
    }
}
