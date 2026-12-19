package com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.weight.image.CircleImageView;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameMediaShareWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final com.yy.hiyo.game.framework.databinding.j a;

    @NotNull
    private final me.drakeet.multitype.f b;
    private final int c;

    @SourceDebugExtension
    public static final class a extends BaseItemBinder<com.yy.hiyo.share.base.a, c> {
        final /* synthetic */ GameMediaShareWindow b;
        final /* synthetic */ k c;

        a(GameMediaShareWindow r1, k r2) {
            this.b = r1;
            this.c = r2;
        }

        public static /* synthetic */ void q(k r0, com.yy.hiyo.share.base.a r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(k r0, com.yy.hiyo.share.base.a r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "$callback");
            Intrinsics.checkNotNullParameter(r1, "$item");
            r0.DE(r1.b());
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((c) r1, (com.yy.hiyo.share.base.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.share.base.a r2) {
            r((c) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull c r4, @NotNull final com.yy.hiyo.share.base.a r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            Intrinsics.checkNotNullParameter(r5, "item");
            CircleImageView r0 = r4.s().b;
            com.yy.hiyo.share.base.utils.b r1 = com.yy.hiyo.share.base.utils.b.a;
            r0.setImageResource(r1.a(r5.b()));
            r4.s().c.setText(x0.k(r1.b(r5.b())));
            View r6 = r4.itemView;
            final k r2 = this.c;
            r6.setOnClickListener(new g(r2, r5));
        }

        @NotNull
        protected c t(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Context r7 = r6.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            com.yy.hiyo.game.framework.databinding.e r8 = com.yy.hiyo.game.framework.databinding.e.c(r2, r6, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…eChannelBinding::inflate)");
            ViewGroup.LayoutParams r9 = r8.b.getLayoutParams();
            Intrinsics.f(r9, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams r10 = (LinearLayout.LayoutParams) r9;
            r10.setMarginStart(GameMediaShareWindow.Cc(this.b));
            r10.setMarginEnd(GameMediaShareWindow.Cc(this.b));
            return new c(this.b, r8);
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r7, e);
            LayoutInflater r11 = LayoutInflater.from(r7);
            Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
            r8 = com.yy.hiyo.game.framework.databinding.e.c(r11, r6, false);
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class b extends RecyclerView.l {
        final /* synthetic */ GameMediaShareWindow a;

        b(GameMediaShareWindow r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3);
            if (r6 != 0) goto L9;
            if (e0.i() == false) goto L7;
            r2.right = w0.d(5);
            goto L9
        L7:
            r2.left = w0.d(5);
        L9:
            if (r6 == (GameMediaShareWindow.Bc(this.a).getItemCount() - 1)) goto L11;
            return;
        L11:
            if (e0.i() == false) goto L13;
            r2.left = w0.d(5);
            return;
        L13:
            r2.right = w0.d(5);
        }
    }

    public final class c extends BaseItemBinder.ViewHolder<com.yy.hiyo.share.base.a> {

        @NotNull
        private final com.yy.hiyo.game.framework.databinding.e b;
        final /* synthetic */ GameMediaShareWindow c;

        public c(@NotNull GameMediaShareWindow r2, com.yy.hiyo.game.framework.databinding.e r3) {
            Intrinsics.checkNotNullParameter(r3, "itemBinding");
            this.c = r2;
            super(r3.b());
            this.b = r3;
        }

        @NotNull
        public final com.yy.hiyo.game.framework.databinding.e s() {
            return this.b;
        }
    }

    public GameMediaShareWindow(@NotNull Context r8, @NotNull final k r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "callback");
        super(r8, r9, "GameImageShareWindow");
        ViewGroup r2 = getBaseLayer();
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        boolean r1 = true;
        LayoutInflater r5 = LayoutInflater.from(r3);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L9
        if (r2 == null) goto L6;
        boolean r6 = true;
    L7:
        com.yy.hiyo.game.framework.databinding.j r0 = com.yy.hiyo.game.framework.databinding.j.c(r5, r2, r6);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(baseLayer…ageShareBinding::inflate)");
        this.a = r0;
        me.drakeet.multitype.f r4 = new me.drakeet.multitype.f();
        this.b = r4;
        this.c = ((a1.f().j() - w0.d(10)) - (w0.d(40) * 5)) / 10;
        r4.w(com.yy.hiyo.share.base.a.class, new a(this, r9));
        r0.d.setLayoutManager(new LinearLayoutManager(r8, 0, e0.i()));
        r0.d.addItemDecoration(new b(this));
        r0.d.setAdapter(r4);
        r0.b.setOnClickListener(new e(r9));
        r0.f.setOnClickListener(new f(r9));
        FontUtils.d(r0.f, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        initView();
        return;
    L6:
        r6 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r7 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        if (r2 != null) goto L14;
        r1 = false;
    L14:
        r0 = com.yy.hiyo.game.framework.databinding.j.c(r7, r2, r1);
        goto L15
    }

    private static final void Ac(k r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "$callback");
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        String r1 = null;
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.service.plugin.a r2 = r0.R2();
        if (r2 == null) goto L9;
        ChannelPluginData r3 = r2.yf();
        if (r3 == null) goto L9;
        String r6 = r3.getPluginId();
    L10:
        if (r6 != null) goto L12;
        r6 = "";
    L12:
        com.yy.hiyo.channel.base.service.j r7 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r7 == null) goto L15;
        r1 = r7.e();
    L15:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "photo_cover_click").p("game_id", r6).p("room_id", r1));
        r4.hy();
        return;
    L9:
        r6 = null;
        goto L10
    }

    public static final /* synthetic */ me.drakeet.multitype.f Bc(GameMediaShareWindow r0) {
        return r0.b;
    }

    public static final /* synthetic */ int Cc(GameMediaShareWindow r0) {
        return r0.c;
    }

    private final void initView() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        boolean r1 = true;
        if (r0 == null) goto L9;
        d1 r2 = r0.t3();
        if (r2 == null) goto L9;
        if (r2.S1() != true) goto L9;
    L10:
        if (r1 == false) goto L12;
        Jc();
        return;
    L12:
        Ec();
        return;
    L9:
        r1 = false;
        goto L10
    }

    public static /* synthetic */ void uc(k r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void wc(k r0, View r1) {
        xc(r0, r1);
    }

    private static final void xc(k r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.c();
    }

    public final void Ec() {
        ViewGroup.LayoutParams r0 = this.a.c.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        YYTextView r2 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvButton");
        com.yy.weight.extensions.k.E(r2);
        r1.A = 0.4265f;
        r1.O = 0.6944f;
        this.a.c.setLayoutParams(r1);
    }

    public final void Fc(@NotNull Bitmap r2) {
        Intrinsics.checkNotNullParameter(r2, "bitmap");
        this.a.c.setImageBitmap(r2);
    }

    public final void Ic(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "filePath");
        this.a.c.setImageURI(Uri.fromFile(new File(r3)));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    public final void Jc() {
        ViewGroup.LayoutParams r0 = this.a.c.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        r1.A = 0.3357f;
        r1.O = 0.5944f;
        YYTextView r2 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvButton");
        com.yy.weight.extensions.k.Y(r2);
        this.a.c.setLayoutParams(r1);
    }

    public final void Kc(@NotNull List<? extends com.yy.hiyo.share.base.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.b.y(r2);
        this.b.notifyDataSetChanged();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.a.g;
    }

    public final void hideLoading() {
        this.a.b().hideLoading();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.appbase.room.b
    public boolean s7() {
        return true;
    }

    public final void showLoading() {
        this.a.b().showLoading();
    }
}
