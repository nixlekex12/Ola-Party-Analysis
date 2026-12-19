package com.duowan.hiyo.dress.innner.business.send.services;

import com.duowan.hiyo.dress.base.d;
import com.duowan.hiyo.dress.base.f;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class a implements d {

    @NotNull
    private final m a;

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
    }

    @Override // com.duowan.hiyo.dress.base.d
    public void B0(long r8, boolean r10, int r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r12, "actId");
        ((b) ServiceManagerProxy.getService(b.class)).B0(r8, r10, r11, r12);
    }

    @Override // com.duowan.hiyo.dress.base.d
    public void C1(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        ((b) ServiceManagerProxy.getService(b.class)).C1(r2);
    }

    @Override // com.duowan.hiyo.dress.base.d
    public void E1() {
        ((b) ServiceManagerProxy.getService(b.class)).E1();
    }

    @Override // com.duowan.hiyo.dress.base.d
    public void hG() {
        ((b) ServiceManagerProxy.getService(b.class)).E1();
    }
}
