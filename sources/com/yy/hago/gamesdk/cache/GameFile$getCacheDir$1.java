package com.yy.hago.gamesdk.cache;

import com.yy.hago.gamesdk.interfaces.d;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.z;
import kotlin.reflect.f;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
final class GameFile$getCacheDir$1 extends MutablePropertyReference0 {
    GameFile$getCacheDir$1(a r1) {
        super(r1);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference0
    @Nullable
    public Object get() {
        return ((a) this.receiver).a();
    }

    @Override // kotlin.jvm.internal.CallableReference
    public String getName() {
        return "bridge";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public f getOwner() {
        return z.b(a.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public String getSignature() {
        return "getBridge()Lcom/yy/hago/gamesdk/interfaces/IHagoBridge;";
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference0
    public void set(@Nullable Object r2) {
        ((a) this.receiver).m((d) r2);
    }
}
