package com.yy.hiyo.channel.component.setting.theme.ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.databinding.t;
import com.yy.hiyo.channel.theme.bean.BackgroundGoodsInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelThemeTabPage extends YYFrameLayout {

    @NotNull
    private final t a;

    @NotNull
    private final List<Object> b;

    @NotNull
    private final me.drakeet.multitype.f c;
    private List<BackgroundGoodsInfo> d;

    @Nullable
    private com.yy.hiyo.channel.component.setting.theme.callback.a f;
    private boolean g;

    @SourceDebugExtension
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
            int r6 = r4.getChildLayoutPosition(r3);
            float r7 = 3;
            int r8 = w0.d(r7);
            if (r6 != 0) goto L5;
        L7:
            int r9 = w0.d(10);
        L8:
            r2.set(r8, r9, w0.d(r7), w0.d(6));
            return;
        L5:
            if (r6 == 1) goto L7;
            r9 = 0;
            goto L8
        }
    }

    public static final class b extends BaseItemBinder<BackgroundGoodsInfo, f> {
        final /* synthetic */ ChannelThemeTabPage b;

        b(ChannelThemeTabPage r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected f q(@NotNull LayoutInflater r7, @NotNull ViewGroup r8) {
            Intrinsics.checkNotNullParameter(r7, "inflater");
            Intrinsics.checkNotNullParameter(r8, "parent");
            ChannelThemeTabPage r1 = this.b;
            com.yy.hiyo.channel.component.setting.theme.callback.a r2 = r1.getCallback();
            Intrinsics.e(r2);
            return new f(r1, r2, null, 4, null);
        }
    }

    public ChannelThemeTabPage(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        t r6 = t.c(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(LayoutInflater.from(context), this, true)");
        this.a = r6;
        ArrayList r1 = new ArrayList();
        this.b = r1;
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f(r1);
        this.c = r2;
        r6.b.setAnimation(null);
        StaggeredGridLayoutManager r3 = new StaggeredGridLayoutManager(2, 1);
        r6.b.addItemDecoration(new a());
        r6.b.setLayoutManager(r3);
        r6.b.setAdapter(r2);
        r2.w(BackgroundGoodsInfo.class, new b(this));
        r6.c.K(false);
        r6.c.T(new g(this));
        r6.d.setRequestCallback(new h(this));
        r6.d.setNoDataCallback(new i(this));
    }

    public ChannelThemeTabPage(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        t r6 = t.c(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(LayoutInflater.from(context), this, true)");
        this.a = r6;
        ArrayList r0 = new ArrayList();
        this.b = r0;
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f(r0);
        this.c = r1;
        r6.b.setAnimation(null);
        StaggeredGridLayoutManager r2 = new StaggeredGridLayoutManager(2, 1);
        r6.b.addItemDecoration(new a());
        r6.b.setLayoutManager(r2);
        r6.b.setAdapter(r1);
        r1.w(BackgroundGoodsInfo.class, new b(this));
        r6.c.K(false);
        r6.c.T(new g(this));
        r6.d.setRequestCallback(new h(this));
        r6.d.setNoDataCallback(new i(this));
    }

    public static /* synthetic */ void gc(ChannelThemeTabPage r0) {
        pc(r0);
    }

    public static /* synthetic */ void hc(ChannelThemeTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        lc(r0, r1);
    }

    private final void hideAllStatus() {
        this.a.d.hideAllStatus();
    }

    public static /* synthetic */ void jc(ChannelThemeTabPage r0, int r1) {
        mc(r0, r1);
    }

    private static final void lc(ChannelThemeTabPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        com.yy.hiyo.channel.component.setting.theme.callback.a r3 = r1.f;
        if (r3 == null) goto L6;
        r3.sl(r1.g);
        return;
    }

    private static final void mc(ChannelThemeTabPage r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.d.showLoading();
        com.yy.hiyo.channel.component.setting.theme.callback.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.sl(r0.g);
        return;
    }

    private static final void pc(ChannelThemeTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.a.c.p() == false) goto L6;
        r1.hideAllStatus();
        return;
    }

    @Nullable
    public final com.yy.hiyo.channel.component.setting.theme.callback.a getCallback() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCallback(@Nullable com.yy.hiyo.channel.component.setting.theme.callback.a r1) {
        this.f = r1;
    }

    public final void setData(@NotNull List<BackgroundGoodsInfo> r3) {
        Intrinsics.checkNotNullParameter(r3, "infos");
        this.a.c.z(true);
        this.d = r3;
        this.b.clear();
        this.b.addAll(r3);
        this.c.notifyDataSetChanged();
        if (r3.isEmpty() == false) goto L5;
        this.a.d.showError();
        return;
    L5:
        this.a.d.showContent();
    }

    public final void setMeTab(boolean r1) {
        this.g = r1;
    }

    public final void x3() {
    }

    public final void z() {
    }
}
