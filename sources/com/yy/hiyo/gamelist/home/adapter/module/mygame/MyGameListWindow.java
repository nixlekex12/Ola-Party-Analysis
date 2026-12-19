package com.yy.hiyo.gamelist.home.adapter.module.mygame;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.a1;
import com.yy.base.utils.i;
import com.yy.framework.extension.DefaultBindingWindow;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.gamelist.databinding.e0;
import com.yy.hiyo.gamelist.databinding.r;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MyGameListWindow extends DefaultBindingWindow<e0> {

    @NotNull
    private final MyGameListController b;
    private double c;

    @NotNull
    private final f d;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.module.mygame.MyGameListWindow$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements n<LayoutInflater, ViewGroup, Boolean, e0> {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        AnonymousClass1() {
            super(3, e0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/yy/hiyo/gamelist/databinding/WindowMyGameListBinding;", 0);
        }

        @NotNull
        public final e0 invoke(@NotNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            return e0.c(r2, r3, r4);
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ e0 invoke(LayoutInflater r1, ViewGroup r2, Boolean r3) {
            return invoke(r1, r2, r3.booleanValue());
        }
    }

    public final class a extends RecyclerView.l {
        private final double a;
        private final float b;
        final /* synthetic */ MyGameListWindow c;

        public a(MyGameListWindow r5) {
            this.c = r5;
            this.a = ((double) (a1.f().j() / 4)) - MyGameListWindow.xc(r5);
            this.b = a1.f().j() * 0.027777778f;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r4, @NotNull View r5, @NotNull RecyclerView r6, @NotNull RecyclerView.x r7) {
            Intrinsics.checkNotNullParameter(r4, "outRect");
            Intrinsics.checkNotNullParameter(r5, "view");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Intrinsics.checkNotNullParameter(r7, "state");
            super.getItemOffsets(r4, r5, r6, r7);
            int r8 = (r6.getChildAdapterPosition(r5) + 1) % 4;
            r4.bottom = com.scwang.smartrefresh.layout.util.b.b(10.0f);
            if (r8 == 0) goto L13;
            if (r8 == 1) goto L11;
            if (r8 != 2) goto L7;
            double r9 = this.a;
            float r0 = this.b;
        L12:
            double r1 = r0 / 2;
        L14:
            int r10 = (int) (r9 - r1);
        L15:
            r4.left = r10;
            return;
        L7:
            if (r8 != 3) goto L17;
            r10 = (int) (this.b / 2);
            goto L15
        L17:
            return;
        L11:
            double r11 = ((double) 2) * this.a;
            r0 = this.b;
            r9 = r11 - ((double) r0);
            goto L12
        L13:
            float r12 = this.b;
            r9 = r12 + (r12 / 2);
            r1 = this.a;
            goto L14
        }
    }

    public final class b extends com.yy.appbase.ui.adapter.b<r, com.yy.hiyo.gamelist.base.service.mygame.b> {
        final /* synthetic */ MyGameListWindow c;

        public b(@NotNull MyGameListWindow r2, @NotNull LayoutInflater r3, @NotNull ViewGroup r4, n<? super LayoutInflater, ? super ViewGroup, ? super Boolean, r> r5) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "inflate");
            this.c = r2;
            super(r3, r4, r5);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.module.mygame.MyGameListWindow$initView$1, reason: invalid class name and case insensitive filesystem */
    public static final class C40291 extends BaseItemBinder<com.yy.hiyo.gamelist.base.service.mygame.b, b> {
        final /* synthetic */ MyGameListWindow b;

        C40291(MyGameListWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(MyGameListWindow r0, com.yy.hiyo.gamelist.base.service.mygame.b r1, View r2) {
            t(r0, r1, r2);
        }

        public static /* synthetic */ boolean r(MyGameListWindow r0, String r1, com.yy.hiyo.gamelist.base.service.mygame.b r2, View r3) {
            return u(r0, r1, r2, r3);
        }

        private static final void t(MyGameListWindow r0, com.yy.hiyo.gamelist.base.service.mygame.b r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            MyGameListController r3 = MyGameListWindow.wc(r0);
            String r4 = r1.a().gid;
            Intrinsics.checkNotNullExpressionValue(r4, "item.gameInfo.gid");
            r3.vO(r4);
        }

        private static final boolean u(MyGameListWindow r1, String r2, com.yy.hiyo.gamelist.base.service.mygame.b r3, View r4) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r3, "$item");
            if (r4 == null) goto L7;
            MyGameListController r5 = MyGameListWindow.wc(r1);
            Intrinsics.checkNotNullExpressionValue(r2, "iconUrl");
            String r6 = r3.a().gid;
            Intrinsics.checkNotNullExpressionValue(r6, "item.gameInfo.gid");
            r5.tO(r4, r2, r6);
            return true;
        L7:
            return true;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            s((b) r1, (com.yy.hiyo.gamelist.base.service.mygame.b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return v(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.gamelist.base.service.mygame.b r2) {
            s((b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return v(r1, r2);
        }

        protected void s(@NotNull b r5, @NotNull final com.yy.hiyo.gamelist.base.service.mygame.b r6) {
            Intrinsics.checkNotNullParameter(r5, "holder");
            Intrinsics.checkNotNullParameter(r6, "item");
            super.l(r5, r6);
            if (TextUtils.isEmpty(r6.a().getIconUrl()) == false) goto L5;
            final String r0 = r6.a().getImIconUrl();
        L6:
            g.R(r5.s().f, r0, i.e(r6.a().getGameBColor()));
            if (r6.b() == false) goto L9;
            YYImageView r1 = r5.s().d;
            Intrinsics.checkNotNullExpressionValue(r1, "holder.binding.ivFavourite");
            k.Y(r1);
        L10:
            r5.s().g.setText(r6.a().getGname());
            View r2 = r5.itemView;
            final MyGameListWindow r3 = this.b;
            r2.setOnClickListener(new com.yy.hiyo.gamelist.home.adapter.module.mygame.b(r3, r6));
            View r4 = r5.itemView;
            final MyGameListWindow r7 = this.b;
            r4.setOnLongClickListener(new c(r7, r0, r6));
            if (r6.a().isGoldMode() == false) goto L13;
            YYImageView r8 = r5.s().c;
            Intrinsics.checkNotNullExpressionValue(r8, "holder.binding.ivCoin");
            k.Y(r8);
        L14:
            MyGameListWindow r9 = this.b;
            GameDownloadingView r10 = r5.s().b;
            Intrinsics.checkNotNullExpressionValue(r10, "holder.binding.gameDownloadViewHolder");
            MyGameListWindow.Ac(r9, r10, r6);
            return;
        L13:
            YYImageView r11 = r5.s().c;
            Intrinsics.checkNotNullExpressionValue(r11, "holder.binding.ivCoin");
            k.E(r11);
            goto L14
        L9:
            YYImageView r12 = r5.s().d;
            Intrinsics.checkNotNullExpressionValue(r12, "holder.binding.ivFavourite");
            k.E(r12);
            goto L10
        L5:
            r0 = r6.a().getIconUrl();
            goto L6
        }

        @NotNull
        protected b v(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            b r0 = new b(this.b, r5, r6, MyGameListWindow$initView$1$onCreateViewHolder$holder$1.INSTANCE);
            r r7 = r0.s();
            MyGameListWindow r8 = this.b;
            r r9 = r7;
            ViewGroup.LayoutParams r1 = r9.b().getLayoutParams();
            r1.width = (int) MyGameListWindow.xc(r8);
            ViewGroup.LayoutParams r2 = r9.f.getLayoutParams();
            r2.height = (int) MyGameListWindow.xc(r8);
            ViewGroup.LayoutParams r10 = r9.b.getLayoutParams();
            r10.height = (int) MyGameListWindow.xc(r8);
            return r0;
        }
    }

    public MyGameListWindow(@NotNull Context r10, @NotNull MyGameListController r11) {
        Intrinsics.checkNotNullParameter(r10, "context");
        Intrinsics.checkNotNullParameter(r11, "controller");
        super(r10, r11, null, "MyGameListWindow", AnonymousClass1.INSTANCE, 4, null);
        this.b = r11;
        this.c = ((double) a1.f().j()) * 0.2083d;
        this.d = new f();
        initView();
    }

    public static final /* synthetic */ void Ac(MyGameListWindow r0, GameDownloadingView r1, com.yy.hiyo.gamelist.base.service.mygame.b r2) {
        r0.Cc(r1, r2);
    }

    private static final void Bc(MyGameListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.n();
    }

    private final void Cc(GameDownloadingView r1, com.yy.hiyo.gamelist.base.service.mygame.b r2) {
        r1.setGameInfo(r2.a());
        r1.setBorderRadius(6);
        r1.setDefaultProgressBarWidth(com.scwang.smartrefresh.layout.util.b.b(75.0f));
    }

    private final void initView() {
        this.d.w(com.yy.hiyo.gamelist.base.service.mygame.b.class, new C40291(this));
        getBinding().c.addItemDecoration(new a(this));
        getBinding().c.setLayoutManager(new GridLayoutManager(getContext(), 4));
        getBinding().c.setAdapter(this.d);
        getBinding().b.setOnClickListener(new com.yy.hiyo.gamelist.home.adapter.module.mygame.a(this));
    }

    public static /* synthetic */ void uc(MyGameListWindow r0, View r1) {
        Bc(r0, r1);
    }

    public static final /* synthetic */ MyGameListController wc(MyGameListWindow r0) {
        return r0.b;
    }

    public static final /* synthetic */ double xc(MyGameListWindow r2) {
        return r2.c;
    }

    public final void Ec(@NotNull List<com.yy.hiyo.gamelist.base.service.mygame.b> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.d.y(r2);
        this.d.notifyDataSetChanged();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return getBinding().b;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }
}
