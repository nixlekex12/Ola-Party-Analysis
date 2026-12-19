package com.yy.hiyo.channel.component.familygroup.familycall.serarch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.r0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends RecyclerView.Adapter<a> {

    @NotNull
    private final List<com.yy.hiyo.channel.component.familygroup.familycall.serarch.a> i;

    @Nullable
    private Function1<? super com.yy.hiyo.channel.component.familygroup.familycall.serarch.a, Unit> j;

    public static final class a extends RecyclerView.a0 {

        @NotNull
        private final r0 b;

        public a(@NotNull r0 r2) {
            Intrinsics.checkNotNullParameter(r2, "binding");
            super(r2.b());
            this.b = r2;
        }

        public final void s(@NotNull com.yy.hiyo.channel.component.familygroup.familycall.serarch.a r6) {
            Intrinsics.checkNotNullParameter(r6, "itemInfo");
            com.yy.base.imageloader.g.R(this.b.b, r6.a(), R.drawable.icon_default_photo);
            this.b.c.setText(x0.l(R.string.tips_channel_owner, new Object[]{r6.b()}));
            this.b.d.setText(x0.l(R.string.title_channel_id_pre, new Object[]{r6.d()}));
        }
    }

    public c() {
        this.i = new ArrayList();
    }

    public static /* synthetic */ void r(c r0, com.yy.hiyo.channel.component.familygroup.familycall.serarch.a r1, View r2) {
        t(r0, r1, r2);
    }

    private static final void t(c r0, com.yy.hiyo.channel.component.familygroup.familycall.serarch.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$itemInfo");
        Function1<? super com.yy.hiyo.channel.component.familygroup.familycall.serarch.a, Unit> r3 = r0.j;
        if (r3 == null) goto L6;
        r3.invoke(r1);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        s((a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    public void s(@NotNull a r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        final com.yy.hiyo.channel.component.familygroup.familycall.serarch.a r5 = this.i.get(r4);
        r3.itemView.setOnClickListener(new b(this, r5));
        r3.s(r5);
    }

    @NotNull
    public a u(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "parent");
        Context r0 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "parent.context");
        LayoutInflater r2 = LayoutInflater.from(r0);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        r0 r7 = r0.c(r2, r5, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(parent.co…elSearchBinding::inflate)");
        return new a(r7);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r0, e);
        LayoutInflater r1 = LayoutInflater.from(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");
        r7 = r0.c(r1, r5, false);
        goto L7
    }

    public final void v(@NotNull List<com.yy.hiyo.channel.component.familygroup.familycall.serarch.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataSource");
        this.i.clear();
        this.i.addAll(r2);
        notifyDataSetChanged();
    }

    public final void w(@Nullable Function1<? super com.yy.hiyo.channel.component.familygroup.familycall.serarch.a, Unit> r1) {
        this.j = r1;
    }
}
