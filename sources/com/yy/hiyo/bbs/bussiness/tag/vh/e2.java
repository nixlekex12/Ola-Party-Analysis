package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.FollowCreateChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e2 extends BaseVH<com.yy.hiyo.bbs.base.bean.r> {

    @NotNull
    public static final a d = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.e2$a$a, reason: collision with other inner class name */
        public static final class C1151a extends BaseItemBinder<com.yy.hiyo.bbs.base.bean.r, e2> {

            @Nullable
            private YYTextView b;

            @Nullable
            private YYTextView c;

            @Nullable
            private YYTextView d;

            @Nullable
            private YYTextView f;

            @Nullable
            private YYTextView g;

            @Nullable
            private YYTextView h;

            @Nullable
            private RoundImageView i;

            @Nullable
            private RoundImageView j;

            @Nullable
            private View k;

            @Nullable
            private View l;

            @Nullable
            private View m;

            @Nullable
            private View n;

            @Nullable
            private View o;

            @Nullable
            private RoundImageView p;

            @Nullable
            private FollowCreateChannel q;

            C1151a() {
            }

            private static final void A(C1151a r3, View r4) {
                Intrinsics.checkNotNullParameter(r3, "this$0");
                FollowCreateChannel r5 = r3.q;
                if (r5 == null) goto L6;
                ProfileReportBean r6 = new ProfileReportBean();
                r6.setUid(r5.user.uid);
                r6.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
                r6.setSource(0);
                com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r6);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r5.user.uid)).p("page", "NewDiscoveryFollowPage").p("post_type", "15"));
                return;
            }

            private static final void B(C1151a r3, View r4) {
                Intrinsics.checkNotNullParameter(r3, "this$0");
                FollowCreateChannel r5 = r3.q;
                if (r5 == null) goto L6;
                ProfileReportBean r6 = new ProfileReportBean();
                r6.setUid(r5.user.uid);
                r6.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
                r6.setSource(0);
                com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r6);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r5.user.uid)).p("page", "NewDiscoveryFollowPage").p("post_type", "15"));
                return;
            }

            public static /* synthetic */ void q(C1151a r0, View r1) {
                z(r0, r1);
            }

            public static /* synthetic */ void r(C1151a r0, View r1) {
                y(r0, r1);
            }

            public static /* synthetic */ void s(C1151a r0, View r1) {
                A(r0, r1);
            }

            public static /* synthetic */ void t(C1151a r0, View r1) {
                B(r0, r1);
            }

            public static /* synthetic */ void u(C1151a r0, View r1) {
                x(r0, r1);
            }

            private static final void x(C1151a r1, View r2) {
                Intrinsics.checkNotNullParameter(r1, "this$0");
                com.yy.framework.core.v.r().e(com.yy.framework.core.d.OPEN_FOLLOWING_RECENT_CREATE_PAGE, r1.q);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followed_channel_created_more_click"));
            }

            private static final void y(C1151a r4, View r5) {
                Intrinsics.checkNotNullParameter(r4, "this$0");
                FollowCreateChannel r6 = r4.q;
                if (r6 != null) goto L5;
                return;
            L5:
                if (r6.channels.isEmpty() == true) goto L9;
                EntryInfo r7 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
                Message r0 = Message.obtain();
                r0.what = com.yy.appbase.a.d.f;
                EnterParam r1 = EnterParam.obtain(r6.channels.get(0).cinfo.cid, 59);
                r1.joinChannel = true;
                r1.joinMemberFrom = "74";
                r1.entryInfo = r7;
                r0.obj = r1;
                com.yy.framework.core.v.r().v(r0);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_join_click").p("room_id", r6.channels.get(0).cinfo.cid).p("page", "NewDiscoveryFollowPage").p("discoverd_group_source", "105").p("send_post_uid", String.valueOf(r6.user.uid)).p("post_pg_source", "14"));
                return;
            }

            private static final void z(C1151a r4, View r5) {
                Intrinsics.checkNotNullParameter(r4, "this$0");
                FollowCreateChannel r6 = r4.q;
                if (r6 != null) goto L5;
                return;
            L5:
                if (r6.channels.isEmpty() == true) goto L9;
                EntryInfo r7 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
                Message r0 = Message.obtain();
                r0.what = com.yy.appbase.a.d.f;
                EnterParam r1 = EnterParam.obtain(r6.channels.get(0).cinfo.cid, 59);
                r1.joinChannel = false;
                r1.joinMemberFrom = "74";
                r1.entryInfo = r7;
                r0.obj = r1;
                com.yy.framework.core.v.r().v(r0);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_click").p("room_id", r6.channels.get(0).cinfo.cid).p("page", "NewDiscoveryFollowPage").p("send_post_uid", String.valueOf(r6.user.uid)));
                return;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                v((e2) r1, (com.yy.hiyo.bbs.base.bean.r) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return w(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.base.bean.r r2) {
                v((e2) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return w(r1, r2);
            }

            protected void v(@NotNull e2 r12, @NotNull com.yy.hiyo.bbs.base.bean.r r13) {
                Intrinsics.checkNotNullParameter(r12, "holder");
                Intrinsics.checkNotNullParameter(r13, "item");
                super.l(r12, r13);
                FollowCreateChannel r14 = r13.a();
                this.q = r14;
                com.yy.base.imageloader.g.R(this.i, CommonExtensionsKt.C(r14.user.avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
                View r15 = this.k;
                boolean r2 = false;
                if (r15 == null) goto L10;
                Boolean r3 = r14.online_status;
                Intrinsics.checkNotNullExpressionValue(r3, "data.online_status");
                if (r3.booleanValue() == false) goto L8;
                int r4 = 0;
            L9:
                r15.setVisibility(r4);
                goto L10
            L8:
                r4 = 8;
            L10:
                YYTextView r16 = this.b;
                if (r16 == null) goto L14;
                r16.setText(r14.user.nick);
            L14:
                YYTextView r17 = this.d;
                if (r17 == null) goto L18;
                r17.setText(com.yy.hiyo.bbs.base.f.a.b(r14.user.last_login_time));
            L18:
                Long r18 = r14.total_channel;
                Intrinsics.checkNotNullExpressionValue(r18, "data.total_channel");
                long r5 = r18.longValue();
                View r6 = this.m;
                if (r5 <= 1) goto L31;
                if (r6 == null) goto L23;
                r6.setVisibility(8);
            L23:
                View r7 = this.o;
                if (r7 == null) goto L27;
                r7.setVisibility(0);
            L27:
                YYTextView r8 = this.h;
                if (r8 == null) goto L39;
                r8.setText(com.yy.base.utils.x0.l(R.string.all_channel_with_count_format, new Object[]{String.valueOf(r14.total_channel)}));
            L39:
                if (r14.channels.isEmpty() == false) goto L41;
                com.yy.base.logger.m.d("FollowCreateChannelVH", "channels is empty", new Object[0]);
            L120:
                View r19 = this.l;
                if (r19 == null) goto L125;
                r19.setVisibility(8);
                return;
            L125:
                return;
            L41:
                YYTextView r9 = this.c;
                if (r9 == null) goto L45;
                r9.setText(r14.channels.get(0).group_name);
            L45:
                com.yy.base.imageloader.g.R(this.j, CommonExtensionsKt.C(r14.channels.get(0).cinfo.avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
                com.yy.base.imageloader.g.R(this.p, r14.channels.get(0).cinfo.avatar, R.drawable.icon_avatar_default_male);
                YYTextView r1 = this.f;
                if (r1 == null) goto L49;
                r1.setText(String.valueOf(r14.channels.get(0).group_members));
            L49:
                YYTextView r10 = this.g;
                if (r10 == null) goto L120;
                Integer r110 = r14.channels.get(0).plugin_info.type;
                int r11 = R.string.follow_title_channel_plugin_type_game;
                if (r110 == null) goto L58;
                if (r110.intValue() != 11) goto L58;
            L56:
                r11 = R.string.follow_title_channel_plugin_type_ktv;
            L119:
                r10.setText(r11);
            L58:
                if (r110 == null) goto L64;
                if (r110.intValue() == 13) goto L56;
            L64:
                if (r110 == null) goto L70;
                if (r110.intValue() != 10) goto L70;
                r11 = R.string.follow_title_channel_plugin_type_chat;
            L70:
                if (r110 == null) goto L76;
                if (r110.intValue() == 12) goto L119;
            L76:
                if (r110 == null) goto L82;
                if (r110.intValue() != 200) goto L82;
            L80:
                boolean r20 = true;
            L88:
                if (r20 == false) goto L91;
            L89:
                boolean r21 = true;
            L97:
                if (r21 == false) goto L100;
            L98:
                r2 = true;
            L105:
                if (r2 == true) goto L119;
                if (r110 == null) goto L114;
                if (r110.intValue() != 15) goto L114;
                r11 = R.string.follow_title_channel_plugin_type_multi_video;
            L114:
                if (r110 == null) goto L56;
                if (r110.intValue() != 14) goto L56;
                r11 = R.string.follow_title_channel_plugin_type_radio;
                goto L119
            L100:
                if (r110 == null) goto L105;
                if (r110.intValue() != 102) goto L105;
            L91:
                if (r110 != null) goto L94;
            L96:
                r21 = false;
                goto L97
            L94:
                if (r110.intValue() != 300) goto L96;
            L82:
                if (r110 != null) goto L85;
            L87:
                r20 = false;
                goto L88
            L85:
                if (r110.intValue() != 100) goto L87;
            L31:
                if (r6 == null) goto L34;
                r6.setVisibility(0);
            L34:
                View r22 = this.o;
                if (r22 == null) goto L39;
                r22.setVisibility(8);
                goto L39
            }

            @NotNull
            protected e2 w(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_follow_create_channel, r4, false);
                this.b = (YYTextView) r5.findViewById(R.id.lfcc_title_name);
                this.c = (YYTextView) r5.findViewById(R.id.lfcc_name);
                this.d = (YYTextView) r5.findViewById(R.id.lfcc_time);
                this.f = (YYTextView) r5.findViewById(R.id.lfcc_count);
                this.g = (YYTextView) r5.findViewById(R.id.lfcc_type);
                this.h = (YYTextView) r5.findViewById(R.id.lfcc_bottom_text);
                this.i = (RoundImageView) r5.findViewById(R.id.lfcc_logo_one);
                this.j = (RoundImageView) r5.findViewById(R.id.lfcc_logo_two);
                this.k = r5.findViewById(R.id.lfcc_online);
                this.l = r5.findViewById(R.id.lfcc_official);
                this.m = r5.findViewById(R.id.lfcc_blank_layout);
                this.n = r5.findViewById(R.id.lfcc_join);
                this.o = r5.findViewById(R.id.lfcc_bottom_all_layout);
                this.p = (RoundImageView) r5.findViewById(R.id.lfcc_channel_bg);
                View r6 = this.n;
                if (r6 == null) goto L5;
                r6.setOnClickListener(new z1(this));
            L5:
                r5.setOnClickListener(new a2(this));
                RoundImageView r7 = this.i;
                if (r7 == null) goto L8;
                r7.setOnClickListener(new b2(this));
            L8:
                YYTextView r8 = this.b;
                if (r8 == null) goto L11;
                r8.setOnClickListener(new c2(this));
            L11:
                View r9 = this.o;
                if (r9 == null) goto L14;
                r9.setOnClickListener(new d2(this));
            L14:
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new e2(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.base.bean.r, e2> a() {
            return new C1151a();
        }
    }

    static {
        d = new a(null);
    }

    public e2(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.bbs.base.bean.r) r1);
    }

    public void w(@NotNull com.yy.hiyo.bbs.base.bean.r r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
    }
}
