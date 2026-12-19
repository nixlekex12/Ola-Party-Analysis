package com.yy.hiyo.channel.module.main.channelnotify;

import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.callback.g;
import com.yy.hiyo.channel.base.callback.h;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelDisbandPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    private final String h;

    @Nullable
    private h i;

    @NotNull
    private String j;

    @NotNull
    private String k;

    public static final class a implements h {
        final /* synthetic */ ChannelDisbandPresenter a;

        a(ChannelDisbandPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.h
        public /* synthetic */ void B(String r1, String r2, BaseImMsg r3) {
            g.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.callback.h
        public void b(@Nullable String r4, @Nullable q r5) {
            if (TextUtils.isEmpty(r4) == true) goto L32;
            String r1 = null;
            if (Intrinsics.c(r4, ChannelDisbandPresenter.jf(this.a)) == true) goto L12;
            l.c r0 = l.o();
            if (r0 == null) goto L9;
            String r2 = r0.u();
        L11:
            if (Intrinsics.c(r4, r2) == true) goto L12;
            return;
        L9:
            r2 = null;
        L12:
            if (r5 == null) goto L14;
            Integer r6 = Integer.valueOf(r5.b);
        L15:
            int r7 = q.b.N;
            if (r6 != null) goto L19;
            return;
        L19:
            if (r6.intValue() != r7) goto L34;
            m.l(ChannelDisbandPresenter.lf(this.a), "disband pid:%s, cid:%s", new Object[]{ChannelDisbandPresenter.jf(this.a), ChannelDisbandPresenter.kf(this.a)});
            if (this.a.getChannel().R2().yf().mode != 1) goto L27;
            l.c r8 = l.o();
            if (r8 == null) goto L26;
            r1 = r8.u();
        L26:
            if (TextUtils.isEmpty(r1) == false) goto L27;
        L28:
            v r9 = v.r();
            if (r9 == null) goto L35;
            r9.d(com.yy.appbase.a.d.g, 1, -1, ChannelDisbandPresenter.kf(this.a));
            return;
        L35:
            return;
        L27:
            ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.tips_disband_room_new_notify);
            goto L28
        L34:
            return;
        L14:
            r6 = null;
            goto L15
        }
    }

    public ChannelDisbandPresenter() {
        this.h = "ChannelDisbandPresenter";
        this.j = "";
        this.k = "";
        if (this.i != null) goto L10;
        this.i = new a(this);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L12;
        r1.Cb(this.i);
        return;
    L12:
        return;
    L11:
        return;
    }

    public static final /* synthetic */ String jf(ChannelDisbandPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ String kf(ChannelDisbandPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ String lf(ChannelDisbandPresenter r0) {
        return r0.h;
    }

    public final void mf(@Nullable String r3, @Nullable String r4) {
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        this.j = r3;
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        this.k = r4;
        m.l(this.h, "initCurrentPid:%s", new Object[]{r3});
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L7;
        r1.Fl(this.i);
    L7:
        this.i = null;
    }
}
