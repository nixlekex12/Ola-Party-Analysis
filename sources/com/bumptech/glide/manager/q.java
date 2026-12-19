package com.bumptech.glide.manager;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class q implements Handler.Callback {
    private static final b k = null;
    private volatile com.bumptech.glide.i a;

    @VisibleForTesting
    final Map<FragmentManager, o> b;

    @VisibleForTesting
    final Map<androidx.fragment.app.FragmentManager, u> c;
    private final Handler d;
    private final b f;
    private final androidx.collection.a<View, Fragment> g;
    private final androidx.collection.a<View, android.app.Fragment> h;
    private final Bundle i;
    private final k j;

    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.manager.q.b
        @NonNull
        public com.bumptech.glide.i a(@NonNull com.bumptech.glide.c r2, @NonNull l r3, @NonNull r r4, @NonNull Context r5) {
            return new com.bumptech.glide.i(r2, r3, r4, r5);
        }
    }

    public interface b {
        @NonNull
        com.bumptech.glide.i a(@NonNull com.bumptech.glide.c r1, @NonNull l r2, @NonNull r r3, @NonNull Context r4);
    }

    static {
        k = new a();
    }

    public q(@Nullable b r2, com.bumptech.glide.f r3) {
        this.b = new HashMap();
        this.c = new HashMap();
        this.g = new androidx.collection.a();
        this.h = new androidx.collection.a();
        this.i = new Bundle();
        if (r2 != null) goto L6;
        r2 = k;
    L6:
        this.f = r2;
        this.d = new Handler(Looper.getMainLooper(), this);
        this.j = b(r3);
    }

    @TargetApi(17)
    private static void a(@NonNull Activity r1) {
        if (r1.isDestroyed() == true) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    private static k b(com.bumptech.glide.f r1) {
        if (com.bumptech.glide.load.resource.bitmap.q.h == false) goto L13;
        if (com.bumptech.glide.load.resource.bitmap.q.g == false) goto L13;
        if (r1.a(com.bumptech.glide.d.c.class) == false) goto L11;
        return new i();
    L11:
        return new j();
    L13:
        return new g();
    }

    @Nullable
    private static Activity c(@NonNull Context r1) {
        if ((r1 instanceof Activity) == false) goto L7;
        return (Activity) r1;
    L7:
        if ((r1 instanceof ContextWrapper) == true) goto L9;
        return null;
    L9:
        return c(((ContextWrapper) r1).getBaseContext());
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    @Deprecated
    private void d(@NonNull FragmentManager r3, @NonNull androidx.collection.a<View, android.app.Fragment> r4) {
        if (Build.VERSION.SDK_INT < 26) goto L10;
        Iterator r5 = p.a(r3).iterator();
    L6:
        if (r5.hasNext() == false) goto L17;
        android.app.Fragment r0 = (android.app.Fragment) r5.next();
        if (r0.getView() == null) goto L6;
        r4.put(r0.getView(), r0);
        d(r0.getChildFragmentManager(), r4);
        goto L6
    L17:
        return;
    L10:
        e(r3, r4);
    }

    @Deprecated
    private void e(@NonNull FragmentManager r5, @NonNull androidx.collection.a<View, android.app.Fragment> r6) {
        int r0 = 0;
    L3:
        int r2 = r0 + 1;
        this.i.putInt("key", r0);
        android.app.Fragment r1 = null;
        r1 = r5.getFragment(this.i, "key");     // Catch: Exception -> L6
    L7:
        if (r1 == null) goto L8;
        if (r1.getView() == null) goto L12;
        r6.put(r1.getView(), r1);
        d(r1.getChildFragmentManager(), r6);
    L12:
        r0 = r2;
        goto L3
    }

    private static void f(@Nullable Collection<Fragment> r2, @NonNull Map<View, Fragment> r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        Iterator<Fragment> r4 = r2.iterator();
    L6:
        if (r4.hasNext() == false) goto L13;
        Fragment r0 = r4.next();
        if (r0 == null) goto L6;
        if (r0.getView() == null) goto L6;
        r3.put(r0.getView(), r0);
        f(r0.getChildFragmentManager().getFragments(), r3);
        goto L6
    }

    @Nullable
    @Deprecated
    private android.app.Fragment g(@NonNull View r3, @NonNull Activity r4) {
        this.h.clear();
        d(r4.getFragmentManager(), this.h);
        View r5 = r4.findViewById(R.id.content);
        android.app.Fragment r0 = null;
    L4:
        if (r3.equals(r5) == true) goto L11;
        r0 = this.h.get(r3);
        if (r0 != null) goto L11;
        if ((r3.getParent() instanceof View) == false) goto L11;
        r3 = (View) r3.getParent();
    L11:
        this.h.clear();
        return r0;
    }

    @Nullable
    private Fragment h(@NonNull View r3, @NonNull FragmentActivity r4) {
        this.g.clear();
        f(r4.getSupportFragmentManager().getFragments(), this.g);
        View r5 = r4.findViewById(R.id.content);
        Fragment r0 = null;
    L4:
        if (r3.equals(r5) == true) goto L11;
        r0 = this.g.get(r3);
        if (r0 != null) goto L11;
        if ((r3.getParent() instanceof View) == false) goto L11;
        r3 = (View) r3.getParent();
    L11:
        this.g.clear();
        return r0;
    }

    @NonNull
    @Deprecated
    private com.bumptech.glide.i i(@NonNull Context r4, @NonNull FragmentManager r5, @Nullable android.app.Fragment r6, boolean r7) {
        o r8 = r(r5, r6);
        com.bumptech.glide.i r9 = r8.e();
        if (r9 != null) goto L8;
        com.bumptech.glide.c r10 = com.bumptech.glide.c.d(r4);
        r9 = this.f.a(r10, r8.c(), r8.f(), r4);
        if (r7 == false) goto L7;
        r9.onStart();
    L7:
        r8.k(r9);
    L8:
        return r9;
    }

    @NonNull
    private com.bumptech.glide.i p(@NonNull Context r5) {
        if (this.a != null) goto L14;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.a != null) goto L8;
        com.bumptech.glide.c r0 = com.bumptech.glide.c.d(r5.getApplicationContext());     // Catch: Throwable -> L10
        this.a = this.f.a(r0, new com.bumptech.glide.manager.b(), new h(), r5.getApplicationContext());     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    L14:
        return this.a;
    }

    @NonNull
    private o r(@NonNull FragmentManager r3, @Nullable android.app.Fragment r4) {
        o r0 = this.b.get(r3);
        if (r0 != null) goto L9;
        o r1 = (o) r3.findFragmentByTag("com.bumptech.glide.manager");
        if (r1 != null) goto L8;
        r1 = new o();
        r1.j(r4);
        this.b.put(r3, r1);
        r3.beginTransaction().add(r1, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.d.obtainMessage(1, r3).sendToTarget();
    L8:
        return r1;
    L9:
        return r0;
    }

    @NonNull
    private u t(@NonNull androidx.fragment.app.FragmentManager r3, @Nullable Fragment r4) {
        u r0 = this.c.get(r3);
        if (r0 != null) goto L9;
        u r1 = (u) r3.findFragmentByTag("com.bumptech.glide.manager");
        if (r1 != null) goto L8;
        r1 = new u();
        r1.l(r4);
        this.c.put(r3, r1);
        r3.beginTransaction().e(r1, "com.bumptech.glide.manager").i();
        this.d.obtainMessage(2, r3).sendToTarget();
    L8:
        return r1;
    L9:
        return r0;
    }

    private static boolean u(Context r0) {
        Activity r1 = c(r0);
        if (r1 != null) goto L5;
    L8:
        return true;
    L5:
        if (r1.isFinishing() == false) goto L8;
        return false;
    }

    @NonNull
    private com.bumptech.glide.i v(@NonNull Context r4, @NonNull androidx.fragment.app.FragmentManager r5, @Nullable Fragment r6, boolean r7) {
        u r8 = t(r5, r6);
        com.bumptech.glide.i r9 = r8.f();
        if (r9 != null) goto L8;
        com.bumptech.glide.c r10 = com.bumptech.glide.c.d(r4);
        r9 = this.f.a(r10, r8.d(), r8.g(), r4);
        if (r7 == false) goto L7;
        r9.onStart();
    L7:
        r8.m(r9);
    L8:
        return r9;
    }

    private boolean w(FragmentManager r6, boolean r7) {
        o r0 = this.b.get(r6);
        o r2 = (o) r6.findFragmentByTag("com.bumptech.glide.manager");
        if (r2 != r0) goto L5;
        return true;
    L5:
        if (r2 == null) goto L12;
        if (r2.e() == null) goto L12;
        throw new IllegalStateException("We've added two fragments with requests! Old: " + r2 + " New: " + r0);
    L12:
        if (r7 == true) goto L22;
        if (r6.isDestroyed() == true) goto L22;
        FragmentTransaction r8 = r6.beginTransaction().add(r0, "com.bumptech.glide.manager");
        if (r2 == null) goto L19;
        r8.remove(r2);
    L19:
        r8.commitAllowingStateLoss();
        this.d.obtainMessage(1, 1, 0, r6).sendToTarget();
        com.bumptech.glide.util.m.u("RMRetriever", 3);
        return false;
    L22:
        if (com.bumptech.glide.util.m.u("RMRetriever", 5) == true) goto L24;
    L28:
        r0.c().c();
        return true;
    L24:
        if (r6.isDestroyed() == false) goto L26;
        String r9 = "Parent was destroyed before our Fragment could be added";
    L27:
        Log.w("RMRetriever", r9);
        goto L28
    L26:
        r9 = "Tried adding Fragment twice and failed twice, giving up!";
        goto L27
    }

    private boolean x(androidx.fragment.app.FragmentManager r6, boolean r7) {
        u r0 = this.c.get(r6);
        u r2 = (u) r6.findFragmentByTag("com.bumptech.glide.manager");
        if (r2 != r0) goto L5;
        return true;
    L5:
        if (r2 == null) goto L12;
        if (r2.f() == null) goto L12;
        throw new IllegalStateException("We've added two fragments with requests! Old: " + r2 + " New: " + r0);
    L12:
        if (r7 == true) goto L22;
        if (r6.isDestroyed() == true) goto L22;
        androidx.fragment.app.s r8 = r6.beginTransaction().e(r0, "com.bumptech.glide.manager");
        if (r2 == null) goto L19;
        r8.o(r2);
    L19:
        r8.k();
        this.d.obtainMessage(2, 1, 0, r6).sendToTarget();
        com.bumptech.glide.util.m.u("RMRetriever", 3);
        return false;
    L22:
        if (r6.isDestroyed() == false) goto L27;
        if (com.bumptech.glide.util.m.u("RMRetriever", 5) == false) goto L29;
        Log.w("RMRetriever", "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
    L29:
        r0.d().c();
        return true;
    L27:
        if (com.bumptech.glide.util.m.u("RMRetriever", 6) == false) goto L29;
        Log.e("RMRetriever", "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
        goto L29
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r7) {
        boolean r1 = false;
        boolean r2 = true;
        if (r7.arg1 != 1) goto L5;
        boolean r0 = true;
    L6:
        int r3 = r7.what;
        Object r4 = null;
        if (r3 != 1) goto L9;
        FragmentManager r8 = (FragmentManager) r7.obj;
        if (w(r8, r0) == false) goto L18;
        Map r5 = this.b;
        androidx.fragment.app.FragmentManager r9 = r8;
    L17:
        r4 = r5.remove(r9);
        r1 = true;
        androidx.fragment.app.FragmentManager r10 = r9;
    L20:
        if (com.bumptech.glide.util.m.u("RMRetriever", 5) == false) goto L24;
        if (r1 == false) goto L24;
        if (r4 != null) goto L24;
        Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + r10);
    L24:
        return r2;
    L18:
        r10 = null;
        goto L20
    L9:
        if (r3 == 2) goto L11;
        r10 = null;
        r2 = false;
        goto L20
    L11:
        androidx.fragment.app.FragmentManager r11 = (androidx.fragment.app.FragmentManager) r7.obj;
        if (x(r11, r0) == false) goto L18;
        r5 = this.c;
        r9 = r11;
        goto L17
    L5:
        r0 = false;
        goto L6
    }

    @NonNull
    public com.bumptech.glide.i j(@NonNull Activity r4) {
        if (com.bumptech.glide.util.m.v() == false) goto L7;
        return l(r4.getApplicationContext());
    L7:
        if ((r4 instanceof FragmentActivity) == true) goto L9;
        a(r4);
        this.j.a(r4);
        return i(r4, r4.getFragmentManager(), null, u(r4));
    L9:
        return o((FragmentActivity) r4);
    }

    @NonNull
    @TargetApi(17)
    @Deprecated
    public com.bumptech.glide.i k(@NonNull android.app.Fragment r4) {
        if (r4.getActivity() == null) goto L14;
        if (com.bumptech.glide.util.m.v() == true) goto L12;
        if (r4.getActivity() == null) goto L9;
        this.j.a(r4.getActivity());
    L9:
        FragmentManager r0 = r4.getChildFragmentManager();
        return i(r4.getActivity(), r0, r4, r4.isVisible());
    L12:
        return l(r4.getActivity().getApplicationContext());
    L14:
        throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
    }

    @NonNull
    public com.bumptech.glide.i l(@NonNull Context r3) {
        if (r3 == null) goto L24;
        if (com.bumptech.glide.util.m.w() == false) goto L22;
        if ((r3 instanceof Application) == true) goto L22;
        if ((r3 instanceof FragmentActivity) == false) goto L12;
        return o((FragmentActivity) r3);
    L12:
        if ((r3 instanceof Activity) == false) goto L16;
        return j((Activity) r3);
    L16:
        if ((r3 instanceof ContextWrapper) == false) goto L22;
        ContextWrapper r0 = (ContextWrapper) r3;
        if (r0.getBaseContext().getApplicationContext() == null) goto L22;
        return l(r0.getBaseContext());
    L22:
        return p(r3);
    L24:
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    @NonNull
    public com.bumptech.glide.i m(@NonNull View r3) {
        if (com.bumptech.glide.util.m.v() == true) goto L5;
        com.bumptech.glide.util.l.d(r3);
        com.bumptech.glide.util.l.e(r3.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity r0 = c(r3.getContext());
        if (r0 == null) goto L5;
        if ((r0 instanceof FragmentActivity) == false) goto L16;
        FragmentActivity r1 = (FragmentActivity) r0;
        Fragment r4 = h(r3, r1);
        if (r4 == null) goto L15;
        return n(r4);
    L15:
        return o(r1);
    L16:
        android.app.Fragment r5 = g(r3, r0);
        if (r5 != null) goto L21;
        return j(r0);
    L21:
        return k(r5);
    L5:
        return l(r3.getContext().getApplicationContext());
    }

    @NonNull
    public com.bumptech.glide.i n(@NonNull Fragment r4) {
        com.bumptech.glide.util.l.e(r4.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (com.bumptech.glide.util.m.v() == false) goto L7;
        return l(r4.getContext().getApplicationContext());
    L7:
        if (r4.getActivity() == null) goto L9;
        this.j.a(r4.getActivity());
    L9:
        androidx.fragment.app.FragmentManager r0 = r4.getChildFragmentManager();
        return v(r4.getContext(), r0, r4, r4.isVisible());
    }

    @NonNull
    public com.bumptech.glide.i o(@NonNull FragmentActivity r4) {
        if (com.bumptech.glide.util.m.v() == true) goto L5;
        a(r4);
        this.j.a(r4);
        return v(r4, r4.getSupportFragmentManager(), null, u(r4));
    L5:
        return l(r4.getApplicationContext());
    }

    @NonNull
    @Deprecated
    o q(Activity r2) {
        return r(r2.getFragmentManager(), null);
    }

    @NonNull
    u s(androidx.fragment.app.FragmentManager r2) {
        return t(r2, null);
    }
}
