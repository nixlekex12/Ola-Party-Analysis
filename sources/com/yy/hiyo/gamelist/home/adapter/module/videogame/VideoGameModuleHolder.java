package com.yy.hiyo.gamelist.home.adapter.module.videogame;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.videogame.e;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.weight.recyclerview.FocusTouchRecyclerView;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class VideoGameModuleHolder extends com.yy.hiyo.gamelist.home.adapter.module.base.a<VideoGameModuleData> implements com.yy.hiyo.gamelist.home.adapter.module.c {

    @NotNull
    private static final b o = null;

    @NotNull
    private final j j;
    private boolean k;

    @NotNull
    private final com.yy.appbase.util.j l;
    private int m;

    @NotNull
    private final Runnable n;

    public static final class a extends RecyclerView.q {
        final /* synthetic */ VideoGameModuleHolder a;

        a(VideoGameModuleHolder r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            VideoGameModuleHolder r4 = this.a;
            r4.itemView.removeCallbacks(VideoGameModuleHolder.V(r4));
            if (r3 == 0) goto L5;
            VideoGameModuleHolder.W(this.a).l(VideoGameModuleHolder.Y(this.a), 0);
            return;
        L5:
            if (VideoGameModuleHolder.Z(this.a) == false) goto L8;
            VideoGameModuleHolder.c0(this.a, false);
            return;
        L8:
            VideoGameModuleHolder.d0(this.a);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "video_module_slide_show"));
        }
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.hiyo.gamelist.home.adapter.item.videogame.a {
        final /* synthetic */ VideoGameModuleHolder a;
        final /* synthetic */ int b;

        c(VideoGameModuleHolder r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.item.videogame.a
        public void a() {
            VideoGameModuleHolder.T(this.a);
            int r3 = 0;
            if (this.b < (VideoGameModuleHolder.W(this.a).getItemCount() - 1)) goto L5;
            VideoGameModuleHolder.Y(this.a).scrollToPosition(0);
        L6:
            VideoGameModuleHolder r0 = this.a;
            if (r3 != 0) goto L10;
            VideoGameModuleHolder.d0(r0);
            return;
        L10:
            if (r3 != (VideoGameModuleHolder.W(r0).getItemCount() - 1)) goto L14;
            VideoGameModuleHolder.c0(this.a, true);
            VideoGameModuleHolder.U(this.a, r3);
            return;
        L14:
            return;
        L5:
            VideoGameModuleHolder.b0(this.a).setTargetPosition(this.b + 2);
            VideoGameModuleHolder.X(this.a).startSmoothScroll(VideoGameModuleHolder.b0(this.a));
            r3 = this.b + 1;
            goto L6
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.item.videogame.a
        public void seekTo(long r2) {
            VideoGameModuleHolder.a0(this.a).c(r2);
        }
    }

    static {
        o = new b(null);
    }

    public VideoGameModuleHolder(@NotNull ModuleContainer r4) {
        Intrinsics.checkNotNullParameter(r4, "itemLayout");
        super(r4);
        this.j = k.b(VideoGameModuleHolder$mVideoPlayerHandler$2.INSTANCE);
        Context r5 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "itemLayout.context");
        this.l = new com.yy.appbase.util.j(r5);
        this.m = -1;
        int r6 = CommonExtensionsKt.d(15).intValue();
        int r0 = CommonExtensionsKt.d(10).intValue();
        P().addItemDecoration(new com.yy.hiyo.gamelist.home.adapter.decoration.b(r6, r0));
        P().addOnScrollListener(new a(this));
        new com.yy.hiyo.gamelist.home.ui.j().a(P());
        this.n = new com.yy.hiyo.gamelist.home.adapter.module.videogame.a(this);
    }

    public static /* synthetic */ void S(VideoGameModuleHolder r0) {
        f0(r0);
    }

    public static final /* synthetic */ void T(VideoGameModuleHolder r0) {
        r0.g0();
    }

    public static final /* synthetic */ void U(VideoGameModuleHolder r0, int r1) {
        r0.h0(r1);
    }

    public static final /* synthetic */ Runnable V(VideoGameModuleHolder r0) {
        return r0.n;
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.adapter.b W(VideoGameModuleHolder r0) {
        return r0.N();
    }

    public static final /* synthetic */ LinearLayoutManager X(VideoGameModuleHolder r0) {
        return r0.O();
    }

    public static final /* synthetic */ FocusTouchRecyclerView Y(VideoGameModuleHolder r0) {
        return r0.P();
    }

    public static final /* synthetic */ boolean Z(VideoGameModuleHolder r0) {
        return r0.k;
    }

    public static final /* synthetic */ e a0(VideoGameModuleHolder r0) {
        return r0.i0();
    }

    public static final /* synthetic */ com.yy.appbase.util.j b0(VideoGameModuleHolder r0) {
        return r0.l;
    }

    public static final /* synthetic */ void c0(VideoGameModuleHolder r0, boolean r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void d0(VideoGameModuleHolder r0) {
        r0.l0();
    }

    private final void e0() {
        Rect r0 = new Rect();
        boolean r2 = true;
        if (this.itemView.getGlobalVisibleRect(r0) == true) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        int r3 = O().findFirstCompletelyVisibleItemPosition();
        int r4 = O().findLastCompletelyVisibleItemPosition();
        int r5 = this.m;
        if (r3 > r5) goto L14;
        if (r5 > r4) goto L14;
    L15:
        if (r2 == false) goto L17;
        r3 = r5;
    L17:
        h0(r3);
        return;
    L14:
        r2 = false;
        goto L15
    L5:
        if (r0.height() < ((this.itemView.getMeasuredHeight() * 1) / 3)) goto L7;
        r1 = true;
        goto L8
    }

    private static final void f0(VideoGameModuleHolder r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.e0();
    }

    private final void g0() {
        this.itemView.removeCallbacks(this.n);
        i0().a();
    }

    private final void h0(int r5) {
        RecyclerView.a0 r0 = P().findViewHolderForAdapterPosition(r5);
        if ((r0 instanceof com.yy.hiyo.gamelist.home.adapter.item.videogame.b) == false) goto L6;
        k0();
        this.m = r5;
        ((com.yy.hiyo.gamelist.home.adapter.item.videogame.b) r0).R(i0(), 0, new c(this, r5));
        return;
    }

    private final e i0() {
        return (e) this.j.getValue();
    }

    private final void k0() {
        int r0 = O().getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L10;
        View r2 = O().getChildAt(r1);
        if (r2 == null) goto L9;
        RecyclerView.a0 r3 = P().getChildViewHolder(r2);
        if ((r3 instanceof com.yy.hiyo.gamelist.home.adapter.item.videogame.b) == false) goto L9;
        ((com.yy.hiyo.gamelist.home.adapter.item.videogame.b) r3).Q();
    L9:
        r1 = r1 + 1;
        goto L3
    }

    private final void l0() {
        this.itemView.removeCallbacks(this.n);
        this.itemView.postDelayed(this.n, 100);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        j0((VideoGameModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.base.a, com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        l0();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.base.a, com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r3) {
        super.G(r3);
        N().l(P(), r3);
        if (r3 != 0) goto L5;
        return;
    L5:
        g0();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void L(AModuleData r1) {
        j0((VideoGameModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.base.a
    @NotNull
    public String R() {
        return "VideoGameModuleHolder";
    }

    protected void j0(@NotNull VideoGameModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.L(r2);
        N().setData(r2.itemList);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.c
    public void l(@NotNull RecyclerView r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "recyclerView");
        Rect r4 = new Rect();
        boolean r5 = false;
        if (this.itemView.getGlobalVisibleRect(r4) == true) goto L5;
    L7:
        if (r5 == true) goto L10;
        g0();
        return;
    L10:
        return;
    L5:
        if (r4.height() < ((P().getMeasuredHeight() * 2) / 4)) goto L7;
        r5 = true;
        goto L7
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void onViewAttach() {
        super.onViewAttach();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void onViewDetach() {
        super.onViewDetach();
        g0();
    }
}
