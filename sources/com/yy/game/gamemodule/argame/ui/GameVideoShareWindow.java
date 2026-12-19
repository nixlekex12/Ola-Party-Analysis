package com.yy.game.gamemodule.argame.ui;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.game.databinding.j0;
import com.yy.game.gamemodule.argame.p;
import com.yy.hiyo.game.framework.bean.ShareParam;
import com.yy.hiyo.mvp.base.x;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.rclayout.RoundedRelativeLayout;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameVideoShareWindow extends DefaultWindow {

    @NotNull
    private final me.drakeet.multitype.f a;

    @NotNull
    private final x b;

    @NotNull
    private final j0 c;

    @NotNull
    private final Runnable d;

    public static final class a extends BaseItemBinder<com.yy.hiyo.share.base.a, BaseItemBinder.ViewHolder<com.yy.hiyo.share.base.a>> {
        final /* synthetic */ p b;

        a(p r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(p r0, com.yy.hiyo.share.base.a r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(p r3, com.yy.hiyo.share.base.a r4, View r5) {
            Intrinsics.checkNotNullParameter(r3, "$callback");
            Intrinsics.checkNotNullParameter(r4, "$item");
            r3.Sx(r4);
            com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20045485").p("function_id", "share_click");
            ShareParam r0 = r3.kA();
            String r1 = null;
            if (r0 == null) goto L5;
            String r2 = r0.getGameId();
        L6:
            com.yy.yylite.commonbase.hiido.a r7 = r6.p("gid", r2);
            ShareParam r8 = r3.kA();
            if (r8 == null) goto L9;
            r1 = Integer.valueOf(r8.getInnerMode()).toString();
        L9:
            i.O(r7.p("source", r1).p("share_click_source", "1").p("share_type", String.valueOf(r4.b())));
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((BaseItemBinder.ViewHolder) r1, (com.yy.hiyo.share.base.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return n(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.share.base.a r2) {
            r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NotNull
        protected BaseItemBinder.ViewHolder<com.yy.hiyo.share.base.a> n(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            return new BaseItemBinder.ViewHolder(r3.inflate(R.layout.item_share_platform, r4, false));
        }

        protected void r(@NotNull BaseItemBinder.ViewHolder<com.yy.hiyo.share.base.a> r4, @NotNull final com.yy.hiyo.share.base.a r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            Intrinsics.checkNotNullParameter(r5, "item");
            super.l(r4, r5);
            CircleImageView r0 = (CircleImageView) r4.itemView.findViewById(R.id.ivSharePlatform);
            if (r0 == null) goto L5;
            r0.setImageResource(com.yy.hiyo.share.base.utils.b.a.a(r5.b()));
        L5:
            View r6 = r4.itemView;
            final p r1 = this.b;
            r6.setOnClickListener(new f(r1, r5));
        }
    }

    public final class b extends RecyclerView.l {
        final /* synthetic */ GameVideoShareWindow a;

        public b(GameVideoShareWindow r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            if (r4.getChildAdapterPosition(r3) == 0) goto L6;
            r2.left = w0.d(20.0f);
            return;
        }
    }

    public GameVideoShareWindow(@NotNull Context r6, @NotNull final p r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "callback");
        super(r6, r7, "GameVideoShareWindow");
        this.a = new me.drakeet.multitype.f();
        this.b = x.c.a(this);
        LayoutInflater r3 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        j0 r8 = j0.c(r3, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(context, …deoShareBinding::inflate)");
        this.c = r8;
        this.a.w(com.yy.hiyo.share.base.a.class, new a(r7));
        getBaseLayer().addView(r8.b());
        r8.i.addItemDecoration(new b(this));
        r8.i.setAdapter(this.a);
        r8.m.setOnClickListener(new com.yy.game.gamemodule.argame.ui.a(r7));
        r8.d.setOnClickListener(new com.yy.game.gamemodule.argame.ui.b(r7));
        r8.c.setOnClickListener(new c(r7));
        r8.b.setOnClickListener(new d(r7));
        this.d = new e(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = j0.c(r9, null, false);
        goto L7
    }

    public static /* synthetic */ void Ac(p r0, View r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void Bc(p r0, View r1) {
        Fc(r0, r1);
    }

    private static final void Cc(p r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        com.yy.hiyo.share.base.a r3 = new com.yy.hiyo.share.base.a();
        r3.d(14);
        r1.Sx(r3);
    }

    private static final void Ec(p r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "$callback");
        r3.closeWindow(true);
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20045485").p("function_id", "back_click");
        ShareParam r0 = r3.kA();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getGameId();
    L6:
        com.yy.yylite.commonbase.hiido.a r6 = r5.p("gid", r2);
        ShareParam r7 = r3.kA();
        if (r7 == null) goto L9;
        r1 = Integer.valueOf(r7.getInnerMode()).toString();
    L9:
        i.O(r6.p("source", r1));
        return;
    L5:
        r2 = null;
        goto L6
    }

    private static final void Fc(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.p1();
    }

    private static final void Ic(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.Pi();
    }

    private static final void Kc(GameVideoShareWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c.b.setVisibility(8);
    }

    private final void Mc() {
        this.c.b.setVisibility(0);
        u.Y(this.d);
        g.P(this.c.b, R.drawable.video_play);
        u.X(this.d, 3000);
    }

    private final void Nc() {
        this.c.b.setVisibility(0);
        g.P(this.c.b, R.drawable.video_pause);
    }

    public static /* synthetic */ void uc(p r0, View r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void wc(p r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void xc(GameVideoShareWindow r0) {
        Kc(r0);
    }

    public final void Jc() {
        CommonStatusLayout r0 = this.c.j;
        if (r0 == null) goto L6;
        r0.hideAllStatus();
        return;
    }

    public final void Oc() {
        CommonStatusLayout r0 = this.c.j;
        if (r0 == null) goto L6;
        r0.showLoading();
        return;
    }

    public final void Sc(@Nullable String r2) {
        if (r2 == null) goto L5;
        g.Q(this.c.c, r2);
        return;
    }

    public final void Tc(boolean r1) {
        if (r1 == false) goto L4;
        Mc();
        return;
    L4:
        Nc();
    }

    public final void Uc(int r3) {
        this.c.g.b().setVisibility(0);
        this.c.g.c.setText(r3 + " %");
        this.c.g.b().setBackground(null);
    }

    public final void Vc(@NotNull List<com.yy.hiyo.share.base.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "shareChannels");
        this.a.y(r2);
        this.a.notifyDataSetChanged();
    }

    @NotNull
    public final j0 getBinding() {
        return this.c;
    }

    @NotNull
    public final x getLifeCycleOwner() {
        return this.b;
    }

    @NotNull
    public final YYRelativeLayout getPreveiwConitner() {
        RoundedRelativeLayout r0 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.previewContiner");
        return r0;
    }

    public final void hideLoading() {
        this.c.g.b().setVisibility(8);
    }
}
