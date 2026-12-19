package com.yy.hiyo.channel.component.familygroup.familycall;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.v0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends RecyclerView.Adapter<RecyclerView.a0> {

    @NotNull
    private static final a k = null;

    @NotNull
    private final List<l> i;

    @Nullable
    private Function1<? super l, Unit> j;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends RecyclerView.a0 {
        public b(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "contentView");
            super(r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.familygroup.familycall.c$c, reason: collision with other inner class name */
    public static final class C1283c extends RecyclerView.a0 {

        @NotNull
        private final v0 b;

        public C1283c(@NotNull v0 r2) {
            Intrinsics.checkNotNullParameter(r2, "binding");
            super(r2.b());
            this.b = r2;
        }

        public final void s(@NotNull l r6) {
            Intrinsics.checkNotNullParameter(r6, "itemData");
            com.yy.base.imageloader.g.R(this.b.c, r6.b(), R.drawable.icon_default_photo);
            this.b.d.setText(x0.l(R.string.tips_channel_owner, new Object[]{r6.c()}));
            this.b.f.setText(x0.l(R.string.title_channel_id_pre, new Object[]{r6.g()}));
            if (r6.a() == false) goto L5;
            RecycleImageView r7 = this.b.b;
            Intrinsics.checkNotNullExpressionValue(r7, "binding.actionView");
            com.yy.weight.extensions.k.J(r7);
            return;
        L5:
            RecycleImageView r0 = this.b.b;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.actionView");
            com.yy.weight.extensions.k.Y(r0);
            if (r6.d() == false) goto L10;
            RecycleImageView r8 = this.b.b;
            int r1 = R.drawable.icon_family_call_remove;
        L8:
            r8.setImageResource(r1);
            return;
        L10:
            if (r6.f() == false) goto L12;
            r8 = this.b.b;
            r1 = R.drawable.icon_family_call_item_selected;
            goto L8
        L12:
            r8 = this.b.b;
            r1 = R.drawable.icon_family_call_item_unselected;
            goto L8
        }

        @NotNull
        public final v0 t() {
            return this.b;
        }
    }

    static {
        k = new a(null);
    }

    public c() {
        this.i = new ArrayList();
    }

    public static /* synthetic */ void r(l r0, c r1, View r2) {
        t(r0, r1, r2);
    }

    private static final void t(l r10, c r11, View r12) {
        Intrinsics.checkNotNullParameter(r10, "$itemData");
        Intrinsics.checkNotNullParameter(r11, "this$0");
        l r13 = new l(r10.e(), r10.b(), r10.c(), r10.g(), r10.d(), true, false, 64, null);
        Function1<? super l, Unit> r14 = r11.j;
        if (r14 == null) goto L6;
        r14.invoke(r13);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        return kotlin.text.h.C(this.i.get(r2).e()) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.a0 r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        if (getItemViewType(r4) == 0) goto L5;
        return;
    L5:
        if ((r3 instanceof C1283c) == false) goto L9;
        final l r5 = this.i.get(r4);
        C1283c r6 = (C1283c) r3;
        r6.t().b.setOnClickListener(new com.yy.hiyo.channel.component.familygroup.familycall.b(r5, this));
        r6.s(r5);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "parent");
        if (r6 != 1) goto L5;
        View r7 = LayoutInflater.from(r5.getContext()).inflate(R.layout.item_family_call_empty_item, r5, false);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView");
        return new b(r7);
    L5:
        Context r8 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "parent.context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L8
        v0 r9 = v0.c(r2, r5, false);     // Catch: Exception -> L8
    L10:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(\n        …ng::inflate\n            )");
        return new C1283c(r9);
    L8:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = v0.c(r10, r5, false);
        goto L10
    }

    @NotNull
    public final List<l> s() {
        return this.i;
    }

    public final void u(@NotNull List<l> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataSource");
        this.i.clear();
        this.i.addAll(r2);
        notifyDataSetChanged();
    }

    public final void v(@Nullable Function1<? super l, Unit> r1) {
        this.j = r1;
    }
}
