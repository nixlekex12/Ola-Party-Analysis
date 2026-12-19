package com.yy.hiyo.gamelist.home.adapter.module.linear;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class c extends f {

    @NotNull
    private final String s;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.b t;

    @Nullable
    private List<? extends AItemData> u;

    public static final class a extends h.b {
        final /* synthetic */ List<AItemData> a;
        final /* synthetic */ List<AItemData> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(List<? extends AItemData> r1, List<? extends AItemData> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.recyclerview.widget.h.b
        public boolean areContentsTheSame(int r2, int r3) {
            AItemData r4 = this.a.get(r2);
            List<AItemData> r0 = this.b;
            if (r0 == null) goto L5;
            AItemData r5 = r0.get(r3);
        L7:
            return Intrinsics.c(r4, r5);
        L5:
            r5 = null;
            goto L7
        }

        @Override // androidx.recyclerview.widget.h.b
        public boolean areItemsTheSame(int r2, int r3) {
            String r4 = this.a.get(r2).getPrimaryKey();
            List<AItemData> r0 = this.b;
            if (r0 == null) goto L7;
            AItemData r5 = r0.get(r3);
            if (r5 == null) goto L7;
            String r6 = r5.getPrimaryKey();
        L9:
            return Intrinsics.c(r4, r6);
        L7:
            r6 = null;
            goto L9
        }

        @Override // androidx.recyclerview.widget.h.b
        public int getNewListSize() {
            List<AItemData> r0 = this.b;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.size();
        }

        @Override // androidx.recyclerview.widget.h.b
        public int getOldListSize() {
            return this.a.size();
        }
    }

    public c(@NotNull ModuleContainer r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.s = "AnimatedLinearModuleViewHolder";
        RecyclerView.Adapter r3 = getRecyclerView().getAdapter();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.HomeListAdapter");
        this.t = (com.yy.hiyo.gamelist.home.adapter.b) r3;
    }

    public static /* synthetic */ void V(c r0) {
        W(r0);
    }

    private static final void W(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.X();
    }

    private final void X() {
        List<? super com.yy.hiyo.gamelist.base.bean.d> r0 = this.t.getData();
        Intrinsics.checkNotNullExpressionValue(r0, "adapter.data");
        List r1 = r.U0(r0);
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.collections.List<com.yy.hiyo.gamelist.home.adapter.item.AItemData>");
        List<? extends AItemData> r2 = this.u;
        h.e r3 = h.c(new a(r1, r2), true);
        Intrinsics.checkNotNullExpressionValue(r3, "oldData: List<AItemData>…       }\n        }, true)");
        this.t.C(r2);
        r3.c(this.t);
        getRecyclerView().scrollToPosition(0);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.f, com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        if (Intrinsics.c(this.t.getData(), this.u) == true) goto L6;
        X();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.f
    protected boolean P() {
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.f
    protected void T(@NotNull List<? extends AItemData> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.u = r2;
        if (Intrinsics.c(this.t.getData(), r2) == true) goto L6;
        this.itemView.post(new b(this));
        return;
    }
}
