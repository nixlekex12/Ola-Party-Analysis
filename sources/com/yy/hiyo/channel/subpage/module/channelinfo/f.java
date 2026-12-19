package com.yy.hiyo.channel.subpage.module.channelinfo;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.hiyo.hgimage.HgImageLoader;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class f extends com.yy.appbase.ui.widget.banner.b<View> {

    @NotNull
    private final List<ActivityBannerInfo> b;

    @Nullable
    private String c;

    public f() {
        this.b = new ArrayList();
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    @NotNull
    public View b(@NotNull Context r10, int r11) {
        Intrinsics.checkNotNullParameter(r10, "context");
        RecycleImageView r0 = new RecycleImageView(r10);
        r0.setClipToOutline(true);
        r0.setOutlineProvider(new m(0, 0, 0.0f, true, w0.d(5), 7, null));
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        String r12 = this.b.get(r11).pic_url;
        Intrinsics.checkNotNullExpressionValue(r12, "datas[position].pic_url");
        HgImageLoader.t(r0).l(r12).y(w0.d(285), w0.d(94)).m();
        return r0;
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public int d() {
        return this.b.size();
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public void g(int r2, @NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemContainer");
        ActivityBannerInfo r4 = this.b.get(r2);
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r4.link_url);
        String r5 = this.c;
        if (r5 == null) goto L6;
        g.a("side_banner_click", String.valueOf(r4.id), r5);
        return;
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public void i(int r2, @NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super.i(r2, r3);
        ActivityBannerInfo r4 = this.b.get(r2);
        String r5 = this.c;
        if (r5 == null) goto L6;
        g.a("side_banner_show", String.valueOf(r4.id), r5);
        return;
    }

    public final void j(@Nullable String r1) {
        this.c = r1;
    }

    public final void k(@NotNull List<ActivityBannerInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        this.b.clear();
        this.b.addAll(r2);
        f();
    }
}
