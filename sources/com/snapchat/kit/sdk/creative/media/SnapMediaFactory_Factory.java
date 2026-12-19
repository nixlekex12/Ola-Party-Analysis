package com.snapchat.kit.sdk.creative.media;

import dagger.internal.c;
import javax.inject.a;

/* JADX INFO: loaded from: classes4.dex */
public final class SnapMediaFactory_Factory implements c<SnapMediaFactory> {
    private final a<com.snapchat.kit.sdk.creative.b.c> a;

    public SnapMediaFactory_Factory(a<com.snapchat.kit.sdk.creative.b.c> r1) {
        this.a = r1;
    }

    public static c<SnapMediaFactory> create(a<com.snapchat.kit.sdk.creative.b.c> r1) {
        return new SnapMediaFactory_Factory(r1);
    }

    public static SnapMediaFactory newSnapMediaFactory(com.snapchat.kit.sdk.creative.b.c r1) {
        return new SnapMediaFactory(r1);
    }

    @Override // javax.inject.a
    public SnapMediaFactory get() {
        return new SnapMediaFactory(this.a.get());
    }

    @Override // javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
