package com.yy.hiyo.channel.plugins.innerpk.room.seat;

import android.content.Context;
import android.view.View;
import com.yy.hiyo.channel.component.seat.k;
import com.yy.hiyo.channel.plugins.audiopk.room.seat.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends l {

    @Nullable
    private k.a h;

    public c(@Nullable k.a r1) {
        super(r1);
        this.h = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.l
    protected void a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        c(new b(r2, this));
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.l
    protected boolean g(int r1) {
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.l, com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r2) {
        int r3 = com.yy.hiyo.channel.plugins.innerpk.util.a.a.a(r2);
        com.yy.hiyo.channel.plugins.audiopk.room.seat.k r0 = b();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.r3(r3);
    }
}
