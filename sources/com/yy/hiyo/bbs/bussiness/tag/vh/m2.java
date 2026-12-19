package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.huawei.hms.framework.common.ContainerUtils;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.FollowJoinChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m2 extends BaseVH<com.yy.hiyo.bbs.base.bean.s> {

    @NotNull
    public static final a d = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.m2$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1160a extends BaseItemBinder<com.yy.hiyo.bbs.base.bean.s, m2> {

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
            private YYTextView i;

            @Nullable
            private YYTextView j;

            @Nullable
            private RoundImageView k;

            @Nullable
            private View l;

            @Nullable
            private RoundImageView m;

            @Nullable
            private View n;

            @Nullable
            private RoundImageView o;

            @Nullable
            private View p;

            @Nullable
            private View q;

            @Nullable
            private View r;

            @Nullable
            private RoundImageView s;

            @Nullable
            private FollowJoinChannel t;

            C1160a() {
            }

            private static final void A(C1160a r4, View r5) {
                Intrinsics.checkNotNullParameter(r4, "this$0");
                FollowJoinChannel r6 = r4.t;
                if (r6 != null) goto L5;
                return;
            L5:
                if (r6.users.size() <= 1) goto L9;
                ProfileReportBean r7 = new ProfileReportBean();
                r7.setUid(r6.users.get(1).uid);
                r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
                r7.setSource(0);
                com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.users.get(1).uid)).p("page", "NewDiscoveryFollowPage").p("post_type", "16"));
                return;
            }

            private static final void B(C1160a r4, View r5) {
                Intrinsics.checkNotNullParameter(r4, "this$0");
                FollowJoinChannel r6 = r4.t;
                if (r6 != null) goto L5;
                return;
            L5:
                if (r6.users.size() <= 1) goto L9;
                ProfileReportBean r7 = new ProfileReportBean();
                r7.setUid(r6.users.get(1).uid);
                r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
                r7.setSource(0);
                com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.users.get(1).uid)).p("page", "NewDiscoveryFollowPage").p("post_type", "16"));
                return;
            }

            private static final void C(C1160a r1, View r2) {
                Intrinsics.checkNotNullParameter(r1, "this$0");
                com.yy.framework.core.v.r().e(com.yy.framework.core.d.OPEN_FOLLOWING_RECENT_JOINED_PAGE, r1.t);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "channel_im_group_join_more_click"));
            }

            private static final void D(C1160a r3, View r4) {
                Intrinsics.checkNotNullParameter(r3, "this$0");
                FollowJoinChannel r5 = r3.t;
                if (r5 == null) goto L11;
                EntryInfo r6 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
                Message r0 = Message.obtain();
                r0.what = com.yy.appbase.a.d.f;
                EnterParam r1 = EnterParam.obtain(r5.channel.cinfo.cid, 59);
                r1.joinChannel = true;
                r1.joinMemberFrom = "74";
                r1.entryInfo = r6;
                r0.obj = r1;
                com.yy.framework.core.v.r().v(r0);
                com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_join_click").p("room_id", r5.channel.cinfo.cid).p("page", "NewDiscoveryFollowPage").p("discoverd_group_source", "106");
                List<UserInfo> r8 = r5.users;
                Intrinsics.checkNotNullExpressionValue(r8, "it.users");
                ArrayList r2 = new ArrayList(kotlin.collections.r.w(r8, 10));
                Iterator<T> r9 = r8.iterator();
            L6:
                if (r9.hasNext() == false) goto L8;
                r2.add(((UserInfo) r9.next()).uid);
                goto L6
            L8:
                com.yy.yylite.commonbase.hiido.i.O(r7.p("send_post_uid", TextUtils.join(ContainerUtils.FIELD_DELIMITER, r2)).p("post_pg_source", "14"));
                return;
            }

            private static final void E(C1160a r3, View r4) {
                Intrinsics.checkNotNullParameter(r3, "this$0");
                FollowJoinChannel r5 = r3.t;
                if (r5 == null) goto L11;
                EntryInfo r6 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
                Message r0 = Message.obtain();
                r0.what = com.yy.appbase.a.d.f;
                EnterParam r1 = EnterParam.obtain(r5.channel.cinfo.cid, 59);
                r1.joinChannel = false;
                r1.joinMemberFrom = "74";
                r1.entryInfo = r6;
                r0.obj = r1;
                com.yy.framework.core.v.r().v(r0);
                com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_click").p("room_id", r5.channel.cinfo.cid).p("page", "NewDiscoveryFollowPage").p("num_id", String.valueOf(r5.total_join));
                List<UserInfo> r8 = r5.users;
                Intrinsics.checkNotNullExpressionValue(r8, "it.users");
                ArrayList r2 = new ArrayList(kotlin.collections.r.w(r8, 10));
                Iterator<T> r9 = r8.iterator();
            L6:
                if (r9.hasNext() == false) goto L8;
                r2.add(((UserInfo) r9.next()).uid);
                goto L6
            L8:
                com.yy.yylite.commonbase.hiido.i.O(r7.p("send_post_uid", TextUtils.join(ContainerUtils.FIELD_DELIMITER, r2)));
                return;
            }

            private static final void F(C1160a r4, View r5) {
                Intrinsics.checkNotNullParameter(r4, "this$0");
                FollowJoinChannel r6 = r4.t;
                if (r6 != null) goto L5;
                return;
            L5:
                if (r6.users.size() <= 0) goto L9;
                ProfileReportBean r7 = new ProfileReportBean();
                r7.setUid(r6.users.get(0).uid);
                r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
                r7.setSource(0);
                com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.users.get(0).uid)).p("page", "NewDiscoveryFollowPage").p("post_type", "16"));
                return;
            }

            public static /* synthetic */ void q(C1160a r0, View r1) {
                B(r0, r1);
            }

            public static /* synthetic */ void r(C1160a r0, View r1) {
                F(r0, r1);
            }

            public static /* synthetic */ void s(C1160a r0, View r1) {
                z(r0, r1);
            }

            public static /* synthetic */ void t(C1160a r0, View r1) {
                E(r0, r1);
            }

            public static /* synthetic */ void u(C1160a r0, View r1) {
                D(r0, r1);
            }

            public static /* synthetic */ void v(C1160a r0, View r1) {
                A(r0, r1);
            }

            public static /* synthetic */ void w(C1160a r0, View r1) {
                C(r0, r1);
            }

            private static final void z(C1160a r4, View r5) {
                Intrinsics.checkNotNullParameter(r4, "this$0");
                FollowJoinChannel r6 = r4.t;
                if (r6 != null) goto L5;
                return;
            L5:
                if (r6.users.size() <= 0) goto L9;
                ProfileReportBean r7 = new ProfileReportBean();
                r7.setUid(r6.users.get(0).uid);
                r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
                r7.setSource(0);
                com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.users.get(0).uid)).p("page", "NewDiscoveryFollowPage").p("post_type", "16"));
                return;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                x((m2) r1, (com.yy.hiyo.bbs.base.bean.s) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return y(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.base.bean.s r2) {
                x((m2) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return y(r1, r2);
            }

            protected void x(@NotNull m2 r13, @NotNull com.yy.hiyo.bbs.base.bean.s r14) {
                Intrinsics.checkNotNullParameter(r13, "holder");
                Intrinsics.checkNotNullParameter(r14, "item");
                super.l(r13, r14);
                FollowJoinChannel r15 = r14.a();
                this.t = r15;
                Long r16 = r15.total_channel;
                Intrinsics.checkNotNullExpressionValue(r16, "data.total_channel");
                long r0 = r16.longValue();
                View r1 = this.p;
                if (r0 <= 1) goto L15;
                if (r1 == null) goto L7;
                r1.setVisibility(8);
            L7:
                View r2 = this.r;
                if (r2 == null) goto L11;
                r2.setVisibility(0);
            L11:
                YYTextView r3 = this.i;
                if (r3 == null) goto L22;
                r3.setText(com.yy.base.utils.x0.l(R.string.all_channel_with_count_format, new Object[]{String.valueOf(r15.total_channel)}));
            L22:
                YYTextView r4 = this.d;
                if (r4 == null) goto L26;
                r4.setText(r15.channel.group_name);
            L26:
                com.yy.base.imageloader.g.R(this.o, CommonExtensionsKt.C(r15.channel.group_avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
                com.yy.base.imageloader.g.R(this.s, r15.channel.group_avatar, R.drawable.icon_avatar_default_male);
                YYTextView r5 = this.g;
                if (r5 == null) goto L30;
                r5.setText(String.valueOf(r15.channel.group_members));
            L30:
                YYTextView r6 = this.h;
                if (r6 == null) goto L103;
                Integer r7 = r15.channel.plugin_info.type;
                int r8 = R.string.follow_title_channel_plugin_type_game;
                if (r7 == null) goto L39;
                if (r7.intValue() != 11) goto L39;
            L37:
                r8 = R.string.follow_title_channel_plugin_type_ktv;
            L101:
                r6.setText(r8);
            L39:
                if (r7 == null) goto L45;
                if (r7.intValue() == 13) goto L37;
            L45:
                if (r7 == null) goto L51;
                if (r7.intValue() != 10) goto L51;
                r8 = R.string.follow_title_channel_plugin_type_chat;
            L51:
                if (r7 == null) goto L57;
                if (r7.intValue() == 12) goto L101;
            L57:
                if (r7 == null) goto L63;
                if (r7.intValue() != 200) goto L63;
            L61:
                boolean r9 = true;
            L69:
                if (r9 == false) goto L72;
            L70:
                boolean r10 = true;
            L78:
                if (r10 == false) goto L81;
            L79:
                boolean r11 = true;
            L87:
                if (r11 == true) goto L101;
                if (r7 == null) goto L96;
                if (r7.intValue() != 15) goto L96;
                r8 = R.string.follow_title_channel_plugin_type_multi_video;
            L96:
                if (r7 == null) goto L37;
                if (r7.intValue() != 14) goto L37;
                r8 = R.string.follow_title_channel_plugin_type_radio;
                goto L101
            L81:
                if (r7 != null) goto L84;
            L86:
                r11 = false;
                goto L87
            L84:
                if (r7.intValue() != 102) goto L86;
            L72:
                if (r7 != null) goto L75;
            L77:
                r10 = false;
                goto L78
            L75:
                if (r7.intValue() != 300) goto L77;
            L63:
                if (r7 != null) goto L66;
            L68:
                r9 = false;
                goto L69
            L66:
                if (r7.intValue() != 100) goto L68;
            L103:
                if (r15.users.isEmpty() == false) goto L132;
                com.yy.base.logger.m.d("FollowJoinChannelVH", "users is empty", new Object[0]);
                YYTextView r17 = this.b;
                if (r17 == null) goto L108;
                r17.setText("");
            L108:
                YYTextView r18 = this.j;
                if (r18 == null) goto L112;
                r18.setText("");
            L112:
                YYTextView r19 = this.c;
                if (r19 == null) goto L116;
                r19.setText("");
            L116:
                RoundImageView r110 = this.k;
                if (r110 == null) goto L120;
                r110.setVisibility(8);
            L120:
                View r111 = this.l;
                if (r111 == null) goto L124;
                r111.setVisibility(8);
            L124:
                RoundImageView r112 = this.m;
                if (r112 == null) goto L128;
                r112.setVisibility(8);
            L128:
                View r113 = this.n;
                if (r113 == null) goto L174;
                r113.setVisibility(8);
            L174:
                YYTextView r114 = this.f;
                if (r114 == null) goto L179;
                r114.setVisibility(8);
                return;
            L179:
                return;
            L132:
                RoundImageView r12 = this.k;
                if (r12 == null) goto L136;
                r12.setVisibility(0);
            L136:
                View r20 = this.l;
                if (r20 == null) goto L140;
                r20.setVisibility(0);
            L140:
                com.yy.base.imageloader.g.R(this.k, CommonExtensionsKt.C(r15.users.get(0).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
                YYTextView r21 = this.b;
                if (r21 == null) goto L144;
                r21.setText(r15.users.get(0).nick);
            L144:
                YYTextView r22 = this.j;
                if (r22 == null) goto L149;
                r22.setText(com.yy.base.utils.x0.l(R.string.others_also_join, new Object[]{String.valueOf(r15.total_join)}));
            L149:
                if (r15.users.size() <= 1) goto L162;
                RoundImageView r23 = this.m;
                if (r23 == null) goto L154;
                r23.setVisibility(0);
            L154:
                View r24 = this.n;
                if (r24 == null) goto L158;
                r24.setVisibility(0);
            L158:
                com.yy.base.imageloader.g.R(this.m, CommonExtensionsKt.C(r15.users.get(1).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
                YYTextView r25 = this.c;
                if (r25 == null) goto L174;
                r25.setText(12289 + r15.users.get(1).nick);
                goto L174
            L162:
                RoundImageView r115 = this.m;
                if (r115 == null) goto L166;
                r115.setVisibility(8);
            L166:
                View r116 = this.n;
                if (r116 == null) goto L170;
                r116.setVisibility(8);
            L170:
                YYTextView r117 = this.c;
                if (r117 == null) goto L174;
                r117.setText("");
                goto L174
            L15:
                if (r1 == null) goto L18;
                r1.setVisibility(0);
            L18:
                View r26 = this.r;
                if (r26 == null) goto L22;
                r26.setVisibility(8);
                goto L22
            }

            @NotNull
            protected m2 y(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_follow_join_channel, r4, false);
                this.b = (YYTextView) r5.findViewById(R.id.lfjc_title_name_one);
                this.c = (YYTextView) r5.findViewById(R.id.lfjc_title_name_two);
                this.d = (YYTextView) r5.findViewById(R.id.lfjc_name);
                this.f = (YYTextView) r5.findViewById(R.id.lfjc_time);
                this.g = (YYTextView) r5.findViewById(R.id.lfjc_count);
                this.h = (YYTextView) r5.findViewById(R.id.lfjc_type);
                this.i = (YYTextView) r5.findViewById(R.id.lfjc_bottom_text);
                this.k = (RoundImageView) r5.findViewById(R.id.lfjc_logo_one);
                this.l = r5.findViewById(R.id.lfjc_logo_one_border);
                this.m = (RoundImageView) r5.findViewById(R.id.lfjc_logo_another);
                this.n = r5.findViewById(R.id.lfjc_logo_another_border);
                this.o = (RoundImageView) r5.findViewById(R.id.lfjc_logo_two);
                this.p = r5.findViewById(R.id.lfjc_blank_layout);
                this.q = r5.findViewById(R.id.lfjc_join);
                this.r = r5.findViewById(R.id.lfjc_bottom_all_layout);
                this.s = (RoundImageView) r5.findViewById(R.id.lfjc_channel_bg);
                this.j = (YYTextView) r5.findViewById(R.id.lfjc_other_text);
                View r6 = this.q;
                if (r6 == null) goto L5;
                r6.setOnClickListener(new f2(this));
            L5:
                r5.setOnClickListener(new g2(this));
                RoundImageView r7 = this.k;
                if (r7 == null) goto L8;
                r7.setOnClickListener(new h2(this));
            L8:
                YYTextView r8 = this.b;
                if (r8 == null) goto L11;
                r8.setOnClickListener(new i2(this));
            L11:
                RoundImageView r9 = this.m;
                if (r9 == null) goto L14;
                r9.setOnClickListener(new j2(this));
            L14:
                YYTextView r10 = this.c;
                if (r10 == null) goto L17;
                r10.setOnClickListener(new k2(this));
            L17:
                View r11 = this.r;
                if (r11 == null) goto L20;
                r11.setOnClickListener(new l2(this));
            L20:
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new m2(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.base.bean.s, m2> a() {
            return new C1160a();
        }
    }

    static {
        d = new a(null);
    }

    public m2(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
    }
}
