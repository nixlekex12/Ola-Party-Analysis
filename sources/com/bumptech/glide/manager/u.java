package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class u extends Fragment {
    private final com.bumptech.glide.manager.a h;
    private final r i;
    private final Set<u> j;

    @Nullable
    private u k;

    @Nullable
    private com.bumptech.glide.i l;

    @Nullable
    private Fragment m;

    private class a implements r {
        final /* synthetic */ u a;

        a(u r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.manager.r
        @NonNull
        public Set<com.bumptech.glide.i> a() {
            Set<u> r0 = this.a.c();
            HashSet r1 = new HashSet(r0.size());
            Iterator<u> r2 = r0.iterator();
        L4:
            if (r2.hasNext() == false) goto L8;
            u r3 = r2.next();
            if (r3.f() == null) goto L4;
            r1.add(r3.f());
            goto L4
        L8:
            return r1;
        }

        public String toString() {
            return super.toString() + "{fragment=" + this.a + "}";
        }
    }

    public u() {
        this(new com.bumptech.glide.manager.a());
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    public u(@NonNull com.bumptech.glide.manager.a r2) {
        this.i = new a(this);
        this.j = new HashSet();
        this.h = r2;
    }

    private void a(u r2) {
        this.j.add(r2);
    }

    @Nullable
    private Fragment e() {
        Fragment r0 = getParentFragment();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.m;
    }

    @Nullable
    private static FragmentManager h(@NonNull Fragment r1) {
    L3:
        if (r1.getParentFragment() == null) goto L6;
        r1 = r1.getParentFragment();
        goto L3
    L6:
        return r1.getFragmentManager();
    }

    private boolean i(@NonNull Fragment r3) {
        Fragment r0 = e();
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

    private void j(@NonNull Context r1, @NonNull FragmentManager r2) {
        n();
        u r3 = com.bumptech.glide.c.d(r1).n().s(r2);
        this.k = r3;
        if (equals(r3) == true) goto L6;
        this.k.a(this);
        return;
    }

    private void k(u r2) {
        this.j.remove(r2);
    }

    private void n() {
        u r0 = this.k;
        if (r0 == null) goto L6;
        r0.k(this);
        this.k = null;
        return;
    }

    @NonNull
    Set<u> c() {
        u r0 = this.k;
        if (r0 != null) goto L7;
        return Collections.emptySet();
    L7:
        if (equals(r0) == true) goto L9;
        HashSet r1 = new HashSet();
        Iterator<u> r2 = this.k.c().iterator();
    L12:
        if (r2.hasNext() == false) goto L17;
        u r3 = r2.next();
        if (i(r3.e()) == false) goto L12;
        r1.add(r3);
        goto L12
    L17:
        return Collections.unmodifiableSet(r1);
    L9:
        return Collections.unmodifiableSet(this.j);
    }

    @NonNull
    com.bumptech.glide.manager.a d() {
        return this.h;
    }

    @Nullable
    public com.bumptech.glide.i f() {
        return this.l;
    }

    @NonNull
    public r g() {
        return this.i;
    }

    void l(@Nullable Fragment r2) {
        this.m = r2;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.getContext() == null) goto L13;
        FragmentManager r0 = h(r2);
        if (r0 != null) goto L10;
        return;
    L10:
        j(r2.getContext(), r0);
        return;
    }

    public void m(@Nullable com.bumptech.glide.i r1) {
        this.l = r1;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context r4) {
        super.onAttach(r4);
        FragmentManager r5 = h(this);
        if (r5 == null) goto L5;
        j(getContext(), r5);     // Catch: IllegalStateException -> L10
        return;
    L10:
        e = move-exception;
        if (com.bumptech.glide.util.m.u("SupportRMFragment", 5) == false) goto L18;
        Log.w("SupportRMFragment", "Unable to register fragment with root", e);
        return;
    L18:
        return;
    L5:
        if (com.bumptech.glide.util.m.u("SupportRMFragment", 5) == false) goto L17;
        Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
        return;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.h.c();
        n();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.m = null;
        n();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.h.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.h.e();
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + e() + "}";
    }
}
