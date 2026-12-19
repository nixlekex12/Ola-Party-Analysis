package com.yy.hiyo.wallet.activity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.proto.callback.k;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes9.dex */
abstract class g<T extends AndroidMessage<T, ?>> extends k<T> {
    private long g;

    g(String r1, long r2) {
        super(r1);
        this.g = r2;
    }

    @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
    public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
        v((AndroidMessage) r1);
    }

    @Override // com.yy.hiyo.proto.callback.k
    public void v(@Nullable T r5) {
        super.v(r5);
        if (r5 != null) goto L5;
        String r6 = "response is null";
    L9:
        u(r6, -1);
        return;
    L5:
        if (x(r5, this.g) == false) goto L7;
        y(r5);
        return;
    L7:
        r6 = "onResponse is invalid , local seq " + this.g + ", remote response " + r5;
        goto L9
    }

    protected abstract boolean x(@NonNull T r1, long r2);

    protected abstract void y(@Nonnull T r1);
}
