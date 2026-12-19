package com.yy.hiyo.im.session.follow;

import android.os.Bundle;
import android.os.Message;
import biz.SourceEntry;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.recommend.bean.d;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.im.session.friend.base.l;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class a implements l {

    @NotNull
    private final h a;

    @NotNull
    private final com.yy.hiyo.relation.base.fans.c b;

    public a(@NotNull h r2, @NotNull com.yy.hiyo.relation.base.fans.c r3) {
        Intrinsics.checkNotNullParameter(r2, "dialogManager");
        Intrinsics.checkNotNullParameter(r3, "model");
        this.a = r2;
        this.b = r3;
    }

    private final com.yy.hiyo.relation.base.fans.b d(com.yy.hiyo.im.session.friend.bean.a r5) {
        com.yy.hiyo.relation.base.fans.b r0 = new com.yy.hiyo.relation.base.fans.b();
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r5.i());
        Intrinsics.checkNotNullExpressionValue(r1, "serviceOf<IUserInfoServi…>().getUserInfo(user.uid)");
        r0.h(r1);
        r0.e(r5.c());
        return r0;
    }

    @Override // com.yy.hiyo.im.session.friend.base.l
    public void a(@NotNull com.yy.hiyo.im.session.friend.bean.a r4) {
        Intrinsics.checkNotNullParameter(r4, "fansUserDetails");
        this.b.c(this.a, d(r4), null);
    }

    @Override // com.yy.hiyo.im.session.friend.base.l
    public void b(@NotNull com.yy.hiyo.im.session.friend.bean.a r6) {
        Intrinsics.checkNotNullParameter(r6, "fansUserDetails");
        UserOnlineDBBean r0 = r6.j();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L16;
        UserOnlineDBBean r2 = r6.j();
        if (r2 == null) goto L13;
        String r3 = r2.getChannelId();
        if (r3 == null) goto L13;
    L14:
        EnterParam r7 = EnterParam.of(r3).Z(186).a0(new EntryInfo(FirstEntType.IM, "3", "4")).o0("follow_uid", String.valueOf(r6.i())).V();
        ((t) ServiceManagerProxy.getService(t.class)).zd(r7);
        return;
    L13:
        r3 = "";
        goto L14
    L16:
        c(r6);
        return;
    L5:
        if (r0.isInRoom() != true) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.im.session.friend.base.l
    public void c(@NotNull com.yy.hiyo.im.session.friend.bean.a r8) {
        Intrinsics.checkNotNullParameter(r8, "fansUserDetails");
        if (r8.c() == null) goto L5;
        d r9 = r8.c();
        Intrinsics.e(r9);
        EnterParam r10 = EnterParam.of(r9.getId()).Z(SourceEntry.SE_FOLLOW.getValue()).a0(new EntryInfo(FirstEntType.FOLLOWING, null, null, 6, null)).V();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r10;
    L6:
        v.r().v(r0);
        return;
    L5:
        r0 = Message.obtain();
        ProfileReportBean r1 = new ProfileReportBean();
        r1.setUid(Long.valueOf(r8.i()));
        r1.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.t()));
        r1.setSource(15);
        r0.what = com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW;
        r0.arg1 = 13;
        r0.arg2 = -1;
        r0.obj = r1;
        r0.setData(new Bundle());
        goto L6
    }
}
