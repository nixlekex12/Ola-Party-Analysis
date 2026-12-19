package com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople;

import android.view.View;
import androidx.annotation.IdRes;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.bbs.base.bean.l;
import com.yy.hiyo.bbs.base.bean.n;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class BbsDiscoverPeopleItemHolder extends com.yy.hiyo.gamelist.home.adapter.item.b<BbsDiscoverPeopleItemData> {

    @NotNull
    private final RoundImageView f;

    @NotNull
    private final YYLinearLayout g;

    @NotNull
    private final YYSvgaImageView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final RecycleImageView j;

    @NotNull
    private final CircleImageView k;

    @NotNull
    private final YYTextView l;

    @NotNull
    private final RecycleImageView m;

    @NotNull
    private final YYTextView n;

    @NotNull
    private final YYTextView o;

    @NotNull
    private final YYTextView p;

    @Nullable
    private f q;

    @NotNull
    private final com.yy.base.event.kvo.helper.a r;

    public BbsDiscoverPeopleItemHolder(@NotNull View r19) {
        Intrinsics.checkNotNullParameter(r19, "itemView");
        super(r19);
        this.f = (RoundImageView) L(R.id.cover_view);
        this.g = (YYLinearLayout) L(R.id.channel_view);
        this.h = (YYSvgaImageView) L(R.id.channel_svga_view);
        this.i = (YYTextView) L(R.id.channel_type_tv);
        RecycleImageView r1 = (RecycleImageView) L(R.id.close_iv);
        this.j = r1;
        CircleImageView r8 = (CircleImageView) L(R.id.avatar_iv);
        this.k = r8;
        YYTextView r9 = (YYTextView) L(R.id.nick_tv);
        this.l = r9;
        RecycleImageView r10 = (RecycleImageView) L(R.id.sex_iv);
        this.m = r10;
        YYTextView r11 = (YYTextView) L(R.id.age_tv);
        this.n = r11;
        this.o = (YYTextView) L(R.id.reason_tv);
        YYTextView r12 = (YYTextView) L(R.id.follow_tv);
        this.p = r12;
        k.k(r19, 0, new AnonymousClass1(this), 1, null);
        k.k(r1, 0, new AnonymousClass2(this), 1, null);
        k.k(r12, 0, new AnonymousClass3(this), 1, null);
        int r3 = 0;
        View[] r2 = {r8, r9, r10, r11};
    L3:
        if (r3 >= 4) goto L5;
        k.k(r2[r3], 0, new BbsDiscoverPeopleItemHolder$special$$inlined$combinedAction$1(this), 1, null);
        r3 = r3 + 1;
        goto L3
    L5:
        this.r = new com.yy.base.event.kvo.helper.a(this);
    }

    private final void I(long r2) {
        com.yy.hiyo.relation.base.a r0 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r0 == null) goto L8;
        RelationInfo r3 = r0.zE(r2);
        if (r3 == null) goto L9;
        this.r.d(r3);
        return;
    L9:
        return;
    }

    private final void J(String r8) {
        g.R(this.f, CommonExtensionsKt.C(r8, 216, 162, false, 4, null), R.drawable.bg_post_image_placeholder);
    }

    private final void K(UserInfoKS r8) {
        g.R(this.k, CommonExtensionsKt.C(r8.avatar, 54, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        this.l.setText(r8.nick);
        if (r8.sex != 1) goto L5;
        int r0 = R.drawable.icon_bbs_male;
    L6:
        this.m.setImageResource(r0);
        this.n.setText(String.valueOf(m.e(r8.birthday)));
        I(r8.uid);
        return;
    L5:
        r0 = R.drawable.icon_bbs_female;
        goto L6
    }

    private final <V extends View> V L(@IdRes int r2) {
        V r3 = (V) this.itemView.findViewById(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(resId)");
        return r3;
    }

    private final void N(UserInfoKS r2, BasePostInfo r3) {
        if (r3 != null) goto L5;
        String r4 = r2.avatar;
        Intrinsics.checkNotNullExpressionValue(r4, "user.avatar");
        J(r4);
        return;
    L5:
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r0 = o.d(r3);
        if (r0 == null) goto L13;
        ArrayList<PostImage> r1 = r0.a();
        if (r1 == null) goto L13;
        PostImage r5 = (PostImage) r.j0(r1);
        if (r5 == null) goto L13;
        String r6 = r5.getThumbnailUrl();
        if (r6 == null) goto L13;
    L17:
        if (r6 != null) goto L19;
    L22:
        boolean r7 = true;
    L23:
        if (r7 == false) goto L25;
        r6 = r2.avatar;
    L25:
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.Notification.URL);
        J(r6);
        return;
    L19:
        if (h.C(r6) == true) goto L22;
        r7 = false;
    L13:
        VideoSectionInfo r8 = o.i(r3);
        if (r8 == null) goto L16;
        r6 = r8.getMSnapThumbnail();
        goto L17
    L16:
        r6 = null;
        goto L17
    }

    private final void Q() {
        if (this.h.m() == false) goto L5;
        return;
    L5:
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.h;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.gamelist.a.a;
        Intrinsics.checkNotNullExpressionValue(r2, "bbs_channel_live");
        r0.m(r1, r2, true);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        O((BbsDiscoverPeopleItemData) r1);
    }

    @Nullable
    public final f M() {
        return this.q;
    }

    protected void O(@NotNull BbsDiscoverPeopleItemData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.A(r4);
        com.yy.hiyo.bbs.base.bean.o r5 = r4.getDiscoverUserItem();
        UserInfoKS r0 = r5.a();
        k.E(this.g);
        if ((r5 instanceof com.yy.hiyo.bbs.base.bean.k) == false) goto L6;
        N(r0, (BasePostInfo) r.k0(((com.yy.hiyo.bbs.base.bean.k) r5).d(), 0));
    L16:
        K(r0);
        this.o.setText(r5.getReason());
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "discoverpeople_user_show").p("page_show_source", "9").p("source", "5").p("uid_type", String.valueOf(r5.getType())).p("token", r5.getToken()).p("re_uid", String.valueOf(r5.a().uid)).p("post_pg_source", "23"));
        return;
    L6:
        if ((r5 instanceof n) == false) goto L10;
        String r1 = r0.avatar;
        Intrinsics.checkNotNullExpressionValue(r1, "user.avatar");
        J(r1);
        k.Y(this.g);
        YYTextView r2 = this.i;
        int r3 = R.string.tips_home_discover_people_item_party;
    L8:
        r2.setText(x0.k(r3));
        goto L16
    L10:
        if ((r5 instanceof l) == false) goto L15;
        String r6 = ((l) r5).e();
        if (h.C(r6) == false) goto L14;
        r6 = r0.avatar;
    L14:
        Intrinsics.checkNotNullExpressionValue(r6, "coverUrl");
        J(r6);
        k.Y(this.g);
        r2 = this.i;
        r3 = R.string.tips_home_discover_people_item_live;
        goto L8
    L15:
        String r7 = r0.avatar;
        Intrinsics.checkNotNullExpressionValue(r7, "user.avatar");
        J(r7);
        goto L16
    }

    public final void P(@Nullable f r1) {
        this.q = r1;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void onFollowStatusUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<RelationInfo>()");
        if (((RelationInfo) r3).isFollow() == false) goto L5;
        YYTextView r4 = this.p;
        r4.setBackgroundResource(R.drawable.bg_follow_white_border);
        r4.setTextColor(x0.b(R.color.color_0b0505));
        int r0 = R.string.string_following;
    L6:
        r4.setText(x0.k(r0));
        return;
    L5:
        r4 = this.p;
        r4.setBackgroundResource(R.drawable.bg_follow_yellow_border);
        r4.setTextColor(x0.b(R.color.color_ffb802));
        r0 = R.string.string_follow;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void onViewAttach() {
        super.onViewAttach();
        I(w().getDiscoverUserItem().a().uid);
        Q();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void onViewDetach() {
        super.onViewDetach();
        this.r.a();
        this.h.J(true);
    }
}
