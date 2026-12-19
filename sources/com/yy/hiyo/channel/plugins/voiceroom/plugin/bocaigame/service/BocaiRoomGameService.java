package com.yy.hiyo.channel.plugins.voiceroom.plugin.bocaigame.service;

import com.yy.hiyo.channel.service.bocaigame.a;
import com.yy.hiyo.channel.service.bocaigame.b;
import com.yy.hiyo.game.base.GameAvatorLocationBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class BocaiRoomGameService extends b {

    @NotNull
    private final j d;

    @NotNull
    private final List<GameAvatorLocationBean> f;

    public BocaiRoomGameService(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = k.b(BocaiRoomGameService$mData$2.INSTANCE);
        this.f = new ArrayList();
    }

    private final a bi() {
        return (a) this.d.getValue();
    }

    @Override // com.yy.hiyo.channel.service.bocaigame.b
    @NotNull
    public a Nh() {
        return bi();
    }

    @Override // com.yy.hiyo.channel.service.bocaigame.b
    public void Th(@Nullable List<? extends GameAvatorLocationBean> r2) {
        this.f.clear();
        if (r2 == null) goto L6;
        this.f.addAll(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.service.bocaigame.b
    public boolean Wh() {
        if (bi().a() != 2) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.service.bocaigame.b
    public boolean Zh(long r8) {
        if (Wh() == false) goto L23;
        Iterator<T> r0 = this.f.iterator();
    L6:
        if (r0.hasNext() == false) goto L13;
        Object r2 = r0.next();
        if (((GameAvatorLocationBean) r2).getUid() != r8) goto L10;
        boolean r4 = true;
    L11:
        if (r4 == false) goto L6;
    L15:
        if (((GameAvatorLocationBean) r2) == null) goto L24;
        return true;
    L24:
        return false;
    L10:
        r4 = false;
        goto L11
    L13:
        r2 = null;
        goto L15
    L23:
        return false;
    }

    @Override // com.yy.hiyo.channel.service.bocaigame.b
    public void clear() {
        this.f.clear();
        bi().b(0);
    }
}
