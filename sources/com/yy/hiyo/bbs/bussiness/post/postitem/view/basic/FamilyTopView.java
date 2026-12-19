package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.content.Context;
import android.os.Message;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.post.postmore.PostItemMoreManager;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.RoundConerImageView;
import java.util.ArrayList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyTopView extends BaseBasicView {

    @NotNull
    private final RoundConerImageView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final AvatarOverLayViews g;

    @NotNull
    private final YYLinearLayout h;

    @NotNull
    private final YYConstraintLayout i;

    @NotNull
    private final View j;

    @Nullable
    private BasePostInfo k;

    @Nullable
    private PostItemMoreManager l;

    @JvmOverloads
    public FamilyTopView(@NotNull Context r8, @NotNull AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "attrs");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public FamilyTopView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        LayoutInflater.from(r2).inflate(R.layout.layout_friend_group_top_item, this, true);
        View r5 = findViewById(R.id.ivAvatar);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.ivAvatar)");
        this.b = (RoundConerImageView) r5;
        View r6 = findViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tvTitle)");
        this.c = (YYTextView) r6;
        View r7 = findViewById(R.id.tvPostNick);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.tvPostNick)");
        this.d = (YYTextView) r7;
        View r8 = findViewById(R.id.avatars);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.avatars)");
        this.g = (AvatarOverLayViews) r8;
        View r9 = findViewById(R.id.btnJoin);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.btnJoin)");
        this.f = (YYTextView) r9;
        View r10 = findViewById(R.id.llPoster);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.llPoster)");
        this.h = (YYLinearLayout) r10;
        View r11 = findViewById(R.id.rootView);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.rootView)");
        this.i = (YYConstraintLayout) r11;
        View r12 = findViewById(R.id.moreIv);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.moreIv)");
        this.j = r12;
    }

    public /* synthetic */ FamilyTopView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = 0;
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void A(FamilyTopView r0, BasePostInfo r1, View r2) {
        O(r0, r1, r2);
    }

    public static /* synthetic */ void B(FamilyTopView r0, BasePostInfo r1, View r2) {
        J(r0, r1, r2);
    }

    public static /* synthetic */ void C(FamilyTopView r0, BasePostInfo r1, View r2) {
        K(r0, r1, r2);
    }

    private final void D(BasePostInfo r11) {
        H("channel_im_group_click");
        int r0 = getAttachPage();
        if (r0 != 2) goto L5;
        EntryInfo r1 = new EntryInfo(FirstEntType.FRIENDS, "3", "1");
    L24:
        String r2 = r11.getFamilyCid();
        if (r2 != null) goto L27;
        r2 = "";
    L27:
        EnterParam.b r3 = EnterParam.of(r2).Z(EnterParam.e.q).a0(r1).g0(false);
        Long r12 = r11.getCreatorUid();
        if (r12 == null) goto L30;
        String r13 = r12.toString();
    L31:
        EnterParam r14 = r3.o0("follow_uid", r13).V();
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.d.f;
        r4.obj = r14;
        com.yy.framework.core.v.r().v(r4);
        return;
    L30:
        r13 = null;
        goto L31
    L5:
        if (r0 != 3) goto L7;
        r1 = new EntryInfo(FirstEntType.FRIENDS, "1", "1");
        goto L24
    L7:
        if (r0 != 6) goto L9;
    L21:
        r1 = new EntryInfo(FirstEntType.FRIENDS, "6", "1");
        goto L24
    L9:
        if (r0 != 19) goto L11;
        r1 = new EntryInfo(FirstEntType.FRIENDS, "7", "1");
        goto L24
    L11:
        if (r0 == 21) goto L21;
        if (r0 == 23) goto L19;
        switch(r0) {
            case 8: goto L18;
            case 9: goto L17;
            case 10: goto L16;
            default: goto L15;
        };
    L15:
        r1 = new EntryInfo(FirstEntType.FRIENDS, null, null, 6, null);
        goto L24
    L16:
        r1 = new EntryInfo(FirstEntType.BIG_PROFILE_CARD, "3", "1");
        goto L24
    L17:
        r1 = new EntryInfo(FirstEntType.FRIENDS, "5", "1");
        goto L24
    L18:
        r1 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
        goto L24
    L19:
        r1 = new EntryInfo(FirstEntType.FRIENDS, "2", "1");
        goto L24
    }

    private final SpannableString E(String r8) {
        String r9 = com.yy.appbase.util.x.b(r8, 15);
        String r0 = x0.l(R.string.tips_create_a_post, new Object[]{r9});
        Intrinsics.checkNotNullExpressionValue(r0, "fullContent");
        Intrinsics.checkNotNullExpressionValue(r9, "shortName");
        int r1 = kotlin.text.h.h0(r0, r9, 0, false, 6, null);
        SpannableString r2 = new SpannableString(r0);
        if (r1 == (-1)) goto L5;
        r2.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#333333")), r1, r9.length() + r1, 17);
    L5:
        return r2;
    }

    private final void F(long r3) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r3));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setSource(0);
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
    }

    private static final void J(FamilyTopView r9, BasePostInfo r10, View r11) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$data");
        int r12 = r9.getAttachPage();
        if (r12 != 2) goto L5;
        EntryInfo r13 = new EntryInfo(FirstEntType.FRIENDS, "3", "1");
    L18:
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        EnterParam r1 = EnterParam.obtain(r10.getFamilyCid(), 59);
        r1.joinChannel = true;
        r1.joinMemberFrom = "74";
        r1.entryInfo = r13;
        Long r14 = r10.getCreatorUid();
        if (r14 == null) goto L21;
        String r15 = r14.toString();
    L22:
        r1.setExtra("follow_uid", r15);
        r0.obj = r1;
        r9.H("channel_im_group_join_click");
        com.yy.framework.core.v.r().v(r0);
        return;
    L21:
        r15 = null;
        goto L22
    L5:
        if (r12 != 3) goto L7;
        r13 = new EntryInfo(FirstEntType.FRIENDS, "1", "1");
        goto L18
    L7:
        if (r12 != 8) goto L9;
        r13 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
        goto L18
    L9:
        if (r12 != 10) goto L11;
        r13 = new EntryInfo(FirstEntType.BIG_PROFILE_CARD, "3", "1");
        goto L18
    L11:
        if (r12 == 23) goto L13;
        r13 = new EntryInfo(FirstEntType.UNKNOWN, null, null, 6, null);
        goto L18
    L13:
        r13 = new EntryInfo(FirstEntType.FRIENDS, "2", "1");
        goto L18
    }

    private static final void K(FamilyTopView r0, BasePostInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        Long r3 = r1.getCreatorUid();
        if (r3 == null) goto L5;
        long r4 = r3.longValue();
    L6:
        r0.F(r4);
        return;
    L5:
        r4 = 0;
        goto L6
    }

    private static final void L(FamilyTopView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r2 = r0.getMViewEventListener();
        if (r2 == null) goto L6;
        r2.Pe();
        return;
    }

    private static final void M(FamilyTopView r0, BasePostInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        r0.D(r1);
    }

    private static final void N(FamilyTopView r0, BasePostInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        r0.D(r1);
    }

    private static final void O(FamilyTopView r2, BasePostInfo r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        PostItemMoreManager r5 = r2.l;
        if (r5 != null) goto L5;
        Context r0 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        r2.l = new PostItemMoreManager(r0, r3, r2.getAttachPage());
    L7:
        PostItemMoreManager r6 = r2.l;
        if (r6 == null) goto L11;
        r6.G0(PostItemMoreManager.FollowType.USER);
        return;
    L11:
        return;
    L5:
        if (r5 == null) goto L7;
        r5.b1(r3);
        goto L7
    }

    public static /* synthetic */ void s(FamilyTopView r0, BasePostInfo r1, View r2) {
        M(r0, r1, r2);
    }

    public static /* synthetic */ void u(FamilyTopView r0, BasePostInfo r1, View r2) {
        N(r0, r1, r2);
    }

    public static /* synthetic */ void z(FamilyTopView r0, View r1) {
        L(r0, r1);
    }

    public final void H(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "functionId");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r0 = getMViewEventListener();
        if (r0 == null) goto L5;
        int r1 = r0.Md();
    L6:
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", r5);
        BasePostInfo r2 = this.k;
        String r3 = null;
        if (r2 == null) goto L9;
        String r4 = r2.getPostId();
    L10:
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("post_id", r4);
        BasePostInfo r8 = this.k;
        if (r8 == null) goto L13;
        r3 = r8.getFamilyCid();
    L13:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("room_id", r3).p("discoverd_group_source", "104").p("post_pg_source", String.valueOf(r1)));
        return;
    L9:
        r4 = null;
        goto L10
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView
    public void setData(@NotNull final BasePostInfo r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        this.k = r8;
        BasePostInfo.c r0 = r8.getFamilyGroupData();
        RoundConerImageView r1 = this.b;
        String r2 = null;
        if (r0 == null) goto L5;
        String r3 = r0.a();
    L6:
        com.yy.base.imageloader.g.R(r1, r3, R.drawable.ico_default_channel_cover);
        YYTextView r4 = this.c;
        if (r0 == null) goto L9;
        r2 = r0.c();
    L9:
        r4.setText(r2);
        ArrayList r5 = new ArrayList();
        String r6 = r8.getCreatorAvatar();
        String r7 = "";
        if (r6 != null) goto L12;
        r6 = "";
    L12:
        r5.add(r6);
        YYTextView r9 = this.d;
        String r10 = r8.getCreatorNick();
        if (r10 == null) goto L16;
        r7 = r10;
    L16:
        r9.setText(E(r7));
        this.g.setAvatarUrls(r5);
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r8) == null) goto L19;
    L22:
        com.yy.weight.extensions.k.J(this.f);
    L23:
        this.f.setOnClickListener(new h(this, r8));
        this.h.setOnClickListener(new i(this, r8));
        this.i.setOnClickListener(new j(this));
        this.b.setOnClickListener(new k(this, r8));
        this.c.setOnClickListener(new l(this, r8));
        View r11 = this.j;
        Long r12 = r8.getCreatorUid();
        long r13 = com.yy.appbase.account.b.n();
        int r14 = 0;
        if (r12 != null) goto L27;
    L28:
        boolean r15 = true;
    L30:
        if (r15 == true) goto L33;
        r14 = 8;
    L33:
        r11.setVisibility(r14);
        this.j.setOnClickListener(new m(this, r8));
        H("channel_show");
        return;
    L27:
        if (r12.longValue() != r13) goto L28;
        r15 = false;
        goto L30
    L19:
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.j(r8) == true) goto L22;
        com.yy.weight.extensions.k.Y(this.f);
        goto L23
    L5:
        r3 = null;
        goto L6
    }
}
