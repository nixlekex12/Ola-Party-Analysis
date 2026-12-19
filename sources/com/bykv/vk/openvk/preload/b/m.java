package com.bykv.vk.openvk.preload.b;

/* JADX INFO: loaded from: classes.dex */
final class m<IN> implements b<IN> {
    private b<IN> a;

    public m(b<IN> r1) {
        this.a = r1;
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final <I> I a(Class<? extends d<I, ?>> r2) {
        return (I) this.a.a(r2);
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object a(IN r1) throws Exception {
        throw new UnsupportedOperationException();
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final <O> O b(Class<? extends d<?, O>> r2) {
        return (O) this.a.b(r2);
    }
}
