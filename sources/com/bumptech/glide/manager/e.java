package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
final class e implements c {
    private final Context a;
    final c.a b;

    e(@NonNull Context r1, @NonNull c.a r2) {
        this.a = r1.getApplicationContext();
        this.b = r2;
    }

    private void c() {
        t.a(this.a).d(this.b);
    }

    private void f() {
        t.a(this.a).e(this.b);
    }

    @Override // com.bumptech.glide.manager.m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.m
    public void onStart() {
        c();
    }

    @Override // com.bumptech.glide.manager.m
    public void onStop() {
        f();
    }
}
