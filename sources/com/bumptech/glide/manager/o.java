package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class o extends Fragment {
    private final com.bumptech.glide.manager.a a;
    private final r b;
    private final Set<o> c;

    @Nullable
    private com.bumptech.glide.i d;

    @Nullable
    private o f;

    @Nullable
    private Fragment g;

    private class a implements r {
        final /* synthetic */ o a;

        a(o r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.manager.r
        @NonNull
        public Set<com.bumptech.glide.i> a() {
            Set<o> r0 = this.a.b();
            HashSet r1 = new HashSet(r0.size());
            Iterator<o> r2 = r0.iterator();
        L4:
            if (r2.hasNext() == false) goto L8;
            o r3 = r2.next();
            if (r3.e() == null) goto L4;
            r1.add(r3.e());
            goto L4
        L8:
            return r1;
        }

        public String toString() {
            return super.toString() + "{fragment=" + this.a + "}";
        }
    }

    public o() {
        this(new com.bumptech.glide.manager.a());
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    o(@NonNull com.bumptech.glide.manager.a r2) {
        this.b = new a(this);
        this.c = new HashSet();
        this.a = r2;
    }

    private void a(o r2) {
        this.c.add(r2);
    }

    @Nullable
    @TargetApi(17)
    private Fragment d() {
        Fragment r0 = getParentFragment();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.g;
    }

    @TargetApi(17)
    private boolean g(@NonNull Fragment r3) {
        Fragment r0 = getParentFragment();
    L3:
        Fragment r1 = r3.getParentFragment();
        if (r1 == null) goto L10;
        if (r1.equals(r0) == true) goto L7;
        r3 = r3.getParentFragment();
        goto L3
    L7:
        return true;
    L10:
        return false;
    }

    private void h(@NonNull Activity r2) {
        l();
        o r3 = com.bumptech.glide.c.d(r2).n().q(r2);
        this.f = r3;
        if (equals(r3) == true) goto L6;
        this.f.a(this);
        return;
    }

    private void i(o r2) {
        this.c.remove(r2);
    }

    private void l() {
        o r0 = this.f;
        if (r0 == null) goto L6;
        r0.i(this);
        this.f = null;
        return;
    }

    @NonNull
    @TargetApi(17)
    Set<o> b() {
        if (equals(this.f) == false) goto L7;
        return Collections.unmodifiableSet(this.c);
    L7:
        if (this.f == null) goto L17;
        HashSet r0 = new HashSet();
        Iterator<o> r1 = this.f.b().iterator();
    L10:
        if (r1.hasNext() == false) goto L15;
        o r2 = r1.next();
        if (g(r2.getParentFragment()) == false) goto L10;
        r0.add(r2);
        goto L10
    L15:
        return Collections.unmodifiableSet(r0);
    L17:
        return Collections.emptySet();
    }

    @NonNull
    com.bumptech.glide.manager.a c() {
        return this.a;
    }

    @Nullable
    public com.bumptech.glide.i e() {
        return this.d;
    }

    @NonNull
    public r f() {
        return this.b;
    }

    void j(@Nullable Fragment r2) {
        this.g = r2;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.getActivity() == null) goto L9;
        h(r2.getActivity());
        return;
    }

    public void k(@Nullable com.bumptech.glide.i r1) {
        this.d = r1;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity r3) {
        super.onAttach(r3);
        h(r3);     // Catch: IllegalStateException -> L5
        return;
    L5:
        e = move-exception;
        if (com.bumptech.glide.util.m.u("RMFragment", 5) == false) goto L12;
        Log.w("RMFragment", "Unable to register fragment with root", e);
        return;
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.a.c();
        l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.a.d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.a.e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + d() + "}";
    }
}
