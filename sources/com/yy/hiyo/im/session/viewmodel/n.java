package com.yy.hiyo.im.session.viewmodel;

import android.graphics.Typeface;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.databinding.BindingAdapter;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.appbase.util.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.model.SearchFriend;
import com.yy.hiyo.im.session.model.e0;
import com.yy.hiyo.im.session.model.j0;
import com.yy.hiyo.im.session.model.k0;
import com.yy.hiyo.im.session.ui.widget.MutipleAvatarView;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.hiyo.relation.base.potential.UserLabel;
import com.yy.hiyo.relation.base.symbol.FriendSymbolView;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class n {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "contacter_create_channel_but_click"));
            Message r4 = Message.obtain();
            r4.what = com.yy.appbase.a.d.G;
            com.yy.hiyo.channel.base.bean.create.a r0 = com.yy.hiyo.channel.base.bean.create.a.b("", com.yy.hiyo.channel.base.bean.create.a.b.g);
            r0.t = 3;
            r4.obj = r0;
            v.r().v(r4);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            z.i().l(y.a(a0.I));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028337").p("function_id", "ent_click").p("ent_id", "2"));
        }
    }

    class c implements com.yy.appbase.service.callback.d {
        final /* synthetic */ HagoOfficialLabel a;

        c(HagoOfficialLabel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            if (r2 == false) goto L4;
            HagoOfficialLabel r3 = this.a;
            int r0 = 0;
        L5:
            r3.setVisibility(r0);
            return;
        L4:
            r3 = this.a;
            r0 = 8;
            goto L5
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            this.a.setVisibility(8);
        }
    }

    class d implements com.yy.base.callback.a<Integer> {
        final /* synthetic */ com.yy.hiyo.relation.base.potential.a a;
        final /* synthetic */ long b;
        final /* synthetic */ YYTextView c;

        class a implements com.yy.base.callback.a<UserLabel> {
            final /* synthetic */ Integer a;
            final /* synthetic */ d b;

            a(d r1, Integer r2) {
                this.b = r1;
                this.a = r2;
            }

            public void a(UserLabel r3) {
                if (r3.getHighDevice() == false) goto L7;
                this.b.c.setVisibility(0);
                YYTextView r4 = this.b.c;
                String r0 = "📱";
            L5:
                r4.setText(r0);
                return;
            L7:
                if (r3.getCafe() == true) goto L9;
            L11:
                this.b.c.setVisibility(8);
                return;
            L9:
                if (this.a.intValue() <= 1) goto L11;
                this.b.c.setVisibility(0);
                r4 = this.b.c;
                r0 = "☕️";
                goto L5
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(UserLabel r1) {
                a(r1);
            }
        }

        d(com.yy.hiyo.relation.base.potential.a r1, long r2, YYTextView r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        public void a(Integer r5) {
            if (this.a.fL(r5.intValue()) == false) goto L5;
            new ArrayList().add(Long.valueOf(this.b));
            this.a.Xw(this.b, new a(this, r5));
            return;
        L5:
            this.c.setVisibility(8);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Integer r1) {
            a(r1);
        }
    }

    class e implements com.yy.base.callback.a<Integer> {
        final /* synthetic */ com.yy.hiyo.relation.base.potential.a a;
        final /* synthetic */ Long b;
        final /* synthetic */ YYTextView c;

        class a implements com.yy.base.callback.a<UserLabel> {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            public void a(UserLabel r4) {
                if (r4.getAcList().isEmpty() == false) goto L5;
            L4:
                this.a.c.setVisibility(8);
                return;
            L5:
                this.a.c.setVisibility(0);
                StringBuilder r0 = new StringBuilder();
                Iterator<String> r5 = r4.getAcList().iterator();
            L7:
                if (r5.hasNext() == false) goto L10;
                r0.append(r5.next());
                goto L7
            L10:
                if (TextUtils.isEmpty(r0) == true) goto L4;
                this.a.c.setText(r0);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(UserLabel r1) {
                a(r1);
            }
        }

        e(com.yy.hiyo.relation.base.potential.a r1, Long r2, YYTextView r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(Integer r4) {
            if (this.a.UH(r4.intValue()) == false) goto L5;
            new ArrayList().add(this.b);
            this.a.Xw(this.b.longValue(), new a(this));
            return;
        L5:
            this.c.setVisibility(8);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Integer r1) {
            a(r1);
        }
    }

    class f implements com.yy.appbase.service.callback.d {
        final /* synthetic */ RecycleImageView a;
        final /* synthetic */ j0 b;

        f(RecycleImageView r1, j0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            if (r2 == false) goto L4;
            this.a.setVisibility(0);
            return;
        L4:
            n.L(this.a, this.b);
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            n.L(this.a, this.b);
        }
    }

    class g implements com.yy.appbase.service.callback.d {
        final /* synthetic */ RecycleImageView a;

        g(RecycleImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r1) {
            if (r1 == true) goto L5;
            n.M(this.a);
            return;
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            n.M(this.a);
        }
    }

    class h implements View.OnClickListener {
        final /* synthetic */ RecycleImageView a;

        h(RecycleImageView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            com.yy.appbase.user.d.a(this.a);
        }
    }

    class i implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ String a;

        i(String r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(RelationInfo r4) {
            if (r4.isFollow() == true) goto L5;
            com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
            String r2 = "follow_click";
        L6:
            com.yy.yylite.commonbase.hiido.i.O(r5.p("function_id", r2).p("follow_enter_type", this.a));
            return false;
        L5:
            r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
            r2 = "no_follow_click";
            goto L6
        }
    }

    class j implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ String a;

        j(String r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(RelationInfo r4) {
            if (r4.isFollow() == true) goto L5;
            com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
            String r2 = "follow_click";
        L6:
            com.yy.yylite.commonbase.hiido.i.O(r5.p("function_id", r2).p("follow_enter_type", this.a));
            return false;
        L5:
            r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
            r2 = "no_follow_click";
            goto L6
        }
    }

    class k implements View.OnTouchListener {
        k() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r2, MotionEvent r3) {
            int r4 = r3.getAction();
            if (r4 != 0) goto L5;
            float r5 = 0.6f;
        L11:
            r2.setAlpha(r5);
            return false;
        L5:
            if (r4 != 1) goto L7;
        L9:
            r5 = 1.0f;
            goto L11
        L7:
            if (r4 == 3) goto L9;
            return false;
        }
    }

    class l implements View.OnClickListener {
        final /* synthetic */ String a;
        final /* synthetic */ long b;

        l(String r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            if (this.a.equals("imRecentMatch") == false) goto L6;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023783").p("function_id", "head_click").p("opposite_uid", String.valueOf(this.b)));
        L6:
            if (this.a.equals("imContactUser") == false) goto L8;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023789").p("function_id", "enter_message_click"));
        L8:
            com.yy.appbase.im.b r0 = new com.yy.appbase.im.b(this.b, 0);
            if (ServiceManagerProxy.getService(com.yy.hiyo.im.r.class) == null) goto L12;
            ((com.yy.hiyo.im.r) ServiceManagerProxy.getService(com.yy.hiyo.im.r.class)).cJ(r0);
            return;
        }
    }

    class m implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ YYRelativeLayout a;

        m(YYRelativeLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void a() {
            YYRelativeLayout r0 = this.a;
            if (r0 == null) goto L5;
            r0.setVisibility(0);
            ViewGroup.LayoutParams r1 = this.a.getLayoutParams();
            r1.height = 0;
            this.a.setLayoutParams(r1);
            this.a.removeAllViews();
        L5:
            z.i().l(y.a(com.yy.hiyo.im.session.constant.b.e));
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(com.yy.socialplatformbase.data.a r2) {
            YYRelativeLayout r3 = this.a;
            if (r3 == null) goto L6;
            r3.setVisibility(0);
            ViewGroup.LayoutParams r4 = this.a.getLayoutParams();
            r4.width = -1;
            r4.height = -2;
            this.a.setLayoutParams(r4);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r1, String r2) {
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.im.session.viewmodel.n$n, reason: collision with other inner class name */
    class ViewOnClickListenerC1976n implements View.OnClickListener {
        final /* synthetic */ SearchFriend a;

        ViewOnClickListenerC1976n(SearchFriend r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r6) {
            if (this.a.getViewState() != 4) goto L6;
            v.r().a(com.yy.hiyo.relation.base.addfriend.a.b);
            return;
        L6:
            if (this.a == null) goto L10;
            ProfileReportBean r7 = new ProfileReportBean();
            r7.setUid(Long.valueOf(this.a.getUid()));
            r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.A()));
            r7.setExtObject(new com.yy.hiyo.im.session.base.data.g(this.a.getFromType(), this.a.getUid(), this.a.isFromIm()));
            r7.setSource(1);
            z.i().l(y.b(a0.R, r7));
            return;
        }
    }

    class o implements View.OnClickListener {
        o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
        }
    }

    class p implements View.OnClickListener {
        final /* synthetic */ ChatSession a;

        p(ChatSession r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r11) {
            ChatSession r12 = this.a;
            if (r12 != null) goto L5;
            return;
        L5:
            if ((r12 instanceof e0) == false) goto L51;
            StringBuilder r13 = new StringBuilder();
            r13.append(this.a.getUid());
            String r0 = "";
            r13.append("");
            String r14 = r13.toString();
            if (this.a.H() != null) goto L9;
        L13:
            ProfileReportBean r1 = new ProfileReportBean();
            r1.setUid(Long.valueOf(this.a.getUid()));
            r1.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.j()));
            r1.setSource(5);
            z.i().l(y.b(a0.R, r1));
            String r2 = "";
            String r4 = r2;
        L14:
            UserOnlineDBBean r5 = this.a.H();
            if (r5 != null) goto L17;
        L30:
            String r6 = "";
        L31:
            com.yy.hiyo.relation.base.a r7 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
            if (r7 == null) goto L40;
            Relation r3 = r7.zE(this.a.getUid()).getRelation();
            if (r3 != Relation.FOLLOW) goto L37;
            r0 = "2";
            goto L40
        L37:
            if (r3 != Relation.FRIEND) goto L39;
            r0 = "3";
            goto L40
        L39:
            r0 = "1";
        L40:
            String r8 = "20023781";
            com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_click").p(RemoteMessageConst.MSGTYPE, "2").p("message_uit_amount_unread", String.valueOf(this.a.E()));
            if (((e0) this.a).P0() <= 0) goto L43;
            String r10 = "1";
        L44:
            com.yy.yylite.commonbase.hiido.i.P(r9.p("is_include_no_action_strategy", r10).p("new_guide_strategy_type", String.valueOf(((e0) this.a).N0())).p("single_status", r6).p("user_indentity", r0).p("click_part", "1"));
            if (this.a.R() == false) goto L47;
            com.yy.yylite.commonbase.hiido.a r15 = com.yy.yylite.commonbase.hiido.a.o();
            r8 = "20023783";
        L48:
            com.yy.yylite.commonbase.hiido.i.O(r15.d(r8).p("function_id", "head_click").p("opposite_uid", r14).p("roomid", r2).p("gid", r4));
            return;
        L47:
            r15 = com.yy.yylite.commonbase.hiido.a.o();
            goto L48
        L43:
            r10 = "0";
            goto L44
        L17:
            if (r5.isOnline() == false) goto L30;
            if (r5.isInRoom() == false) goto L25;
            if ("radio_video".equals(r5.getChannelPlugin()) == false) goto L25;
            r6 = "3";
        L25:
            if (r5.isInRoom() == true) goto L27;
        L29:
            r6 = "1";
            goto L31
        L27:
            if ("radio_video".equals(r5.getChannelPlugin()) == false) goto L29;
            r6 = "2";
            goto L31
        L9:
            if (this.a.H().isInRoom() == false) goto L13;
            if (TextUtils.isEmpty(this.a.H().getChannelId()) == true) goto L13;
            EnterParam r16 = EnterParam.of(this.a.H().getChannelId()).Z(145).a0(new EntryInfo(FirstEntType.IM, "1", "2")).o0("follow_uid", r14).V();
            ((com.yy.hiyo.channel.base.t) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.t.class)).zd(r16);
            r2 = this.a.H().getChannelId();
            r4 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r2).R2().yf().getPluginId();
            goto L14
        }
    }

    class q implements View.OnClickListener {
        final /* synthetic */ ChatSession a;

        q(ChatSession r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r10) {
            ChatSession r11 = this.a;
            if (r11 != null) goto L5;
            return;
        L5:
            if ((r11 instanceof e0) == false) goto L44;
            String r12 = this.a.getUid() + "";
            ProfileReportBean r1 = new ProfileReportBean();
            r1.setUid(Long.valueOf(this.a.getUid()));
            r1.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.j()));
            r1.setSource(5);
            z.i().l(y.b(a0.R, r1));
            UserOnlineDBBean r2 = this.a.H();
            String r3 = "3";
            if (r2 != null) goto L9;
        L22:
            String r4 = "";
        L23:
            com.yy.hiyo.relation.base.a r5 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
            if (r5 == null) goto L32;
            Relation r6 = r5.zE(this.a.getUid()).getRelation();
            if (r6 != Relation.FOLLOW) goto L29;
            r3 = "2";
        L33:
            String r7 = "20023781";
            com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_click").p(RemoteMessageConst.MSGTYPE, "2").p("message_uit_amount_unread", String.valueOf(this.a.E()));
            if (((e0) this.a).P0() <= 0) goto L36;
            String r9 = "1";
        L37:
            com.yy.yylite.commonbase.hiido.i.P(r8.p("is_include_no_action_strategy", r9).p("new_guide_strategy_type", String.valueOf(((e0) this.a).N0())).p("single_status", r4).p("user_indentity", r3).p("click_part", "1"));
            if (this.a.R() == false) goto L40;
            com.yy.yylite.commonbase.hiido.a r13 = com.yy.yylite.commonbase.hiido.a.o();
            r7 = "20023783";
        L41:
            com.yy.yylite.commonbase.hiido.i.O(r13.d(r7).p("function_id", "head_click").p("opposite_uid", r12).p("roomid", "").p("gid", ""));
            return;
        L40:
            r13 = com.yy.yylite.commonbase.hiido.a.o();
            goto L41
        L36:
            r9 = "0";
            goto L37
        L29:
            if (r6 == Relation.FRIEND) goto L33;
            r3 = "1";
            goto L33
        L32:
            r3 = "";
            goto L33
        L9:
            if (r2.isOnline() == false) goto L22;
            if (r2.isInRoom() == false) goto L17;
            if ("radio_video".equals(r2.getChannelPlugin()) == false) goto L17;
            r4 = "3";
        L17:
            if (r2.isInRoom() == true) goto L19;
        L21:
            r4 = "1";
            goto L23
        L19:
            if ("radio_video".equals(r2.getChannelPlugin()) == false) goto L21;
            r4 = "2";
            goto L23
        }
    }

    class r implements View.OnTouchListener {
        r() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r2, MotionEvent r3) {
            int r4 = r3.getAction();
            if (r4 != 0) goto L5;
            float r5 = 0.6f;
        L11:
            r2.setAlpha(r5);
            return false;
        L5:
            if (r4 != 1) goto L7;
        L9:
            r5 = 1.0f;
            goto L11
        L7:
            if (r4 == 3) goto L9;
            return false;
        }
    }

    class s implements View.OnClickListener {
        final /* synthetic */ j0 a;

        s(j0 r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r7) {
            if (this.a != null) goto L5;
            return;
        L5:
            StringBuilder r8 = new StringBuilder();
            r8.append(this.a.getUid());
            String r0 = "";
            r8.append("");
            String r9 = r8.toString();
            if (this.a.l() == null) goto L13;
            if (this.a.l().isInRoom() == false) goto L13;
            if (this.a.l().getChannelId() == null) goto L13;
            EnterParam r1 = EnterParam.of(this.a.l().getChannelId()).Z(186).a0(new EntryInfo(FirstEntType.IM, "3", "3")).V();
            ((com.yy.hiyo.channel.base.t) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.t.class)).zd(r1);
            r0 = this.a.l().getChannelId();
            String r2 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r0).R2().yf().getPluginId();
        L18:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023789").p("function_id", "head_click").p("opposite_uid", r9).p("roomid", r0).p("gid", r2));
            return;
        L13:
            if (this.a.getUid() != 10) goto L15;
        L17:
            r2 = "";
            goto L18
        L15:
            if (this.a.getUid() == 13) goto L17;
            ProfileReportBean r3 = new ProfileReportBean();
            r3.setUid(Long.valueOf(this.a.getUid()));
            r3.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.t()));
            r3.setSource(5);
            z.i().l(y.b(a0.R, r3));
            goto L17
        }
    }

    class t implements View.OnClickListener {
        t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            v.r().a(com.yy.hiyo.relation.base.addfriend.a.b);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023789").p("function_id", "add_friends_click"));
        }
    }

    @BindingAdapter
    public static void A(FriendSymbolView r0, long r1) {
        r0.i(r1);
    }

    @BindingAdapter
    public static void B(HagoOfficialLabel r2, long r3) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new c(r2));
    }

    @BindingAdapter
    public static void C(YYTextView r2, long r3) {
        com.yy.hiyo.relation.base.potential.a r0 = (com.yy.hiyo.relation.base.potential.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.potential.a.class);
        r0.Qj(new d(r0, r3, r2));
    }

    @BindingAdapter
    public static void D(YYSvgaImageView r2, j0 r3) {
        if (r3 != null) goto L4;
    L12:
        r2.I();
        r2.setVisibility(8);
        return;
    L4:
        if (r3.l() == null) goto L12;
        if (r3.l().isOnline() == false) goto L12;
        if (r3.l().isInRoom() == false) goto L12;
        r2.setVisibility(0);
        DyResLoader.a.m(r2, com.yy.appbase.c.i, true);
    }

    @BindingAdapter
    public static void E(CircleImageView r2, SearchFriend r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getViewState() != 4) goto L6;
        r2.setImageDrawable(x0.e(R.drawable.icon_friendlist_add_btn));
        return;
    L6:
        com.yy.base.imageloader.g.R(r2, r3.getAvatarUrl() + x1.s(75), com.yy.appbase.ui.utils.b.a(r3.getSex()));
    }

    @BindingAdapter
    public static void F(YYImageView r2, UserOnlineDBBean r3) {
        if (r3 != null) goto L5;
    L12:
        r2.setImageResource(0);
        return;
    L5:
        if (r3.isOnline() == false) goto L12;
        if (r3.isInRoom() == false) goto L10;
        r2.setImageResource(0);
        return;
    L10:
        r2.setImageResource(R.drawable.shape_contact_user_status_online_small);
    }

    @BindingAdapter
    public static void G(YYImageView r1, @Nullable UserOnlineDBBean r2) {
        if (r2 != null) goto L4;
    L11:
        int r3 = 0;
    L9:
        r1.setImageResource(r3);
        return;
    L4:
        if (r2.isOnline() == false) goto L11;
        if (r2.isInRoom() == false) goto L11;
        r3 = R.drawable.im_page_in_room_state;
        goto L9
    }

    @BindingAdapter
    public static void H(MutipleAvatarView r0, int r1) {
        r0.setLocalResBg(r1);
    }

    @BindingAdapter
    public static void I(YYRelativeLayout r1, String r2, com.yy.hiyo.im.session.model.b r3) {
        if (r1 != null) goto L5;
        return;
    L5:
        if ((r3 instanceof com.yy.hiyo.im.session.model.b) == false) goto L8;
        ((com.yy.hiyo.wallet.base.h) r3.F0().U(com.yy.hiyo.wallet.base.h.class)).s5(5, r1, new m(r1));
        return;
    }

    @BindingAdapter
    public static void J(GameDownloadingView r5, ChatSession r6) {
        if ((r6 instanceof com.yy.hiyo.im.session.model.q) == false) goto L5;
    L8:
        ImMessageDBBean r7 = (ImMessageDBBean) r6.q();
        GameInfo r8 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r7.getReserve1());
        if (r8 == null) goto L13;
        r5.setMarkBackground(-1291845632);
        int r0 = com.yy.appbase.f.d;
        int r2 = com.yy.appbase.f.c;
        r5.setVisibility(0);
        r5.setType(2);
        r5.setProgressBarWidth(r0);
        r5.setBorderRadius(45);
        r5.setDefaultProgressBarWidth(r0);
        r5.setPauseImgSize(r2);
        r5.setProgressBarDrawable(R.drawable.download_ffc102_progress_bar);
        r5.setPauseTextVisibility(8);
        r5.setProgressShow(true);
        r5.setDownloadViewType(2);
        r5.setGameInfo(r8);
        return;
    L13:
        return;
    L5:
        if ((r6 instanceof com.yy.hiyo.im.session.model.t) == true) goto L8;
        r5.setVisibility(8);
    }

    @BindingAdapter
    public static <Adapter extends com.yy.hiyo.im.session.ui.adapter.c> void K(PullToRefreshListView r0, Adapter r1) {
        r0.setAdapter(r1);
    }

    public static void L(RecycleImageView r1, j0 r2) {
        if (r2 != null) goto L4;
    L7:
        r1.setVisibility(8);
        return;
    L4:
        if (TextUtils.isEmpty(r2.h()) == true) goto L7;
        r1.setVisibility(0);
        com.yy.base.imageloader.g.Q(r1, r2.h());
    }

    public static void M(RecycleImageView r1) {
        r1.setOnClickListener(new h(r1));
    }

    @BindingAdapter
    public static void N(YYTextView r0, ChatSession r1) {
        FontUtils.d(r0, FontUtils.b(FontUtils.FontType.HagoNumber));
    }

    @BindingAdapter
    public static void O(YYTextView r2, long r3) {
        r2.setText(com.yy.base.utils.d.a.b(new Date(r3), "yyyyMMdd"));
    }

    @BindingAdapter
    public static void P(RecycleImageView r0, int r1) {
        r0.setImageResource(r1);
    }

    @BindingAdapter
    public static void Q(YYTextView r0, boolean r1) {
        if (r1 == false) goto L4;
        Typeface r2 = Typeface.DEFAULT_BOLD;
    L5:
        r0.setTypeface(r2);
        return;
    L4:
        r2 = Typeface.DEFAULT;
        goto L5
    }

    @BindingAdapter
    public static void R(YYTextView r8, long r9, boolean r11) {
        if (r11 == false) goto L6;
        int r10 = R.string.tips_drawer_new;
    L4:
        String r12 = x0.k(r10);
    L5:
        r8.setText(r12);
        return;
    L6:
        long r0 = (System.currentTimeMillis() - r9) / 1000;
        if (r0 > 60) goto L10;
        r10 = R.string.now;
        goto L4
    L10:
        if (r0 > 3600) goto L17;
        int r13 = (int) (r0 / 60);
        if (r13 != 1) goto L14;
        int r14 = R.string.x_min;
    L15:
        r12 = x0.l(r14, new Object[]{Integer.valueOf(r13)});
        goto L5
    L14:
        r14 = R.string.x_mins;
        goto L15
    L17:
        if (r0 > 86400) goto L24;
        int r15 = (int) ((r0 / 60) / 60);
        if (r15 != 1) goto L21;
        int r16 = R.string.x_hour;
    L22:
        r12 = x0.l(r16, new Object[]{Integer.valueOf(r15)});
        goto L5
    L21:
        r16 = R.string.x_hours;
        goto L22
    L24:
        if (r0 > 2592000) goto L30;
        int r17 = (int) (((r0 / 24) / 60) / 60);
        if (r17 != 1) goto L28;
        int r18 = R.string.x_day;
    L29:
        r12 = x0.l(r18, new Object[]{Integer.valueOf(r17)});
        goto L5
    L28:
        r18 = R.string.x_days;
        goto L29
    L30:
        r12 = x0.l(R.string.x_month, new Object[]{Integer.valueOf((int) ((((r0 / 30) / 24) / 60) / 60))});
        goto L5
    }

    @BindingAdapter
    public static void S(YYTextView r1, String r2) {
        r1.setCompoundDrawablesWithIntrinsicBounds(i0.a.b(r2), 0, 0, 0);
    }

    @BindingAdapter
    public static void T(RecycleImageView r3, j0 r4) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r4.getUid(), new g(r3));
    }

    public static /* synthetic */ void a(FollowView r0, RelationInfo r1, Relation r2) {
        s(r0, r1, r2);
    }

    @BindingAdapter
    public static void b(YYTextView r2, j0 r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.o() == false) goto L7;
        r2.setVisibility(8);
        return;
    L7:
        r2.setVisibility(0);
        FontUtils.d(r2, FontUtils.b(FontUtils.FontType.HagoNumber));
        r2.setText(p1.p("%d", new Object[]{Integer.valueOf(com.yy.base.utils.m.e(r3.getBirthday()))}));
    }

    @BindingAdapter
    public static void c(YYView r2, j0 r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (p1.E(r3.i()) == false) goto L8;
    L6:
        r2.setVisibility(8);
        return;
    L8:
        if (r3.o() == true) goto L6;
        r2.setVisibility(0);
    }

    @BindingAdapter
    public static void d(final FollowView r3, SearchFriend r4) {
        if (r4 == null) goto L5;
        r3.setFollowStatusListener(new com.yy.hiyo.im.session.viewmodel.m(r3));
        r3.Cc();
        String r0 = String.valueOf(19);
        r3.setClickInterceptor(new i(r0));
        r3.lc(r4.getUid(), com.yy.hiyo.relation.base.follow.c.a.b(r0));
        return;
    }

    @BindingAdapter
    public static void e(FollowView r5, j0 r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.getUid() != 10) goto L6;
    L8:
        r5.setVisibility(8);
        return;
    L6:
        if (r6.getUid() == 13) goto L8;
        r5.Cc();
        String r0 = String.valueOf(21);
        r5.lc(r6.getUid(), com.yy.hiyo.relation.base.follow.c.a.b(r0));
        r5.setVisibility(0);
        r5.setClickInterceptor(new j(r0));
    }

    @BindingAdapter
    public static void f(YYTextView r1, j0 r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (p1.E(r2.i()) == false) goto L7;
        r1.setVisibility(8);
        return;
    L7:
        r1.setVisibility(0);
        r1.setText(r2.i());
    }

    @BindingAdapter
    public static void g(CircleImageView r1, SearchFriend r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        r1.setOnTouchListener(new k());
        r1.setOnClickListener(new ViewOnClickListenerC1976n(r2));
    }

    @BindingAdapter
    public static void h(YYLinearLayout r0, ChatSession r1) {
        if (r0 != null) goto L4;
        return;
    L4:
        r0.setOnClickListener(new o());
    }

    @BindingAdapter
    public static void i(YYRelativeLayout r0, com.yy.hiyo.im.session.ui.adapter.d r1) {
        r0.setOnClickListener(new t());
    }

    @BindingAdapter
    public static void j(YYRelativeLayout r0, com.yy.hiyo.im.session.ui.adapter.d r1) {
        r0.setOnClickListener(new b());
    }

    @BindingAdapter
    public static void k(YYRelativeLayout r0, com.yy.hiyo.im.session.ui.adapter.d r1) {
        r0.setOnClickListener(new a());
    }

    @BindingAdapter
    public static void l(YYRelativeLayout r1, long r2, String r4) {
        r1.setOnClickListener(new l(r4, r2));
    }

    @BindingAdapter
    public static void m(MutipleAvatarView r1, ChatSession r2) {
        if (r1 != null) goto L4;
    L12:
        if (r1 == null) goto L15;
        r1.setOnClickListener(null);
        return;
    L15:
        return;
    L4:
        if ((r2 instanceof com.yy.hiyo.im.session.model.q) == true) goto L12;
        if ((r2 instanceof com.yy.hiyo.im.session.model.r) == true) goto L12;
        if ((r2 instanceof com.yy.hiyo.im.session.model.t) == true) goto L12;
        r1.setOnClickListener(new p(r2));
    }

    @BindingAdapter
    public static void n(CircleImageView r1, j0 r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        r1.setOnTouchListener(new r());
        r1.setOnClickListener(new s(r2));
    }

    @BindingAdapter
    public static void o(MutipleAvatarView r1, ChatSession r2) {
        if (r1 != null) goto L4;
    L12:
        if (r1 == null) goto L15;
        r1.setOnClickListener(null);
        return;
    L15:
        return;
    L4:
        if ((r2 instanceof com.yy.hiyo.im.session.model.q) == true) goto L12;
        if ((r2 instanceof com.yy.hiyo.im.session.model.r) == true) goto L12;
        if ((r2 instanceof com.yy.hiyo.im.session.model.t) == true) goto L12;
        r1.setOnClickListener(new q(r2));
    }

    @BindingAdapter
    public static void p(YYTextView r3, k0 r4) {
        if (r4.d() >= 4) goto L5;
    L16:
        r3.setVisibility(8);
        return;
    L5:
        if (r4.a().isEmpty() == false) goto L8;
        r3.setVisibility(8);
        return;
    L8:
        r3.setVisibility(0);
        StringBuilder r0 = new StringBuilder();
        Iterator<String> r5 = r4.a().iterator();
    L10:
        if (r5.hasNext() == false) goto L13;
        r0.append(r5.next());
        goto L10
    L13:
        if (TextUtils.isEmpty(r0.toString()) == true) goto L16;
        r3.setText(r0.toString());
    }

    @BindingAdapter
    public static void q(YYTextView r2, Long r3) {
        com.yy.hiyo.relation.base.potential.a r0 = (com.yy.hiyo.relation.base.potential.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.potential.a.class);
        r0.Qj(new e(r0, r3, r2));
    }

    @BindingAdapter
    public static void r(YYTextView r3, k0 r4) {
        if (r4.d() > 0) goto L5;
    L13:
        r3.setVisibility(8);
        return;
    L5:
        if (r4.c() == false) goto L9;
        r3.setVisibility(0);
        String r5 = "📱";
    L7:
        r3.setText(r5);
        return;
    L9:
        if (r4.b() == false) goto L13;
        if (r4.d() <= 1) goto L13;
        r3.setVisibility(0);
        r5 = "☕️";
        goto L7
    }

    private static /* synthetic */ void s(FollowView r0, RelationInfo r1, Relation r2) {
        r0.setEnabled(!r1.isFollow());
    }

    @BindingAdapter
    public static void t(RecycleImageView r1, String r2) {
        com.yy.base.imageloader.g.Q(r1, r2 + x1.r());
    }

    @BindingAdapter
    public static void u(MutipleAvatarView r0, int r1) {
        r0.setType(r1);
    }

    @BindingAdapter
    public static void v(MutipleAvatarView r0, List<String> r1) {
        r0.setmAvatars(r1);
    }

    @BindingAdapter
    public static void w(RecycleImageView r4, j0 r5) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r5.getUid(), new f(r4, r5));
    }

    @BindingAdapter
    public static void x(MutipleAvatarView r0, int r1) {
        r0.setBgColor(r1);
    }

    @BindingAdapter
    public static void y(CircleImageView r6, j0 r7) {
        if (r7 == null) goto L12;
        r7.q();
        long r0 = r7.getUid();
        int r4 = R.drawable.im_icon_hago_official;
        if (r0 != 10) goto L7;
    L10:
        com.yy.base.imageloader.g.R(r6, r7.getAvatarUrl() + x1.s(75), r4);
        return;
    L7:
        if (r7.getUid() != 13) goto L9;
        r4 = R.drawable.icon_recharge_account_avatar;
        goto L10
    L9:
        com.yy.appbase.ui.utils.b.a(r7.getSex());
        goto L10
    }

    @BindingAdapter
    public static void z(YYImageView r0, int r1) {
        r0.setImageResource(r1);
    }
}
