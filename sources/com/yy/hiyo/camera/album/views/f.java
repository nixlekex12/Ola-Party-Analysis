package com.yy.hiyo.camera.album.views;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Runnable {
    final /* synthetic */ MyRecyclerView a;

    f(MyRecyclerView r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (MyRecyclerView.g(this.a) == false) goto L7;
        MyRecyclerView r0 = this.a;
        int r2 = -MyRecyclerView.d(r0);
    L5:
        r0.scrollBy(0, r2);
        MyRecyclerView.c(this.a).postDelayed(this, MyRecyclerView.b(this.a));
        return;
    L7:
        if (MyRecyclerView.f(this.a) == false) goto L10;
        r0 = this.a;
        r2 = MyRecyclerView.d(r0);
        goto L5
    }
}
