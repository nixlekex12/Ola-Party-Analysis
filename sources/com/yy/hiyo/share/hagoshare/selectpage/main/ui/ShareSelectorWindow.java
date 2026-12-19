package com.yy.hiyo.share.hagoshare.selectpage.main.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.architecture.ViewModelWindow;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.share.databinding.l;
import com.yy.hiyo.share.hagoshare.data.CardData;
import com.yy.hiyo.share.hagoshare.selectpage.main.viewmodel.SelectPageViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ShareSelectorWindow extends ViewModelWindow {
    private View d;

    @NotNull
    private final List<com.yy.hiyo.share.hagoshare.selectpage.main.data.a> f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;
    public h i;
    public CardData j;

    @NotNull
    private final l k;

    public ShareSelectorWindow(@NotNull Context r5, @NotNull g0 r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "callbacks");
        super(PageMvpContext.k.b((FragmentActivity) r5, "NativeShareSelectWindow"), r6, "ShareSelectorWindow");
        this.f = new ArrayList();
        LazyThreadSafetyMode r7 = LazyThreadSafetyMode.NONE;
        this.g = k.a(r7, new ShareSelectorWindow$adapter$2(this));
        this.h = k.a(r7, new ShareSelectorWindow$viewModel$2(this));
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        l r9 = l.c(r2, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(null, Win…SelectorBinding::inflate)");
        this.k = r9;
        Mc();
        getViewModel().df();
        getViewModel().bf();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = l.c(r10, null, false);
        goto L7
    }

    public static /* synthetic */ void Ac(ShareSelectorWindow r0, View r1) {
        Yc(r0, r1);
    }

    public static /* synthetic */ void Bc(ShareSelectorWindow r0, com.yy.hiyo.share.hagoshare.selectpage.main.data.a r1) {
        Tc(r0, r1);
    }

    public static /* synthetic */ void Cc(ShareSelectorWindow r0, Boolean r1) {
        Vc(r0, r1);
    }

    public static /* synthetic */ void Ec(ShareSelectorWindow r0, View r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void Fc(ShareSelectorWindow r0, View r1) {
        Oc(r0, r1);
    }

    public static /* synthetic */ void Ic(ShareSelectorWindow r0, View r1) {
        Sc(r0, r1);
    }

    public static /* synthetic */ void Jc(ShareSelectorWindow r0, List r1) {
        ad(r0, r1);
    }

    public static final /* synthetic */ List Kc(ShareSelectorWindow r0) {
        return r0.f;
    }

    private final void Mc() {
        YYLinearLayout r0 = this.k.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.d = r0;
        if (r0 != null) goto L5;
        Intrinsics.x("contentView");
    L5:
        SimpleTitleBar r1 = this.k.g;
        r1.C3(R.drawable.icon_nav_back, new a(this));
        r1.setLeftTitle(x0.k(R.string.title_choose_share));
        this.k.d.setOnClickListener(new b(this));
        this.k.c.setOnClickListener(new c(this));
        this.k.b.setAdapter(getAdapter());
        ViewGroup r2 = getBaseLayer();
        View r3 = this.d;
        if (r3 != null) goto L8;
        Intrinsics.x("contentView");
        r3 = null;
    L8:
        r2.addView(r3);
        getAdapter().w(com.yy.hiyo.share.hagoshare.selectpage.main.data.a.class, com.yy.hiyo.share.hagoshare.selectpage.main.ui.viewholder.b.b.a(new d(this)));
        Uc();
    }

    private static final void Nc(ShareSelectorWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getUiCallback().d();
    }

    private static final void Oc(ShareSelectorWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getUiCallback().R3(r0.getCardData());
    }

    private static final void Sc(ShareSelectorWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getUiCallback().lB(r0.getCardData());
    }

    private static final void Tc(ShareSelectorWindow r2, com.yy.hiyo.share.hagoshare.selectpage.main.data.a r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        h r0 = r2.getUiCallback();
        CardData r4 = r2.getCardData();
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r0.GC(r4, r3);
    }

    private final void Uc() {
        getViewModel().af().j(this, new e(this));
        getViewModel().Ze().j(this, new f(this));
    }

    private static final void Vc(final ShareSelectorWindow r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.booleanValue() == false) goto L9;
        r2.k.g.D3(R.drawable.icon_create_channel, new g(r2));
        return;
    }

    private static final void Yc(ShareSelectorWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getUiCallback().M4();
    }

    private static final void ad(ShareSelectorWindow r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isEmpty() == false) goto L8;
        return;
    L8:
        if (r2.d != null) goto L10;
        Intrinsics.x("contentView");
    L10:
        YYTextView r0 = r2.k.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.recentlySessionView");
        com.yy.weight.extensions.k.Y(r0);
        YYRecyclerView r1 = r2.k.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.chatSessionListView");
        com.yy.weight.extensions.k.Y(r1);
        r2.f.clear();
        r2.f.addAll(r3);
        r2.getAdapter().notifyDataSetChanged();
    }

    private final me.drakeet.multitype.f getAdapter() {
        return (me.drakeet.multitype.f) this.g.getValue();
    }

    private final SelectPageViewModel getViewModel() {
        return (SelectPageViewModel) this.h.getValue();
    }

    @NotNull
    public final CardData getCardData() {
        CardData r0 = this.j;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("cardData");
        return null;
    }

    @NotNull
    public final h getUiCallback() {
        h r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("uiCallback");
        return null;
    }

    @Override // com.yy.architecture.ViewModelWindow, com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        y r0 = y.a(com.yy.appbase.notify.a.F0);
        z.i().l(r0);
    }

    public final void setCardData(@NotNull CardData r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void setUiCallback(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }
}
