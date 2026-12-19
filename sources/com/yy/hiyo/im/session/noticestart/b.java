package com.yy.hiyo.im.session.noticestart;

import android.view.View;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.NoticeStartShowDBBean;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.i0;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.user.base.e;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends BaseItemBinder.ViewHolder<NoticeStartShowDBBean> {
    private final CircleImageView b;
    private final YYTextView c;
    private final YYTextView d;
    private final RecycleImageView f;
    private final YYTextView g;
    private final YYTextView h;
    private final YYTextView i;

    public b(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        r2.setOnClickListener(new a(this));
        this.b = (CircleImageView) r2.findViewById(R.id.avatar);
        this.c = (YYTextView) r2.findViewById(R.id.tv_name);
        this.d = (YYTextView) r2.findViewById(R.id.relationTv);
        this.f = (RecycleImageView) r2.findViewById(R.id.iv_sex);
        this.g = (YYTextView) r2.findViewById(R.id.ageTv);
        this.h = (YYTextView) r2.findViewById(R.id.zodiacTv);
        this.i = (YYTextView) r2.findViewById(R.id.tv_time);
    }

    public static /* synthetic */ void s(b r0, View r1) {
        t(r0, r1);
    }

    private static final void t(b r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.u(r2.getData().getUid());
    }

    private final void u(long r3) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r3));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.C()));
        r0.setSource(0);
        v.r().d(e.z, -1, -1, r0);
    }

    private final void w() {
        RelationInfo r0 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(getData().getUid());
        if (r0.isFriend() == false) goto L7;
        YYTextView r1 = this.d;
        int r2 = R.string.friend;
    L5:
        r1.setText(x0.k(r2));
        this.d.setVisibility(0);
        return;
    L7:
        if (r0.isFan() == false) goto L9;
        r1 = this.d;
        r2 = R.string.short_title_fans_list_title;
        goto L5
    L9:
        this.d.setVisibility(8);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(NoticeStartShowDBBean r1) {
        v(r1);
    }

    public void v(@NotNull NoticeStartShowDBBean r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.c.setText(r4.getNick());
        g.Q(this.b, r4.getAvatar());
        RecycleImageView r0 = this.f;
        if (r4.getSex() != 1) goto L5;
        int r1 = R.drawable.icon_male_full;
    L6:
        g.P(r0, r1);
        this.h.setText(i0.a.a(r4.getBirthday()));
        this.g.setText(String.valueOf(m.e(r4.getBirthday())));
        YYTextView r2 = this.i;
        Intrinsics.checkNotNullExpressionValue(r2, CrashHianalyticsData.TIME);
        k.R(r2);
        this.i.setText(CommonExtensionsKt.f(Long.valueOf(r4.getTs())));
        w();
        return;
    L5:
        r1 = R.drawable.icon_female_full;
        goto L6
    }
}
