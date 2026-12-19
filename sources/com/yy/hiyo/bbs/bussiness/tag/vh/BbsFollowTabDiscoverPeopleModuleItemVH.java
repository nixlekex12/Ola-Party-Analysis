package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class BbsFollowTabDiscoverPeopleModuleItemVH extends BaseVH<com.yy.hiyo.bbs.base.bean.o> {

    @NotNull
    public static final a r = null;

    @NotNull
    private final RoundImageView d;

    @NotNull
    private final YYLinearLayout f;

    @NotNull
    private final YYSvgaImageView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final RecycleImageView i;

    @NotNull
    private final CircleImageView j;

    @NotNull
    private final YYTextView k;

    @NotNull
    private final RecycleImageView l;

    @NotNull
    private final YYTextView m;

    @NotNull
    private final YYTextView n;

    @NotNull
    private final YYTextView o;

    @Nullable
    private l3 p;

    @NotNull
    private final com.yy.base.event.kvo.helper.a q;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.BbsFollowTabDiscoverPeopleModuleItemVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1141a extends BaseItemBinder<com.yy.hiyo.bbs.base.bean.o, BbsFollowTabDiscoverPeopleModuleItemVH> {
            final /* synthetic */ l3 b;

            C1141a(l3 r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected BbsFollowTabDiscoverPeopleModuleItemVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_bbs_follow_tab_discover_people_module_item, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                BbsFollowTabDiscoverPeopleModuleItemVH r6 = new BbsFollowTabDiscoverPeopleModuleItemVH(r5);
                r6.K(this.b);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.base.bean.o, BbsFollowTabDiscoverPeopleModuleItemVH> a(@NotNull l3 r2) {
            Intrinsics.checkNotNullParameter(r2, "clickEvent");
            return new C1141a(r2);
        }
    }

    static {
        r = new a(null);
    }

    public BbsFollowTabDiscoverPeopleModuleItemVH(@NotNull View r23) {
        Intrinsics.checkNotNullParameter(r23, "itemView");
        super(r23, null, 2, null);
        this.d = (RoundImageView) B(R.id.cover_view);
        this.f = (YYLinearLayout) B(R.id.channel_view);
        this.g = (YYSvgaImageView) B(R.id.channel_svga_view);
        this.h = (YYTextView) B(R.id.channel_type_tv);
        RecycleImageView r8 = (RecycleImageView) B(R.id.close_iv);
        this.i = r8;
        CircleImageView r14 = (CircleImageView) B(R.id.avatar_iv);
        this.j = r14;
        YYTextView r15 = (YYTextView) B(R.id.nick_tv);
        this.k = r15;
        RecycleImageView r13 = (RecycleImageView) B(R.id.sex_iv);
        this.l = r13;
        YYTextView r12 = (YYTextView) B(R.id.age_tv);
        this.m = r12;
        this.n = (YYTextView) B(R.id.reason_tv);
        YYTextView r11 = (YYTextView) B(R.id.follow_tv);
        this.o = r11;
        com.yy.weight.extensions.k.k(r23, 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(r8, 0, new AnonymousClass2(this), 1, null);
        com.yy.weight.extensions.k.k(r11, 0, new AnonymousClass3(this), 1, null);
        int r5 = 0;
        View[] r4 = {r14, r15, r13, r12};
    L3:
        if (r5 >= 4) goto L5;
        com.yy.weight.extensions.k.k(r4[r5], 0, new BbsFollowTabDiscoverPeopleModuleItemVH$special$$inlined$combinedAction$1(this), 1, null);
        r5 = r5 + 1;
        goto L3
    L5:
        this.q = new com.yy.base.event.kvo.helper.a(this);
    }

    private final void A(UserInfoKS r8) {
        com.yy.base.imageloader.g.R(this.j, CommonExtensionsKt.C(r8.avatar, 54, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        this.k.setText(r8.nick);
        if (r8.sex != 1) goto L5;
        int r0 = R.drawable.icon_bbs_male;
    L6:
        this.l.setImageResource(r0);
        this.m.setText(String.valueOf(com.yy.base.utils.m.e(r8.birthday)));
        y(r8.uid);
        return;
    L5:
        r0 = R.drawable.icon_bbs_female;
        goto L6
    }

    private final <V extends View> V B(@IdRes int r2) {
        V r3 = (V) this.itemView.findViewById(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(resId)");
        return r3;
    }

    private final void D(String r5) {
        EnterParam r6 = EnterParam.of(r5).Z(119).a0(new EntryInfo(FirstEntType.FRIENDS, "4", "5")).h0("73").e0(false).V();
        Intrinsics.checkNotNullExpressionValue(r6, "of(channelId)\n          …lse)\n            .build()");
        com.yy.hiyo.channel.base.t r0 = (com.yy.hiyo.channel.base.t) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.t.class);
        if (r0 == null) goto L5;
        r0.zd(r6);
    L5:
        J();
    }

    private final void E(com.yy.hiyo.bbs.base.bean.k r5) {
        BasePostInfo r0 = (BasePostInfo) kotlin.collections.r.k0(r5.d(), 0);
        if (r0 != null) goto L5;
        return;
    L5:
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.C0726a.a;
        Bundle r2 = new Bundle();
        r2.putString("bbs_post_detail_postid", r0.getPostId());
        r2.putInt("bbs_post_detail_from", 8);
        r2.putString("bbs_post_detail_token", r5.getToken());
        r1.setData(r2);
        com.yy.framework.core.v.r().v(r1);
    }

    private final void F(long r3) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r3));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setSource(0);
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
    }

    private final void G(com.yy.hiyo.bbs.base.bean.o r5) {
        int r1 = 2;
        if ((r5 instanceof com.yy.hiyo.bbs.base.bean.k) == false) goto L6;
        E((com.yy.hiyo.bbs.base.bean.k) r5);
        r1 = 1;
    L13:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followtab_recommenduser_card_click").p("token", r5.getToken()).p("other_uid", String.valueOf(r5.a().uid)).p("source", "4").p("re_uid", String.valueOf(r5.a().uid)).p("uid_type", String.valueOf(r5.getType())).p("post_pg_source", "23").p("jump_to", String.valueOf(r1)));
        return;
    L6:
        if ((r5 instanceof com.yy.hiyo.bbs.base.bean.n) == false) goto L10;
        String r0 = ((com.yy.hiyo.bbs.base.bean.n) r5).d();
    L8:
        D(r0);
        goto L13
    L10:
        if ((r5 instanceof com.yy.hiyo.bbs.base.bean.l) == false) goto L12;
        r0 = ((com.yy.hiyo.bbs.base.bean.l) r5).d();
        goto L8
    L12:
        F(r5.a().uid);
        r1 = 4;
        goto L13
    }

    private final void H(UserInfoKS r2, BasePostInfo r3) {
        if (r3 != null) goto L5;
        String r4 = r2.avatar;
        Intrinsics.checkNotNullExpressionValue(r4, "user.avatar");
        z(r4);
        return;
    L5:
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r0 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r3);
        if (r0 == null) goto L13;
        ArrayList<PostImage> r1 = r0.a();
        if (r1 == null) goto L13;
        PostImage r5 = (PostImage) kotlin.collections.r.j0(r1);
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
        z(r6);
        return;
    L19:
        if (kotlin.text.h.C(r6) == true) goto L22;
        r7 = false;
    L13:
        VideoSectionInfo r8 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r3);
        if (r8 == null) goto L16;
        r6 = r8.getMSnapThumbnail();
        goto L17
    L16:
        r6 = null;
        goto L17
    }

    private final com.yy.yylite.commonbase.hiido.a I() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20042169");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"20042169\")");
        return r0;
    }

    private final void J() {
        com.yy.yylite.commonbase.hiido.i.O(I().p("function_id", "follow_into_room_avatar_click").p("group_type", "2"));
    }

    private final void M() {
        if (this.g.m() == false) goto L5;
        return;
    L5:
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.g;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.bbs.e1.a;
        Intrinsics.checkNotNullExpressionValue(r2, "bbs_channel_live");
        r0.m(r1, r2, true);
    }

    public static final /* synthetic */ void w(BbsFollowTabDiscoverPeopleModuleItemVH r0, long r1) {
        r0.F(r1);
    }

    public static final /* synthetic */ void x(BbsFollowTabDiscoverPeopleModuleItemVH r0, com.yy.hiyo.bbs.base.bean.o r1) {
        r0.G(r1);
    }

    private final void y(long r2) {
        com.yy.hiyo.relation.base.a r0 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r0 == null) goto L8;
        RelationInfo r3 = r0.zE(r2);
        if (r3 == null) goto L9;
        this.q.d(r3);
        return;
    L9:
        return;
    }

    private final void z(String r8) {
        com.yy.base.imageloader.g.R(this.d, CommonExtensionsKt.C(r8, 216, 162, false, 4, null), R.drawable.bg_post_image_placeholder);
    }

    @Nullable
    public final l3 C() {
        return this.p;
    }

    public final void K(@Nullable l3 r1) {
        this.p = r1;
    }

    public void L(@NotNull com.yy.hiyo.bbs.base.bean.o r14) {
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.DATA);
        super.setData(r14);
        UserInfoKS r0 = r14.a();
        com.yy.weight.extensions.k.E(this.f);
        if ((r14 instanceof com.yy.hiyo.bbs.base.bean.k) == false) goto L6;
        H(r0, (BasePostInfo) kotlin.collections.r.k0(((com.yy.hiyo.bbs.base.bean.k) r14).d(), 0));
    L16:
        A(r0);
        this.n.setText(r14.getReason());
        if (r14.c() == false) goto L19;
        int r8 = 4;
    L21:
        if (r14.c() == false) goto L23;
        int r10 = 8;
    L24:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.o(com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a, 23, r14.getType(), r14.a().uid, r14.getToken(), r8, 0, r10, 32, null);
        return;
    L23:
        r10 = 7;
        goto L24
    L19:
        r8 = 3;
        goto L21
    L6:
        if ((r14 instanceof com.yy.hiyo.bbs.base.bean.n) == false) goto L10;
        String r1 = r14.a().avatar;
        Intrinsics.checkNotNullExpressionValue(r1, "data.user.avatar");
        z(r1);
        com.yy.weight.extensions.k.Y(this.f);
        YYTextView r2 = this.h;
        int r3 = R.string.tips_bbs_party;
    L8:
        r2.setText(com.yy.base.utils.x0.k(r3));
        goto L16
    L10:
        if ((r14 instanceof com.yy.hiyo.bbs.base.bean.l) == false) goto L15;
        String r4 = ((com.yy.hiyo.bbs.base.bean.l) r14).e();
        if (kotlin.text.h.C(r4) == false) goto L14;
        r4 = r0.avatar;
    L14:
        Intrinsics.checkNotNullExpressionValue(r4, "coverUrl");
        z(r4);
        com.yy.weight.extensions.k.Y(this.f);
        r2 = this.h;
        r3 = R.string.tips_bbs_live;
        goto L8
    L15:
        String r5 = r0.avatar;
        Intrinsics.checkNotNullExpressionValue(r5, "user.avatar");
        z(r5);
        goto L16
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void onFollowStatusUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<RelationInfo>()");
        if (((RelationInfo) r3).isFollow() == false) goto L5;
        YYTextView r4 = this.o;
        r4.setBackgroundResource(R.drawable.bg_follow_white_border);
        r4.setTextColor(com.yy.base.utils.x0.b(R.color.color_0b0505));
        int r0 = R.string.string_following;
    L6:
        r4.setText(com.yy.base.utils.x0.k(r0));
        return;
    L5:
        r4 = this.o;
        r4.setBackgroundResource(R.drawable.bg_follow_yellow_border);
        r4.setTextColor(com.yy.base.utils.x0.b(R.color.color_ffb802));
        r0 = R.string.string_follow;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        y(getData().a().uid);
        M();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.q.a();
        this.g.J(true);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        L((com.yy.hiyo.bbs.base.bean.o) r1);
    }
}
