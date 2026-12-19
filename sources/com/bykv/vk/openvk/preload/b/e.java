package com.bykv.vk.openvk.preload.b;

/* JADX INFO: loaded from: classes.dex */
public interface e {

    public static class a implements e {
        public a() {
        }

        @Override // com.bykv.vk.openvk.preload.b.e
        public final <T> T a(Class<T> r2) {
            return r2.newInstance();
        L4:
            e = move-exception;
            throw new RuntimeException(e);
        }
    }

    <T> T a(Class<T> r1);
}
