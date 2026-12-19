package com.yy.hiyo.channel.plugins.party3d.ad;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class g extends YYConstraintLayout {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.base.callback.a<CommodityItem> d;

    @NotNull
    private final com.yy.hiyo.channel.plugins.party3d.databinding.d f;

    @Nullable
    private CommodityItem g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public g(@NotNull Context r4, @NotNull com.yy.base.callback.a<CommodityItem> r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.party3d.databinding.d r8 = com.yy.hiyo.channel.plugins.party3d.databinding.d.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…wardViewBinding::inflate)");
        this.f = r8;
        FontUtils.d(r8.d, FontUtils.b(FontUtils.FontType.HagoTitle));
        FontUtils.d(r8.b, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        r8.getRoot().setOnClickListener(new e());
        r8.b.setOnClickListener(new f(this));
        r8.getRoot().setBackgroundColor(i.e("#99000000"));
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.party3d.databinding.d.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void r3(g r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(View r0) {
        t3(r0);
    }

    private static final void t3(View r0) {
    }

    private static final void u3(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.onResponse(r0.g);
    }

    @NotNull
    public final com.yy.base.callback.a<CommodityItem> getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull CommodityItem r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        this.g = r5;
        this.f.d.setText(x0.l(R.string.ad_reward_title, new Object[]{r5.getName()}));
        this.f.b.setText(x0.k(R.string.ad_reward_accept_btn));
        RecycleImageView r0 = this.f.c;
        String r6 = r5.getIcon();
        float r1 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        com.yy.base.imageloader.g.C(r0, r6, w0.d(r1), w0.d(r1));
    }
}
