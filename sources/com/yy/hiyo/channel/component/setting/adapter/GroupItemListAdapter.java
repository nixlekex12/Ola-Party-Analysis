package com.yy.hiyo.channel.component.setting.adapter;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.appbase.util.y;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.m;
import com.yy.base.utils.p;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import com.yy.hiyo.channel.component.setting.callback.r;
import com.yy.hiyo.channel.component.setting.data.n;
import com.yy.hiyo.channel.component.setting.data.o;
import com.yy.hiyo.channel.databinding.q0;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class GroupItemListAdapter<T extends IGroupItem<?>> extends RecyclerView.Adapter<j<T>> {

    @Nullable
    private final r i;

    @NotNull
    private final List<T> j;

    @NotNull
    private final String k;

    public static final class GroupMemberVH extends j<com.yy.hiyo.channel.component.setting.data.i> {

        @Nullable
        private final r b;
        private final int c;

        @NotNull
        private final CircleImageView d;

        @NotNull
        private final YYImageView f;

        @NotNull
        private final YYTextView g;

        @NotNull
        private final YYImageView h;

        @NotNull
        private final YYImageView i;

        @NotNull
        private final YYImageView j;

        @NotNull
        private final YYTextView k;

        @NotNull
        private final YYTextView l;

        @NotNull
        private final YYTextView m;

        @NotNull
        private final YYTextView n;

        @NotNull
        private final YYFrameLayout o;

        @NotNull
        private final HagoOfficialLabel p;

        public static final class a implements com.yy.appbase.service.callback.d {
            final /* synthetic */ GroupMemberVH a;

            a(GroupMemberVH r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.d
            public void a(boolean r2) {
                HagoOfficialLabel r0 = GroupMemberVH.A(this.a);
                if (r0 == null) goto L10;
                if (r2 == false) goto L7;
                int r3 = 0;
            L8:
                r0.setVisibility(r3);
                return;
            L7:
                r3 = 8;
                goto L8
            }

            @Override // com.yy.appbase.service.callback.d
            public void onFailed() {
                HagoOfficialLabel r0 = GroupMemberVH.A(this.a);
                if (r0 == null) goto L7;
                r0.setVisibility(8);
                return;
            }
        }

        public GroupMemberVH(@NotNull View r9, @Nullable r r10, int r11) {
            Intrinsics.checkNotNullParameter(r9, "itemView");
            super(r9);
            this.b = r10;
            this.c = r11;
            View r12 = r9.findViewById(R.id.avatar_img);
            Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.avatar_img)");
            this.d = (CircleImageView) r12;
            View r13 = r9.findViewById(R.id.online_state_img);
            Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.online_state_img)");
            this.f = (YYImageView) r13;
            View r14 = r9.findViewById(R.id.username_tv);
            Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.id.username_tv)");
            this.g = (YYTextView) r14;
            View r15 = r9.findViewById(R.id.identity_img);
            Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.identity_img)");
            this.h = (YYImageView) r15;
            View r16 = r9.findViewById(R.id.edit_member_img);
            Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.id.edit_member_img)");
            YYImageView r17 = (YYImageView) r16;
            this.i = r17;
            View r0 = r9.findViewById(R.id.gender_img);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.gender_img)");
            this.j = (YYImageView) r0;
            View r1 = r9.findViewById(R.id.age_local_tv);
            Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.age_local_tv)");
            this.k = (YYTextView) r1;
            View r2 = r9.findViewById(R.id.invite_btn);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.invite_btn)");
            YYTextView r3 = (YYTextView) r2;
            this.l = r3;
            View r4 = r9.findViewById(R.id.channelnick_tv);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.channelnick_tv)");
            this.m = (YYTextView) r4;
            View r5 = r9.findViewById(R.id.tv_channel_title);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tv_channel_title)");
            this.n = (YYTextView) r5;
            View r6 = r9.findViewById(R.id.fl_channel_title);
            Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.fl_channel_title)");
            this.o = (YYFrameLayout) r6;
            View r7 = r9.findViewById(R.id.hagoOfficialIv);
            Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.hagoOfficialIv)");
            this.p = (HagoOfficialLabel) r7;
            com.yy.weight.extensions.k.k(r9, 0, new AnonymousClass1(this), 1, null);
            r9.setOnLongClickListener(new com.yy.hiyo.channel.component.setting.adapter.e(this));
            r17.setOnClickListener(new com.yy.hiyo.channel.component.setting.adapter.f(this));
            r3.setOnClickListener(new com.yy.hiyo.channel.component.setting.adapter.g(this));
            if (r11 != 1) goto L7;
            int r18 = R.drawable.icon_admin_edit;
        L5:
            r17.setImageDrawable(x0.e(r18));
            return;
        L7:
            if (r11 != 9) goto L10;
            r18 = R.drawable.report_radio_nor;
            goto L5
        L10:
            if (r11 != 10) goto L14;
            r3.setVisibility(0);
            return;
        }

        public static final /* synthetic */ HagoOfficialLabel A(GroupMemberVH r0) {
            return r0.p;
        }

        private final void B(String r4, String r5, YYTextView r6) {
            if (com.yy.base.utils.r.e(r5) == false) goto L6;
            return;
        L6:
            if (r4.length() <= 0) goto L8;
            boolean r0 = true;
        L9:
            if (r0 == false) goto L16;
            Intrinsics.e(r5);
            if (kotlin.text.h.S(r5, r4, true) == false) goto L17;
            int r1 = kotlin.text.h.d0(r5, r4, 0, true);
            if (r1 < 0) goto L18;
            int r7 = r4.length() + r1;
            SpannableStringBuilder r2 = new SpannableStringBuilder(r5);
            r2.setSpan(new ForegroundColorSpan(x0.b(R.color.color_ffc102)), r1, r7, 17);
            r6.setText(r2);
            return;
        L18:
            return;
        L17:
            return;
        L16:
            return;
        L8:
            r0 = false;
            goto L9
        }

        private final void D(long r3) {
            ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new a(this));
        }

        private final void E(UserInfoKS r11, com.yy.hiyo.channel.component.setting.data.i r12) {
            if (r11 == null) goto L67;
            String r0 = r11.nick;
            Intrinsics.checkNotNullExpressionValue(r0, "userInfoKS.nick");
            ChannelUser r1 = r12.c().a();
            if (r1 != null) goto L6;
        L8:
            boolean r2 = false;
        L9:
            String r5 = null;
            if (r2 == false) goto L35;
            ChannelUser r3 = r12.c().a();
            if (r3 == null) goto L14;
            String r4 = r3.remark;
        L16:
            if (com.yy.base.utils.r.e(r4) == true) goto L35;
            r r6 = this.b;
            if (r6 == null) goto L20;
            String r7 = r6.getCurrentSearchKey();
        L22:
            if (com.yy.base.utils.r.e(r7) == false) goto L30;
            this.m.setVisibility(8);
            ChannelUser r8 = r12.c().a();
            if (r8 == null) goto L26;
            r0 = r8.remark;
        L27:
            if (r0 != null) goto L29;
            r0 = "";
        L36:
            this.g.setText(r0);
            com.yy.base.imageloader.g.K(this.d, r11.avatar, R.drawable.icon_avatar_default_female);
            if (r11.hideLocation != 1) goto L39;
            this.k.setText(String.valueOf(m.e(r11.birthday)));
        L45:
            if (r11.sex != ESexType.ESTFemale.getValue()) goto L47;
            YYImageView r13 = this.j;
            int r9 = R.drawable.icon_round_female;
        L48:
            r13.setImageResource(r9);
            r r14 = this.b;
            if (r14 == null) goto L59;
            String r15 = r14.getCurrentSearchKey();
            if (r15 == null) goto L59;
            B(r15, r0, this.g);
            if (this.m.getVisibility() != 0) goto L59;
            ChannelUser r10 = r12.c().a();
            if (r10 == null) goto L57;
            r5 = r10.remark;
        L57:
            B(r15, r5, this.m);
        L59:
            if (r12.c().a() == null) goto L65;
            ChannelUser r16 = r12.c().a();
            Intrinsics.e(r16);
            if (r16.isShowChannelTitle == false) goto L65;
            ChannelUser r17 = r12.c().a();
            Intrinsics.e(r17);
            if (com.yy.base.utils.r.e(r17.channelTitleName) == true) goto L65;
            this.o.setVisibility(0);
            YYTextView r18 = this.n;
            ChannelUser r19 = r12.c().a();
            Intrinsics.e(r19);
            r18.setText(r19.channelTitleName);
            int r110 = w0.d(2.0f);
            YYTextView r20 = this.n;
            ChannelUser r111 = r12.c().a();
            Intrinsics.e(r111);
            r20.setBackground(p.c(r110, com.yy.base.utils.i.e(r111.channelTitleBg)));
            return;
        L65:
            this.o.setVisibility(8);
            return;
        L47:
            r13 = this.j;
            r9 = R.drawable.icon_round_male;
            goto L48
        L39:
            if (TextUtils.isEmpty(r11.lastLoginLocation) == true) goto L41;
            String r21 = r11.lastLoginLocation;
            String r22 = "userInfoKS.lastLoginLocation";
        L42:
            Intrinsics.checkNotNullExpressionValue(r21, r22);
            this.k.setText(x0.l(R.string.hint_member_info_age_local, new Object[]{Integer.valueOf(m.e(r11.birthday)), r21}));
            goto L45
        L41:
            r21 = x0.k(R.string.profile_no_location);
            r22 = "getString(R.string.profile_no_location)";
            goto L42
        L29:
            Intrinsics.checkNotNullExpressionValue(r0, "dataItem.data().groupUser?.remark ?: \"\"");
            goto L36
        L26:
            r0 = null;
            goto L27
        L30:
            YYTextView r23 = this.m;
            ChannelUser r24 = r12.c().a();
            if (r24 == null) goto L33;
            String r25 = r24.remark;
        L34:
            r23.setText(r25);
            this.m.setVisibility(0);
            goto L36
        L33:
            r25 = null;
            goto L34
        L20:
            r7 = null;
            goto L22
        L14:
            r4 = null;
        L35:
            this.m.setVisibility(8);
            goto L36
        L6:
            if (r1.isShowChannelNick != true) goto L8;
            r2 = true;
            goto L9
        }

        public static /* synthetic */ boolean t(GroupMemberVH r0, View r1) {
            return w(r0, r1);
        }

        public static /* synthetic */ void u(GroupMemberVH r0, View r1) {
            x(r0, r1);
        }

        public static /* synthetic */ void v(GroupMemberVH r0, View r1) {
            y(r0, r1);
        }

        private static final boolean w(GroupMemberVH r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r2.getAdapterPosition() == (-1)) goto L9;
            r r0 = r2.b;
            if (r0 == null) goto L10;
            int r4 = r2.getAdapterPosition();
            Intrinsics.checkNotNullExpressionValue(r3, "it");
            r0.ea(r4, r3);
            return true;
        L10:
            return true;
        L9:
            return true;
        }

        private static final void x(GroupMemberVH r1, View r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (r1.getAdapterPosition() == (-1)) goto L8;
            r r3 = r1.b;
            if (r3 == null) goto L9;
            r3.Za(r1.getAdapterPosition());
            return;
        L9:
            return;
        }

        private static final void y(GroupMemberVH r1, View r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (r1.getAdapterPosition() == (-1)) goto L8;
            r r3 = r1.b;
            if (r3 == null) goto L9;
            r3.C5(r1.getAdapterPosition());
            return;
        L9:
            return;
        }

        public static final /* synthetic */ r z(GroupMemberVH r0) {
            return r0.b;
        }

        public void C(@NotNull com.yy.hiyo.channel.component.setting.data.i r8, int r9) {
            Intrinsics.checkNotNullParameter(r8, "dataItem");
            com.yy.hiyo.channel.component.setting.data.g r10 = r8.c();
            E(r10.c(), r8);
            ChannelUser r0 = r10.a();
            Long r1 = null;
            if (r0 == null) goto L5;
            Integer r2 = Integer.valueOf(r0.roleType);
        L7:
            if (r2 != null) goto L10;
        L13:
            if (r2 == null) goto L19;
            if (r2.intValue() != 10) goto L19;
            YYImageView r3 = this.h;
            int r4 = R.drawable.icon_group_administrator;
        L12:
            r3.setImageDrawable(x0.e(r4));
        L26:
            if (r8.c().a() == null) goto L32;
            YYImageView r5 = this.f;
            ChannelUser r6 = r8.c().a();
            if (r6 == null) goto L30;
            Integer r7 = Integer.valueOf(r6.status);
        L31:
            Intrinsics.e(r7);
            r5.setBackground(y.a(r7.intValue()));
            goto L32
        L30:
            r7 = null;
        L32:
            UserInfoKS r11 = r10.c();
            if (r11 == null) goto L35;
            D(Long.valueOf(r11.uid).longValue());
        L35:
            r r12 = this.b;
            if (r12 != null) goto L38;
        L40:
            boolean r13 = false;
        L41:
            int r14 = -1;
            if (r13 == false) goto L56;
            int r15 = this.b.getMyRole();
            ChannelUser r16 = r8.c().a();
            if (r16 == null) goto L46;
            int r17 = r16.roleType;
        L47:
            if (r15 <= r17) goto L49;
        L55:
            this.i.setVisibility(0);
        L57:
            int r18 = this.c;
            if (r18 == 9) goto L60;
            if (r18 == 10) goto L66;
            return;
        L66:
            if (r8.e() == false) goto L69;
            this.l.setBackground(x0.e(R.drawable.bg_channel_member_invite));
            this.l.setTextColor(x0.b(R.color.color_white));
            YYTextView r19 = this.l;
            int r20 = R.string.title_channel_invite_member;
        L68:
            r19.setText(x0.k(r20));
            return;
        L69:
            this.l.setBackground(x0.e(R.color.transparent));
            this.l.setTextColor(x0.b(R.color.color_999999));
            ChannelUser r21 = r8.c().a();
            if (r21 == null) goto L72;
            r14 = r21.roleType;
        L72:
            r19 = this.l;
            if (r14 <= 1) goto L75;
            r20 = R.string.title_channel_has_joined;
            goto L68
        L75:
            r20 = R.string.title_channel_has_invite_member;
            goto L68
        L60:
            if (r8.e() == false) goto L62;
            YYImageView r22 = this.i;
            int r23 = R.drawable.report_radio_pre;
        L63:
            r22.setImageDrawable(x0.e(r23));
            return;
        L62:
            r22 = this.i;
            r23 = R.drawable.report_radio_nor;
            goto L63
        L49:
            if (this.b.J() == false) goto L56;
            r r24 = this.b;
            UserInfoKS r25 = r8.c().c();
            if (r25 == null) goto L54;
            r1 = Long.valueOf(r25.uid);
        L54:
            if (r24.d1(r1) == true) goto L56;
        L46:
            r17 = -1;
        L56:
            this.i.setVisibility(4);
            goto L57
        L38:
            if (r12.v3() != true) goto L40;
            r13 = true;
        L19:
            if (r2 != null) goto L22;
        L24:
            this.h.setVisibility(8);
            goto L26
        L22:
            if (r2.intValue() != 5) goto L24;
            r3 = this.h;
            r4 = R.drawable.icon_group_member;
            goto L12
        L10:
            if (r2.intValue() != 15) goto L13;
            r3 = this.h;
            r4 = R.drawable.icon_group_host;
            goto L12
        L5:
            r2 = null;
            goto L7
        }

        @Override // com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter.j
        public /* bridge */ /* synthetic */ void s(com.yy.hiyo.channel.component.setting.data.i r1, int r2) {
            C(r1, r2);
        }
    }

    public static final class a extends j<IGroupItem<?>> {

        @Nullable
        private final r b;
        private final int c;

        @NotNull
        private final YYTextView d;

        @NotNull
        private final YYImageView f;

        public a(@NotNull View r2, @Nullable r r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
            this.b = r3;
            this.c = r4;
            View r5 = r2.findViewById(R.id.desc_tv);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.desc_tv)");
            this.d = (YYTextView) r5;
            View r6 = r2.findViewById(R.id.add_identify_img);
            Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.add_identify_img)");
            this.f = (YYImageView) r6;
            r2.setOnClickListener(new com.yy.hiyo.channel.component.setting.adapter.a(this));
        }

        public static /* synthetic */ void t(a r0, View r1) {
            u(r0, r1);
        }

        private static final void u(a r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r2.getAdapterPosition() == (-1)) goto L13;
            int r4 = r2.c;
            int r0 = 11;
            if (r4 == 2) goto L8;
            if (r4 == 11) goto L9;
            r0 = 0;
        L9:
            r r5 = r2.b;
            if (r5 == null) goto L14;
            r5.K3(r2.getAdapterPosition(), r0);
            return;
        L14:
            return;
        L8:
            r0 = 2;
            goto L9
        }

        private final void v(boolean r2) {
            if (r2 == false) goto L4;
            this.d.setTextColor(x0.b(R.color.color_0b0505));
            YYImageView r3 = this.f;
            int r0 = R.drawable.icon_add_new_member_nor;
        L5:
            r3.setImageDrawable(x0.e(r0));
            return;
        L4:
            this.d.setTextColor(x0.b(R.color.color_cccccc));
            r3 = this.f;
            r0 = R.drawable.icon_add_new_member_dis;
            goto L5
        }

        @Override // com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter.j
        public /* bridge */ /* synthetic */ void s(IGroupItem<?> r1, int r2) {
            w(r1, r2);
        }

        public void w(@NotNull IGroupItem<?> r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "dataItem");
            if ((r2 instanceof com.yy.hiyo.channel.component.setting.data.a) == false) goto L7;
            com.yy.hiyo.channel.component.setting.data.a r4 = (com.yy.hiyo.channel.component.setting.data.a) r2;
            this.d.setText(r4.b());
            boolean r5 = r4.c();
        L5:
            v(r5);
            return;
        L7:
            if ((r2 instanceof com.yy.hiyo.channel.component.setting.data.b) == false) goto L10;
            com.yy.hiyo.channel.component.setting.data.b r6 = (com.yy.hiyo.channel.component.setting.data.b) r2;
            this.d.setText(r6.b());
            r5 = r6.c();
            goto L5
        }
    }

    public static final class b extends j<com.yy.hiyo.channel.component.setting.data.c> {

        @NotNull
        private final RoundImageView b;

        @NotNull
        private final YYImageView c;

        @NotNull
        private final YYFrameLayout d;

        @NotNull
        private final YYTextView f;

        @NotNull
        private final RecycleImageView g;

        public b(@NotNull View r4, @Nullable final r r5) {
            Intrinsics.checkNotNullParameter(r4, "itemView");
            super(r4);
            View r0 = r4.findViewById(R.id.background_iv);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.background_iv)");
            RoundImageView r1 = (RoundImageView) r0;
            this.b = r1;
            View r2 = r4.findViewById(R.id.selected_iv);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.selected_iv)");
            this.c = (YYImageView) r2;
            View r3 = r4.findViewById(R.id.fl_theme_expire);
            Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.fl_theme_expire)");
            this.d = (YYFrameLayout) r3;
            View r6 = r4.findViewById(R.id.tv_theme_expire);
            Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.tv_theme_expire)");
            YYTextView r7 = (YYTextView) r6;
            this.f = r7;
            View r8 = r4.findViewById(R.id.icon_anim);
            Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.icon_anim)");
            this.g = (RecycleImageView) r8;
            com.yy.weight.extensions.k.H(r7);
            r1.setOnClickListener(new com.yy.hiyo.channel.component.setting.adapter.b(this, r5));
        }

        public static /* synthetic */ void t(b r0, r r1, View r2) {
            u(r0, r1, r2);
        }

        private static final void u(b r1, r r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (r1.getAdapterPosition() == (-1)) goto L7;
            if (r2 == null) goto L8;
            r2.K3(r1.getAdapterPosition(), 0);
            return;
        L8:
            return;
        }

        private final String v(int r8, long r9) {
            long r0 = s1.k() / ((long) 1000);
            if (r9 <= 0) goto L6;
            com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "themeId:%s, expireTime:%s, realTime:%s", new Object[]{Integer.valueOf(r8), Long.valueOf(r9), Long.valueOf(r0)});
        L6:
            if (r9 >= r0) goto L9;
            String r10 = x0.k(R.string.short_tips_theme_today_expire);
            Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.short_tips_theme_today_expire)");
            return r10;
        L9:
            int r11 = (int) ((r9 - r0) / ((long) 86400));
            if (r11 > 0) goto L12;
            String r12 = x0.k(R.string.short_tips_theme_today_expire);
            String r13 = "{\n                    Re…expire)\n                }";
        L13:
            Intrinsics.checkNotNullExpressionValue(r12, r13);
            return r12;
        L12:
            r12 = x0.l(R.string.short_tips_theme_expire, new Object[]{Integer.valueOf(r11)});
            r13 = "{\n                    Re…erTime)\n                }";
            goto L13
        }

        @Override // com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter.j
        public /* bridge */ /* synthetic */ void s(com.yy.hiyo.channel.component.setting.data.c r1, int r2) {
            w(r1, r2);
        }

        public void w(@NotNull com.yy.hiyo.channel.component.setting.data.c r7, int r8) {
            Intrinsics.checkNotNullParameter(r7, "dataItem");
            com.yy.base.imageloader.g.R(this.b, r7.b().getPreUrl(), R.drawable.icon_default_photo);
            int r0 = 0;
            if (r7.c() == false) goto L5;
            this.c.setVisibility(0);
        L6:
            long r1 = r7.b().getExpire();
            YYFrameLayout r2 = this.d;
            if (r1 <= 0) goto L9;
            r2.setVisibility(0);
            this.f.setText(v(r7.b().getThemeId(), r7.b().getExpire()));
        L10:
            RecycleImageView r3 = this.g;
            if (r7.b().isDynamic() == true) goto L14;
            r0 = 8;
        L14:
            r3.setVisibility(r0);
            return;
        L9:
            r2.setVisibility(8);
            goto L10
        L5:
            this.c.setVisibility(4);
            goto L6
        }
    }

    public static final class c extends j<com.yy.hiyo.channel.component.setting.data.f> {

        @NotNull
        private final YYTextView b;

        public c(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
            View r3 = r2.findViewById(R.id.content_tv);
            Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.content_tv)");
            this.b = (YYTextView) r3;
        }

        @Override // com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter.j
        public /* bridge */ /* synthetic */ void s(com.yy.hiyo.channel.component.setting.data.f r1, int r2) {
            t(r1, r2);
        }

        public void t(@NotNull com.yy.hiyo.channel.component.setting.data.f r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "dataItem");
            this.b.setText(r1.b());
        }
    }

    public static final class d extends j<com.yy.hiyo.channel.component.setting.data.e> {

        @NotNull
        private final CircleImageView b;

        public d(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
            View r3 = r2.findViewById(R.id.avatar_img);
            Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.avatar_img)");
            this.b = (CircleImageView) r3;
        }

        @Override // com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter.j
        public /* bridge */ /* synthetic */ void s(com.yy.hiyo.channel.component.setting.data.e r1, int r2) {
            t(r1, r2);
        }

        public void t(@NotNull com.yy.hiyo.channel.component.setting.data.e r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "dataItem");
            com.yy.base.imageloader.g.K(this.b, r2.b(), R.drawable.icon_avatar_default_male);
        }
    }

    public static final class e extends j<com.yy.hiyo.channel.component.setting.data.i> {

        @Nullable
        private final r b;

        @NotNull
        private final CircleImageView c;

        @NotNull
        private final YYImageView d;

        @NotNull
        private final YYTextView f;

        @NotNull
        private final YYImageView g;

        @NotNull
        private final YYImageView h;

        @NotNull
        private final YYImageView i;

        @NotNull
        private final YYTextView j;

        @Nullable
        private com.yy.hiyo.channel.component.setting.data.i k;

        public e(@NotNull View r2, @Nullable r r3) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
            this.b = r3;
            View r4 = r2.findViewById(R.id.channel_invite_avatar_img);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.…hannel_invite_avatar_img)");
            this.c = (CircleImageView) r4;
            View r5 = r2.findViewById(R.id.channel_invite_online_state_img);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.…_invite_online_state_img)");
            this.d = (YYImageView) r5;
            View r6 = r2.findViewById(R.id.channel_invite_username_tv);
            Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.…annel_invite_username_tv)");
            this.f = (YYTextView) r6;
            View r7 = r2.findViewById(R.id.channel_invite_identity_img);
            Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.…nnel_invite_identity_img)");
            this.g = (YYImageView) r7;
            View r8 = r2.findViewById(R.id.channel_invite_edit_member_img);
            Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.…l_invite_edit_member_img)");
            this.h = (YYImageView) r8;
            View r9 = r2.findViewById(R.id.channel_invite_gender_img);
            Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.…hannel_invite_gender_img)");
            this.i = (YYImageView) r9;
            View r10 = r2.findViewById(R.id.channel_invite_age_local_tv);
            Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.…nnel_invite_age_local_tv)");
            this.j = (YYTextView) r10;
            r2.setOnClickListener(new com.yy.hiyo.channel.component.setting.adapter.c(this));
            r2.setOnLongClickListener(new com.yy.hiyo.channel.component.setting.adapter.d(this));
        }

        public static /* synthetic */ void t(e r0, View r1) {
            v(r0, r1);
        }

        public static /* synthetic */ boolean u(e r0, View r1) {
            return w(r0, r1);
        }

        private static final void v(e r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            if (r4.getAdapterPosition() == (-1)) goto L13;
            r r6 = r4.b;
            if (r6 == null) goto L14;
            int r0 = r4.getAdapterPosition();
            com.yy.hiyo.channel.component.setting.data.i r1 = r4.k;
            boolean r2 = false;
            if (r1 != null) goto L9;
        L11:
            r6.Z2(r0, 1, !r2, r4.k);
            return;
        L9:
            if (r1.h() != true) goto L11;
            r2 = true;
            goto L11
        L14:
            return;
        }

        private static final boolean w(e r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r2.getAdapterPosition() == (-1)) goto L9;
            r r0 = r2.b;
            if (r0 == null) goto L10;
            int r4 = r2.getAdapterPosition();
            Intrinsics.checkNotNullExpressionValue(r3, "it");
            r0.ea(r4, r3);
            return true;
        L10:
            return true;
        L9:
            return true;
        }

        private final void y(UserInfoKS r8) {
            if (r8 == null) goto L30;
            this.f.setText(r8.nick);
            com.yy.base.imageloader.g.K(this.c, r8.avatar, R.drawable.icon_avatar_default_female);
            if (r8.hideLocation != 1) goto L6;
            this.j.setText(String.valueOf(m.e(r8.birthday)));
        L12:
            if (r8.sex != ESexType.ESTFemale.getValue()) goto L14;
            YYImageView r0 = this.i;
            int r1 = R.drawable.icon_round_female;
        L15:
            r0.setImageResource(r1);
            r r2 = this.b;
            if (r2 == null) goto L31;
            String r3 = r2.getCurrentSearchKey();
            if (r3 != null) goto L20;
            return;
        L20:
            if (r3.length() <= 0) goto L22;
            boolean r4 = true;
        L23:
            if (r4 == false) goto L33;
            String r5 = r8.nick;
            Intrinsics.checkNotNullExpressionValue(r5, "userInfoKS.nick");
            if (kotlin.text.h.S(r5, r3, true) == false) goto L34;
            String r6 = r8.nick;
            Intrinsics.checkNotNullExpressionValue(r6, "userInfoKS.nick");
            int r7 = kotlin.text.h.d0(r6, r3, 0, true);
            if (r7 < 0) goto L35;
            int r9 = r3.length() + r7;
            SpannableStringBuilder r10 = new SpannableStringBuilder(r8.nick);
            r10.setSpan(new ForegroundColorSpan(x0.b(R.color.color_ffc102)), r7, r9, 17);
            this.f.setText(r10);
            return;
        L35:
            return;
        L34:
            return;
        L33:
            return;
        L22:
            r4 = false;
            goto L23
        L31:
            return;
        L14:
            r0 = this.i;
            r1 = R.drawable.icon_round_male;
            goto L15
        L6:
            if (TextUtils.isEmpty(r8.lastLoginLocation) == true) goto L8;
            String r11 = r8.lastLoginLocation;
            String r12 = "userInfoKS.lastLoginLocation";
        L9:
            Intrinsics.checkNotNullExpressionValue(r11, r12);
            this.j.setText(x0.l(R.string.hint_member_info_age_local, new Object[]{Integer.valueOf(m.e(r8.birthday)), r11}));
            goto L12
        L8:
            r11 = x0.k(R.string.profile_no_location);
            r12 = "getString(R.string.profile_no_location)";
            goto L9
        }

        @Override // com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter.j
        public /* bridge */ /* synthetic */ void s(com.yy.hiyo.channel.component.setting.data.i r1, int r2) {
            x(r1, r2);
        }

        public void x(@NotNull com.yy.hiyo.channel.component.setting.data.i r8, int r9) {
            Intrinsics.checkNotNullParameter(r8, "dataItem");
            this.k = r8;
            com.yy.hiyo.channel.component.setting.data.g r10 = r8.c();
            y(r10.c());
            ChannelUser r0 = r10.a();
            if (r0 == null) goto L5;
            Integer r1 = Integer.valueOf(r0.roleType);
        L6:
            int r2 = 8;
            if (r1 == null) goto L14;
            if (r1.intValue() != 15) goto L14;
            YYImageView r3 = this.g;
            int r4 = R.drawable.icon_group_host;
        L12:
            r3.setImageDrawable(x0.e(r4));
        L26:
            YYImageView r5 = this.d;
            if (r10.b() != 1) goto L29;
            r2 = 0;
        L29:
            r5.setVisibility(r2);
            YYImageView r6 = this.h;
            if (r8.h() == false) goto L32;
            int r7 = R.drawable.report_radio_pre;
        L33:
            r6.setBackgroundResource(r7);
            if (r8.g() == false) goto L36;
            this.itemView.setEnabled(false);
            this.h.setBackgroundResource(R.drawable.report_radio_disenable);
            return;
        L36:
            this.itemView.setEnabled(true);
            return;
        L32:
            r7 = R.drawable.report_radio_nor;
        L14:
            if (r1 == null) goto L20;
            if (r1.intValue() != 10) goto L20;
            r3 = this.g;
            r4 = R.drawable.icon_group_administrator;
        L20:
            if (r1 != null) goto L23;
        L25:
            this.g.setVisibility(8);
            goto L26
        L23:
            if (r1.intValue() != 5) goto L25;
            r3 = this.g;
            r4 = R.drawable.icon_group_member;
            goto L12
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class f extends j<com.yy.hiyo.channel.component.setting.data.m> {

        @Nullable
        private final r b;

        @NotNull
        private final YYTextView c;

        @NotNull
        private final CheckBox d;

        public f(@NotNull View r2, @Nullable r r3) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
            this.b = r3;
            View r4 = r2.findViewById(R.id.desc_tv);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.desc_tv)");
            this.c = (YYTextView) r4;
            View r5 = r2.findViewById(R.id.checkbox);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.checkbox)");
            this.d = (CheckBox) r5;
            r2.setOnClickListener(new com.yy.hiyo.channel.component.setting.adapter.h(this));
        }

        public static /* synthetic */ void t(f r0, View r1) {
            u(r0, r1);
        }

        private static final void u(f r1, View r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (r1.getAdapterPosition() == (-1)) goto L8;
            r r3 = r1.b;
            if (r3 == null) goto L9;
            r3.K3(r1.getAdapterPosition(), 5);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter.j
        public /* bridge */ /* synthetic */ void s(com.yy.hiyo.channel.component.setting.data.m r1, int r2) {
            v(r1, r2);
        }

        public void v(@NotNull com.yy.hiyo.channel.component.setting.data.m r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "dataItem");
            this.c.setText(r2.b().a());
            this.d.setChecked(r2.c());
        }
    }

    public static final class g extends j<n> {

        @NotNull
        private final YYTextView b;

        public g(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
            View r3 = r2.findViewById(R.id.summary_tv);
            Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.summary_tv)");
            this.b = (YYTextView) r3;
        }

        @Override // com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter.j
        public /* bridge */ /* synthetic */ void s(n r1, int r2) {
            t(r1, r2);
        }

        public void t(@NotNull n r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "dataItem");
            this.b.setText(r1.b());
        }
    }

    public static final class h extends j<IGroupItem<?>> {

        @NotNull
        private final q0 b;

        @Nullable
        private final r c;
        private final int d;

        public h(@NotNull q0 r3, @Nullable r r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "binding");
            YYConstraintLayout r0 = r3.b();
            Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
            super(r0);
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public static /* synthetic */ void t(h r0, View r1) {
            w(r0, r1);
        }

        public static /* synthetic */ void u(h r0, View r1) {
            x(r0, r1);
        }

        private static final void w(h r1, View r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r3 = r1.c;
            if (r3 == null) goto L6;
            r3.K3(r1.getAdapterPosition(), r1.d);
            return;
        }

        private static final void x(h r1, View r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r r3 = r1.c;
            if (r3 == null) goto L6;
            r3.K3(r1.getAdapterPosition(), r1.d);
            return;
        }

        @Override // com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter.j
        public /* bridge */ /* synthetic */ void s(IGroupItem<?> r1, int r2) {
            v(r1, r2);
        }

        public void v(@NotNull IGroupItem<?> r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "dataItem");
            Object r7 = r5.a();
            if ((r7 instanceof o) == false) goto L5;
            o r8 = (o) r7;
        L6:
            if (r8 == null) goto L16;
            this.b.f.setText(r8.d());
            int r3 = 0;
            this.b.b.setText(x0.l(R.string.hint_channel_total_members_count, new Object[]{Integer.valueOf(r8.a())}));
            YYTextView r9 = this.b.d;
            if (r8.b() == false) goto L10;
            int r0 = 0;
        L11:
            r9.setVisibility(r0);
            YYImageView r10 = this.b.c;
            if (r8.b() == true) goto L15;
            r3 = 4;
        L15:
            r10.setVisibility(r3);
            goto L16
        L10:
            r0 = 4;
        L16:
            this.b.d.setOnClickListener(new com.yy.hiyo.channel.component.setting.adapter.i(this));
            this.b.c.setOnClickListener(new com.yy.hiyo.channel.component.setting.adapter.j(this));
            return;
        L5:
            r8 = null;
            goto L6
        }
    }

    public static final class i extends j<com.yy.hiyo.channel.component.setting.data.k> {

        @NotNull
        private final RoundImageView b;

        @NotNull
        private final YYImageView c;

        @NotNull
        private final YYFrameLayout d;

        @NotNull
        private final YYTextView f;

        public i(@NotNull View r4, @Nullable final r r5) {
            Intrinsics.checkNotNullParameter(r4, "itemView");
            super(r4);
            View r0 = r4.findViewById(R.id.background_iv);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.background_iv)");
            RoundImageView r1 = (RoundImageView) r0;
            this.b = r1;
            View r2 = r4.findViewById(R.id.selected_iv);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.selected_iv)");
            this.c = (YYImageView) r2;
            View r3 = r4.findViewById(R.id.fl_theme_expire);
            Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.fl_theme_expire)");
            this.d = (YYFrameLayout) r3;
            View r6 = r4.findViewById(R.id.tv_theme_expire);
            Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.tv_theme_expire)");
            this.f = (YYTextView) r6;
            r1.setOnClickListener(new k(this, r5));
        }

        public static /* synthetic */ void t(i r0, r r1, View r2) {
            u(r0, r1, r2);
        }

        private static final void u(i r1, r r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (r1.getAdapterPosition() == (-1)) goto L7;
            if (r2 == null) goto L8;
            r2.K3(r1.getAdapterPosition(), 0);
            return;
        L8:
            return;
        }

        private final String v(int r8, long r9) {
            long r0 = s1.k() / ((long) 1000);
            if (r9 <= 0) goto L6;
            com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "themeId:%s, expireTime:%s, realTime:%s", new Object[]{Integer.valueOf(r8), Long.valueOf(r9), Long.valueOf(r0)});
        L6:
            if (r9 >= r0) goto L9;
            String r10 = x0.k(R.string.short_tips_theme_today_expire);
            Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.short_tips_theme_today_expire)");
            return r10;
        L9:
            int r11 = (int) ((r9 - r0) / ((long) 86400));
            if (r11 > 0) goto L12;
            String r12 = x0.k(R.string.short_tips_theme_today_expire);
            String r13 = "{\n                    Re…expire)\n                }";
        L13:
            Intrinsics.checkNotNullExpressionValue(r12, r13);
            return r12;
        L12:
            r12 = x0.l(R.string.short_tips_theme_expire, new Object[]{Integer.valueOf(r11)});
            r13 = "{\n                    Re…erTime)\n                }";
            goto L13
        }

        @Override // com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter.j
        public /* bridge */ /* synthetic */ void s(com.yy.hiyo.channel.component.setting.data.k r1, int r2) {
            w(r1, r2);
        }

        public void w(@NotNull com.yy.hiyo.channel.component.setting.data.k r6, int r7) {
            Intrinsics.checkNotNullParameter(r6, "dataItem");
            com.yy.base.imageloader.g.R(this.b, r6.b().getUrl(), R.drawable.icon_default_photo);
            if (r6.c() == false) goto L5;
            this.c.setVisibility(0);
        L7:
            if (r6.b().getExpire() <= 0) goto L9;
            this.d.setVisibility(0);
            this.f.setText(v(r6.b().getThemeId(), r6.b().getExpire()));
            return;
        L9:
            this.d.setVisibility(8);
            return;
        L5:
            this.c.setVisibility(4);
            goto L7
        }
    }

    public static abstract class j<T> extends RecyclerView.a0 {
        public j(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
        }

        public abstract void s(T r1, int r2);
    }

    public GroupItemListAdapter(@Nullable r r1) {
        this.i = r1;
        this.j = new ArrayList();
        this.k = "ChannelItemListAdapter";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        return this.j.get(r2).type();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        v((j) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return w(r1, r2);
    }

    @NotNull
    public final List<T> r() {
        return this.j;
    }

    public final void s(int r2, @NotNull T r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        this.j.add(r2, r3);
        notifyItemInserted(r2);
    }

    public final void setData(@NotNull List<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        this.j.clear();
        this.j.addAll(r2);
        notifyDataSetChanged();
    }

    public final void t(@NotNull T r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        this.j.add(r2);
        notifyItemInserted(this.j.size() - 1);
    }

    public final void u(@NotNull List<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        this.j.addAll(r2);
        notifyDataSetChanged();
    }

    public void v(@NotNull j<T> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        r2.s(this.j.get(r3), r3);
    }

    @NotNull
    public j<T> w(@NotNull ViewGroup r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "parent");
        switch(r8) {
            case 1: goto L30;
            case 2: goto L28;
            case 3: goto L21;
            case 4: goto L19;
            case 5: goto L17;
            case 6: goto L15;
            case 7: goto L13;
            case 8: goto L11;
            case 9: goto L30;
            case 10: goto L9;
            case 11: goto L28;
            case 12: goto L21;
            case 13: goto L7;
            case 14: goto L5;
            default: goto L4;
        };
    L4:
        Context r2 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "parent.context");
        LayoutInflater r1 = LayoutInflater.from(r2);     // Catch: Exception -> L34
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L34
        q0 r9 = q0.c(r1, r7, false);     // Catch: Exception -> L34
    L36:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(\n        …inflate\n                )");
        return new h(r9, this.i, r8);
    L34:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r3 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        r9 = q0.c(r3, r7, false);
        goto L36
    L5:
        View r10 = LayoutInflater.from(r7.getContext()).inflate(R.layout.item_channel_selector_multi_list_channel, r7, false);
        Intrinsics.checkNotNullExpressionValue(r10, "from(parent.context).inf…           parent, false)");
        return new f(r10, this.i);
    L7:
        View r11 = LayoutInflater.from(r7.getContext()).inflate(R.layout.item_channel_background_a, r7, false);
        Intrinsics.checkNotNullExpressionValue(r11, "from(parent.context).inf…kground_a, parent, false)");
        return new b(r11, this.i);
    L9:
        View r12 = LayoutInflater.from(r7.getContext()).inflate(R.layout.item_channel_member_list_invite, r7, false);
        Intrinsics.checkNotNullExpressionValue(r12, "from(parent.context).inf…           parent, false)");
        return new e(r12, this.i);
    L11:
        View r13 = LayoutInflater.from(r7.getContext()).inflate(R.layout.item_channel_background, r7, false);
        Intrinsics.checkNotNullExpressionValue(r13, "from(parent.context).inf…ackground, parent, false)");
        return new i(r13, this.i);
    L13:
        View r14 = LayoutInflater.from(r7.getContext()).inflate(R.layout.item_channel_list_circle_avatar_channel, r7, false);
        Intrinsics.checkNotNullExpressionValue(r14, "from(parent.context).inf…                   false)");
        return new d(r14);
    L15:
        View r15 = LayoutInflater.from(r7.getContext()).inflate(R.layout.item_channel_list_circle_number_channel, r7, false);
        Intrinsics.checkNotNullExpressionValue(r15, "from(parent.context).inf…                   false)");
        return new c(r15);
    L17:
        View r16 = LayoutInflater.from(r7.getContext()).inflate(R.layout.item_channel_selector_list_channel, r7, false);
        Intrinsics.checkNotNullExpressionValue(r16, "from(parent.context).inf…           parent, false)");
        return new f(r16, this.i);
    L19:
        View r17 = LayoutInflater.from(r7.getContext()).inflate(R.layout.item_channel_role_permission_list_channel, r7, false);
        Intrinsics.checkNotNullExpressionValue(r17, "from(parent.context).inf…                   false)");
        return new g(r17);
    L21:
        Context r4 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "parent.context");
        LayoutInflater r5 = LayoutInflater.from(r4);     // Catch: Exception -> L24
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L24
        q0 r18 = q0.c(r5, r7, false);     // Catch: Exception -> L24
    L26:
        Intrinsics.checkNotNullExpressionValue(r18, "bindingInflate(\n        …inflate\n                )");
        return new h(r18, this.i, r8);
    L24:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r4, e);
        LayoutInflater r6 = LayoutInflater.from(r4);
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");
        r18 = q0.c(r6, r7, false);
        goto L26
    L28:
        View r19 = LayoutInflater.from(r7.getContext()).inflate(R.layout.item_channel_add_identify_list_channel, r7, false);
        Intrinsics.checkNotNullExpressionValue(r19, "from(parent.context).inf…           parent, false)");
        return new a(r19, this.i, r8);
    L30:
        View r20 = LayoutInflater.from(r7.getContext()).inflate(R.layout.item_channel_member_list_channel, r7, false);
        Intrinsics.checkNotNullExpressionValue(r20, "from(parent.context).inf…           parent, false)");
        return new GroupMemberVH(r20, this.i, r8);
    }

    public final void x(int r2) {
        if (r2 >= this.j.size()) goto L6;
        this.j.remove(r2);
        notifyItemRemoved(r2);
        return;
    }
}
