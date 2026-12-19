package com.yy.hiyo.channel.component.teamup.quicktool;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.databinding.c4;
import com.yy.hiyo.channel.databinding.d4;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class QuickToolsView extends YYFrameLayout {

    @NotNull
    public static final c d = null;

    @NotNull
    private final d4 a;

    @NotNull
    private final me.drakeet.multitype.f b;

    @Nullable
    private d c;

    @SourceDebugExtension
    public static final class a extends BaseItemBinder<com.yy.hiyo.channel.component.teamup.quicktool.a, com.yy.hiyo.channel.component.teamup.quicktool.b> {
        final /* synthetic */ QuickToolsView b;

        a(QuickToolsView r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(com.yy.hiyo.channel.component.teamup.quicktool.b r0, QuickToolsView r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(com.yy.hiyo.channel.component.teamup.quicktool.b r0, QuickToolsView r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "$this_apply");
            Intrinsics.checkNotNullParameter(r1, "this$0");
            int r3 = r0.getData().b();
            if (r3 != 1) goto L5;
            d r4 = r1.getOnClickListener();
            if (r4 == null) goto L30;
            r4.a();
            return;
        L30:
            return;
        L5:
            if (r3 != 2) goto L7;
            d r5 = r1.getOnClickListener();
            if (r5 == null) goto L28;
            r5.d();
            return;
        L28:
            return;
        L7:
            if (r3 != 3) goto L9;
            d r6 = r1.getOnClickListener();
            if (r6 == null) goto L26;
            r6.b();
            return;
        L26:
            return;
        L9:
            if (r3 != 4) goto L31;
            d r7 = r1.getOnClickListener();
            if (r7 == null) goto L24;
            r7.c();
            return;
        L24:
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @NotNull
        protected com.yy.hiyo.channel.component.teamup.quicktool.b r(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Context r7 = r6.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            c4 r8 = c4.c(r2, r6, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
            final com.yy.hiyo.channel.component.teamup.quicktool.b r9 = new com.yy.hiyo.channel.component.teamup.quicktool.b(r8);
            final QuickToolsView r10 = this.b;
            r9.u(new com.yy.hiyo.channel.component.teamup.quicktool.c(r9, r10));
            return r9;
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r7, e);
            LayoutInflater r11 = LayoutInflater.from(r7);
            Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
            r8 = c4.c(r11, r6, false);
            goto L7
        }
    }

    public static final class b extends RecyclerView.l {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            r2.set(w0.d(10.0f), 0, 0, 0);
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface d {
        void a();

        void b();

        void c();

        void d();
    }

    static {
        d = new c(null);
    }

    @JvmOverloads
    public QuickToolsView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public QuickToolsView(@NotNull Context r4, @Nullable AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        d4 r9 = d4.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…oolsViewBinding::inflate)");
        this.a = r9;
        me.drakeet.multitype.f r10 = new me.drakeet.multitype.f();
        this.b = r10;
        r10.w(com.yy.hiyo.channel.component.teamup.quicktool.a.class, new a(this));
        r9.b.setLayoutManager(new LinearLayoutManager(r4, 0, false));
        r9.b.addItemDecoration(new b());
        r9.b.setAdapter(r10);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = d4.b(r11, this);
        goto L7
    }

    public /* synthetic */ QuickToolsView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Nullable
    public final d getOnClickListener() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull List<com.yy.hiyo.channel.component.teamup.quicktool.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.b.y(r2);
        this.b.notifyDataSetChanged();
    }

    public final void setOnClickListener(@Nullable d r1) {
        this.c = r1;
    }
}
