package com.bumptech.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<R> implements g<R> {
    private final g<Drawable> a;

    /* JADX INFO: renamed from: com.bumptech.glide.request.transition.a$a, reason: collision with other inner class name */
    private final class C0177a implements f<R> {
        private final f<Drawable> a;
        final /* synthetic */ a b;

        C0177a(a r1, f<Drawable> r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.bumptech.glide.request.transition.f
        public boolean a(R r4, f.a r5) {
            BitmapDrawable r1 = new BitmapDrawable(r5.getView().getResources(), this.b.b(r4));
            return this.a.a(r1, r5);
        }
    }

    public a(g<Drawable> r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.request.transition.g
    public f<R> a(DataSource r2, boolean r3) {
        return new C0177a(this, this.a.a(r2, r3));
    }

    protected abstract Bitmap b(R r1);
}
