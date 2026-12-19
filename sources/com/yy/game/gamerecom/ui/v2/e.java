package com.yy.game.gamerecom.ui.v2;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.game.gamerecom.RecomGameController;
import com.yy.game.gamerecom.ui.v2.viewholder.RecommendGameViewHolder;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class e implements com.yy.framework.core.ui.dialog.frame.f, RecomGameController.b {

    @Nullable
    private final IGameDialogCallback a;

    @NotNull
    private final List<com.yy.game.gamerecom.bean.c> b;

    @NotNull
    private final com.yy.game.gamerecom.a c;

    @Nullable
    private final String d;

    @Nullable
    private com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.c> f;

    @Nullable
    private com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.c> g;

    @Nullable
    private YYSvgaImageView h;
    private Context i;

    @Nullable
    private RecyclerView j;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ RecyclerView a;

        a(RecyclerView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            if (this.a.getChildAdapterPosition(r3) != 0) goto L5;
            r2.set(0, 0, CommonExtensionsKt.d(5).intValue(), 0);
            return;
        L5:
            r2.set(CommonExtensionsKt.d(5).intValue(), 0, 0, 0);
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ e a;
        final /* synthetic */ YYSvgaImageView b;

        b(e r1, YYSvgaImageView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r5) {
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            Context r1 = e.f(this.a);
            if (r1 != null) goto L5;
            Intrinsics.x("mContext");
            r1 = null;
        L5:
            Bitmap r2 = com.yy.base.memoryrecycle.b.l(r1.getResources(), R.drawable.icon_game_exit_recommend_game);
            if (r2 == null) goto L9;
            YYSvgaImageView r3 = this.b;
            r0.n(r2, "img_14");
            r3.x(r5, r0);
            r3.setLoops(-1);
            r3.setClearsAfterStop(false);
            r3.A();
            return;
        }
    }

    public e(@Nullable IGameDialogCallback r2, @NotNull List<com.yy.game.gamerecom.bean.c> r3, @NotNull com.yy.game.gamerecom.a r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r3, "recommendGameList");
        Intrinsics.checkNotNullParameter(r4, "clickGameCallback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public static /* synthetic */ void b(Dialog r0, e r1, View r2) {
        j(r0, r1, r2);
    }

    public static /* synthetic */ void c(e r0, RecyclerView r1) {
        l(r0, r1);
    }

    public static /* synthetic */ void d(e r0, DialogInterface r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void e(Dialog r0, e r1, View r2) {
        i(r0, r1, r2);
    }

    public static final /* synthetic */ Context f(e r0) {
        return r0.i;
    }

    private final void g(RecyclerView r7) {
        RecyclerView.Adapter r0 = r7.getAdapter();
        if (r0 == null) goto L5;
        int r1 = r0.getItemCount();
    L7:
        if (r1 <= 0) goto L15;
        RecyclerView.a0 r4 = r7.findViewHolderForAdapterPosition(0);
        if ((r4 instanceof com.yy.game.gamerecom.ui.v2.viewholder.a) == false) goto L11;
        com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.c> r5 = (com.yy.game.gamerecom.ui.v2.viewholder.a) r4;
    L12:
        this.f = r5;
        if (r5 == null) goto L15;
        com.yy.game.gamerecom.ui.v2.viewholder.a.v(r5, true, false, 2, null);
        goto L15
    L11:
        r5 = null;
    L15:
        if (r1 <= 1) goto L24;
        RecyclerView.a0 r8 = r7.findViewHolderForAdapterPosition(1);
        if ((r8 instanceof com.yy.game.gamerecom.ui.v2.viewholder.a) == false) goto L19;
        com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.c> r9 = (com.yy.game.gamerecom.ui.v2.viewholder.a) r8;
    L20:
        this.g = r9;
        if (r9 == null) goto L25;
        com.yy.game.gamerecom.ui.v2.viewholder.a.v(r9, false, true, 1, null);
        return;
    L25:
        return;
    L19:
        r9 = null;
        goto L20
    L24:
        return;
    L5:
        r1 = 0;
        goto L7
    }

    private final void h(final Dialog r5) {
        Context r0 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "dialog.context");
        this.i = r0;
        Window r1 = r5.getWindow();
        if (r1 == null) goto L5;
        r1.setDimAmount(0.85f);
    L5:
        r5.setContentView(m());
        r5.findViewById(R.id.ivClose).setOnClickListener(new com.yy.game.gamerecom.ui.v2.a(r5, this));
        r5.findViewById(R.id.tvQuit).setOnClickListener(new com.yy.game.gamerecom.ui.v2.b(r5, this));
        ((TextView) r5.findViewById(R.id.tvTitle)).setText(R.string.title_game_exit_guide_new);
        ((ImageView) r5.findViewById(R.id.ivTitleIcon)).setImageResource(R.drawable.icon_game_exit_recommend_gift);
        r5.setOnDismissListener(new c(this));
        o((YYSvgaImageView) r5.findViewById(R.id.svgaFloat));
        final RecyclerView r6 = (RecyclerView) r5.findViewById(R.id.tvRecommendList);
        this.j = r6;
        Intrinsics.e(r6);
        r6.setLayoutManager(new LinearLayoutManager(r6.getContext(), 0, false));
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f();
        r2.w(com.yy.game.gamerecom.bean.c.class, RecommendGameViewHolder.n.a(this.c));
        r2.y(this.b);
        r6.setAdapter(r2);
        r6.addItemDecoration(new a(r6));
        r6.postDelayed(new d(this, r6), 300);
    }

    private static final void i(Dialog r0, e r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$this_with");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        com.yy.game.gamerecom.e.a.a();
        IGameDialogCallback r3 = r1.a;
        if (r3 == null) goto L6;
        r3.onCancel();
        return;
    }

    private static final void j(Dialog r0, e r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$this_with");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        com.yy.game.gamerecom.e.a.b();
        IGameDialogCallback r3 = r1.a;
        if (r3 == null) goto L6;
        r3.onOk();
        return;
    }

    private static final void k(e r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.n();
    }

    private static final void l(e r1, RecyclerView r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$this_with");
        r1.g(r2);
    }

    private final int m() {
        return R.layout.dialog_game_exit_recommend;
    }

    private final void n() {
        com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.c> r0 = this.f;
        if (r0 == null) goto L5;
        r0.t();
    L5:
        com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.c> r1 = this.g;
        if (r1 == null) goto L8;
        r1.t();
    L8:
        YYSvgaImageView r2 = this.h;
        if (r2 == null) goto L11;
        r2.I();
    L11:
        this.f = null;
        this.g = null;
    }

    private final void o(YYSvgaImageView r4) {
        this.h = r4;
        if (r4 == null) goto L6;
        DyResLoader r0 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.game.a.m;
        Intrinsics.checkNotNullExpressionValue(r1, "game_exit_recommend");
        r0.k(r4, r1, new b(this, r4));
        return;
    }

    @Override // com.yy.game.gamerecom.RecomGameController.b
    public void a(@NotNull List<? extends com.yy.game.gamerecom.bean.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        RecyclerView r3 = this.j;
        if (r3 == null) goto L8;
        RecyclerView.Adapter r4 = r3.getAdapter();
        if (r4 == null) goto L9;
        r4.notifyDataSetChanged();
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.l0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r1) {
        if (r1 == null) goto L5;
        h(r1);
        return;
    }
}
