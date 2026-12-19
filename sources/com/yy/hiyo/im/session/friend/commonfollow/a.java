package com.yy.hiyo.im.session.friend.commonfollow;

import android.os.Bundle;
import android.os.Message;
import biz.SourceEntry;
import com.yy.appbase.recommend.bean.d;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.relation.base.fans.c;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.hiyo.im.session.follow.a {
    public a(@NotNull h r2, @NotNull c r3) {
        Intrinsics.checkNotNullParameter(r2, "dialogManager");
        Intrinsics.checkNotNullParameter(r3, "model");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.im.session.follow.a, com.yy.hiyo.im.session.friend.base.l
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
        r1.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.k()));
        r1.setSource(30);
        r0.what = com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW;
        r0.arg1 = 13;
        r0.arg2 = -1;
        r0.obj = r1;
        r0.setData(new Bundle());
        goto L6
    }
}
