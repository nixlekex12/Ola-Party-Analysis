package com.yy.im.module.room.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.config.n7;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.im.databinding.g0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class l extends com.yy.framework.core.ui.l {

    @NotNull
    private final com.yy.im.module.room.widget.callback.a a;

    @Nullable
    private DefaultWindow b;

    @NotNull
    private final g0 c;

    @NotNull
    private me.drakeet.multitype.f d;
    private int f;

    @NotNull
    private com.yy.im.module.room.widget.callback.a g;

    public static final class a extends RecyclerView.l {
        private final int a;

        a() {
            this.a = w0.d(15.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            if (r4.getChildAdapterPosition(r3) == 0) goto L6;
            r2.set(0, this.a, 0, 0);
            return;
        }
    }

    public static final class b implements com.yy.im.module.room.widget.callback.a {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // com.yy.im.module.room.widget.callback.a
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.a.getListener().a(r2);
            this.a.V();
        }

        @Override // com.yy.im.module.room.widget.callback.a
        public void b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.a.getListener().b(r2);
        }
    }

    public l(@Nullable Context r4, @NotNull com.yy.im.module.room.widget.callback.a r5) {
        Intrinsics.checkNotNullParameter(r5, "listener");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        g0 r7 = g0.c(r1, this, false);     // Catch: Exception -> L5
    L7:
        this.c = r7;
        this.d = new me.drakeet.multitype.f();
        this.g = new b(this);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, -2);
        r8.addRule(12);
        setContent(r7.b(), r8);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        initView();
        showBlackMask(true);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = g0.c(r9, this, false);
        goto L7
    }

    public static /* synthetic */ void U(l r0, View r1) {
        W(r0, r1);
    }

    private static final void W(l r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Y();
    }

    private final void Y() {
        this.d.y(n7.b.a(this.f));
        this.d.notifyDataSetChanged();
        this.f++;
    }

    public final void V() {
        DefaultWindow r0 = this.b;
        if (r0 == null) goto L7;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(this, true);
    L7:
        this.b = null;
    }

    public final void X(@NotNull DefaultWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        this.b = r2;
        r2.getPanelLayer().xc(this, true);
        showBlackMask(true);
        Y();
    }

    @NotNull
    public final com.yy.im.module.room.widget.callback.a getListener() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void initView() {
        this.d.w(String.class, com.yy.im.module.room.widget.vh.b.g.a(this.g));
        this.c.d.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.c.d.addItemDecoration(new a());
        this.c.d.setAdapter(this.d);
        this.c.b.setOnClickListener(new k(this));
    }
}
