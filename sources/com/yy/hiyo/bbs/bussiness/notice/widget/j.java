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
import com.yy.base.memoryrecycle.views.YYView;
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
public final class j extends BaseItemBinder.ViewHolder<com.yy.hiyo.bbs.bussiness.notice.a> {

    @Nullable
    private RelationInfo b;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.notice.listener.a c;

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
    private YYView k;

    @NotNull
    private RecycleImageView l;

    @NotNull
    private YYTextView m;

    @NotNull
    private HagoOfficialLabel n;

    @NotNull
    private YYLinearLayout o;

    @NotNull
    private TextView p;

    @NotNull
    private View q;

    @NotNull
    private MultiAvatarView r;

    @NotNull
    private RecycleImageView s;

    @NotNull
    private YYTextView t;

    @NotNull
    private LinearLayout u;

    @NotNull
    private YYTextView v;

    @NotNull
    private final com.yy.base.event.kvo.helper.a w;

    @Nullable
    private UserBBSMedalInfo x;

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
        final /* synthetic */ j a;
        final /* synthetic */ boolean b;
        final /* synthetic */ BbsNoticeDBBean c;
        final /* synthetic */ boolean d;
        final /* synthetic */ com.yy.base.event.kvo.b e;

        b(j r1, boolean r2, BbsNoticeDBBean r3, boolean r4, com.yy.base.event.kvo.b r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r5) {
            if (r5 == false) goto L4;
            j.H(this.a);
            return;
        L4:
            j.E(this.a, this.b, this.c, this.d, this.e);
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            j.E(this.a, this.b, this.c, this.d, this.e);
        }
    }

    @SourceDebugExtension
    public static final class c implements a0 {
        final /* synthetic */ j a;

        c(j r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r10, @Nullable List<UserInfoKS> r11) {
            if (r11 == null) goto L34;
            YYLinearLayout r0 = j.F(this.a);
            if (r0 == null) goto L8;
            r0.setVisibility(0);
        L8:
            YYLinearLayout r1 = j.F(this.a);
            if (r1 == null) goto L11;
            r1.removeAllViews();
        L11:
            ViewGroup.LayoutParams r2 = j.G(this.a).getLayoutParams();
            Intrinsics.f(r2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            int r12 = w0.d(53.0f);
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r2)).topMargin = r12;
            LinkedHashSet r13 = new LinkedHashSet();
            j r3 = this.a;
            Iterator<T> r4 = r11.iterator();
        L13:
            if (r4.hasNext() == false) goto L46;
            UserInfoKS r5 = (UserInfoKS) r4.next();
            if (r13.contains(Long.valueOf(r5.uid)) == true) goto L13;
            r13.add(Long.valueOf(r5.uid));
            Context r6 = null;
            if (j.F(r3).getChildCount() < 5) goto L18;
            if (j.F(r3).getChildCount() != 5) goto L13;
            YYLinearLayout r7 = j.F(r3);
            if (r7 == null) goto L30;
            r6 = r7.getContext();
        L30:
            CircleImageView r8 = new CircleImageView(r6);
            j.F(r3).addView(r8);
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
            YYLinearLayout r14 = j.F(r3);
            if (r14 == null) goto L21;
            r6 = r14.getContext();
        L21:
            CircleImageView r15 = new CircleImageView(r6);
            j.F(r3).addView(r15);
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
            ViewGroup.LayoutParams r17 = j.G(this.a).getLayoutParams();
            Intrinsics.f(r17, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            int r18 = w0.d(21.0f);
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r17)).topMargin = r18;
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    public j(@NotNull View r3) {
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
        View r7 = r3.findViewById(R.id.coverView);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.coverView)");
        this.k = (YYView) r7;
        View r8 = r3.findViewById(R.id.playIv);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.playIv)");
        this.l = (RecycleImageView) r8;
        View r9 = r3.findViewById(R.id.p_content_tv);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.p_content_tv)");
        this.m = (YYTextView) r9;
        View r10 = r3.findViewById(R.id.lbnli_bbs_logo);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.lbnli_bbs_logo)");
        this.n = (HagoOfficialLabel) r10;
        View r11 = r3.findViewById(R.id.ll_bbs_notice_user);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.ll_bbs_notice_user)");
        this.o = (YYLinearLayout) r11;
        View r12 = r3.findViewById(R.id.follow_icon);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.follow_icon)");
        this.p = (TextView) r12;
        View r13 = r3.findViewById(R.id.create_new_tag);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.create_new_tag)");
        this.q = r13;
        View r14 = r3.findViewById(R.id.avatarsInvite);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.id.avatarsInvite)");
        this.r = (MultiAvatarView) r14;
        View r15 = r3.findViewById(R.id.iv_gender);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.iv_gender)");
        this.s = (RecycleImageView) r15;
        View r16 = r3.findViewById(R.id.tv_age_and_relation);
        Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.id.tv_age_and_relation)");
        this.t = (YYTextView) r16;
        View r17 = r3.findViewById(R.id.nick_layout);
        Intrinsics.checkNotNullExpressionValue(r17, "itemView.findViewById(R.id.nick_layout)");
        this.u = (LinearLayout) r17;
        View r18 = r3.findViewById(R.id.tv_more);
        Intrinsics.checkNotNullExpressionValue(r18, "itemView.findViewById(R.id.tv_more)");
        this.v = (YYTextView) r18;
        this.w = new com.yy.base.event.kvo.helper.a(this);
        r3.setOnClickListener(new f(this));
        this.n.setOnClickListener(new g(this));
        this.o.setOnClickListener(new h(this));
    }

    public static /* synthetic */ void A(j r0, View r1) {
        V(r0, r1);
    }

    private static final void B(j r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.getData().b() <= 0) goto L5;
        boolean r5 = true;
    L6:
        com.yy.hiyo.bbs.bussiness.notice.listener.a r1 = r3.c;
        if (r1 == null) goto L9;
        r1.R1(r3.getData().a().get(0));
    L9:
        if (r5 == true) goto L11;
        r3.d.setBackgroundColor(com.yy.base.utils.i.e("#ffffffff"));
    L11:
        com.yy.hiyo.bbs.bussiness.notice.a r6 = r3.getData();
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        r3.N(r6);
        return;
    L5:
        r5 = false;
        goto L6
    }

    private static final void C(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.appbase.user.d.a(r0.n);
    }

    private static final void D(j r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.bbs.bussiness.notice.listener.a r3 = r1.c;
        if (r3 == null) goto L6;
        r3.z0(r1.getData().a().get(0));
        return;
    }

    public static final /* synthetic */ void E(j r0, boolean r1, BbsNoticeDBBean r2, boolean r3, com.yy.base.event.kvo.b r4) {
        r0.I(r1, r2, r3, r4);
    }

    public static final /* synthetic */ YYLinearLayout F(j r0) {
        return r0.o;
    }

    public static final /* synthetic */ YYTextView G(j r0) {
        return r0.i;
    }

    public static final /* synthetic */ void H(j r0) {
        r0.U();
    }

    private final void I(boolean r2, BbsNoticeDBBean r3, boolean r4, com.yy.base.event.kvo.b r5) {
        if (r2 == false) goto L13;
        if (r3 == null) goto L5;
        ArrayList<Long> r6 = r3.p();
    L6:
        if (r6 != null) goto L8;
    L11:
        this.n.setVisibility(8);
    L12:
        this.n.setOnClickListener(new e(this));
        goto L13
    L8:
        if (r3.p().size() != 1) goto L11;
        this.n.setVisibility(0);
        Long r7 = r3.p().get(0);
        Intrinsics.checkNotNullExpressionValue(r7, "data.likeUserUidList[0]");
        UserBBSMedalInfo r8 = UserBBSMedalInfo.info(r7.longValue());
        this.x = r8;
        this.w.d(r8);
        goto L12
    L5:
        r6 = null;
    L13:
        if (r4 == false) goto L17;
        if (r5 == null) goto L18;
        L(r5);
        return;
    L18:
        return;
    }

    private static final void J(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.appbase.user.d.a(r0.n);
    }

    private final void K(Long r10, boolean r11, BbsNoticeDBBean r12, boolean r13, com.yy.base.event.kvo.b r14) {
        if (r10 == null) goto L4;
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r10.longValue(), new b(this, r11, r12, r13, r14));
        return;
    L4:
        I(r11, r12, r13, r14);
    }

    private final void M(boolean r18) {
        List r2 = com.yy.base.utils.json.a.i(getData().a().get(0).l(), String.class);
        List<com.yy.appbase.data.e> r4 = com.yy.base.utils.json.a.i(getData().a().get(0).m(), com.yy.appbase.data.e.class);
        Intrinsics.checkNotNullExpressionValue(r4, "friendData");
        if ((!r4.isEmpty()) == true) goto L5;
        return;
    L5:
        if (r4.get(0).a() != 1) goto L9;
        int r5 = R.string.invite_friend_platform_phone;
    L7:
        String r6 = x0.k(r5);
        if (r2.size() <= 1) goto L15;
        MultiAvatarView r8 = this.r;
        Intrinsics.checkNotNullExpressionValue(r2, "avatars");
        r8.setUrls(kotlin.collections.r.D0(kotlin.collections.r.N0(r2, 2)));
        this.r.setVisibility(0);
        this.f.setVisibility(4);
    L16:
        if (r18 == false) goto L18;
        String r3 = "#0B0505";
    L19:
        int r7 = com.yy.base.utils.i.e(r3);
        if (r4.size() != 1) goto L25;
        String r11 = x0.l(R.string.invite_friend_content_single, new Object[]{r6, r4.get(0).b()});
        SpannableString r9 = new SpannableString(r11);
        Intrinsics.checkNotNullExpressionValue(r11, "text");
        int r10 = kotlin.text.h.h0(r11, r4.get(0).b(), 0, false, 6, null);
        r9.setSpan(new a(r4.get(0).c()), r10, r4.get(0).b().length() + r10, 18);
        r9.setSpan(new ForegroundColorSpan(r7), r10, r4.get(0).b().length() + r10, 18);
        if (r18 == true) goto L32;
        r9.setSpan(new StyleSpan(1), r10, r4.get(0).b().length() + r10, 18);
    L32:
        this.h.setMovementMethod(com.yy.framework.core.ui.p.b());
        this.h.setText(r9);
        return;
    L25:
        if (r4.size() != 2) goto L29;
        String r12 = x0.l(R.string.invite_friend_content_much, new Object[]{r6, r4.get(0).b(), r4.get(1).b()});
        r9 = new SpannableString(r12);
    L27:
        Intrinsics.checkNotNullExpressionValue(r12, "text");
        S(r4, r12, r9, r18);
        goto L32
    L29:
        if (r4.size() < 3) goto L31;
        r12 = x0.l(R.string.invite_friend_content_more, new Object[]{r6, r4.get(0).b(), r4.get(1).b(), Integer.valueOf(r4.size() - 2)});
        r9 = new SpannableString(r12);
        goto L27
    L31:
        r9 = new SpannableString("");
        goto L32
    L18:
        r3 = "#000505";
        goto L19
    L15:
        com.yy.base.imageloader.g.R(this.f, (String) r2.get(0), R.drawable.icon_avatar_default_female);
        this.r.setVisibility(8);
        this.f.setVisibility(0);
        goto L16
    L9:
        if (r4.get(0).a() != 2) goto L11;
        r5 = R.string.invite_friend_platform_facebook;
        goto L7
    L11:
        r5 = R.string.invite_friend_platform_zalo;
        goto L7
    }

    private static final void O(BbsNoticeDBBean r8, View r9) {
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

    private static final void P(BbsNoticeDBBean r0, j r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r3 = r0.M();
        com.yy.hiyo.bbs.bussiness.notice.listener.a r4 = r1.c;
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

    private static final void Q(View r5) {
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.g, new com.yy.hiyo.bbs.bussiness.tag.tagcreate.c(com.yy.hiyo.bbs.bussiness.tag.tagcreate.h.a.a, null, 2, null));
        b1.a.R0();
    }

    private static final void R(j r0, com.yy.hiyo.bbs.bussiness.notice.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$atAllNoticeListBean");
        com.yy.hiyo.bbs.bussiness.notice.listener.a r3 = r0.c;
        if (r3 == null) goto L6;
        r3.S1(r1);
        return;
    }

    private final void S(List<com.yy.appbase.data.e> r12, String r13, SpannableString r14, boolean r15) {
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

    private final void U() {
        this.n.setVisibility(0);
        this.n.setOnClickListener(new i(this));
    }

    private static final void V(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.appbase.user.d.b(r0.n);
    }

    private final void W() {
        int r1 = 0;
        BbsNoticeDBBean r0 = getData().a().get(0);
        ArrayList<Long> r2 = r0.p();
        boolean r3 = true;
        if (r2 != null) goto L5;
    L8:
        boolean r4 = true;
    L9:
        if (r4 == false) goto L33;
        RelationInfo r5 = this.b;
        if (r5 != null) goto L13;
    L21:
        int r6 = 0;
    L22:
        YYTextView r7 = this.t;
        if (r0.c() != 0) goto L28;
        if (r6 != 0) goto L26;
        String r8 = "";
    L31:
        r7.setText(r8);
        goto L33
    L26:
        StringBuilder r9 = new StringBuilder();
        r9.append(' ');
    L27:
        r9.append(x0.k(r6));
        r8 = r9.toString();
        goto L31
    L28:
        if (r6 != 0) goto L30;
        r8 = String.valueOf(r0.c());
        goto L31
    L30:
        r9 = new StringBuilder();
        r9.append(r0.c());
        r9.append(", ");
        goto L27
    L13:
        if (r5.isFriend() == false) goto L16;
        r6 = R.string.friend;
        goto L22
    L16:
        if (r5.isFollow() == false) goto L19;
        r6 = R.string.string_following;
        goto L22
    L19:
        if (r5.isFan() == false) goto L21;
        r6 = R.string.title_follower;
    L33:
        if (r0.O() == false) goto L45;
        RelationInfo r10 = this.b;
        if (r10 != null) goto L37;
    L39:
        r3 = false;
    L40:
        if (r3 == true) goto L45;
        if (com.yy.base.utils.r.f(r0.p()) == false) goto L45;
        TextView r11 = this.p;
    L46:
        r11.setVisibility(r1);
        return;
    L37:
        if (r10.isFollow() != true) goto L39;
    L45:
        r11 = this.p;
        r1 = 8;
        goto L46
    L5:
        if (r2.isEmpty() == true) goto L8;
        r4 = false;
        goto L9
    }

    public static /* synthetic */ void s(j r0, com.yy.hiyo.bbs.bussiness.notice.a r1, View r2) {
        R(r0, r1, r2);
    }

    public static /* synthetic */ void t(j r0, View r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void u(BbsNoticeDBBean r0, View r1) {
        O(r0, r1);
    }

    public static /* synthetic */ void v(j r0, View r1) {
        J(r0, r1);
    }

    public static /* synthetic */ void w(j r0, View r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void x(j r0, View r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void y(View r0) {
        Q(r0);
    }

    public static /* synthetic */ void z(BbsNoticeDBBean r0, j r1, View r2) {
        P(r0, r1, r2);
    }

    public final void L(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        if (getData().a().get(0) != null) goto L6;
        return;
    L6:
        if (getData().a().get(0).p() != null) goto L8;
    L14:
        this.n.setVisibility(8);
        return;
    L8:
        if (getData().a().get(0).p().size() != 1) goto L14;
        Object r6 = r5.n(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(r6, "event.caseNewValue(ArrayList<MedalInfo>())");
        ArrayList r7 = (ArrayList) r6;
        if (r7.isEmpty() == true) goto L14;
        this.n.setVisibility(0);
        HagoOfficialLabel r0 = this.n;
        Object r8 = r7.get(0);
        Intrinsics.f(r8, "null cannot be cast to non-null type net.ihago.medal.srv.mgr.MedalInfo");
        com.yy.base.imageloader.g.Q(r0, ((MedalInfo) r8).url);
    }

    public void N(@NotNull final com.yy.hiyo.bbs.bussiness.notice.a r15) {
        Intrinsics.checkNotNullParameter(r15, "atAllNoticeListBean");
        super.setData(r15);
        YYTextView r0 = this.v;
        if (r15.b() <= 1) goto L5;
        String r1 = x0.l(R.string.tips_check_unread_at_all_fans, new Object[]{Integer.valueOf(r15.b() - 1)});
    L6:
        r0.setText(r1);
        this.v.setOnClickListener(new com.yy.hiyo.bbs.bussiness.notice.widget.a(this, r15));
        List<BbsNoticeDBBean> r16 = r15.a();
        Long r2 = null;
        if (r16 == null) goto L9;
        final BbsNoticeDBBean r17 = r16.get(0);
    L10:
        if (r17 != null) goto L12;
        return;
    L12:
        if (r17.K() != 10) goto L16;
        this.h.setMaxLines(6);
        this.f.setImageDrawable(x0.e(R.drawable.icon_public_msg_avatar));
        if (p1.E(r17.e()) == true) goto L36;
        com.yy.base.imageloader.g.Q(this.f, r17.e());
    L36:
        this.f.setOnClickListener(new com.yy.hiyo.bbs.bussiness.notice.widget.b(r17, this));
        if (r17.n() != 2) goto L39;
        YYTextView r3 = this.g;
        String r5 = r17.G();
    L40:
        r3.setText(r5);
        if (r17.M() == false) goto L43;
        this.i.setVisibility(8);
        this.h.setTextSize(12.0f);
    L71:
        this.h.setText(r17.j());
        ViewGroup.LayoutParams r4 = this.i.getLayoutParams();
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r4)).topMargin = w0.d(21.0f);
        if (r17.R() == true) goto L74;
        View r6 = this.d;
        int r8 = com.yy.base.utils.i.e("#fffff9e8");
    L75:
        r6.setBackgroundColor(r8);
        this.m.setVisibility(8);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        this.o.setVisibility(8);
        this.q.setVisibility(8);
        if (r17.n() != 1) goto L79;
    L77:
        this.m.setVisibility(8);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.l.setVisibility(8);
    L121:
        this.p.setBackgroundResource(R.drawable.bg_follow_base);
        this.p.setTypeface(FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        this.p.setText(this.itemView.getContext().getString(R.string.string_follow));
        if (com.yy.base.utils.r.f(r17.p()) == false) goto L141;
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L128;
        com.yy.hiyo.relation.base.a r9 = (com.yy.hiyo.relation.base.a) r7.U(com.yy.hiyo.relation.base.a.class);
        if (r9 == null) goto L128;
        RelationInfo r10 = r9.zE(r17.K());
    L129:
        this.b = r10;
        if (r10 == null) goto L132;
        this.w.d(r10);
    L132:
        YYTextView r11 = this.t;
        if (r17.c() != 0) goto L135;
        String r12 = "";
    L136:
        r11.setText(r12);
        com.yy.weight.extensions.k.Y(this.t);
        com.yy.weight.extensions.k.Y(this.s);
        RecycleImageView r13 = this.s;
        if (r17.E() != 0) goto L139;
        int r14 = R.drawable.icon_bbs_filter_female;
    L140:
        r13.setImageResource(r14);
    L143:
        if (r17.O() == false) goto L149;
        this.p.setOnClickListener(new d(r17));
        if (com.yy.base.utils.r.f(r17.p()) == false) goto L147;
        this.p.setVisibility(0);
        W();
    L148:
        this.h.setTextSize(12.0f);
        YYTextView r18 = this.h;
        String r19 = "#999999";
    L150:
        r18.setTextColor(com.yy.base.utils.i.e(r19));
        UserBBSMedalInfo r20 = this.x;
        if (r20 == null) goto L153;
        r2 = Long.valueOf(r20.uid);
    L153:
        K(r2, true, r17, false, null);
        com.yy.appbase.kvomodule.module.c r21 = (com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        if (r21 == null) goto L165;
        r21.z(r17.p(), new c(this));
        return;
    L165:
        return;
    L147:
        this.p.setVisibility(8);
        this.h.setText(x0.l(R.string.title_short_follow_other, new Object[]{Integer.valueOf(com.yy.base.utils.r.t(r17.p()))}));
        goto L148
    L149:
        this.p.setVisibility(8);
        this.h.setTextSize(16.0f);
        r18 = this.h;
        r19 = "#0b0505";
        goto L150
    L139:
        r14 = R.drawable.icon_bbs_filter_male;
        goto L140
    L135:
        r12 = String.valueOf(r17.c());
    L128:
        r10 = null;
        goto L129
    L141:
        com.yy.weight.extensions.k.J(this.t);
        com.yy.weight.extensions.k.E(this.s);
        goto L143
    L79:
        if (r17.M() == false) goto L82;
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        this.u.setVisibility(8);
        M(r17.R());
        goto L121
    L82:
        if (r17.T() == false) goto L101;
        this.m.setVisibility(0);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        if (r17.t() != null) goto L86;
    L99:
        this.m.setText(r17.k());
        goto L121
    L86:
        if (r17.t().size() == 0) goto L99;
        if (r17.S() == false) goto L99;
        SpannableStringBuilder r22 = new SpannableStringBuilder();
        r22.append(EmojiManager.INSTANCE.getExpressionString(r17.j()));
        ArrayList<Integer> r23 = r17.r();
        Intrinsics.checkNotNullExpressionValue(r23, "data.mentionedIndexList");
        Iterator<T> r24 = r23.iterator();
    L92:
        if (r24.hasNext() == false) goto L98;
        Integer r25 = (Integer) r24.next();
        String r26 = r17.s().get(r17.r().indexOf(r25));
        ForegroundColorSpan r110 = new ForegroundColorSpan(com.yy.base.utils.i.e("#0091ff"));
        Intrinsics.checkNotNullExpressionValue(r25, "it");
        if (r25.intValue() >= r17.j().length()) goto L92;
        if ((r25.intValue() + ('@' + r26).length()) > r17.j().length()) goto L92;
        r22.setSpan(r110, r25.intValue(), r25.intValue() + ('@' + r26).length(), 33);
        goto L92
    L98:
        this.h.setText(r22);
        this.m.setVisibility(8);
        goto L121
    L101:
        if (r17.L() == false) goto L105;
        this.m.setVisibility(8);
        this.j.setVisibility(0);
        this.k.setVisibility(8);
        this.l.setVisibility(8);
    L103:
        com.yy.base.imageloader.g.Q(this.j, r17.k());
        goto L121
    L105:
        if (r17.U() == false) goto L108;
        this.m.setVisibility(8);
        this.j.setVisibility(0);
        this.k.setVisibility(0);
        this.l.setVisibility(0);
        goto L103
    L108:
        if (r17.V() == true) goto L77;
        if (r17.J() != 2) goto L121;
        View r27 = this.q;
        com.yy.hiyo.bbs.base.bean.b r28 = ((com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.b.class)).w1().f();
        if (r28 != null) goto L115;
        int r29 = 8;
    L120:
        r27.setVisibility(r29);
        this.q.setOnClickListener(new com.yy.hiyo.bbs.bussiness.notice.widget.c());
        goto L121
    L115:
        if (r28.d() <= 0) goto L117;
        int r30 = 0;
    L118:
        r29 = Integer.valueOf(r30).intValue();
        goto L120
    L117:
        r30 = 8;
        goto L118
    L74:
        r6 = this.d;
        r8 = -1;
        goto L75
    L43:
        this.h.setTextSize(16.0f);
        this.i.setVisibility(0);
        ArrayList<Long> r31 = r17.t();
        if (r31 != null) goto L46;
    L49:
        boolean r32 = true;
    L50:
        if (r32 == true) goto L52;
    L65:
        int r33 = R.string.tips_at_time_ago_from;
    L67:
        if (r17.z() != SourceType.GroupSpace.getValue()) goto L69;
        d0 r34 = d0.a;
        String r35 = String.format(x0.k(R.string.title_channel_post) + ": %s", Arrays.copyOf(new Object[]{r17.g()}, 1));
        Intrinsics.checkNotNullExpressionValue(r35, "format(format, *args)");
    L70:
        this.i.setText(x0.l(r33, new Object[]{com.yy.hiyo.bbs.base.f.a.b(Long.valueOf(r17.H())), r35}));
        goto L71
    L69:
        r35 = x0.k(R.string.title_channel_square);
        goto L70
    L52:
        if (r17.d() != 0) goto L65;
        int r36 = r17.I();
        if (r36 == 0) goto L64;
        if (r36 == 1) goto L63;
        if (r36 != 2) goto L59;
        r33 = R.string.tips_reply_time_ago_from;
        goto L67
    L59:
        if (r36 == 1000) goto L61;
        r33 = R.string.tips_post_source;
        goto L67
    L61:
        r33 = R.string.tips_followed_time_ago_from;
        goto L67
    L63:
        r33 = R.string.tips_commented_time_ago_from;
        goto L67
    L64:
        r33 = R.string.tips_likes_time_ago_from;
        goto L67
    L46:
        if (r31.isEmpty() == true) goto L49;
        r32 = false;
        goto L50
    L39:
        r3 = this.g;
        r5 = r17.u();
        goto L40
    L16:
        int r37 = Integer.MAX_VALUE;
        if (r17.J() == 0) goto L20;
        YYTextView r38 = this.h;
    L19:
        r38.setMaxLines(r37);
        com.yy.base.imageloader.g.R(this.f, r17.e(), R.drawable.icon_avatar_default_female);
        goto L36
    L20:
        String r39 = r17.w();
        if (r39 != null) goto L23;
    L26:
        boolean r40 = true;
    L27:
        if (r40 == false) goto L30;
        com.yy.base.imageloader.g.R(this.f, r17.e(), R.drawable.icon_avatar_default_female);
        this.h.setMaxLines(5);
        goto L36
    L30:
        if (r17.F() != 0) goto L33;
        r38 = this.h;
        goto L19
    L33:
        if (r17.F() >= 0) goto L35;
        r38 = this.h;
        r37 = 3;
        goto L19
    L35:
        r38 = this.h;
        r37 = r17.F();
        goto L19
    L23:
        if (r39.length() == 0) goto L26;
        r40 = false;
        goto L27
    L9:
        r17 = null;
        goto L10
    L5:
        r1 = x0.k(R.string.tips_check_all_at_all_fans);
        goto L6
    }

    public final void T(@Nullable com.yy.hiyo.bbs.bussiness.notice.listener.a r1) {
        this.c = r1;
    }

    @KvoMethodAnnotation(name = "medalInfoList", sourceClass = UserBBSMedalInfo.class, thread = 1)
    public void onUserMedalList(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        UserBBSMedalInfo r0 = this.x;
        if (r0 == null) goto L5;
        Long r1 = Long.valueOf(r0.uid);
    L6:
        K(r1, false, null, true, r8);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        this.w.a();
        UserBBSMedalInfo r0 = this.x;
        if (r0 == null) goto L5;
        this.w.d(r0);
    L5:
        RelationInfo r1 = this.b;
        if (r1 == null) goto L9;
        this.w.d(r1);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.w.a();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.bbs.bussiness.notice.a r1) {
        N(r1);
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void updateFollowStatus(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        this.b = (RelationInfo) r2.t();
        W();
    }
}
