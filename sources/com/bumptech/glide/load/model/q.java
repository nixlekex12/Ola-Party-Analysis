package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class q<Model, Data> implements n<Model, Data> {
    private final List<n<Model, Data>> a;
    private final androidx.core.util.e<List<Throwable>> b;

    static class a<Data> implements com.bumptech.glide.load.data.d<Data>, com.bumptech.glide.load.data.d.a<Data> {
        private final List<com.bumptech.glide.load.data.d<Data>> a;
        private final androidx.core.util.e<List<Throwable>> b;
        private int c;
        private Priority d;
        private com.bumptech.glide.load.data.d.a<? super Data> f;

        @Nullable
        private List<Throwable> g;
        private boolean h;

        a(@NonNull List<com.bumptech.glide.load.data.d<Data>> r1, @NonNull androidx.core.util.e<List<Throwable>> r2) {
            this.b = r2;
            com.bumptech.glide.util.l.c(r1);
            this.a = r1;
            this.c = 0;
        }

        private void e() {
            if (this.h == false) goto L6;
            return;
        L6:
            if (this.c >= (this.a.size() - 1)) goto L8;
            this.c++;
            c(this.d, this.f);
            return;
        L8:
            com.bumptech.glide.util.l.d(this.g);
            this.f.onLoadFailed(new GlideException("Fetch failed", new ArrayList(this.g)));
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Data> a() {
            return this.a.get(0).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            List<Throwable> r0 = this.g;
            if (r0 == null) goto L5;
            this.b.b(r0);
        L5:
            this.g = null;
            Iterator<com.bumptech.glide.load.data.d<Data>> r1 = this.a.iterator();
        L7:
            if (r1.hasNext() == false) goto L9;
            r1.next().b();
            goto L7
        }

        @Override // com.bumptech.glide.load.data.d
        public void c(@NonNull Priority r2, @NonNull com.bumptech.glide.load.data.d.a<? super Data> r3) {
            this.d = r2;
            this.f = r3;
            this.g = this.b.a();
            this.a.get(this.c).c(r2, this);
            if (this.h == false) goto L6;
            cancel();
            return;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.h = true;
            Iterator<com.bumptech.glide.load.data.d<Data>> r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            r0.next().cancel();
            goto L4
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void d(@Nullable Data r2) {
            if (r2 == null) goto L4;
            this.f.d(r2);
            return;
        L4:
            e();
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource getDataSource() {
            return this.a.get(0).getDataSource();
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void onLoadFailed(@NonNull Exception r2) {
            ((List) com.bumptech.glide.util.l.d(this.g)).add(r2);
            e();
        }
    }

    q(@NonNull List<n<Model, Data>> r1, @NonNull androidx.core.util.e<List<Throwable>> r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.bumptech.glide.load.model.n
    public n.a<Data> a(@NonNull Model r8, int r9, int r10, @NonNull com.bumptech.glide.load.f r11) {
        int r0 = this.a.size();
        ArrayList r1 = new ArrayList(r0);
        int r3 = 0;
        com.bumptech.glide.load.c r4 = null;
    L3:
        if (r3 >= r0) goto L11;
        n<Model, Data> r5 = this.a.get(r3);
        if (r5.b(r8) == false) goto L9;
        n.a<Data> r6 = r5.a(r8, r9, r10, r11);
        if (r6 == null) goto L9;
        r4 = r6.a;
        r1.add(r6.c);
    L9:
        r3 = r3 + 1;
        goto L3
    L11:
        if (r1.isEmpty() == true) goto L19;
        if (r4 != null) goto L14;
        return null;
    L14:
        return new n.a(r4, new a(r1, this.b));
    L19:
        return null;
    }

    @Override // com.bumptech.glide.load.model.n
    public boolean b(@NonNull Model r3) {
        Iterator<n<Model, Data>> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().b(r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.a.toArray()) + '}';
    }
}
