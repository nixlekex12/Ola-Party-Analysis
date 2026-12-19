package com.yy.appbase.extensions;

import android.view.View;
import android.view.ViewParent;
import androidx.core.view.s0;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class ViewExtensionsKt$scrollTopRefresh$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $result;
    final /* synthetic */ RecyclerView $this_scrollTopRefresh;

    /* JADX WARN: Multi-variable type inference failed */
    ViewExtensionsKt$scrollTopRefresh$1(RecyclerView r1, Function1<? super Boolean, Unit> r2) {
        this.$this_scrollTopRefresh = r1;
        this.$result = r2;
        super(1);
    }

    public static /* synthetic */ void a(ViewParent r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(ViewParent r2) {
        SmartRefreshLayout r3 = (SmartRefreshLayout) r2;
        if (r3.getState() == RefreshState.RefreshFinish) goto L6;
        r3.z(true);
        return;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r6) {
        ViewParent r0 = this.$this_scrollTopRefresh.getParent();
    L3:
        if (r0 == null) goto L14;
        if ((r0 instanceof AbstractWindow) == true) goto L14;
        if ((r0 instanceof s0) == false) goto L13;
        if ((r0 instanceof View) == false) goto L13;
        View r1 = (View) r0;
        if (r1.getScrollY() == 0) goto L13;
        r1.scrollTo(r1.getScrollX(), -1);
    L13:
        r0 = r0.getParent();
    L14:
        final ViewParent r2 = this.$this_scrollTopRefresh.getParent();
    L15:
        if (r2 == null) goto L24;
        if ((r2 instanceof AbstractWindow) == true) goto L24;
        if ((r2 instanceof SmartRefreshLayout) == false) goto L23;
        SmartRefreshLayout r3 = (SmartRefreshLayout) r2;
        if (r3.E() == false) goto L23;
        r3.p();
        this.$this_scrollTopRefresh.postDelayed(new m(r2), 4000);
    L23:
        r2 = r2.getParent();
    L24:
        Function1<Boolean, Unit> r4 = this.$result;
        if (r4 == null) goto L39;
        r4.invoke(Boolean.valueOf(r6));
        return;
    }
}
