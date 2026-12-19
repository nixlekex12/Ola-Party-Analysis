package com.yy.hiyo.search.dfm;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.aab.DFM;
import com.yy.hiyo.aab.IDFMService;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AabLoadingWindow extends DefaultWindow {

    @NotNull
    private final SearchAabLoadingController a;

    @NotNull
    private final com.yy.hiyo.search.base.databinding.a b;

    public AabLoadingWindow(@NotNull Context r14, @NotNull SearchAabLoadingController r15) {
        Intrinsics.checkNotNullParameter(r14, "context");
        Intrinsics.checkNotNullParameter(r15, "controller");
        super(r14, r15, "AabLoadingWindow");
        this.a = r15;
        ViewGroup r16 = getBaseLayer();
        Context r17 = getContext();
        Intrinsics.checkNotNullExpressionValue(r17, "context");
        boolean r1 = true;
        LayoutInflater r3 = LayoutInflater.from(r17);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r16 == null) goto L6;
        boolean r4 = true;
    L7:
        com.yy.hiyo.search.base.databinding.a r18 = com.yy.hiyo.search.base.databinding.a.c(r3, r16, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r18, "bindingInflate(baseLayer…ngWindowBinding::inflate)");
        this.b = r18;
        r18.f.showLoading(x0.k(R.string.pull_to_refresh_refreshing_label));
        k.k(r18.c, 0, new AnonymousClass1(this), 1, null);
        k.k(r18.b, 0, new AnonymousClass2(this), 1, null);
        r18.f.setRequestCallback(new a(this));
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r17, e);
        LayoutInflater r19 = LayoutInflater.from(r17);
        Intrinsics.checkNotNullExpressionValue(r19, "from(context)");
        if (r16 != null) goto L14;
        r1 = false;
    L14:
        r18 = com.yy.hiyo.search.base.databinding.a.c(r19, r16, r1);
        goto L15
    }

    public static final /* synthetic */ void Ac(AabLoadingWindow r0) {
        r0.Bc();
    }

    private final void Bc() {
        ToastUtils.l(g.b, R.string.search_aab_no_ready_tips);
    }

    public static /* synthetic */ void uc(AabLoadingWindow r0, int r1) {
        wc(r0, r1);
    }

    private static final void wc(AabLoadingWindow r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b.f.showLoading();
        ((IDFMService) ServiceManagerProxy.getService(IDFMService.class)).SN(DFM.SEARCH, 3);
    }

    public static final /* synthetic */ SearchAabLoadingController xc(AabLoadingWindow r0) {
        return r0.a;
    }

    public final void Cc() {
        this.b.f.showError(0, x0.k(R.string.search_aab_fail_and_restart));
    }
}
