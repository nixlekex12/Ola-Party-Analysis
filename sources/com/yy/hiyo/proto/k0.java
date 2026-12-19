package com.yy.hiyo.proto;

import com.squareup.wire.AndroidMessage;
import common.Result;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class k0<RES extends AndroidMessage<RES, ?>> extends c<RES> {

    @NotNull
    private final RES c;

    public k0(@NotNull RES r2, @Nullable com.yy.hiyo.proto.callback.a<RES> r3) {
        Intrinsics.checkNotNullParameter(r2, "mActualReq");
        super(r3);
        this.c = r2;
    }

    @Override // com.yy.hiyo.proto.c
    public /* bridge */ /* synthetic */ Object h(com.joyy.hagorpc.s r1) {
        return s(r1);
    }

    @Override // com.yy.hiyo.proto.c
    public void i(@Nullable com.joyy.hagorpc.r r1, int r2, @Nullable String r3, @Nullable Map<String, ? extends List<String>> r4) {
    }

    @Override // com.yy.hiyo.proto.c
    public void j(@Nullable com.joyy.hagorpc.r r1, @Nullable Result r2, @Nullable Map<String, ? extends List<String>> r3) {
    }

    @Override // com.yy.hiyo.proto.c
    public boolean n() {
        return false;
    }

    @Nullable
    public RES s(@NotNull com.joyy.hagorpc.s r2) {
        Intrinsics.checkNotNullParameter(r2, "res");
        Object r3 = this.c.adapter().decode(r2.c());
        if ((r3 instanceof AndroidMessage) == true) goto L7;
        return null;
    L7:
        return (RES) r3;
    }
}
