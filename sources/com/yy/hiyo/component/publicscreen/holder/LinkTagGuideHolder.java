package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.cbase.publicscreen.msg.LinkTagGuideMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class LinkTagGuideHolder extends d<LinkTagGuideMsg> {

    @NotNull
    private final com.yy.hiyo.component.publicscreen.databinding.b r;

    @Nullable
    private com.yy.hiyo.mvp.base.x s;

    public LinkTagGuideHolder(@NotNull com.yy.hiyo.component.publicscreen.databinding.b r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b(), false);
        this.r = r3;
        r3.b.setMovementMethod(com.yy.appbase.ui.utils.c.a());
        j0();
    }

    public static /* synthetic */ void e0(LinkTagGuideHolder r0, Boolean r1) {
        h0(r0, r1);
    }

    public static /* synthetic */ void f0(LinkTagGuideHolder r0, LinkTagGuideMsg r1, View r2) {
        i0(r0, r1, r2);
    }

    private static final void h0(LinkTagGuideHolder r4, Boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.r.c.setText(((Number) CommonExtensionsKt.y(com.yy.appbase.extension.a.a(r5), Integer.valueOf(R.string.btn_tag_connected), Integer.valueOf(R.string.btn_tag_connect))).intValue());
        r4.r.c.setSelected(com.yy.appbase.extension.a.a(r5));
    }

    private static final void i0(LinkTagGuideHolder r2, LinkTagGuideMsg r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        com.yy.hiyo.component.publicscreen.callback.e r5 = r2.d;
        if (r5 != null) goto L5;
    L7:
        com.yy.hiyo.channel.cbase.channelhiido.a r6 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        TagBean r7 = r3.getTagBean();
        if (r7 == null) goto L10;
        String r8 = r7.getMId();
    L12:
        if (r8 != null) goto L14;
    L17:
        boolean r9 = true;
    L18:
        r6.b4(!r9);
        return;
    L14:
        if (r8.length() == 0) goto L17;
        r9 = false;
        goto L18
    L10:
        r8 = null;
        goto L12
    L5:
        if (com.yy.appbase.extension.a.a(r3.isConnected().f()) == true) goto L7;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.u;
        r0.obj = r2.E();
        r5.b(r0);
        goto L7
    }

    private final void j0() {
        com.yy.hiyo.mvp.base.x r0 = new com.yy.hiyo.mvp.base.x("LinkTagGuideHolder");
        r0.E0(Lifecycle.Event.ON_START);
        r0.E0(Lifecycle.Event.ON_RESUME);
        this.s = r0;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        g0((LinkTagGuideMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void N() {
        super.N();
        com.yy.hiyo.mvp.base.x r0 = this.s;
        if (r0 == null) goto L5;
        r0.E0(Lifecycle.Event.ON_DESTROY);
    L5:
        this.s = null;
    }

    public void g0(@NotNull final LinkTagGuideMsg r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.A(r8, r9);
        if (this.s != null) goto L5;
        j0();
    L5:
        boolean r0 = false;
        String r1 = null;
        if (r8.getTagBean() != null) goto L8;
        this.r.b.setText(R.string.short_tips_channel_link_tag_guide_empty);
    L9:
        com.yy.hiyo.mvp.base.x r10 = this.s;
        if (r10 == null) goto L12;
        r8.isConnected().j(r10, new h4(this));
    L12:
        this.r.c.setOnClickListener(new i4(this, r8));
        com.yy.hiyo.channel.cbase.channelhiido.a r11 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        TagBean r12 = r8.getTagBean();
        if (r12 == null) goto L15;
        r1 = r12.getMId();
    L15:
        if (r1 != null) goto L17;
    L18:
        r0 = true;
    L19:
        r11.c4(!r0);
        return;
    L17:
        if (r1.length() != 0) goto L19;
    L8:
        TagBean r13 = r8.getTagBean();
        Intrinsics.e(r13);
        String r14 = r13.getMText();
        TextAppearanceSpan r5 = com.yy.weight.span.f.d().c(-16739841).a(true).e(13).b();
        Intrinsics.checkNotNullExpressionValue(r5, "of().color(0xFF0091FF.to…ld(true).size(13).build()");
        ChainSpan.b.c(ChainSpan.h, null, 1, null).append(com.yy.base.utils.x0.k(R.string.short_tips_channel_link_tag_guide)).append("\n").e().w('#' + r14, new Object[]{r5}).s(new LinkTagGuideHolder$bindView$1(this, r8)).g().a(new LinkTagGuideHolder$bindView$2(this)).build();
        goto L9
    }

    @NotNull
    public final com.yy.hiyo.component.publicscreen.databinding.b k0() {
        return this.r;
    }
}
