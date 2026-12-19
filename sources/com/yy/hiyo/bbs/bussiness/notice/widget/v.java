package com.yy.hiyo.bbs.bussiness.notice.widget;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.user.UserBBSMedalInfo;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.appbase.widget.MultiAvatarView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.bbs.srv.entity.SourceType;
import net.ihago.medal.srv.mgr.MedalInfo;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class v extends BaseItemBinder.ViewHolder<BbsNoticeDBBean> {

    @Nullable
    private RelationInfo b;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.notice.listener.b c;

    @NotNull
    private View d;

    @NotNull
    private RecycleImageView f;

    @NotNull
    private YYTextView g;

    @NotNull
    private YYTextView h;

    @NotNull
    private YYTextView i;

    @NotNull
    private RecycleImageView j;

    @NotNull
    private RecycleImageView k;

    @NotNull
    private YYTextView l;

    @NotNull
    private HagoOfficialLabel m;

    @NotNull
    private YYLinearLayout n;

    @NotNull
    private TextView o;

    @NotNull
    private View p;

    @NotNull
    private MultiAvatarView q;

    @NotNull
    private RecycleImageView r;

    @NotNull
    private YYTextView s;

    @NotNull
    private LinearLayout t;

    @NotNull
    private final com.yy.base.event.kvo.helper.a u;

    @Nullable
    private UserBBSMedalInfo v;

    private static final class a extends ClickableSpan {
        private final long a;

        public a(long r1) {
            this.a = r1;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, "widget");
            ProfileReportBean r5 = new ProfileReportBean();
            r5.setUid(Long.valueOf(this.a));
            com.yy.framework.core.v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r5);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint r2) {
            Intrinsics.checkNotNullParameter(r2, "ds");
            super.updateDrawState(r2);
            r2.setUnderlineText(false);
        }
    }

    public static final class b implements com.yy.appbase.service.callback.d {
        final /* synthetic */ v a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;
        final /* synthetic */ com.yy.base.event.kvo.b d;

        b(v r1, boolean r2, boolean r3, com.yy.base.event.kvo.b r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r4) {
            if (r4 == false) goto L4;
            v.G(this.a);
            return;
        L4:
            v.D(this.a, this.b, this.c, this.d);
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            v.D(this.a, this.b, this.c, this.d);
        }
    }

    @SourceDebugExtension
    public static final class c implements a0 {
        final /* synthetic */ v a;

        c(v r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r10, @Nullable List<UserInfoKS> r11) {
            if (r11 == null) goto L34;
            YYLinearLayout r0 = v.E(this.a);
            if (r0 == null) goto L8;
            r0.setVisibility(0);
        L8:
            YYLinearLayout r1 = v.E(this.a);
            if (r1 == null) goto L11;
            r1.removeAllViews();
        L11:
            ViewGroup.LayoutParams r2 = v.F(this.a).getLayoutParams();
            Intrinsics.f(r2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            int r12 = w0.d(53.0f);
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r2)).topMargin = r12;
            LinkedHashSet r13 = new LinkedHashSet();
            v r3 = this.a;
            Iterator<T> r4 = r11.iterator();
        L13:
            if (r4.hasNext() == false) goto L46;
            UserInfoKS r5 = (UserInfoKS) r4.next();
            if (r13.contains(Long.valueOf(r5.uid)) == true) goto L13;
            r13.add(Long.valueOf(r5.uid));
            Context r6 = null;
            if (v.E(r3).getChildCount() < 5) goto L18;
            if (v.E(r3).getChildCount() != 5) goto L13;
            YYLinearLayout r7 = v.E(r3);
            if (r7 == null) goto L30;
            r6 = r7.getContext();
        L30:
            CircleImageView r8 = new CircleImageView(r6);
            v.E(r3).addView(r8);
            ViewGroup.LayoutParams r9 = r8.getLayoutParams();
            r9.height = w0.d(30.0f);
            r9.width = w0.d(30.0f);
            if (r11.indexOf(r5) <= 0) goto L33;
            Intrinsics.f(r9, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) r9).setMarginStart(w0.d(5.0f));
        L33:
            com.yy.base.imageloader.g.P(r8, R.drawable.btn_more_like);
            goto L13
        L18:
            YYLinearLayout r14 = v.E(r3);
            if (r14 == null) goto L21;
            r6 = r14.getContext();
        L21:
            CircleImageView r15 = new CircleImageView(r6);
            v.E(r3).addView(r15);
            ViewGroup.LayoutParams r16 = r15.getLayoutParams();
            r16.height = w0.d(30.0f);
            r16.width = w0.d(30.0f);
            if (r11.indexOf(r5) <= 0) goto L24;
            Intrinsics.f(r16, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) r16).setMarginStart(w0.d(5.0f));
        L24:
            com.yy.base.imageloader.g.Q(r15, r5.avatar);
            goto L13
        L46:
            return;
        L34:
            ViewGroup.LayoutParams r17 = v.F(this.a).getLayoutParams();
            Intrinsics.f(r17, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            int r18 = w0.d(21.0f);
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r17)).topMargin = r18;
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    public v(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.root);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.root)");
        this.d = r0;
        View r1 = r3.findViewById(R.id.header_iv);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.header_iv)");
        this.f = (RecycleImageView) r1;
        View r2 = r3.findViewById(R.id.nick_tv);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.nick_tv)");
        this.g = (YYTextView) r2;
        View r4 = r3.findViewById(R.id.content_tv);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.content_tv)");
        this.h = (YYTextView) r4;
        View r5 = r3.findViewById(R.id.tv_other_info);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tv_other_info)");
        this.i = (YYTextView) r5;
        View r6 = r3.findViewById(R.id.p_image_iv);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.p_image_iv)");
        this.j = (RecycleImageView) r6;
        View r7 = r3.findViewById(R.id.playIv);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.playIv)");
        this.k = (RecycleImageView) r7;
        View r8 = r3.findViewById(R.id.p_content_tv);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.p_content_tv)");
        this.l = (YYTextView) r8;
        View r9 = r3.findViewById(R.id.lbnli_bbs_logo);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.lbnli_bbs_logo)");
        this.m = (HagoOfficialLabel) r9;
        View r10 = r3.findViewById(R.id.ll_bbs_notice_user);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.ll_bbs_notice_user)");
        this.n = (YYLinearLayout) r10;
        View r11 = r3.findViewById(R.id.follow_icon);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.follow_icon)");
        this.o = (TextView) r11;
        View r12 = r3.findViewById(R.id.create_new_tag);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.create_new_tag)");
        this.p = r12;
        View r13 = r3.findViewById(R.id.avatarsInvite);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.avatarsInvite)");
        this.q = (MultiAvatarView) r13;
        View r14 = r3.findViewById(R.id.iv_gender);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.id.iv_gender)");
        this.r = (RecycleImageView) r14;
        View r15 = r3.findViewById(R.id.tv_age_and_relation);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.tv_age_and_relation)");
        this.s = (YYTextView) r15;
        View r16 = r3.findViewById(R.id.nick_layout);
        Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.id.nick_layout)");
        this.t = (LinearLayout) r16;
        this.u = new com.yy.base.event.kvo.helper.a(this);
        r3.setOnClickListener(new r(this));
        this.m.setOnClickListener(new s(this));
        this.n.setOnClickListener(new t(this));
    }

    private static final void A(v r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        boolean r5 = r3.getData().R();
        com.yy.hiyo.bbs.bussiness.notice.listener.b r0 = r3.c;
        if (r0 == null) goto L5;
        BbsNoticeDBBean r2 = r3.getData();
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.DATA);
        r0.R1(r2);
    L5:
        if (r5 == true) goto L7;
        r3.d.setBackgroundColor(-1);
    L7:
        BbsNoticeDBBean r6 = r3.getData();
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        r3.M(r6);
    }

    private static final void B(v r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.appbase.user.d.a(r0.m);
    }

    private static final void C(v r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.bbs.bussiness.notice.listener.b r3 = r1.c;
        if (r3 == null) goto L6;
        BbsNoticeDBBean r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.z0(r4);
        return;
    }

    public static final /* synthetic */ void D(v r0, boolean r1, boolean r2, com.yy.base.event.kvo.b r3) {
        r0.H(r1, r2, r3);
    }

    public static final /* synthetic */ YYLinearLayout E(v r0) {
        return r0.n;
    }

    public static final /* synthetic */ YYTextView F(v r0) {
        return r0.i;
    }

    public static final /* synthetic */ void G(v r0) {
        r0.S();
    }

    private final void H(boolean r3, boolean r4, com.yy.base.event.kvo.b r5) {
        if (r3 == true) goto L4;
    L11:
        if (r4 == false) goto L15;
        if (r5 == null) goto L16;
        K(r5);
        return;
    L16:
        return;
    L15:
        return;
    L4:
        if (getData().p() != null) goto L6;
    L9:
        this.m.setVisibility(8);
    L10:
        this.m.setOnClickListener(new q(this));
        goto L11
    L6:
        if (getData().p().size() != 1) goto L9;
        this.m.setVisibility(0);
        Long r6 = getData().p().get(0);
        Intrinsics.checkNotNullExpressionValue(r6, "data.likeUserUidList[0]");
        UserBBSMedalInfo r7 = UserBBSMedalInfo.info(r6.longValue());
        this.v = r7;
        this.u.d(r7);
        goto L10
    }

    private static final void I(v r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.appbase.user.d.a(r0.m);
    }

    private final void J(Long r4, boolean r5, boolean r6, com.yy.base.event.kvo.b r7) {
        if (r4 == null) goto L4;
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r4.longValue(), new b(this, r5, r6, r7));
        return;
    L4:
        H(r5, r6, r7);
    }

    private final void L(boolean r18) {
        List r2 = com.yy.base.utils.json.a.i(getData().l(), String.class);
        List<com.yy.appbase.data.e> r3 = com.yy.base.utils.json.a.i(getData().m(), com.yy.appbase.data.e.class);
        Intrinsics.checkNotNullExpressionValue(r3, "friendData");
        if ((!r3.isEmpty()) == true) goto L5;
        return;
    L5:
        if (r3.get(0).a() != 1) goto L9;
        int r6 = R.string.invite_friend_platform_phone;
    L7:
        String r7 = x0.k(r6);
        if (r2.size() <= 1) goto L15;
        MultiAvatarView r8 = this.q;
        Intrinsics.checkNotNullExpressionValue(r2, "avatars");
        r8.setUrls(kotlin.collections.r.D0(kotlin.collections.r.N0(r2, 2)));
        this.q.setVisibility(0);
        this.f.setVisibility(4);
    L16:
        if (r18 == false) goto L18;
        String r4 = "#0B0505";
    L19:
        int r5 = com.yy.base.utils.i.e(r4);
        if (r3.size() != 1) goto L25;
        String r11 = x0.l(R.string.invite_friend_content_single, new Object[]{r7, r3.get(0).b()});
        SpannableString r9 = new SpannableString(r11);
        Intrinsics.checkNotNullExpressionValue(r11, "text");
        int r10 = kotlin.text.h.h0(r11, r3.get(0).b(), 0, false, 6, null);
        r9.setSpan(new a(r3.get(0).c()), r10, r3.get(0).b().length() + r10, 18);
        r9.setSpan(new ForegroundColorSpan(r5), r10, r3.get(0).b().length() + r10, 18);
        if (r18 == true) goto L32;
        r9.setSpan(new StyleSpan(1), r10, r3.get(0).b().length() + r10, 18);
    L32:
        this.h.setMovementMethod(com.yy.framework.core.ui.p.b());
        this.h.setText(r9);
        return;
    L25:
        if (r3.size() != 2) goto L29;
        String r12 = x0.l(R.string.invite_friend_content_much, new Object[]{r7, r3.get(0).b(), r3.get(1).b()});
        r9 = new SpannableString(r12);
    L27:
        Intrinsics.checkNotNullExpressionValue(r12, "text");
        Q(r3, r12, r9, r18);
        goto L32
    L29:
        if (r3.size() < 3) goto L31;
        r12 = x0.l(R.string.invite_friend_content_more, new Object[]{r7, r3.get(0).b(), r3.get(1).b(), Integer.valueOf(r3.size() - 2)});
        r9 = new SpannableString(r12);
        goto L27
    L31:
        r9 = new SpannableString("");
        goto L32
    L18:
        r4 = "#000505";
        goto L19
    L15:
        com.yy.base.imageloader.g.R(this.f, (String) r2.get(0), R.drawable.icon_avatar_default_female);
        this.q.setVisibility(8);
        this.f.setVisibility(0);
        goto L16
    L9:
        if (r3.get(0).a() != 2) goto L11;
        r6 = R.string.invite_friend_platform_facebook;
        goto L7
    L11:
        r6 = R.string.invite_friend_platform_zalo;
        goto L7
    }

    private static final void N(BbsNoticeDBBean r0, v r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$data");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r3 = r0.M();
        com.yy.hiyo.bbs.bussiness.notice.listener.b r4 = r1.c;
        if (r3 == false) goto L6;
        if (r4 == null) goto L9;
        r4.R1(r0);
        return;
    L9:
        return;
    L6:
        if (r4 == null) goto L11;
        r4.x0(r0);
        return;
    }

    private static final void O(View r5) {
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.g, new com.yy.hiyo.bbs.bussiness.tag.tagcreate.c(com.yy.hiyo.bbs.bussiness.tag.tagcreate.h.a.a, null, 2, null));
        b1.a.R0();
    }

    private static final void P(BbsNoticeDBBean r8, View r9) {
        Intrinsics.checkNotNullParameter(r8, "$data");
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L7;
        RelationInfo r10 = r1.zE(r8.K());
    L8:
        if (r10 == null) goto L15;
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L16;
        com.yy.hiyo.relation.base.a r3 = (com.yy.hiyo.relation.base.a) r2.U(com.yy.hiyo.relation.base.a.class);
        if (r3 == null) goto L17;
        com.yy.hiyo.relation.base.a.C2277a.b(r3, r10.getUid(), EPath.PATH_BBS.getValue(), null, null, 12, null);
        return;
    L17:
        return;
    L16:
        return;
    L15:
        return;
    L7:
        r10 = null;
        goto L8
    }

    private final void Q(List<com.yy.appbase.data.e> r12, String r13, SpannableString r14, boolean r15) {
        if (r15 == false) goto L4;
        String r0 = "#0B0505";
    L5:
        int r1 = com.yy.base.utils.i.e(r0);
        int r2 = kotlin.text.h.h0(r13, r12.get(0).b(), 0, false, 6, null);
        int r16 = kotlin.text.h.h0(r13, r12.get(1).b(), 0, false, 6, null);
        if (r2 < 0) goto L13;
        if (r16 < 0) goto L15;
        r14.setSpan(new a(r12.get(0).c()), r2, r12.get(0).b().length() + r2, 18);
        r14.setSpan(new a(r12.get(1).c()), r16, r12.get(1).b().length() + r16, 18);
        r14.setSpan(new ForegroundColorSpan(r1), r2, r12.get(0).b().length() + r2, 18);
        r14.setSpan(new ForegroundColorSpan(r1), r16, r12.get(1).b().length() + r16, 18);
        if (r15 == true) goto L14;
        r14.setSpan(new StyleSpan(1), r2, r12.get(0).b().length() + r2, 18);
        r14.setSpan(new StyleSpan(1), r16, r12.get(1).b().length() + r16, 18);
        return;
    L14:
        return;
    L15:
        return;
    L13:
        return;
    L4:
        r0 = "#000505";
        goto L5
    }

    private final void S() {
        this.m.setVisibility(0);
        this.m.setOnClickListener(new u(this));
    }

    private static final void T(v r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.appbase.user.d.b(r0.m);
    }

    private final void U() {
        ArrayList<Long> r0 = getData().p();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L33;
        RelationInfo r3 = this.b;
        if (r3 != null) goto L13;
    L21:
        int r4 = 0;
    L22:
        YYTextView r5 = this.s;
        if (getData().c() != 0) goto L28;
        if (r4 != 0) goto L26;
        String r6 = "";
    L31:
        r5.setText(r6);
        goto L33
    L26:
        StringBuilder r7 = new StringBuilder();
        r7.append(' ');
    L27:
        r7.append(x0.k(r4));
        r6 = r7.toString();
        goto L31
    L28:
        if (r4 != 0) goto L30;
        r6 = String.valueOf(getData().c());
        goto L31
    L30:
        r7 = new StringBuilder();
        r7.append(getData().c());
        r7.append(", ");
        goto L27
    L13:
        if (r3.isFriend() == false) goto L16;
        r4 = R.string.friend;
        goto L22
    L16:
        if (r3.isFollow() == false) goto L19;
        r4 = R.string.string_following;
        goto L22
    L19:
        if (r3.isFan() == false) goto L21;
        r4 = R.string.title_follower;
    L33:
        if (getData().O() == false) goto L45;
        RelationInfo r8 = this.b;
        if (r8 != null) goto L37;
    L39:
        r1 = false;
    L40:
        if (r1 == true) goto L45;
        if (com.yy.base.utils.r.f(getData().p()) == false) goto L45;
        this.o.setVisibility(0);
        return;
    L37:
        if (r8.isFollow() != true) goto L39;
    L45:
        this.o.setVisibility(8);
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    public static /* synthetic */ void s(v r0, View r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void t(v r0, View r1) {
        I(r0, r1);
    }

    public static /* synthetic */ void u(v r0, View r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void v(View r0) {
        O(r0);
    }

    public static /* synthetic */ void w(v r0, View r1) {
        T(r0, r1);
    }

    public static /* synthetic */ void x(BbsNoticeDBBean r0, View r1) {
        P(r0, r1);
    }

    public static /* synthetic */ void y(BbsNoticeDBBean r0, v r1, View r2) {
        N(r0, r1, r2);
    }

    public static /* synthetic */ void z(v r0, View r1) {
        A(r0, r1);
    }

    public final void K(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (getData() != null) goto L6;
        return;
    L6:
        if (getData().p() != null) goto L8;
    L14:
        this.m.setVisibility(8);
        return;
    L8:
        if (getData().p().size() != 1) goto L14;
        Object r5 = r4.n(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(r5, "event.caseNewValue(ArrayList<MedalInfo>())");
        ArrayList r6 = (ArrayList) r5;
        if (r6.isEmpty() == true) goto L14;
        this.m.setVisibility(0);
        HagoOfficialLabel r0 = this.m;
        Object r7 = r6.get(0);
        Intrinsics.f(r7, "null cannot be cast to non-null type net.ihago.medal.srv.mgr.MedalInfo");
        com.yy.base.imageloader.g.Q(r0, ((MedalInfo) r7).url);
    }

    public void M(@NotNull final BbsNoticeDBBean r14) {
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.DATA);
        super.setData(r14);
        if (r14.K() != 10) goto L7;
        this.h.setMaxLines(6);
        this.f.setImageDrawable(x0.e(R.drawable.icon_public_msg_avatar));
        if (p1.E(r14.e()) == true) goto L27;
        com.yy.base.imageloader.g.Q(this.f, r14.e());
    L27:
        this.f.setOnClickListener(new n(r14, this));
        if (r14.n() != 2) goto L30;
        YYTextView r0 = this.g;
        String r4 = r14.G();
    L31:
        r0.setText(r4);
        this.h.setText(r14.j());
        if (r14.M() == false) goto L34;
        this.i.setVisibility(8);
        this.h.setTextSize(12.0f);
    L62:
        ViewGroup.LayoutParams r1 = this.i.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r1)).topMargin = w0.d(21.0f);
        if (r14.R() == true) goto L65;
        View r2 = this.d;
        int r7 = com.yy.base.utils.i.e("#fffff9e8");
    L66:
        r2.setBackgroundColor(r7);
        this.l.setVisibility(8);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.n.setVisibility(8);
        this.p.setVisibility(8);
        if (r14.n() != 1) goto L70;
    L68:
        this.l.setVisibility(8);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
    L116:
        this.o.setBackgroundResource(R.drawable.bg_follow_base);
        this.o.setTypeface(FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        this.o.setText(this.itemView.getContext().getString(R.string.string_follow));
        if (com.yy.base.utils.r.f(r14.p()) == false) goto L136;
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L123;
        com.yy.hiyo.relation.base.a r5 = (com.yy.hiyo.relation.base.a) r3.U(com.yy.hiyo.relation.base.a.class);
        if (r5 == null) goto L123;
        RelationInfo r6 = r5.zE(r14.K());
    L124:
        this.b = r6;
        if (r6 == null) goto L127;
        this.u.d(r6);
    L127:
        YYTextView r8 = this.s;
        if (r14.c() != 0) goto L130;
        String r9 = "";
    L131:
        r8.setText(r9);
        com.yy.weight.extensions.k.Y(this.s);
        com.yy.weight.extensions.k.Y(this.r);
        RecycleImageView r10 = this.r;
        if (r14.E() != 0) goto L134;
        int r11 = R.drawable.icon_bbs_filter_female;
    L135:
        r10.setImageResource(r11);
    L138:
        if (r14.O() == false) goto L144;
        this.o.setOnClickListener(new p(r14));
        if (com.yy.base.utils.r.f(r14.p()) == false) goto L142;
        this.o.setVisibility(0);
        U();
    L143:
        this.h.setTextSize(12.0f);
        YYTextView r12 = this.h;
        String r13 = "#999999";
    L145:
        r12.setTextColor(com.yy.base.utils.i.e(r13));
        J(Long.valueOf(r14.K()), true, false, null);
        com.yy.appbase.kvomodule.module.c r15 = (com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        if (r15 == null) goto L156;
        r15.z(r14.p(), new c(this));
        return;
    L156:
        return;
    L142:
        this.o.setVisibility(8);
        this.h.setText(x0.l(R.string.title_short_follow_other, new Object[]{Integer.valueOf(com.yy.base.utils.r.t(r14.p()))}));
        goto L143
    L144:
        this.o.setVisibility(8);
        this.h.setTextSize(16.0f);
        r12 = this.h;
        r13 = "#0b0505";
        goto L145
    L134:
        r11 = R.drawable.icon_bbs_filter_male;
        goto L135
    L130:
        r9 = String.valueOf(r14.c());
    L123:
        r6 = null;
        goto L124
    L136:
        com.yy.weight.extensions.k.E(this.s);
        com.yy.weight.extensions.k.E(this.r);
        goto L138
    L70:
        if (r14.M() == false) goto L73;
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.t.setVisibility(8);
        L(r14.R());
        goto L116
    L73:
        if (r14.T() == false) goto L96;
        this.l.setVisibility(0);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        if (r14.t() != null) goto L77;
    L94:
        this.l.setText(r14.k());
        goto L116
    L77:
        if (r14.t().size() == 0) goto L94;
        if (r14.S() == false) goto L94;
        SpannableStringBuilder r16 = new SpannableStringBuilder();
        r16.append(EmojiManager.INSTANCE.getExpressionString(r14.j()));
        ArrayList<Integer> r17 = r14.r();
        Intrinsics.checkNotNullExpressionValue(r17, "data.mentionedIndexList");
        Iterator<T> r18 = r17.iterator();
    L83:
        if (r18.hasNext() == false) goto L93;
        Integer r19 = (Integer) r18.next();
        String r20 = r14.s().get(r14.r().indexOf(r19));
        ForegroundColorSpan r21 = new ForegroundColorSpan(com.yy.base.utils.i.e("#0091ff"));
        int r110 = r14.j().length();
        Intrinsics.checkNotNullExpressionValue(r19, "it");
        int r111 = r19.intValue();
        if (r111 < 0) goto L88;
        if (r111 >= r110) goto L88;
        boolean r112 = true;
    L89:
        if (r112 == false) goto L83;
        if ((r19.intValue() + ('@' + r20).length()) > r14.j().length()) goto L83;
        r16.setSpan(r21, r19.intValue(), r19.intValue() + ('@' + r20).length(), 33);
    L88:
        r112 = false;
        goto L89
    L93:
        this.h.setText(r16);
        this.l.setVisibility(8);
        goto L116
    L96:
        if (r14.L() == false) goto L100;
        this.l.setVisibility(8);
        this.j.setVisibility(0);
        this.k.setVisibility(8);
    L98:
        com.yy.base.imageloader.g.Q(this.j, r14.k());
        goto L116
    L100:
        if (r14.U() == false) goto L103;
        this.l.setVisibility(8);
        this.j.setVisibility(0);
        this.k.setVisibility(0);
        goto L98
    L103:
        if (r14.V() == true) goto L68;
        if (r14.J() != 2) goto L116;
        View r22 = this.p;
        com.yy.hiyo.bbs.base.bean.b r23 = ((com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.b.class)).w1().f();
        if (r23 != null) goto L110;
        int r24 = 8;
    L115:
        r22.setVisibility(r24);
        this.p.setOnClickListener(new o());
        goto L116
    L110:
        if (r23.d() <= 0) goto L112;
        int r25 = 0;
    L113:
        r24 = Integer.valueOf(r25).intValue();
        goto L115
    L112:
        r25 = 8;
        goto L113
    L65:
        r2 = this.d;
        r7 = -1;
        goto L66
    L34:
        this.h.setTextSize(16.0f);
        this.i.setVisibility(0);
        ArrayList<Long> r26 = r14.t();
        if (r26 != null) goto L37;
    L40:
        boolean r27 = true;
    L41:
        if (r27 == true) goto L43;
    L56:
        int r28 = R.string.tips_at_time_ago_from;
    L58:
        if (r14.z() != SourceType.GroupSpace.getValue()) goto L60;
        d0 r29 = d0.a;
        String r30 = String.format(x0.k(R.string.title_channel_post) + ": %s", Arrays.copyOf(new Object[]{r14.g()}, 1));
        Intrinsics.checkNotNullExpressionValue(r30, "format(format, *args)");
    L61:
        this.i.setText(x0.l(r28, new Object[]{com.yy.hiyo.bbs.base.f.a.b(Long.valueOf(r14.H())), r30}));
        goto L62
    L60:
        r30 = x0.k(R.string.title_channel_square);
        goto L61
    L43:
        if (r14.d() != 0) goto L56;
        int r31 = r14.I();
        if (r31 == 0) goto L55;
        if (r31 == 1) goto L54;
        if (r31 != 2) goto L50;
        r28 = R.string.tips_reply_time_ago_from;
        goto L58
    L50:
        if (r31 == 1000) goto L52;
        r28 = R.string.tips_post_source;
        goto L58
    L52:
        r28 = R.string.tips_followed_time_ago_from;
        goto L58
    L54:
        r28 = R.string.tips_commented_time_ago_from;
        goto L58
    L55:
        r28 = R.string.tips_likes_time_ago_from;
        goto L58
    L37:
        if (r26.isEmpty() == true) goto L40;
        r27 = false;
        goto L41
    L30:
        r0 = this.g;
        r4 = r14.u();
        goto L31
    L7:
        int r32 = Integer.MAX_VALUE;
        if (r14.J() == 0) goto L11;
        YYTextView r33 = this.h;
    L10:
        r33.setMaxLines(r32);
        com.yy.base.imageloader.g.R(this.f, r14.e(), R.drawable.icon_avatar_default_female);
        goto L27
    L11:
        String r34 = r14.w();
        if (r34 != null) goto L14;
    L17:
        boolean r35 = true;
    L18:
        if (r35 == false) goto L21;
        com.yy.base.imageloader.g.R(this.f, r14.e(), R.drawable.icon_avatar_default_female);
        this.h.setMaxLines(5);
        goto L27
    L21:
        if (r14.F() != 0) goto L24;
        r33 = this.h;
        goto L10
    L24:
        if (r14.F() >= 0) goto L26;
        r33 = this.h;
        r32 = 3;
        goto L10
    L26:
        r33 = this.h;
        r32 = r14.F();
        goto L10
    L14:
        if (r34.length() == 0) goto L17;
        r35 = false;
        goto L18
    }

    public final void R(@Nullable com.yy.hiyo.bbs.bussiness.notice.listener.b r1) {
        this.c = r1;
    }

    @KvoMethodAnnotation(name = "medalInfoList", sourceClass = UserBBSMedalInfo.class, thread = 1)
    public void onUserMedalList(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        UserBBSMedalInfo r0 = this.v;
        if (r0 == null) goto L5;
        Long r1 = Long.valueOf(r0.uid);
    L6:
        J(r1, false, true, r4);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        this.u.a();
        UserBBSMedalInfo r0 = this.v;
        if (r0 == null) goto L5;
        this.u.d(r0);
    L5:
        RelationInfo r1 = this.b;
        if (r1 == null) goto L9;
        this.u.d(r1);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.u.a();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(BbsNoticeDBBean r1) {
        M(r1);
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void updateFollowStatus(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        this.b = (RelationInfo) r2.t();
        U();
    }
}
