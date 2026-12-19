package com.yy.hiyo.proto;

import common.Result;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class o0 extends c<byte[]> {

    @NotNull
    public static final a d = null;

    @NotNull
    private final byte[] c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public o0(@NotNull byte[] r2, @Nullable com.yy.hiyo.proto.callback.a<byte[]> r3) {
        Intrinsics.checkNotNullParameter(r2, "mActualReq");
        super(r3);
        this.c = r2;
    }

    @Override // com.yy.hiyo.proto.c
    public /* bridge */ /* synthetic */ byte[] h(com.joyy.hagorpc.s r1) {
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
    public byte[] s(@NotNull com.joyy.hagorpc.s r2) {
        Intrinsics.checkNotNullParameter(r2, "res");
        return r2.c();
    }
}
