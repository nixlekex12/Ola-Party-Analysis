package com.yy.hiyo.channel.module.main.channelnotify;

import android.text.TextUtils;
import com.yy.appbase.account.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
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
public final class ChannelUserRoleChangePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    private final String h;

    @Nullable
    private h i;
    private int j;
    private int k;

    @NotNull
    private String l;

    @NotNull
    private String m;

    public static final class a implements h {
        final /* synthetic */ ChannelUserRoleChangePresenter a;

        a(ChannelUserRoleChangePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.h
        public /* synthetic */ void B(String r1, String r2, BaseImMsg r3) {
            g.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.callback.h
        public void b(@Nullable String r7, @Nullable q r8) {
            if (TextUtils.isEmpty(r7) == true) goto L38;
            Integer r1 = null;
            if (Intrinsics.c(r7, ChannelUserRoleChangePresenter.jf(this.a)) == true) goto L12;
            l.c r0 = l.o();
            if (r0 == null) goto L9;
            String r2 = r0.u();
        L11:
            if (Intrinsics.c(r7, r2) == true) goto L12;
            return;
        L9:
            r2 = null;
        L12:
            if (r8 == null) goto L14;
            r1 = Integer.valueOf(r8.b);
        L14:
            int r3 = q.b.I;
            if (r1 != null) goto L18;
            return;
        L18:
            if (r1.intValue() != r3) goto L40;
            NotifyDataDefine.UserRoleChange r9 = r8.c.L;
            if (r9 == null) goto L41;
            ChannelUserRoleChangePresenter r4 = this.a;
            if (r9.uid != b.n()) goto L42;
            m.l(ChannelUserRoleChangePresenter.nf(r4), "newrole: " + r9.roleType + " oldRoleType: " + r9.oldRoleType, new Object[0]);
            if (ChannelUserRoleChangePresenter.mf(r4) == r9.roleType) goto L26;
        L28:
            ChannelUserRoleChangePresenter.qf(r4, r9.roleType);
            ChannelUserRoleChangePresenter.pf(r4, r9.oldRoleType);
            if (r9.roleType <= 1) goto L31;
            return;
        L31:
            if (Intrinsics.c(r9.type, "2") == true) goto L33;
            return;
        L33:
            if (r9.channelType != 1) goto L45;
            m.l(ChannelUserRoleChangePresenter.nf(r4), "handleNotify， pid:%s, currendCid:%s", new Object[]{r7, ChannelUserRoleChangePresenter.kf(r4)});
            v r10 = v.r();
            if (r10 == null) goto L46;
            r10.d(com.yy.appbase.a.d.g, 1, -1, ChannelUserRoleChangePresenter.kf(r4));
            return;
        L46:
            return;
        L45:
            return;
        L26:
            if (ChannelUserRoleChangePresenter.lf(r4) != r9.oldRoleType) goto L28;
            return;
        L42:
            return;
        L41:
            return;
        L40:
            return;
        }
    }

    public ChannelUserRoleChangePresenter() {
        this.h = "ChannelUserRoleChangePresenter";
        this.j = -1;
        this.k = -1;
        this.l = "";
        this.m = "";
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

    public static final /* synthetic */ String jf(ChannelUserRoleChangePresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ String kf(ChannelUserRoleChangePresenter r0) {
        return r0.m;
    }

    public static final /* synthetic */ int lf(ChannelUserRoleChangePresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ int mf(ChannelUserRoleChangePresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ String nf(ChannelUserRoleChangePresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void pf(ChannelUserRoleChangePresenter r0, int r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void qf(ChannelUserRoleChangePresenter r0, int r1) {
        r0.j = r1;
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

    public final void rf(@Nullable String r3, @Nullable String r4) {
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        this.l = r3;
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        this.m = r4;
        m.l(this.h, "initCurrentPid:%s", new Object[]{r3});
    }
}
