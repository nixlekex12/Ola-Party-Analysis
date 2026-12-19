package com.yy.game.gamerecom.ui.v2;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.game.gamerecom.RecomGameController;
import com.yy.game.gamerecom.RecomSP;
import com.yy.game.gamerecom.ui.v2.viewholder.RecommendChannelViewHolder;
import com.yy.game.gamerecom.ui.v2.viewholder.RecommendGameViewHolder;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class n implements com.yy.framework.core.ui.dialog.frame.f, RecomGameController.b {

    @Nullable
    private final IGameDialogCallback a;

    @NotNull
    private final List<com.yy.game.gamerecom.bean.a> b;

    @NotNull
    private final com.yy.game.gamerecom.a c;

    @Nullable
    private final String d;

    @Nullable
    private com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.a> f;

    @Nullable
    private com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.a> g;
    private YYImageView h;
    private YYTextView i;

    @Nullable
    private YYRecyclerView j;

    @Nullable
    private YYSvgaImageView k;
    private Context l;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ n a;

        a(n r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            YYRecyclerView r6 = n.g(this.a);
            if (r6 == null) goto L5;
            Integer r7 = Integer.valueOf(r6.getChildAdapterPosition(r3));
        L7:
            if (r7 != null) goto L10;
        L12:
            r2.set(CommonExtensionsKt.d(5).intValue(), 0, 0, 0);
            return;
        L10:
            if (r7.intValue() != 0) goto L12;
            r2.set(0, 0, CommonExtensionsKt.d(5).intValue(), 0);
            return;
        L5:
            r7 = null;
            goto L7
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ n a;
        final /* synthetic */ YYSvgaImageView b;

        b(n r1, YYSvgaImageView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r5) {
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            Context r1 = n.f(this.a);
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

    /* JADX WARN: Multi-variable type inference failed */
    public n(@Nullable IGameDialogCallback r2, @NotNull List<? extends com.yy.game.gamerecom.bean.a> r3, @NotNull com.yy.game.gamerecom.a r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r3, "recommendGameList");
        Intrinsics.checkNotNullParameter(r4, "clickGameCallback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public static /* synthetic */ void b(Dialog r0, n r1, View r2) {
        l(r0, r1, r2);
    }

    public static /* synthetic */ void c(n r0, DialogInterface r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void d(Dialog r0, n r1, View r2) {
        k(r0, r1, r2);
    }

    public static /* synthetic */ void e(n r0) {
        n(r0);
    }

    public static final /* synthetic */ Context f(n r0) {
        return r0.l;
    }

    public static final /* synthetic */ YYRecyclerView g(n r0) {
        return r0.j;
    }

    private final void h(RecyclerView r7) {
        RecyclerView.Adapter r0 = r7.getAdapter();
        if (r0 == null) goto L5;
        int r1 = r0.getItemCount();
    L7:
        if (r1 <= 0) goto L15;
        RecyclerView.a0 r4 = r7.findViewHolderForAdapterPosition(0);
        if ((r4 instanceof com.yy.game.gamerecom.ui.v2.viewholder.a) == false) goto L11;
        com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.a> r5 = (com.yy.game.gamerecom.ui.v2.viewholder.a) r4;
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
        com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.a> r9 = (com.yy.game.gamerecom.ui.v2.viewholder.a) r8;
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

    private final void i(final Dialog r6) {
        Context r0 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "dialog.context");
        this.l = r0;
        Window r1 = r6.getWindow();
        if (r1 == null) goto L5;
        r1.setDimAmount(0.85f);
    L5:
        com.yy.game.databinding.a r2 = com.yy.game.databinding.a.c(r6.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(layoutInflater)");
        r6.setContentView(r2.b());
        j(this, r6);
        YYImageView r3 = this.h;
        YYTextView r4 = null;
        if (r3 != null) goto L8;
        Intrinsics.x("btnCloseDialog");
        r3 = null;
    L8:
        r3.setOnClickListener(new j(r6, this));
        YYTextView r5 = this.i;
        if (r5 != null) goto L11;
        Intrinsics.x("btnQuitGame");
    L12:
        r4.setOnClickListener(new k(r6, this));
        r6.setOnDismissListener(new l(this));
        t(r2.h);
        u(r2.c);
        s(r2.d);
        me.drakeet.multitype.f r7 = new me.drakeet.multitype.f();
        r7.w(com.yy.game.gamerecom.bean.c.class, RecommendGameViewHolder.n.a(this.c));
        r7.w(com.yy.game.gamerecom.bean.b.class, RecommendChannelViewHolder.i.a(this.c, this.d));
        r7.y(this.b);
        YYRecyclerView r8 = this.j;
        if (r8 == null) goto L16;
        r8.setLayoutManager(new LinearLayoutManager(r6.getContext(), 0, false));
    L16:
        YYRecyclerView r9 = this.j;
        if (r9 == null) goto L20;
        r9.setAdapter(r7);
    L20:
        YYRecyclerView r10 = this.j;
        if (r10 == null) goto L23;
        r10.addItemDecoration(new a(this));
    L23:
        YYRecyclerView r11 = this.j;
        if (r11 == null) goto L26;
        r11.postDelayed(new m(this), 300);
    L26:
        r();
        return;
    L11:
        r4 = r5;
        goto L12
    }

    private static final void j(n r2, Dialog r3) {
        View r0 = r3.findViewById(R.id.ivClose);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.ivClose)");
        r2.h = (YYImageView) r0;
        View r1 = r3.findViewById(R.id.tvQuit);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.tvQuit)");
        r2.i = (YYTextView) r1;
        r2.j = (YYRecyclerView) r3.findViewById(R.id.tvRecommendList);
        r2.k = (YYSvgaImageView) r3.findViewById(R.id.svgaFloat);
    }

    private static final void k(Dialog r0, n r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$this_with");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        com.yy.game.gamerecom.e.a.a();
        IGameDialogCallback r3 = r1.a;
        if (r3 == null) goto L6;
        r3.onCancel();
        return;
    }

    private static final void l(Dialog r0, n r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$this_with");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        com.yy.game.gamerecom.e.a.b();
        IGameDialogCallback r3 = r1.a;
        if (r3 == null) goto L6;
        r3.onOk();
        return;
    }

    private static final void m(n r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.q();
    }

    private static final void n(n r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        YYRecyclerView r0 = r1.j;
        if (r0 == null) goto L6;
        r1.h(r0);
        return;
    }

    private final com.yy.game.gamerecom.bean.b o() {
        List<com.yy.game.gamerecom.bean.a> r0 = this.b;
        if (r0 == null) goto L12;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        Object r2 = r1.next();
        if ((((com.yy.game.gamerecom.bean.a) r2) instanceof com.yy.game.gamerecom.bean.b) == false) goto L6;
    L11:
        com.yy.game.gamerecom.bean.a r3 = (com.yy.game.gamerecom.bean.a) r2;
    L14:
        if ((r3 instanceof com.yy.game.gamerecom.bean.b) == true) goto L16;
        return null;
    L16:
        return (com.yy.game.gamerecom.bean.b) r3;
    L10:
        r2 = null;
        goto L11
    L12:
        r3 = null;
        goto L14
    }

    private final int p() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L8;
        r2 r1 = ((q2) r0).a();
        if (r1 != null) goto L7;
        return 2;
    L7:
        return r1.i0;
    L8:
        return 2;
    }

    private final void q() {
        com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.a> r0 = this.f;
        if (r0 == null) goto L5;
        r0.t();
    L5:
        com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.a> r1 = this.g;
        if (r1 == null) goto L8;
        r1.t();
    L8:
        YYSvgaImageView r2 = this.k;
        if (r2 == null) goto L11;
        r2.I();
    L11:
        this.f = null;
        this.g = null;
    }

    private final void r() {
        Iterator<T> r0 = this.b.iterator();
    L3:
        com.yy.game.gamerecom.bean.b r2 = null;
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if ((((com.yy.game.gamerecom.bean.a) r1) instanceof com.yy.game.gamerecom.bean.b) == false) goto L3;
    L10:
        if ((r1 instanceof com.yy.game.gamerecom.bean.b) == false) goto L12;
        r2 = (com.yy.game.gamerecom.bean.b) r1;
    L12:
        if (r2 == null) goto L21;
        RecomSP r3 = RecomSP.a;
        int r4 = r3.a(r2.a()) + 1;
        if (r4 < p()) goto L16;
        com.yy.game.gamerecom.e.a.l(r2.a(), true);
    L16:
        r3.c(r2.a(), r4);
        return;
    L21:
        return;
    L8:
        r1 = null;
        goto L10
    }

    private final void s(YYSvgaImageView r5) {
        if (r5 == null) goto L13;
        com.yy.game.gamerecom.bean.b r0 = o();
        boolean r1 = false;
        if (r0 == null) goto L9;
        if (r0.g() != true) goto L9;
        r1 = true;
    L9:
        if (r1 == false) goto L11;
        DyResLoader r2 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.game.a.m;
        Intrinsics.checkNotNullExpressionValue(r3, "game_exit_recommend");
        r2.m(r5, r3, true);
        return;
    L11:
        DyResLoader r4 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r6 = com.yy.game.a.m;
        Intrinsics.checkNotNullExpressionValue(r6, "game_exit_recommend");
        r4.k(r5, r6, new b(this, r5));
        return;
    }

    private final void t(YYTextView r4) {
        if (r4 == null) goto L14;
        com.yy.game.gamerecom.bean.b r0 = o();
        boolean r1 = true;
        if (r0 != null) goto L6;
    L8:
        r1 = false;
    L9:
        if (r1 == false) goto L11;
        int r2 = R.string.title_game_exit_guide_new;
    L12:
        r4.setText(x0.k(r2));
        return;
    L11:
        r2 = R.string.title_game_exit_guide_old;
        goto L12
    L6:
        if (r0.g() != true) goto L8;
    }

    private final void u(YYImageView r4) {
        if (r4 == null) goto L14;
        com.yy.game.gamerecom.bean.b r0 = o();
        boolean r1 = true;
        if (r0 != null) goto L6;
    L8:
        r1 = false;
    L9:
        if (r1 == false) goto L11;
        int r2 = R.drawable.icon_game_exit_recommend_gift;
    L12:
        r4.setImageResource(r2);
        return;
    L11:
        r2 = R.drawable.icon_game_exit_recommend_game;
        goto L12
    L6:
        if (r0.g() != true) goto L8;
    }

    @Override // com.yy.game.gamerecom.RecomGameController.b
    public void a(@NotNull List<? extends com.yy.game.gamerecom.bean.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        YYRecyclerView r3 = this.j;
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
        i(r1);
        return;
    }
}
