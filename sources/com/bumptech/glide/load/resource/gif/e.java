package com.bumptech.glide.load.resource.gif;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class e extends com.bumptech.glide.load.resource.drawable.b<c> {
    public e(c r1) {
        super(r1);
    }

    @Override // com.bumptech.glide.load.engine.t
    public void a() {
        ((c) this.a).stop();
        ((c) this.a).k();
    }

    @Override // com.bumptech.glide.load.engine.t
    @NonNull
    public Class<c> b() {
        return c.class;
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return ((c) this.a).i();
    }

    @Override // com.bumptech.glide.load.resource.drawable.b, com.bumptech.glide.load.engine.o
    public void initialize() {
        ((c) this.a).e().prepareToDraw();
    }
}
