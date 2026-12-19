package com.yy.hiyo.gamelist.home.adapter.module.base;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.adapter.module.b;
import com.yy.hiyo.gamelist.home.adapter.module.d;
import com.yy.hiyo.gamelist.home.adapter.module.e;
import com.yy.hiyo.gamelist.statistics.g;
import com.yy.weight.recyclerview.FocusTouchRecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a<T extends AModuleData> extends b<T> implements e {

    @NotNull
    private final FocusTouchRecyclerView g;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.b h;

    @NotNull
    private final LinearLayoutManager i;

    public a(@NotNull ModuleContainer r6) {
        Intrinsics.checkNotNullParameter(r6, "itemLayout");
        super(r6);
        FocusTouchRecyclerView r0 = new FocusTouchRecyclerView(r6.getContext(), R());
        this.g = r0;
        com.yy.hiyo.gamelist.home.adapter.b r1 = new com.yy.hiyo.gamelist.home.adapter.b(r0);
        this.h = r1;
        LinearLayoutManager r2 = new LinearLayoutManager(r6.getContext(), 0, false);
        this.i = r2;
        r0.setNestedScrollingEnabled(false);
        r6.setModuleContentView(r0);
        r0.setAdapter(r1);
        r0.setLayoutManager(r2);
        r0.addOnScrollListener(new com.yy.hiyo.gamelist.statistics.a(true));
        r0.addOnScrollListener(new g(r0));
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        this.h.e(this.g);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r3) {
        super.G(r3);
        this.h.l(this.g, r3);
    }

    @NotNull
    protected final com.yy.hiyo.gamelist.home.adapter.b N() {
        return this.h;
    }

    @NotNull
    protected final LinearLayoutManager O() {
        return this.i;
    }

    @NotNull
    protected final FocusTouchRecyclerView P() {
        return this.g;
    }

    @NotNull
    public FocusTouchRecyclerView Q() {
        return this.g;
    }

    @NotNull
    public abstract String R();

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public /* synthetic */ boolean b1(int r1) {
        return d.a(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public /* bridge */ /* synthetic */ RecyclerView getRecyclerView() {
        return Q();
    }
}
