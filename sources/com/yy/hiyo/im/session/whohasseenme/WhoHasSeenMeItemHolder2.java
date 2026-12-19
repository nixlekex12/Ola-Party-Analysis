package com.yy.hiyo.im.session.whohasseenme;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.AccessRecordDbBean;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.base.utils.y1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.im.session.databinding.i1;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.api.accessrecords.EPage;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class WhoHasSeenMeItemHolder2 extends BaseItemBinder.ViewHolder<AccessRecordDbBean> {

    @NotNull
    private final i1 b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    public WhoHasSeenMeItemHolder2(@NotNull i1 r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
        this.c = kotlin.k.b(new WhoHasSeenMeItemHolder2$avatarView$2(this));
        this.d = kotlin.k.b(new WhoHasSeenMeItemHolder2$sexView$2(this));
        this.f = kotlin.k.b(new WhoHasSeenMeItemHolder2$ageZodiac$2(this));
        this.g = kotlin.k.b(new WhoHasSeenMeItemHolder2$timeView$2(this));
        this.h = kotlin.k.b(new WhoHasSeenMeItemHolder2$nameView$2(this));
        this.i = kotlin.k.b(new WhoHasSeenMeItemHolder2$accessFromView$2(this));
        this.j = kotlin.k.b(new WhoHasSeenMeItemHolder2$onlinView$2(this));
        this.k = kotlin.k.b(new WhoHasSeenMeItemHolder2$inRoomSvga$2(this));
        y().setOnClickListener(new q(this));
    }

    private final YYSvgaImageView A() {
        return (YYSvgaImageView) this.k.getValue();
    }

    private final YYTextView B() {
        return (YYTextView) this.h.getValue();
    }

    private final YYImageView C() {
        return (YYImageView) this.j.getValue();
    }

    private final RecycleImageView D() {
        return (RecycleImageView) this.d.getValue();
    }

    private final YYTextView E() {
        return (YYTextView) this.g.getValue();
    }

    private final void F(long r3) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r3));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.C()));
        r0.setSource(0);
        v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
    }

    private final void G() {
        if (TextUtils.isEmpty(getData().e()) == false) goto L5;
        String r0 = x0.k(y1.b(getData().d()));
    L6:
        x().setText(com.yy.base.utils.m.e(getData().d()) + " , " + r0);
        YYTextView r1 = x();
        Intrinsics.checkNotNullExpressionValue(r1, "ageZodiac");
        com.yy.weight.extensions.k.R(r1);
        return;
    L5:
        r0 = getData().e();
        goto L6
    }

    private static final void I(WhoHasSeenMeItemHolder2 r2, AccessRecordDbBean r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        r2.F(r3.i());
        com.yy.hiyo.im.session.base.report.a.a.o(r3.i());
    }

    private final void J(long r4) {
        if (r4 != 1) goto L5;
        int r5 = R.drawable.icon_male_full;
    L6:
        Drawable r6 = x0.e(r5);
        D().setImageDrawable(r6);
        return;
    L5:
        r5 = R.drawable.icon_female_full;
        goto L6
    }

    public static /* synthetic */ void s(WhoHasSeenMeItemHolder2 r0, AccessRecordDbBean r1, View r2) {
        I(r0, r1, r2);
    }

    public static /* synthetic */ void t(WhoHasSeenMeItemHolder2 r0, View r1) {
        u(r0, r1);
    }

    private static final void u(WhoHasSeenMeItemHolder2 r9, View r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        AccessRecordDbBean r11 = r9.getData();
        boolean r0 = true;
        if (r11 == null) goto L9;
        UserOnlineDBBean r12 = r11.g();
        if (r12 == null) goto L9;
        if (r12.isInRoom() != true) goto L9;
    L10:
        String r13 = "";
        if (r0 == false) goto L24;
        UserOnlineDBBean r1 = r9.getData().g();
        if (r1 == null) goto L16;
        String r2 = r1.getChannelId();
        if (r2 == null) goto L16;
    L17:
        EnterParam r3 = EnterParam.of(r2).Z(186).a0(new EntryInfo(FirstEntType.IM, "1", "7")).o0("follow_uid", String.valueOf(r9.getData().i())).V();
        ((com.yy.hiyo.channel.base.t) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.t.class)).zd(r3);
        UserOnlineDBBean r4 = r9.getData().g();
        if (r4 == null) goto L23;
        String r5 = r4.getChannelId();
        if (r5 == null) goto L23;
        r13 = r5;
    L23:
        String r6 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r13).R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r6, "serviceOf<IChannelCenter…ce.curPluginData.pluginId");
        String r7 = r13;
        String r8 = r6;
    L25:
        com.yy.hiyo.im.session.base.report.a.a.i(r9.getData().i(), r9.getData().b(), r7, r8);
        return;
    L16:
        r2 = "";
        goto L17
    L24:
        r9.F(r9.getData().i());
        r7 = "";
        r8 = r7;
    L9:
        r0 = false;
        goto L10
    }

    private final String v(int r2) {
        if (r2 != EPage.kEPageSocial.getValue()) goto L6;
        int r3 = R.string.tips_who_has_seen_me_access_from_social;
    L21:
        String r4 = x0.k(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(resId)");
        return r4;
    L6:
        if (r2 != EPage.kEPageAddress.getValue()) goto L9;
        r3 = R.string.tips_who_has_seen_me_access_from_address;
        goto L21
    L9:
        if (r2 != EPage.kEPageGame.getValue()) goto L12;
        r3 = R.string.tips_who_has_seen_me_access_from_game;
        goto L21
    L12:
        if (r2 != EPage.kEPageSearch.getValue()) goto L15;
        r3 = R.string.tips_who_has_seen_me_access_from_search;
        goto L21
    L15:
        if (r2 != EPage.kEPageChannel.getValue()) goto L18;
        r3 = R.string.tips_who_has_seen_me_access_from_channel;
        goto L21
    L18:
        if (r2 != EPage.kEPageDiscover.getValue()) goto L20;
        r3 = R.string.tips_who_has_seen_me_access_from_discover;
        goto L21
    L20:
        r3 = R.string.tips_who_has_seen_me_access_from_other;
        goto L21
    }

    private final YYTextView w() {
        return (YYTextView) this.i.getValue();
    }

    private final YYTextView x() {
        return (YYTextView) this.f.getValue();
    }

    private final CircleImageView y() {
        return (CircleImageView) this.c.getValue();
    }

    public void H(@NotNull final AccessRecordDbBean r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        B().setText(r6.f());
        YYTextView r0 = B();
        Intrinsics.checkNotNullExpressionValue(r0, "nameView");
        com.yy.weight.extensions.k.Q(r0);
        com.yy.base.imageloader.g.R(y(), r6.c() + x1.s(75), com.yy.appbase.ui.utils.b.a((int) r6.h()));
        J(r6.h());
        G();
        this.itemView.setOnClickListener(new p(this, r6));
        com.yy.hiyo.im.session.viewmodel.n.R(E(), r6.b() * ((long) 1000), false);
        YYTextView r1 = E();
        Intrinsics.checkNotNullExpressionValue(r1, "timeView");
        com.yy.weight.extensions.k.R(r1);
        w().setText(v(r6.a()));
        YYTextView r2 = w();
        Intrinsics.checkNotNullExpressionValue(r2, "accessFromView");
        com.yy.weight.extensions.k.R(r2);
        UserOnlineDBBean r3 = r6.g();
        if (r3 != null) goto L5;
        C().setVisibility(4);
        C().setImageResource(0);
        return;
    L5:
        if (r3.isOnline() == true) goto L7;
        C().setVisibility(4);
        return;
    L7:
        C().setVisibility(0);
        if (r3.isInRoom() == false) goto L19;
        C().setImageResource(0);
        YYSvgaImageView r4 = A();
        Intrinsics.checkNotNullExpressionValue(r4, "inRoomSvga");
        com.yy.weight.extensions.k.Y(r4);
        if (p1.k(r6.g().getChannelPlugin(), "radio_video") == false) goto L12;
    L17:
        com.yy.hiyo.dyres.inner.d r7 = com.yy.hiyo.channel.base.h.d;
    L18:
        Intrinsics.checkNotNullExpressionValue(r7, "{\n                      …ave\n                    }");
        DyResLoader.a.m(A(), r7, true);
        return;
    L12:
        if (p1.k(r6.g().getChannelPlugin(), "multivideo") == true) goto L17;
        if (p1.k(r6.g().getChannelPlugin(), "radio") == true) goto L17;
        r7 = com.yy.hiyo.channel.base.h.c;
        goto L18
    L19:
        C().setImageResource(R.drawable.shape_contact_user_status_online_small);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(AccessRecordDbBean r1) {
        H(r1);
    }

    @NotNull
    public final i1 z() {
        return this.b;
    }
}
