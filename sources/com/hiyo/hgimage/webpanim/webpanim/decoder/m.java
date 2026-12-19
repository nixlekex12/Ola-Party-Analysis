package com.hiyo.hgimage.webpanim.webpanim.decoder;

/* JADX INFO: loaded from: classes2.dex */
public class m extends com.bumptech.glide.load.resource.drawable.b<k> {
    public m(k r1) {
        super(r1);
    }

    @Override // com.bumptech.glide.load.engine.t
    public void a() {
        ((k) this.a).stop();
        ((k) this.a).l();
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<k> b() {
        return k.class;
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return ((k) this.a).i();
    }

    @Override // com.bumptech.glide.load.resource.drawable.b, com.bumptech.glide.load.engine.o
    public void initialize() {
        ((k) this.a).e().prepareToDraw();
    }
}
