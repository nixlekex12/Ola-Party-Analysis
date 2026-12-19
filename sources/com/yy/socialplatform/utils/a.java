package com.yy.socialplatform.utils;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private b a;
    private FragmentActivity b;

    /* JADX INFO: renamed from: com.yy.socialplatform.utils.a$a, reason: collision with other inner class name */
    public static class C2708a extends Fragment {
        private b h;

        public C2708a() {
        }

        public void a(b r1) {
            this.h = r1;
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityResult(int r2, int r3, Intent r4) {
            super.onActivityResult(r2, r3, r4);
            b r0 = this.h;
            if (r0 == null) goto L6;
            r0.a(this, r2, r3, r4);
        L6:
            if (getActivity() == null) goto L9;
            getActivity().getSupportFragmentManager().beginTransaction().o(this).i();
            return;
        }

        @Override // androidx.fragment.app.Fragment
        public void onCreate(@Nullable Bundle r1) {
            super.onCreate(r1);
            b r2 = this.h;
            if (r2 == null) goto L6;
            r2.b(this);
            return;
        }

        @Override // androidx.fragment.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            b r0 = this.h;
            if (r0 == null) goto L6;
            r0.c(this);
            return;
        }
    }

    public interface b {
        void a(Fragment r1, int r2, int r3, Intent r4);

        void b(Fragment r1);

        void c(Fragment r1);
    }

    private a(FragmentActivity r1) {
        this.b = r1;
    }

    public static a b(FragmentActivity r1) {
        return new a(r1);
    }

    public a a(b r1) {
        this.a = r1;
        return this;
    }

    public void c() {
        C2708a r0 = new C2708a();
        r0.a(this.a);
        this.b.getSupportFragmentManager().beginTransaction().e(r0, "ActivityResultHelper").i();
    }
}
