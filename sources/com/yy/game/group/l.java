package com.yy.game.group;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.TeamMatchGameGroupThemeConfig;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.game.databinding.v;
import com.yy.game.group.model.GameGroupModel;
import com.yy.hiyo.game.base.bean.GameGroupEnterParams;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class l extends YYFrameLayout {
    private final boolean a;

    @NotNull
    private final List<Object> b;

    @NotNull
    private final me.drakeet.multitype.f c;

    @NotNull
    private final GameGroupEnterParams d;

    @NotNull
    private WeakReference<com.yy.hiyo.mvp.base.h> f;

    @Nullable
    private final GameGroupModel g;

    @NotNull
    private final b h;

    @NotNull
    private final v i;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            r2.top = CommonExtensionsKt.d(12).intValue();
            RecyclerView.a0 r6 = r4.findContainingViewHolder(r3);
            if (r6 == null) goto L5;
            int r7 = r6.getAdapterPosition();
        L6:
            RecyclerView.Adapter r8 = r4.getAdapter();
            if (r8 == null) goto L9;
            int r9 = r8.getItemCount();
        L11:
            if (r7 != (r9 - 1)) goto L14;
            r2.bottom = CommonExtensionsKt.d(30).intValue();
            return;
        L14:
            return;
        L9:
            r9 = 0;
            goto L11
        L5:
            r7 = -1;
            goto L6
        }
    }

    public final class b implements n<com.yy.appbase.page.a<List<? extends GroupInfo>>> {
        final /* synthetic */ l a;

        public b(l r1) {
            this.a = r1;
        }

        @Override // com.yy.game.group.n
        public /* bridge */ /* synthetic */ void a(com.yy.appbase.page.a<List<? extends GroupInfo>> r1) {
            k(r1);
        }

        @Override // com.yy.game.group.n
        public /* bridge */ /* synthetic */ void b(com.yy.appbase.page.a<List<? extends GroupInfo>> r1, boolean r2) {
            i(r1, r2);
        }

        @Override // com.yy.game.group.n
        public void c() {
            this.a.getBinding().c.r();
            this.a.getBinding().c.K(false);
        }

        @Override // com.yy.game.group.n
        public /* bridge */ /* synthetic */ void d(com.yy.appbase.page.a<List<? extends GroupInfo>> r1) {
            j(r1);
        }

        @Override // com.yy.game.group.n
        public void e() {
            this.a.getBinding().c.w();
        }

        @Override // com.yy.game.group.n
        public void f() {
            this.a.getBinding().c.r();
        }

        @Override // com.yy.game.group.n
        public void g(boolean r1) {
        }

        @Override // com.yy.game.group.n
        public void h() {
            ToastUtils.q(com.yy.base.g.b, "第一页就无数据", 1);
        }

        public void i(@NotNull com.yy.appbase.page.a<List<GroupInfo>> r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            List<GroupInfo> r4 = r2.a();
            if (r4 == null) goto L5;
            l r5 = this.a;
            l.jc(r5).clear();
            l.jc(r5).addAll(r4);
            l.hc(r5).notifyDataSetChanged();
        L5:
            this.a.getBinding().c.K(true);
        }

        public void j(@NotNull com.yy.appbase.page.a<List<GroupInfo>> r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            List<GroupInfo> r4 = r3.a();
            if (r4 == null) goto L5;
            l r0 = this.a;
            l.jc(r0).addAll(r4);
            l.hc(r0).notifyDataSetChanged();
        L5:
            this.a.getBinding().c.r();
        }

        public void k(@NotNull com.yy.appbase.page.a<List<GroupInfo>> r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            List<GroupInfo> r4 = r3.a();
            if (r4 == null) goto L5;
            l r0 = this.a;
            l.jc(r0).addAll(r4);
            l.hc(r0).notifyDataSetChanged();
        L5:
            this.a.getBinding().c.r();
            this.a.getBinding().c.K(false);
        }
    }

    public static final class c implements u<com.yy.appbase.page.a<List<? extends GroupInfo>>> {
        final /* synthetic */ l a;

        c(l r1) {
            this.a = r1;
        }

        public void a(@Nullable com.yy.appbase.page.a<List<GroupInfo>> r3) {
            if (r3 == null) goto L7;
            List<GroupInfo> r4 = r3.a();
            if (r4 == null) goto L8;
            l r0 = this.a;
            l.jc(r0).addAll(r4);
            l.hc(r0).notifyDataSetChanged();
            return;
        L8:
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(com.yy.appbase.page.a<List<? extends GroupInfo>> r1) {
            a(r1);
        }
    }

    public l(@NotNull GameGroupEnterParams r6, @Nullable com.yy.hiyo.mvp.base.h r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r6, "params");
        com.yy.appbase.unifyconfig.config.a r1 = null;
        if (r7 == null) goto L5;
        Context r2 = r7.getContext();
    L6:
        super(r2);
        this.a = r8;
        ArrayList r9 = new ArrayList();
        this.b = r9;
        this.c = new me.drakeet.multitype.f(r9);
        this.d = r6;
        this.f = new WeakReference(r7);
        if (r7 == null) goto L9;
        GameGroupModel r10 = (GameGroupModel) r7.getViewModel(GameGroupModel.class);
    L10:
        this.g = r10;
        this.h = new b(this);
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r3 = LayoutInflater.from(r11);     // Catch: Exception -> L13
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L13
        v r12 = v.c(r3, this, true);     // Catch: Exception -> L13
    L15:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(context, …GameListBinding::inflate)");
        this.i = r12;
        com.yy.appbase.unifyconfig.config.a r13 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_MATCH_ROOM_GAME_GROUP_THEME);
        if ((r13 instanceof TeamMatchGameGroupThemeConfig) == false) goto L18;
        r1 = r13;
    L18:
        YYFrameLayout r14 = r12.b();
        this.c.w(GroupInfo.class, h.k.a(r6, (TeamMatchGameGroupThemeConfig) r1, this.a));
        r12.b.setAdapter(this.c);
        r12.b.setLayoutManager(new LinearLayoutManager(r14.getContext()));
        r12.b.addItemDecoration(new a());
        r12.c.K(false);
        r12.c.L(false);
        if (this.a == false) goto L21;
        r12.c.R(new k(this));
    L21:
        lc();
        return;
    L13:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r15 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r12 = v.c(r15, this, true);
        goto L15
    L9:
        r10 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    public static /* synthetic */ void gc(l r0, com.scwang.smartrefresh.layout.api.i r1) {
        mc(r0, r1);
    }

    public static final /* synthetic */ me.drakeet.multitype.f hc(l r0) {
        return r0.c;
    }

    public static final /* synthetic */ List jc(l r0) {
        return r0.b;
    }

    private final void lc() {
        if (this.a == false) goto L7;
        GameGroupModel r0 = this.g;
        if (r0 == null) goto L18;
        r0.ff(this.d, true, this.h);
        return;
    L18:
        return;
    L7:
        com.yy.hiyo.mvp.base.h r1 = this.f.get();
        if (r1 == null) goto L20;
        GameGroupModel r2 = this.g;
        if (r2 == null) goto L14;
        t<com.yy.appbase.page.a<List<GroupInfo>>> r3 = r2.cf();
        if (r3 == null) goto L14;
        r3.j(r1.G2(), new c(this));
    L14:
        GameGroupModel r4 = this.g;
        if (r4 == null) goto L21;
        r4.df(this.d.getGameId());
        return;
    L21:
        return;
    }

    private static final void mc(l r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        GameGroupModel r4 = r2.g;
        if (r4 == null) goto L6;
        r4.ff(r2.d, false, r2.h);
        return;
    }

    @NotNull
    public final v getBinding() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
