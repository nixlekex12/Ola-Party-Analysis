package com.yy.hiyo.gamelist.home.inflater.core;

import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbsModuleDataInflater implements a {

    @Nullable
    private AModuleData a;
    private volatile boolean b;

    public AbsModuleDataInflater() {
    }

    public static final /* synthetic */ AModuleData g(AbsModuleDataInflater r0) {
        return r0.a;
    }

    private final void h(AModuleData r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.inflater.core.a
    public void b() {
        this.b = false;
    }

    @Override // com.yy.hiyo.gamelist.home.inflater.core.a
    public void c(@NotNull AModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, "moduleData");
        h(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.inflater.core.a
    public void d() {
        this.a = null;
    }

    @Override // com.yy.hiyo.gamelist.home.inflater.core.a
    public void e() {
        this.b = true;
    }

    @Override // com.yy.hiyo.gamelist.home.inflater.core.a
    public void f(@NotNull AModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, "moduleData");
        h(r2);
    }

    protected final boolean i() {
        return this.b;
    }

    protected final void j(@NotNull final List<? extends AItemData> r2) {
        Intrinsics.checkNotNullParameter(r2, "itemList");
        k.w(this, new AbsModuleDataInflater$notifyModuleDataUpdate$1(this, r2));
    }
}
