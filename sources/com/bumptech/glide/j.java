package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.j;
import com.bumptech.glide.util.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class j<CHILD extends j<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    private com.bumptech.glide.request.transition.g<? super TranscodeType> a;

    public j() {
        this.a = com.bumptech.glide.request.transition.e.c();
    }

    private CHILD e() {
        return this;
    }

    public final CHILD b() {
        return (CHILD) super.clone();
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    final com.bumptech.glide.request.transition.g<? super TranscodeType> c() {
        return this.a;
    }

    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return b();
    }

    @NonNull
    public final CHILD f(@NonNull com.bumptech.glide.request.transition.g<? super TranscodeType> r1) {
        this.a = (com.bumptech.glide.request.transition.g) l.d(r1);
        return (CHILD) e();
    }
}
