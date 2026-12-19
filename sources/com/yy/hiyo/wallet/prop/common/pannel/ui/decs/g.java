package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.zc;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.bean.GiftAdBean;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class g extends YYConstraintLayout {

    @NotNull
    private static final a k = null;

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.x d;

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.b f;

    @Nullable
    private GiftItemInfo g;

    @Nullable
    private GiftAdBean h;

    @NotNull
    private String i;

    @NotNull
    private final com.yy.hiyo.wallet.databinding.v j;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public g(@NotNull Context r3, @Nullable com.yy.hiyo.wallet.prop.common.pannel.x r4, @Nullable com.yy.hiyo.wallet.prop.common.pannel.b r5, int r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.d = r4;
        this.f = r5;
        this.i = "";
        LayoutInflater r7 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.wallet.databinding.v r8 = com.yy.hiyo.wallet.databinding.v.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(context, …dDecsNewBinding::inflate)");
        this.j = r8;
        r8.c.setBackgroundResource(r6);
        FontUtils.d(r8.h, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        FontUtils.d(r8.b, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        setOnClickListener(new e());
        r8.b.setOnClickListener(new f(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r9 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.wallet.databinding.v.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void r3(View r0) {
        t3(r0);
    }

    public static /* synthetic */ void s3(g r0, View r1) {
        u3(r0, r1);
    }

    private static final void t3(View r0) {
    }

    private static final void u3(g r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.hiyo.wallet.prop.gift.statis.a.b();
        GiftAdBean r7 = r5.h;
        Long r0 = null;
        if (r7 == null) goto L5;
        Long r8 = Long.valueOf(r7.getGiftAdWatchNum());
    L6:
        long r1 = CommonExtensionsKt.p(r8);
        GiftAdBean r9 = r5.h;
        if (r9 == null) goto L10;
        r0 = Long.valueOf(r9.getGiftAdWatchLimitNum());
    L10:
        if (r1 >= CommonExtensionsKt.p(r0)) goto L12;
        r5.v3();
        return;
    L12:
        ToastUtils.n(r5.getContext(), x0.k(R.string.tip_limit_gift_decs_ad));
        return;
    L5:
        r8 = null;
        goto L6
    }

    private final void v3() {
        if (this.h != null) goto L5;
        return;
    L5:
        ((com.yy.hiyo.wallet.base.revenue.ad.c) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.revenue.ad.c.class)).AD(zc.c.a());
    }

    private final void w3(int r4) {
        com.yy.hiyo.wallet.prop.common.pannel.x r5 = this.d;
        if (r5 == null) goto L5;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.a(r5, 0, 0, 2, null);
    L5:
        setVisibility(0);
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.x getMGiftDecsCallback() {
        return this.d;
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.b getPresenter() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
    }

    public final void y3(@NotNull GiftItemInfo r7, @Nullable GiftAdBean r8) {
        Intrinsics.checkNotNullParameter(r7, "giftItemInfo");
        this.h = r8;
        this.g = r7;
        this.j.h.setSelected(true);
        float r1 = 40;
        com.yy.base.imageloader.g.C(this.j.f, r7.getStaticIcon(), w0.d(r1), w0.d(r1));
        w3(r7.getPropsId());
        com.yy.hiyo.wallet.prop.common.pannel.x r0 = this.d;
        if (r0 == null) goto L6;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.c(r0, r7, "", 0, 4, null);
        return;
    }
}
