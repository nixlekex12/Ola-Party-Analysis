package com.yy.hiyo.gamelist.home.adapter.item.base;

import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.callback.u;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements u {

    @Nullable
    private WeakReference<b> a;

    @Nullable
    private String b;

    public d() {
    }

    public final void a(@NotNull String r2, @NotNull WeakReference<b> r3) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "gameWrapper");
        this.a = r3;
        this.b = r2;
    }

    @Override // com.yy.hiyo.game.service.callback.u
    public void j2(@Nullable GameInfoSource r3, @Nullable List<GameInfo> r4) {
        String r0 = this.b;
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        WeakReference<b> r1 = this.a;
        if (r1 == null) goto L11;
        b r2 = r1.get();
        if (r2 == null) goto L12;
        r2.h(r0, r3, r4);
        return;
    L12:
        return;
    }
}
