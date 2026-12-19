package com.yy.hiyo.im.session.ui.gamehistory;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.session.base.data.GameHistoryData;
import com.yy.hiyo.im.session.databinding.g1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a extends YYConstraintLayout {

    @NotNull
    private final g1 d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private final GameHistoryData h;

    @Nullable
    private g i;

    public a(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8);
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        LayoutInflater r4 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L5
        g1 r1 = g1.c(r4, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r1, "bindingInflate(this, Lay…sionPageBinding::inflate)");
        this.d = r1;
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f();
        this.f = r2;
        com.yy.base.event.kvo.helper.a r5 = new com.yy.base.event.kvo.helper.a(this);
        this.g = r5;
        GameHistoryData r6 = ((com.yy.hiyo.im.session.base.service.c) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.service.c.class)).Zi();
        this.h = r6;
        r1.c.setLayoutManager(new LinearLayoutManager(r8));
        r1.c.setAdapter(r2);
        r2.w(com.yy.hiyo.im.session.base.data.e.class, d.u.a());
        YYRecyclerView r7 = r1.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.recyclerView");
        this.i = new g(r7);
        r1.d.setLeftTitle(x0.k(R.string.tip_im_session_game_play_together));
        showLoading();
        r5.d(r6);
        ((com.yy.hiyo.im.session.base.service.c) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.service.c.class)).mh();
        e.a.d();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r9 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r1 = g1.c(r9, this, true);
        goto L7
    }

    private final void hideLoading() {
        this.d.b.hideLoading();
    }

    private final void hideNoData() {
        this.d.b.hideNoData();
    }

    private final void r3(String r3, int r4) {
        this.d.b.showNoData(r4, r3, null);
    }

    static /* synthetic */ void s3(a r0, String r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = null;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = R.drawable.default_no_data;
    L8:
        r0.r3(r1, r2);
    }

    private final void showLoading() {
        this.d.b.showLoading();
    }

    private final void t3() {
        hideLoading();
        if (this.h.getList().isEmpty() == false) goto L5;
        s3(this, null, 0, 3, null);
        return;
    L5:
        hideNoData();
        this.f.y(this.h.getList());
        this.f.notifyDataSetChanged();
        g r0 = this.i;
        if (r0 == null) goto L10;
        r0.b();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g r0 = this.i;
        if (r0 == null) goto L5;
        r0.c();
    L5:
        this.i = null;
    }

    @KvoMethodAnnotation(name = "kvo_play_together_list", sourceClass = GameHistoryData.class)
    public final void updateGamePlayTogetherList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        t3();
    }
}
