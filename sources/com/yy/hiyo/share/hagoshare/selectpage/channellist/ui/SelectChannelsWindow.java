package com.yy.hiyo.share.hagoshare.selectpage.channellist.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.architecture.ViewModelWindow;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.share.hagoshare.selectpage.channellist.viewmodel.SelectChannelsViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class SelectChannelsWindow extends ViewModelWindow {

    @NotNull
    private final List<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a> d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @NotNull
    private final com.yy.hiyo.share.databinding.j h;
    public Function0<Unit> i;
    public Function1<? super com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a, Unit> j;

    public SelectChannelsWindow(@NotNull Context r5, @NotNull g0 r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "uiCallBacks");
        super(PageMvpContext.k.b((FragmentActivity) r5, "SelectChannelWindow"), r6, "SelectChannelWindow");
        this.d = new ArrayList();
        LazyThreadSafetyMode r7 = LazyThreadSafetyMode.NONE;
        this.f = k.a(r7, new SelectChannelsWindow$adapter$2(this));
        this.g = k.a(r7, new SelectChannelsWindow$viewModel$2(this));
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.share.databinding.j r9 = com.yy.hiyo.share.databinding.j.c(r2, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(null, Win…ChannelsBinding::inflate)");
        this.h = r9;
        Jc();
        Nc();
        getViewModel().Ze();
        r9.c.setOnStatusClickListener(new a(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.share.databinding.j.c(r10, null, false);
        goto L7
    }

    public static /* synthetic */ void Ac(SelectChannelsWindow r0, com.yy.architecture.c r1) {
        Oc(r0, r1);
    }

    public static /* synthetic */ void Bc(SelectChannelsWindow r0, View r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void Cc(SelectChannelsWindow r0, View r1) {
        Fc(r0, r1);
    }

    public static /* synthetic */ void Ec(SelectChannelsWindow r0, com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a r1) {
        Mc(r0, r1);
    }

    private static final void Fc(SelectChannelsWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getViewModel().Ze();
    }

    public static final /* synthetic */ List Ic(SelectChannelsWindow r0) {
        return r0.d;
    }

    private final void Jc() {
        SimpleTitleBar r0 = this.h.d;
        r0.C3(R.drawable.icon_nav_back, new c(this));
        r0.setLeftTitle(x0.k(R.string.title_choose_channel));
        getBaseLayer().addView(this.h.b());
        getAdapter().w(com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a.class, com.yy.hiyo.share.hagoshare.selectpage.channellist.ui.viewholder.b.c.a(new d(this)));
        this.h.b.setAdapter(getAdapter());
    }

    private static final void Kc(SelectChannelsWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getOnBackClick().invoke();
    }

    private static final void Mc(SelectChannelsWindow r1, com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function1<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a, Unit> r3 = r1.getOnItemClick();
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.invoke(r2);
    }

    private final void Nc() {
        getViewModel().Ye().j(this, new b(this));
    }

    private static final void Oc(SelectChannelsWindow r1, com.yy.architecture.c r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if ((r2 instanceof com.yy.architecture.c.b) == false) goto L6;
        r1.h.c.showLoading();
        return;
    L6:
        if ((r2 instanceof com.yy.architecture.c.a) == false) goto L9;
        r1.h.c.showError();
        return;
    L9:
        if ((r2 instanceof com.yy.architecture.c.C0796c) == false) goto L17;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        if (com.yy.architecture.d.a(r2) == false) goto L13;
        r1.h.c.hideLoading();
        r1.d.clear();
        r1.d.addAll((Collection) ((com.yy.architecture.c.C0796c) r2).a());
        r1.getAdapter().notifyDataSetChanged();
        return;
    L13:
        r1.h.c.showNoDataCenter();
        return;
    }

    private final f getAdapter() {
        return (f) this.f.getValue();
    }

    private final SelectChannelsViewModel getViewModel() {
        return (SelectChannelsViewModel) this.g.getValue();
    }

    @NotNull
    public final Function0<Unit> getOnBackClick() {
        Function0<Unit> r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("onBackClick");
        return null;
    }

    @NotNull
    public final Function1<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a, Unit> getOnItemClick() {
        Function1 r0 = this.j;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("onItemClick");
        return null;
    }

    public final void setOnBackClick(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void setOnItemClick(@NotNull Function1<? super com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }
}
