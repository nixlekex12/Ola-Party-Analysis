package com.yy.hiyo.module.homepage.noactionuser.likeme;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.m;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.CircleImageView;
import java.util.Arrays;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.k;
import net.ihago.room.api.rrec.RoomTabItem;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class LikeMeListViewHolder extends BaseItemBinder.ViewHolder<RoomTabItem> {

    @NotNull
    private final com.yy.hiyo.home.databinding.a b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final com.yy.base.event.kvo.helper.a j;

    public LikeMeListViewHolder(@NotNull com.yy.hiyo.home.databinding.a r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
        this.c = k.b(new LikeMeListViewHolder$avatarView$2(this));
        this.d = k.b(new LikeMeListViewHolder$cityView$2(this));
        this.f = k.b(new LikeMeListViewHolder$nameView$2(this));
        this.g = k.b(new LikeMeListViewHolder$sexAndAgeView$2(this));
        this.h = k.b(new LikeMeListViewHolder$followBtn$2(this));
        this.i = k.b(new LikeMeListViewHolder$followedView$2(this));
        this.j = new com.yy.base.event.kvo.helper.a(this);
    }

    private final YYImageView A() {
        return (YYImageView) this.i.getValue();
    }

    private final YYTextView B() {
        return (YYTextView) this.f.getValue();
    }

    private final YYTextView C() {
        return (YYTextView) this.g.getValue();
    }

    private final void D(long r3) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r3));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.u()));
        r0.setSource(11);
        v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
    }

    private static final void F(LikeMeListViewHolder r3, RoomTabItem r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$data");
        Long r6 = r4.owner;
        Intrinsics.checkNotNullExpressionValue(r6, "data.owner");
        r3.v(r6.longValue());
        Long r7 = r4.owner;
        Intrinsics.checkNotNullExpressionValue(r7, "data.owner");
        r3.D(r7.longValue());
        b.a.c(r4);
    }

    private static final void G(LikeMeListViewHolder r0, RoomTabItem r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        Long r3 = r1.owner;
        Intrinsics.checkNotNullExpressionValue(r3, "data.owner");
        r0.D(r3.longValue());
    }

    private static final void H(LikeMeListViewHolder r2, RoomTabItem r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        Long r5 = r3.owner;
        Intrinsics.checkNotNullExpressionValue(r5, "data.owner");
        r2.D(r5.longValue());
        b.a.b(r3);
    }

    private final void I(long r4) {
        if (r4 != 1) goto L5;
        int r5 = R.drawable.icon_male_blue;
    L6:
        Drawable r6 = x0.e(r5);
        C().setCompoundDrawablesRelativeWithIntrinsicBounds(r6, null, null, null);
        return;
    L5:
        r5 = R.drawable.icon_female_orange;
        goto L6
    }

    private final void J(RelationInfo r3) {
        if (r3.isFollow() == false) goto L5;
        z().setVisibility(8);
        A().setVisibility(0);
        return;
    L5:
        z().setVisibility(0);
        A().setVisibility(8);
    }

    public static /* synthetic */ void s(LikeMeListViewHolder r0, RoomTabItem r1, View r2) {
        F(r0, r1, r2);
    }

    public static /* synthetic */ void t(LikeMeListViewHolder r0, RoomTabItem r1, View r2) {
        G(r0, r1, r2);
    }

    public static /* synthetic */ void u(LikeMeListViewHolder r0, RoomTabItem r1, View r2) {
        H(r0, r1, r2);
    }

    private final void v(long r10) {
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L6;
        com.yy.hiyo.relation.base.a.C2277a.b(r1, r10, EPath.PATH_BBS.getValue(), null, null, 12, null);
        return;
    }

    private final CircleImageView w() {
        return (CircleImageView) this.c.getValue();
    }

    private final YYTextView y() {
        return (YYTextView) this.d.getValue();
    }

    private final YYTextView z() {
        return (YYTextView) this.h.getValue();
    }

    public void E(@NotNull final RoomTabItem r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        B().setText(r7.nick_name);
        com.yy.base.imageloader.g.R(w(), r7.url + x1.s(75), com.yy.appbase.ui.utils.b.a((int) r7.sex.longValue()));
        Drawable r0 = x0.e(R.drawable.icon_follow_and_like);
        int r1 = w0.d(16.0f);
        r0.setBounds(0, 0, r1, r1);
        z().setCompoundDrawables(r0, null, null, null);
        z().setOnClickListener(new c(this, r7));
        this.itemView.setOnClickListener(new d(this, r7));
        w().setOnClickListener(new e(this, r7));
        Long r2 = r7.sex;
        Intrinsics.checkNotNullExpressionValue(r2, "data.sex");
        I(r2.longValue());
        C().setText(String.valueOf(m.e(r7.birthday)));
        String r3 = r7.city;
        Intrinsics.checkNotNullExpressionValue(r3, "data.city");
        if (r3.length() <= 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L8;
        YYTextView r5 = y();
        d0 r6 = d0.a;
        String r8 = x0.k(R.string.city);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.city)");
        String r9 = String.format(r8, Arrays.copyOf(new Object[]{r7.city}, 1));
        Intrinsics.checkNotNullExpressionValue(r9, "format(format, *args)");
        r5.setText(r9);
    L8:
        this.j.a();
        c0 r10 = ServiceManagerProxy.d();
        if (r10 == null) goto L16;
        com.yy.hiyo.relation.base.a r11 = (com.yy.hiyo.relation.base.a) r10.U(com.yy.hiyo.relation.base.a.class);
        if (r11 == null) goto L17;
        Long r12 = r7.owner;
        Intrinsics.checkNotNullExpressionValue(r12, "data.owner");
        RelationInfo r13 = r11.zE(r12.longValue());
        if (r13 == null) goto L18;
        this.j.d(r13);
        J(r13);
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(RoomTabItem r1) {
        E(r1);
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void updateFollowStatus(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<RelationInfo>()");
        J((RelationInfo) r3);
    }

    @NotNull
    public final com.yy.hiyo.home.databinding.a x() {
        return this.b;
    }
}
