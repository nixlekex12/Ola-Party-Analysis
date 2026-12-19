package com.yy.hiyo.emotion.base.hotemoji;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.weight.DotProgressBar;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class HotEmojiTab extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.emotion.base.databinding.d a;

    @NotNull
    private f b;

    @Nullable
    private c c;

    public static final class a extends BaseItemBinder<com.yy.hiyo.emotion.base.hotemoji.a, e> {
        final /* synthetic */ HotEmojiTab b;

        a(HotEmojiTab r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(HotEmojiTab r0, com.yy.hiyo.emotion.base.hotemoji.a r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(HotEmojiTab r0, com.yy.hiyo.emotion.base.hotemoji.a r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            c r3 = HotEmojiTab.gc(r0);
            if (r3 == null) goto L6;
            r3.q(r1);
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((e) r1, (com.yy.hiyo.emotion.base.hotemoji.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.emotion.base.hotemoji.a r2) {
            r((e) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull e r3, @NotNull final com.yy.hiyo.emotion.base.hotemoji.a r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final HotEmojiTab r0 = this.b;
            r3.v(new b(r0, r4));
        }

        @NotNull
        protected e t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_item_custom_emoji);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…layout_item_custom_emoji)");
            return new e(r5);
        }
    }

    public HotEmojiTab(@Nullable Context r4) {
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.emotion.base.databinding.d r6 = com.yy.hiyo.emotion.base.databinding.d.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…mojiPageBinding::inflate)");
        this.a = r6;
        this.b = new f();
        hc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.emotion.base.databinding.d.b(r7, this);
        goto L7
    }

    public HotEmojiTab(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.emotion.base.databinding.d r7 = com.yy.hiyo.emotion.base.databinding.d.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…mojiPageBinding::inflate)");
        this.a = r7;
        this.b = new f();
        hc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.emotion.base.databinding.d.b(r8, this);
        goto L7
    }

    public HotEmojiTab(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.emotion.base.databinding.d r7 = com.yy.hiyo.emotion.base.databinding.d.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…mojiPageBinding::inflate)");
        this.a = r7;
        this.b = new f();
        hc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.emotion.base.databinding.d.b(r8, this);
        goto L7
    }

    public static final /* synthetic */ c gc(HotEmojiTab r0) {
        return r0.c;
    }

    private final void hc() {
        this.b.w(com.yy.hiyo.emotion.base.hotemoji.a.class, new a(this));
        GridLayoutManager r0 = new GridLayoutManager(getContext(), 4);
        this.a.b.setAdapter(this.b);
        this.a.b.setLayoutManager(r0);
        jc();
    }

    private final void mc(boolean r3) {
        DotProgressBar r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mEmojiLoadingView");
        if (r3 == false) goto L8;
        if (r0.getVisibility() == 0) goto L11;
        r0.setVisibility(0);
        return;
    L11:
        return;
    L8:
        if (r0.getVisibility() == 8) goto L13;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc() {
        com.yy.hiyo.emotion.base.d r0 = com.yy.hiyo.emotion.base.d.a;
        mc(r0.j().isEmpty());
        this.b.y(r0.j());
        this.b.notifyDataSetChanged();
    }

    public final void lc(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "uiCallback");
        this.c = r2;
    }
}
