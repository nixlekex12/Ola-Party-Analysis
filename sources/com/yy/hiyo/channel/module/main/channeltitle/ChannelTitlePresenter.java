package com.yy.hiyo.channel.module.main.channeltitle;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.t;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.s;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelTitlePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a h = null;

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

    public ChannelTitlePresenter() {
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "page");
        super.Fc(r5, r6);
        l r7 = (l) ServiceManagerProxy.getService(l.class);
        if (r7 == null) goto L5;
        j r8 = r7.tm(e());
    L6:
        if (r8 == null) goto L9;
        String r0 = Ze().baseInfo.highActiveTitle;
        Intrinsics.checkNotNullExpressionValue(r0, "channelDetailInfo.baseInfo.highActiveTitle");
        String r1 = Ze().baseInfo.midActiveTitle;
        Intrinsics.checkNotNullExpressionValue(r1, "channelDetailInfo.baseInfo.midActiveTitle");
        String r2 = Ze().baseInfo.lowActiveTitle;
        Intrinsics.checkNotNullExpressionValue(r2, "channelDetailInfo.baseInfo.lowActiveTitle");
        t r9 = new t(r0, r1, r2);
        m.l("ChannelTitlePresenter", "onPageAttach:%s", new Object[]{r9});
        s r10 = r8.V2();
        String r3 = Ze().baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r3, "channelDetailInfo.baseInfo.getChannelId()");
        r10.EM(r3, r9);
        return;
    L9:
        return;
    L5:
        r8 = null;
        goto L6
    }
}
