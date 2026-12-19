package com.yy.hiyo.bbs.bussiness.musicmaster;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.callback.q;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import com.yy.hiyo.bbs.bussiness.common.s;
import com.yy.hiyo.bbs.databinding.o3;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class MusicMasterWindow extends DefaultWindow {

    @NotNull
    private Context a;

    @Nullable
    private g0 b;

    @Nullable
    private a c;
    private View d;
    private SimpleTitleBar f;

    @NotNull
    private final o3 g;

    public MusicMasterWindow(@NotNull Context r3, @Nullable g0 r4, @Nullable String r5, @Nullable a r6) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        super(r3, r4, r5);
        this.a = r3;
        this.b = r4;
        this.c = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        o3 r9 = o3.c(r8);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(WindowMusicMasterBinding::inflate)");
        this.g = r9;
        initView();
        xc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = o3.c(r10);
        goto L7
    }

    private final void Ac() {
        SimpleTitleBar r0 = this.f;
        SimpleTitleBar r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mTitleBar");
        r0 = null;
    L5:
        r0.C3(R.drawable.icon_nav_back, new g(this));
        SimpleTitleBar r2 = this.f;
        if (r2 != null) goto L8;
        Intrinsics.x("mTitleBar");
        r2 = null;
    L8:
        r2.setLeftTitle(x0.k(R.string.title_music_master));
        SimpleTitleBar r3 = this.f;
        if (r3 != null) goto L11;
        Intrinsics.x("mTitleBar");
    L12:
        r1.D3(R.drawable.music_master_back, new h(this));
        return;
    L11:
        r1 = r3;
        goto L12
    }

    private static final void Bc(MusicMasterWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.c;
        if (r2 == null) goto L6;
        r2.onBack();
        return;
    }

    private static final void Cc(MusicMasterWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.c;
        if (r2 == null) goto L6;
        r2.N2();
        return;
    }

    private final void initView() {
        setBackgroundColor(x0.b(R.color.white));
        YYConstraintLayout r0 = this.g.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.d = r0;
        SimpleTitleBar r1 = this.g.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.musicMasterTitleBar");
        this.f = r1;
        Ac();
        ViewGroup r2 = getBaseLayer();
        View r3 = this.d;
        if (r3 != null) goto L5;
        Intrinsics.x("mRootView");
        r3 = null;
    L5:
        r2.addView(r3);
        this.g.c.setPostAttachType(13);
        this.g.c.setEnterPostDetailParam(14);
        CommonPostListView r4 = this.g.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.musicMasterList");
        CommonPostListView.G0(r4, 7, null, 2, null);
        this.g.c.setAutoActivityPause(true);
    }

    public static /* synthetic */ void uc(MusicMasterWindow r0, View r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void wc(MusicMasterWindow r0, View r1) {
        Cc(r0, r1);
    }

    private final void xc() {
    }

    public final void Ec(@NotNull List<? extends BasePostInfo> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.g.c.x1(new com.yy.hiyo.bbs.bussiness.common.a(r3, r4));
    }

    public final void Fc() {
        this.g.c.hide();
    }

    public final void Ic() {
        this.g.c.show();
    }

    public final void Jc(@NotNull List<? extends BasePostInfo> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.g.c.x1(new s(r3, r4));
    }

    @Nullable
    public final g0 getMCallback() {
        return this.b;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @Nullable
    public final a getMUiCallback() {
        return this.c;
    }

    public final void setMCallback(@Nullable g0 r1) {
        this.b = r1;
    }

    public final void setMContext(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void setMUiCallback(@Nullable a r1) {
        this.c = r1;
    }

    public final void setRefreshCallback(@NotNull q r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.g.c.setCallback(r2);
    }

    public final void showError() {
        this.g.c.showError();
    }

    public final void showLoading() {
        this.g.c.showLoading();
    }

    public final void showNoData() {
        this.g.c.v1();
    }
}
