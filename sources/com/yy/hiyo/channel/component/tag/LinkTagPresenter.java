package com.yy.hiyo.channel.component.tag;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.b1;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.LinkTagGuideMsg;
import com.yy.hiyo.mvp.base.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class LinkTagPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {
    public LinkTagPresenter() {
    }

    public static /* synthetic */ void jf(Function1 r0, Boolean r1) {
        tf(r0, r1);
    }

    public static /* synthetic */ void kf(Function1 r0, Boolean r1) {
        pf(r0, r1);
    }

    private final void lf(String r10) {
        v.r().d(com.yy.appbase.a.s.a, -1, -1, new w0(r10, 1, false, 4, null));
    }

    private final void mf(final Function1<? super Boolean, Unit> r11) {
        b1 r9 = new b1(FromType.CHANNEL_SETTING, null, true, null, e(), new LinkTagPresenter$enterTopicSquare$param$1(r11), 2, null);
        v.r().e(com.yy.appbase.a.s.l, r9);
    }

    private final void nf(String r3, final Function1<? super Boolean, Unit> r4) {
        getChannel().x().O0(r3, new b(r4));
    }

    private static final void pf(Function1 r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private final void sf(final Function1<? super Boolean, Unit> r3) {
        getChannel().x().v3(new a(r3));
    }

    private static final void tf(Function1 r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        String r4 = (String) r3.F7().getExtra("RECOMMEND_TAG_ID", "");
        getChannel().x().c5(this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public final void qf(int r2, @NotNull final LinkTagGuideMsg r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if (r2 != com.yy.hiyo.channel.base.bean.a.u) goto L14;
        if (r3.getTagBean() == null) goto L12;
        TagBean r4 = r3.getTagBean();
        if (r4 == null) goto L10;
        String r5 = r4.getMId();
        if (r5 == null) goto L10;
    L11:
        nf(r5, new LinkTagPresenter$onLinkTagItemAction$1(r3));
        return;
    L10:
        r5 = "";
        goto L11
    L12:
        mf(new LinkTagPresenter$onLinkTagItemAction$2(r3));
        return;
    L14:
        if (r2 != com.yy.hiyo.channel.base.bean.a.v) goto L19;
        TagBean r6 = r3.getTagBean();
        if (r6 == null) goto L24;
        lf(r6.getMId());
        return;
    L24:
        return;
    L19:
        if (r2 != com.yy.hiyo.channel.base.bean.a.w) goto L26;
        sf(new LinkTagPresenter$onLinkTagItemAction$4(r3));
        return;
    }

    public final void rf(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        lf(r2);
    }
}
