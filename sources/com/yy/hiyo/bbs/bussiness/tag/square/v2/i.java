package com.yy.hiyo.bbs.bussiness.tag.square.v2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.bbs.base.bean.h1;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import com.yy.hiyo.bbs.bussiness.tag.square.j1;
import com.yy.hiyo.bbs.bussiness.tag.square.l1;
import com.yy.hiyo.bbs.databinding.f2;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class i extends YYFrameLayout {

    @NotNull
    public static final b g = null;

    @NotNull
    private final Context a;

    @Nullable
    private j1 b;
    private boolean c;

    @Nullable
    private l1 d;

    @NotNull
    private final f2 f;

    public static final class a implements CommonPostListView.d {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.common.CommonPostListView.d
        public boolean a() {
            return i.gc(this.a);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new b(null);
    }

    public i(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "mContext");
        super(r5);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        f2 r7 = f2.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ListPageBinding::inflate)");
        this.f = r7;
        r7.b.setEnableRefresh(false);
        r7.b.setAutoActivityPause(false);
        r7.b.setOuterCallback(new a(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = f2.c(r8, this, true);
        goto L7
    }

    public static final /* synthetic */ boolean gc(i r0) {
        return r0.c;
    }

    public final void a9(boolean r2, @Nullable com.yy.appbase.common.c r3) {
        j1 r0 = this.b;
        if (r0 == null) goto L7;
        if (r0 == null) goto L8;
        r0.k(r2, r3);
        return;
    L8:
        return;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hc() {
        m.l("BbsSquareTopicPostListPage", "clearPage", new Object[0]);
        j1 r0 = this.b;
        if (r0 == null) goto L5;
        r0.e();
    L5:
        this.b = null;
        this.f.b.c1();
    }

    public final void jc(boolean r5) {
        m.l("BbsSquareTopicPostListPage", "hide", new Object[0]);
        if (r5 == false) goto L5;
        this.c = false;
    L5:
        this.f.b.hide();
    }

    public final void lc(@NotNull l1 r4) {
        Intrinsics.checkNotNullParameter(r4, "dataRepository");
        m.l("BbsSquareTopicPostListPage", "initPage", new Object[0]);
        j1 r0 = this.b;
        if (r0 == null) goto L6;
        if (r0 == null) goto L6;
        r0.e();
    L6:
        this.d = r4;
        CommonPostListView r1 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.postListView");
        this.b = new j1(r1, r4);
        this.f.b.setTopicId(r4.d().a());
        j1 r5 = this.b;
        if (r5 == null) goto L10;
        r5.m();
        return;
    }

    public final void mc(@Nullable n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r5) {
        CommonPostListView r0 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.postListView");
        CommonPostListView.i1(r0, r5, false, 2, null);
    }

    public final void pc(boolean r4) {
        m.l("BbsSquareTopicPostListPage", "show", new Object[0]);
        if (r4 == false) goto L5;
        this.c = true;
    L5:
        this.f.b.show();
        l1 r5 = this.d;
        if (r5 == null) goto L11;
        com.yy.hiyo.bbs.base.service.d r0 = (com.yy.hiyo.bbs.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.d.class);
        if (r0 == null) goto L12;
        r0.Oi(new h1(r5.d().a()));
        return;
    L12:
        return;
    }

    public final void shown() {
        m.l("BbsSquareTopicPostListPage", "shown", new Object[0]);
        j1 r0 = this.b;
        if (r0 == null) goto L6;
        r0.n();
        return;
    }
}
