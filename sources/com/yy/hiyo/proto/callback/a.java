package com.yy.hiyo.proto.callback;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.joyy.hagorpc.r;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a<T> extends b<T> {
    public a() {
    }

    @Override // com.yy.hiyo.proto.callback.b
    public abstract void e(@Nullable T r1);

    @Override // com.yy.hiyo.proto.callback.g
    public boolean g0() {
        return true;
    }

    public abstract void j(@Nullable r r1);

    public abstract void k(@NonNull T r1, long r2, String r4);
}
