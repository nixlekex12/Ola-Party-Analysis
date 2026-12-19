package com.yy.hiyo.channel.component.seat.holder;

import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b<T extends SeatItem, H extends h<T>> extends BaseItemBinder<T, H> {
    public b() {
    }

    @Override // me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ long b(Object r3) {
        return q((SeatItem) r3);
    }

    protected long q(@NotNull T r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        return r3.index;
    }
}
