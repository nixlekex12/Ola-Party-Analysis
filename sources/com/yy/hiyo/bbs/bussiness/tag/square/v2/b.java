package com.yy.hiyo.bbs.bussiness.tag.square.v2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.databinding.x;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b extends RecyclerView.Adapter<C1124b> {

    @NotNull
    private final Context i;

    @NotNull
    private final List<TagBean> j;

    @Nullable
    private a k;

    public interface a {
        void a(@NotNull TagBean r1);
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.square.v2.b$b, reason: collision with other inner class name */
    public static final class C1124b extends RecyclerView.a0 {

        @NotNull
        private final x b;

        public C1124b(@NotNull x r2) {
            Intrinsics.checkNotNullParameter(r2, "binding");
            super(r2.b());
            this.b = r2;
        }

        @NotNull
        public final x s() {
            return this.b;
        }
    }

    public b(@NotNull Context r2, @NotNull List<TagBean> r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mList");
        this.i = r2;
        this.j = r3;
    }

    public static /* synthetic */ void r(b r0, TagBean r1, View r2) {
        u(r0, r1, r2);
    }

    private final String s(long r2) {
        return s0.a.c(r2);
    }

    private static final void u(b r0, TagBean r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$bean");
        a r3 = r0.k;
        if (r3 == null) goto L6;
        r3.a(r1);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        t((C1124b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return v(r1, r2);
    }

    public void t(@NotNull C1124b r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "vh");
        final TagBean r7 = this.j.get(r6);
        YYTextView r0 = r5.s().c;
        Intrinsics.checkNotNullExpressionValue(r0, "vh.binding.postCountTv");
        k.H(r0);
        r5.s().f.setText(r7.getMText());
        com.yy.base.imageloader.g.R(r5.s().b, r7.getMImage(), R.drawable.tag_detail_default_bg);
        r5.s().c.setText(x0.l(R.string.tips_hot_tag_post_count, new Object[]{s(r7.getPostCount())}));
        r5.itemView.setOnClickListener(new com.yy.hiyo.bbs.bussiness.tag.square.v2.a(this, r7));
    }

    @NotNull
    public C1124b v(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "p0");
        Context r0 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "p0.context");
        LayoutInflater r2 = LayoutInflater.from(r0);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        x r7 = x.c(r2, r5, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(p0.contex…reHotTagBinding::inflate)");
        return new C1124b(r7);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r0, e);
        LayoutInflater r1 = LayoutInflater.from(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");
        r7 = x.c(r1, r5, false);
        goto L7
    }

    public final void w(@Nullable a r1) {
        this.k = r1;
    }
}
