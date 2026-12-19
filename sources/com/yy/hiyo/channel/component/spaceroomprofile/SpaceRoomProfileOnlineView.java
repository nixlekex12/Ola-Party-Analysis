package com.yy.hiyo.channel.component.spaceroomprofile;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.c3;
import com.yy.appbase.unifyconfig.config.d3;
import com.yy.appbase.unifyconfig.config.o3;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.databinding.t5;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.RoundImageView;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.BannedStatus;
import net.ihago.channel.srv.mgr.GetBannedStatusReq;
import net.ihago.channel.srv.mgr.GetBannedStatusRes;
import net.ihago.channel.srv.mgr.GetOnlinesReq;
import net.ihago.channel.srv.mgr.GetOnlinesRes;
import net.ihago.money.api.dressup.EGender;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SpaceRoomProfileOnlineView extends YYLinearLayout {

    @NotNull
    public static final b r = null;

    @NotNull
    private final String a;

    @NotNull
    private final i b;

    @NotNull
    private final t5 c;

    @NotNull
    private List<Long> d;

    @NotNull
    private List<String> f;

    @NotNull
    private List<Long> g;

    @NotNull
    private List<String> h;

    @NotNull
    private final RecyclerView.Adapter<RecyclerView.a0> i;
    private final long j;
    private final int k;

    @NotNull
    private final Map<Long, DressGender> l;

    @NotNull
    private final Map<Long, ProhibitData> m;

    @NotNull
    private final Map<Long, MicStatusData> n;
    private boolean o;

    @NotNull
    private final f p;

    @NotNull
    private final j1 q;

    private static final class DressGender extends com.yy.base.event.kvo.e {

        @NotNull
        public static final a Companion = null;

        @KvoFieldAnnotation(name = "gender")
        private int gender;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public DressGender() {
            this.gender = EGender.GENDER_NONE.getValue();
        }

        public final int getGender() {
            return this.gender;
        }

        public final void setGender(int r2) {
            setValue("gender", Integer.valueOf(r2));
        }
    }

    private static final class MicStatusData extends com.yy.base.event.kvo.e {

        @NotNull
        public static final a Companion = null;

        @KvoFieldAnnotation(name = "kvo_in_mic_status")
        private boolean inMic;

        @KvoFieldAnnotation(name = "kvo_mic_status")
        private long micStatus;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public MicStatusData() {
        }

        public final boolean getInMic() {
            return this.inMic;
        }

        public final long getMicStatus() {
            return this.micStatus;
        }

        public final void setInMic(boolean r2) {
            setValue("kvo_in_mic_status", Boolean.valueOf(r2));
        }

        public final void setMicStatus(long r1) {
            setValue("kvo_mic_status", Long.valueOf(r1));
        }
    }

    private static final class ProhibitData extends com.yy.base.event.kvo.e {

        @NotNull
        public static final a Companion = null;

        @KvoFieldAnnotation(name = "kvo_prohibit")
        private boolean banned;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public ProhibitData() {
        }

        public final boolean getBanned() {
            return this.banned;
        }

        public final void setBanned(boolean r2) {
            setValue("kvo_prohibit", Boolean.valueOf(r2));
        }
    }

    @SourceDebugExtension
    public static final class a extends RecyclerView.Adapter<RecyclerView.a0> {
        final /* synthetic */ SpaceRoomProfileOnlineView i;
        final /* synthetic */ c3 j;

        a(SpaceRoomProfileOnlineView r1, c3 r2) {
            this.i = r1;
            this.j = r2;
        }

        private final Object getItem(int r2) {
            if (r2 >= SpaceRoomProfileOnlineView.H(this.i).size()) goto L7;
            List r0 = SpaceRoomProfileOnlineView.H(this.i);
        L6:
            return r0.get(r2);
        L7:
            r2 = r2 - SpaceRoomProfileOnlineView.H(this.i).size();
            if (r2 >= SpaceRoomProfileOnlineView.F(this.i).size()) goto L10;
            r0 = SpaceRoomProfileOnlineView.F(this.i);
            goto L6
        L10:
            r2 = r2 - SpaceRoomProfileOnlineView.F(this.i).size();
            if (r2 >= SpaceRoomProfileOnlineView.u(this.i).size()) goto L13;
            r0 = SpaceRoomProfileOnlineView.u(this.i);
            goto L6
        L13:
            r2 = r2 - SpaceRoomProfileOnlineView.u(this.i).size();
            r0 = SpaceRoomProfileOnlineView.s(this.i);
            goto L6
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return ((SpaceRoomProfileOnlineView.F(this.i).size() + SpaceRoomProfileOnlineView.H(this.i).size()) + SpaceRoomProfileOnlineView.s(this.i).size()) + SpaceRoomProfileOnlineView.u(this.i).size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int r1) {
            return !(getItem(r1) instanceof Long) ? 1 : 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NotNull RecyclerView.a0 r13, int r14) {
            Intrinsics.checkNotNullParameter(r13, "holder");
            if ((r13 instanceof d) == false) goto L15;
            Object r0 = getItem(r14);
            Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Long");
            long r3 = ((Long) r0).longValue();
            d r1 = (d) r13;
            long r5 = SpaceRoomProfileOnlineView.C(this.i);
            int r7 = SpaceRoomProfileOnlineView.E(this.i);
            Map r15 = SpaceRoomProfileOnlineView.J(this.i);
            Long r2 = Long.valueOf(r3);
            Object r4 = r15.get(r2);
            if (r4 != null) goto L7;
            r4 = new DressGender();
            r15.put(r2, r4);
        L7:
            DressGender r8 = (DressGender) r4;
            Map r16 = SpaceRoomProfileOnlineView.D(this.i);
            Long r6 = Long.valueOf(r3);
            Object r9 = r16.get(r6);
            if (r9 != null) goto L10;
            r9 = new ProhibitData();
            r16.put(r6, r9);
        L10:
            ProhibitData r10 = (ProhibitData) r9;
            Map r17 = SpaceRoomProfileOnlineView.B(this.i);
            Long r11 = Long.valueOf(r3);
            Object r12 = r17.get(r11);
            Object r18 = r12;
            if (r12 != null) goto L13;
            MicStatusData r19 = new MicStatusData();
            r19.setInMic(false);
            r17.put(r11, r19);
            r18 = r19;
        L13:
            r1.E(r14, r3, r5, r7, r8, r10, (MicStatusData) r18, this.j);
            return;
        L15:
            if ((r13 instanceof e) == false) goto L19;
            Object r20 = getItem(r14);
            Intrinsics.f(r20, "null cannot be cast to non-null type kotlin.String");
            ((e) r13).s(r14, (String) r20);
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "parent");
            if (r6 != 0) goto L5;
            View r7 = LayoutInflater.from(r5.getContext()).inflate(R.layout.view_space_room_profile_online_holder, r5, false);
            Intrinsics.checkNotNullExpressionValue(r7, "from(parent.context)\n   …           parent, false)");
            return new d(r7, SpaceRoomProfileOnlineView.z(this.i), SpaceRoomProfileOnlineView.A(this.i), SpaceRoomProfileOnlineView.K(this.i));
        L5:
            View r8 = LayoutInflater.from(r5.getContext()).inflate(R.layout.view_space_room_profile_online_title_holder, r5, false);
            Intrinsics.checkNotNullExpressionValue(r8, "from(parent.context)\n   …           parent, false)");
            return new e(r8);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface c {
        void a(long r1);
    }

    private static final class d extends RecyclerView.a0 {

        @NotNull
        private final String b;

        @NotNull
        private final i c;

        @NotNull
        private final c d;
        private final RoundImageView f;
        private final YYTextView g;
        private final View h;
        private final RecycleImageView i;
        private final RecycleImageView j;
        private final RecycleImageView k;
        private final RecycleImageView l;

        @NotNull
        private final com.yy.base.event.kvo.helper.a m;
        private final g0 n;

        @Nullable
        private d3 o;

        @Nullable
        private UserInfoKS p;

        @Nullable
        private DressGender q;

        @Nullable
        private ProhibitData r;

        @Nullable
        private MicStatusData s;
        private int t;
        private int u;
        private long v;

        public static final class a implements d1.b {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.b
            public void a(@Nullable com.yy.hiyo.channel.base.service.j r1, int r2, @Nullable String r3, @Nullable Exception r4) {
                com.yy.base.logger.m.d("SpaceRoomProfileOnlineView", "onBandUser onError errorCode" + r2 + " errorTips:" + r3, new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.b
            public void b(@Nullable com.yy.hiyo.channel.base.service.j r5, long r6, long r8) {
                boolean r7 = false;
                com.yy.base.logger.m.l("SpaceRoomProfileOnlineView", "onBandUser onSuccess:uid:" + r6 + " banTime:" + r8, new Object[0]);
                ProhibitData r9 = d.y(this.a);
                if (r9 != null) goto L6;
            L9:
                com.yy.hiyo.channel.component.spaceroomprofile.g r10 = com.yy.hiyo.channel.component.spaceroomprofile.g.a;
                String r11 = this.a.B();
                Integer r2 = null;
                if (r5 == null) goto L16;
                com.yy.hiyo.channel.base.service.plugin.a r3 = r5.R2();
                if (r3 == null) goto L16;
                ChannelPluginData r4 = r3.yf();
                if (r4 == null) goto L16;
                String r12 = r4.getPluginId();
            L17:
                if (r5 == null) goto L21;
                d1 r13 = r5.t3();
                if (r13 == null) goto L21;
                r2 = Integer.valueOf(r13.d4());
            L21:
                String r14 = String.valueOf(r2);
                if (r8 <= 0) goto L24;
                String r15 = "0";
            L25:
                r10.c(r11, r12, r14, r15);
                return;
            L24:
                r15 = "1";
            L16:
                r12 = null;
                goto L17
            L6:
                if (r8 <= 0) goto L8;
                r7 = true;
            L8:
                r9.setBanned(r7);
                goto L9
            }

            @Override // com.yy.hiyo.channel.base.service.d1.b
            public void c() {
                com.yy.base.logger.m.d("SpaceRoomProfileOnlineView", "onBandUser onFailUnauthorized", new Object[0]);
            }
        }

        public static final class b implements z0 {
            final /* synthetic */ d a;

            b(d r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.z0
            public void R(long r4) {
                if (r4 != 1) goto L6;
                ToastUtils.q(this.a.itemView.getContext(), x0.k(R.string.tips_channel_notice_no_permit), 0);
                return;
            }

            @Override // com.yy.hiyo.channel.base.service.z0
            public void onSuccess() {
            }
        }

        public d(@NotNull View r2, @NotNull String r3, @NotNull i r4, @NotNull c r5) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            Intrinsics.checkNotNullParameter(r3, "mCid");
            Intrinsics.checkNotNullParameter(r4, "mListener");
            Intrinsics.checkNotNullParameter(r5, "optionListener");
            super(r2);
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = (RoundImageView) r2.findViewById(R.id.vsrpoh_logo);
            this.g = (YYTextView) r2.findViewById(R.id.vsrpoh_name);
            this.h = r2.findViewById(R.id.vsrpoh_sex);
            this.i = (RecycleImageView) r2.findViewById(R.id.vsrpoh_owner);
            RecycleImageView r6 = (RecycleImageView) r2.findViewById(R.id.vsrpoh_message);
            this.j = r6;
            this.k = (RecycleImageView) r2.findViewById(R.id.vsrpoh_banned);
            this.l = (RecycleImageView) r2.findViewById(R.id.vsrpoh_mic);
            this.m = new com.yy.base.event.kvo.helper.a(this);
            this.n = (g0) ServiceManagerProxy.getService(g0.class);
            this.t = -1;
            this.u = -1;
            r2.setOnClickListener(new c0(this));
            r6.setOnClickListener(new d0(this));
        }

        private final void C() {
            DressGender r0 = this.q;
            if (r0 == null) goto L54;
            UserInfoKS r1 = this.p;
            if (r1 == null) goto L55;
            int r2 = r0.getGender();
            EGender r3 = EGender.GENDER_WOMEN;
            if (r2 != r3.getValue()) goto L9;
            int r4 = R.drawable.icon_avatar_default_female;
        L10:
            String r5 = r1.avatar3d;
            boolean r6 = true;
            if (r5 != null) goto L13;
        L16:
            boolean r7 = true;
        L18:
            if (r7 == true) goto L20;
            com.yy.base.imageloader.g.D(this.f, r5, 50, 50, r4);
            return;
        L20:
            if (this.o == null) goto L50;
            int r8 = r0.getGender();
            String r9 = null;
            if (r8 != EGender.GENDER_MAN.getValue()) goto L29;
            d3 r10 = this.o;
            if (r10 == null) goto L40;
            o3 r11 = r10.b();
            if (r11 == null) goto L40;
        L27:
            r9 = r11.a();
        L40:
            com.yy.base.logger.m.l("SpaceRoomProfileOnlineView", "handleAvatar url: " + r9, new Object[0]);
            if (r9 != null) goto L43;
        L46:
            RoundImageView r12 = this.f;
            if (r6 == true) goto L51;
            com.yy.base.imageloader.g.D(r12, r9, 50, 50, r4);
            return;
        L51:
            com.yy.base.imageloader.g.Z(r4, r12, com.yy.base.imageloader.d.a());
            return;
        L43:
            if (kotlin.text.h.C(r9) == true) goto L46;
            r6 = false;
            goto L46
        L29:
            if (r8 != r3.getValue()) goto L35;
            d3 r13 = this.o;
            if (r13 == null) goto L40;
            r11 = r13.a();
            if (r11 == null) goto L40;
        L35:
            d3 r14 = this.o;
            if (r14 == null) goto L40;
            r11 = r14.c();
            if (r11 == null) goto L40;
        L50:
            com.yy.base.logger.m.d("SpaceRoomProfileOnlineView", "handleAvatar config is null", new Object[0]);
            r12 = this.f;
            goto L51
        L13:
            if (kotlin.text.h.C(r5) == true) goto L16;
            r7 = false;
            goto L18
        L9:
            r4 = R.drawable.icon_avatar_default_male;
            goto L10
        L55:
            return;
        }

        private static final void D(d r0, boolean r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.z(!r1);
        }

        private final void F() {
            if (this.t <= this.u) goto L25;
            MicStatusData r0 = this.s;
            final boolean r1 = true;
            if (r0 != null) goto L7;
        L9:
            boolean r2 = false;
        L10:
            if (r2 == false) goto L26;
            this.l.setVisibility(0);
            MicStatusData r3 = this.s;
            if (r3 == null) goto L14;
            long r5 = r3.getMicStatus();
        L16:
            if ((r5 & 8) > 0) goto L19;
            r1 = false;
        L19:
            RecycleImageView r4 = this.l;
            if (r1 == false) goto L22;
            int r6 = R.drawable.icon_virtual_profile_online_open_mic;
        L23:
            com.yy.base.imageloader.g.P(r4, r6);
            this.l.setOnClickListener(new b0(this, r1));
            return;
        L22:
            r6 = R.drawable.icon_virtual_profile_online_close_mic;
            goto L23
        L14:
            r5 = 0;
            goto L16
        L26:
            return;
        L7:
            if (r0.getInMic() != true) goto L9;
            r2 = true;
            goto L10
        }

        private static final void G(d r3, boolean r4, View r5) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            com.yy.hiyo.channel.base.service.j r6 = r3.A();
            if (r6 == null) goto L7;
            t0 r7 = r6.D3();
            if (r7 == null) goto L7;
            r7.f4(r3.v, r4, new b(r3));
        L7:
            com.yy.hiyo.channel.component.spaceroomprofile.g r8 = com.yy.hiyo.channel.component.spaceroomprofile.g.a;
            String r0 = r3.b;
            com.yy.hiyo.channel.base.service.j r1 = r3.A();
            Integer r2 = null;
            if (r1 == null) goto L14;
            com.yy.hiyo.channel.base.service.plugin.a r9 = r1.R2();
            if (r9 == null) goto L14;
            ChannelPluginData r10 = r9.yf();
            if (r10 == null) goto L14;
            String r11 = r10.getPluginId();
        L15:
            com.yy.hiyo.channel.base.service.j r12 = r3.A();
            if (r12 == null) goto L20;
            d1 r13 = r12.t3();
            if (r13 == null) goto L20;
            r2 = Integer.valueOf(r13.d4());
        L20:
            r8.b(r0, r11, String.valueOf(r2), r4);
            return;
        L14:
            r11 = null;
            goto L15
        }

        public static /* synthetic */ void s(d r0, boolean r1, View r2) {
            D(r0, r1, r2);
        }

        public static /* synthetic */ void t(d r0, View r1) {
            w(r0, r1);
        }

        public static /* synthetic */ void u(d r0, View r1) {
            x(r0, r1);
        }

        public static /* synthetic */ void v(d r0, boolean r1, View r2) {
            G(r0, r1, r2);
        }

        private static final void w(d r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            UserInfoKS r6 = r4.p;
            if (r6 == null) goto L6;
            ProfileReportBean r0 = new ProfileReportBean();
            r0.setUid(Long.valueOf(r6.uid));
            r0.setSource(22);
            com.yy.framework.core.v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, 13, -1, r0);
            r4.c.b();
            return;
        }

        private static final void x(d r5, View r6) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            UserInfoKS r7 = r5.p;
            if (r7 == null) goto L14;
            Message r0 = Message.obtain();
            r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
            Bundle r1 = new Bundle();
            r1.putLong("target_uid", r7.uid);
            r1.putInt("im_page_source", 11);
            r0.setData(r1);
            com.yy.framework.core.v.r().n(r0);
            r5.c.b();
            i r2 = r5.c;
            String r3 = r5.b;
            long r4 = r7.uid;
            com.yy.hiyo.channel.base.service.j r8 = r5.A();
            if (r8 == null) goto L11;
            com.yy.hiyo.channel.base.service.plugin.a r9 = r8.R2();
            if (r9 == null) goto L11;
            ChannelPluginData r10 = r9.yf();
            if (r10 == null) goto L11;
            String r11 = r10.getPluginId();
        L12:
            r2.c(r3, r4, r11);
            return;
        L11:
            r11 = null;
            goto L12
        }

        public static final /* synthetic */ ProhibitData y(d r0) {
            return r0.r;
        }

        @Nullable
        public final com.yy.hiyo.channel.base.service.j A() {
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.tm(this.b);
        }

        @NotNull
        public final String B() {
            return this.b;
        }

        public final void E(int r3, long r4, long r6, int r8, @NotNull DressGender r9, @NotNull ProhibitData r10, @NotNull MicStatusData r11, @Nullable c3 r12) {
            Intrinsics.checkNotNullParameter(r9, "dressGender");
            Intrinsics.checkNotNullParameter(r10, "prohibit");
            Intrinsics.checkNotNullParameter(r11, "micStatus");
            this.p = this.n.u3(r4);
            this.t = r8;
            com.yy.hiyo.channel.base.service.j r5 = A();
            if (r5 == null) goto L7;
            d1 r7 = r5.t3();
            if (r7 == null) goto L7;
            int r13 = r7.H1(r4);
        L8:
            this.u = r13;
            this.v = r4;
            this.q = r9;
            this.r = r10;
            this.s = r11;
            if (r12 == null) goto L11;
            d3 r14 = r12.a();
        L12:
            this.o = r14;
            RecycleImageView r15 = this.j;
            if (r4 != com.yy.appbase.account.b.n()) goto L15;
            int r16 = 4;
        L16:
            r15.setVisibility(r16);
            RecycleImageView r17 = this.i;
            if (r4 != r6) goto L19;
            int r18 = 0;
        L20:
            r17.setVisibility(r18);
            if (this.u < 10) goto L27;
            this.i.setVisibility(0);
            RecycleImageView r19 = this.i;
            if (this.u != 10) goto L25;
            int r20 = R.drawable.icon_space_profile_online_master;
        L26:
            com.yy.base.imageloader.g.P(r19, r20);
        L28:
            this.m.d(this.p);
            this.m.d(r9);
            this.m.d(r10);
            this.m.d(r11);
            return;
        L25:
            r20 = R.drawable.icon_space_profile_online_owner;
            goto L26
        L27:
            this.i.setVisibility(8);
            goto L28
        L19:
            r18 = 8;
            goto L20
        L15:
            r16 = 0;
            goto L16
        L11:
            r14 = null;
        L7:
            r13 = -1;
            goto L8
        }

        @KvoMethodAnnotation(name = "kvo_prohibit", sourceClass = ProhibitData.class, thread = 1)
        public final void onBannedStatus(@NotNull com.yy.base.event.kvo.b r3) {
            Intrinsics.checkNotNullParameter(r3, "eventIntent");
            Object r4 = r3.n(Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(r4, "eventIntent.caseNewValue(false)");
            final boolean r5 = ((Boolean) r4).booleanValue();
            if (this.t <= this.u) goto L10;
            this.k.setVisibility(0);
            RecycleImageView r0 = this.k;
            if (r5 == false) goto L7;
            int r1 = R.drawable.icon_virtual_profile_online_banned;
        L8:
            com.yy.base.imageloader.g.P(r0, r1);
            this.k.setOnClickListener(new e0(this, r5));
            return;
        L7:
            r1 = R.drawable.icon_virtual_profile_online_un_banned;
            goto L8
        }

        @KvoMethodAnnotation(name = "gender", sourceClass = DressGender.class, thread = 1)
        public final void onGender(@NotNull com.yy.base.event.kvo.b r3) {
            Intrinsics.checkNotNullParameter(r3, "eventIntent");
            Object r4 = r3.n(Integer.valueOf(EGender.GENDER_NONE.getValue()));
            Intrinsics.checkNotNullExpressionValue(r4, "eventIntent.caseNewValue…Gender.GENDER_NONE.value)");
            int r5 = ((Number) r4).intValue();
            if (r5 != EGender.GENDER_MAN.getValue()) goto L7;
            this.h.setVisibility(0);
            View r6 = this.h;
            int r0 = R.drawable.icon_space_room_online_male;
        L5:
            r6.setBackgroundResource(r0);
        L10:
            C();
            return;
        L7:
            if (r5 != EGender.GENDER_WOMEN.getValue()) goto L9;
            this.h.setVisibility(0);
            r6 = this.h;
            r0 = R.drawable.icon_space_room_online_female;
            goto L5
        L9:
            this.h.setVisibility(4);
            goto L10
        }

        @KvoMethodAnnotation(name = "kvo_in_mic_status", sourceClass = MicStatusData.class, thread = 1)
        public final void onInMicStatus(@NotNull com.yy.base.event.kvo.b r2) {
            Intrinsics.checkNotNullParameter(r2, "eventIntent");
            F();
        }

        @KvoMethodAnnotation(name = "avatar3d", sourceClass = UserInfoKS.class, thread = 1)
        public final void onLogo(@NotNull com.yy.base.event.kvo.b r2) {
            Intrinsics.checkNotNullParameter(r2, "eventIntent");
            C();
        }

        @KvoMethodAnnotation(name = "kvo_mic_status", sourceClass = MicStatusData.class, thread = 1)
        public final void onMicStatus(@NotNull com.yy.base.event.kvo.b r2) {
            Intrinsics.checkNotNullParameter(r2, "eventIntent");
            F();
        }

        @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
        public final void onNick(@NotNull com.yy.base.event.kvo.b r2) {
            Intrinsics.checkNotNullParameter(r2, "eventIntent");
            this.g.setText((CharSequence) r2.o());
        }

        public final void z(boolean r7) {
            if (r7 == false) goto L7;
            ProhibitData r8 = this.r;
            if (r8 == null) goto L6;
            r8.getBanned();
        L6:
            Message r9 = Message.obtain();
            r9.what = com.yy.appbase.a.d.Q;
            r9.obj = this.b;
            r9.getData().putLong("ban_user_id", this.v);
            r9.getData().putString("ban_source", "1");
            com.yy.framework.core.v.r().v(r9);
            this.d.a(this.v);
            return;
        L7:
            com.yy.hiyo.channel.base.service.j r10 = A();
            if (r10 == null) goto L14;
            d1 r0 = r10.t3();
            if (r0 == null) goto L15;
            r0.S2(this.v, -1, new a(this));
            return;
        L15:
            return;
        }
    }

    private static final class e extends RecyclerView.a0 {
        private final YYTextView b;

        public e(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.vsrpoth_text);
        }

        public final void s(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            this.b.setText(r2);
        }
    }

    public static final class f implements c {
        final /* synthetic */ SpaceRoomProfileOnlineView a;

        f(SpaceRoomProfileOnlineView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.spaceroomprofile.SpaceRoomProfileOnlineView.c
        public void a(long r1) {
            SpaceRoomProfileOnlineView.O(this.a, true);
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<GetOnlinesRes> {
        final /* synthetic */ SpaceRoomProfileOnlineView g;

        g(SpaceRoomProfileOnlineView r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetOnlinesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.d("SpaceRoomProfileOnlineView", "refreshAudience error " + r4 + ", " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetOnlinesRes) r1, r2, r4);
        }

        public void x(@NotNull GetOnlinesRes r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, "msgTip");
            super.w(r4, r5, r7);
            if (q(r5) == false) goto L5;
            com.yy.base.logger.m.l("SpaceRoomProfileOnlineView", "refreshAudience size: " + r4.uids.size(), new Object[0]);
            SpaceRoomProfileOnlineView r6 = this.g;
            List r8 = SpaceRoomProfileOnlineView.F(r6);
            List<Long> r9 = r4.uids;
            Intrinsics.checkNotNullExpressionValue(r9, "message.uids");
            SpaceRoomProfileOnlineView.L(r6, r8, r9);
            ((g0) ServiceManagerProxy.getService(g0.class)).O6(r4.uids, null);
            SpaceRoomProfileOnlineView r10 = this.g;
            List<Long> r11 = r4.uids;
            Intrinsics.checkNotNullExpressionValue(r11, "message.uids");
            SpaceRoomProfileOnlineView.M(r10, r11);
            SpaceRoomProfileOnlineView r12 = this.g;
            List<Long> r13 = r4.uids;
            Intrinsics.checkNotNullExpressionValue(r13, "message.uids");
            SpaceRoomProfileOnlineView.N(r12, r13);
            return;
        L5:
            com.yy.base.logger.m.d("SpaceRoomProfileOnlineView", "refreshAudience rpc error: " + r5 + ", " + r7, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class h extends com.yy.hiyo.proto.callback.k<GetBannedStatusRes> {
        final /* synthetic */ SpaceRoomProfileOnlineView g;

        h(SpaceRoomProfileOnlineView r1) {
            this.g = r1;
            super("SpaceRoomProfileOnlineView requestUserBannedStatus");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetBannedStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            super.u(r2, r3);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetBannedStatusRes) r1, r2, r4);
        }

        public void x(@NotNull GetBannedStatusRes r6, long r7, @NotNull String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
            super.w(r6, r7, r9);
            com.yy.base.logger.m.l("SpaceRoomProfileOnlineView", "setFreeSeatCount message: " + r6, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r7) == false) goto L15;
            List<BannedStatus> r8 = r6.list;
            Intrinsics.checkNotNullExpressionValue(r8, "message.list");
            SpaceRoomProfileOnlineView r10 = this.g;
            Iterator<T> r11 = r8.iterator();
        L6:
            if (r11.hasNext() == false) goto L19;
            BannedStatus r12 = (BannedStatus) r11.next();
            Map r13 = SpaceRoomProfileOnlineView.D(r10);
            Long r1 = r12.uid;
            Intrinsics.checkNotNullExpressionValue(r1, "it.uid");
            Object r2 = r13.get(r1);
            if (r2 != null) goto L10;
            r2 = new ProhibitData();
            r13.put(r1, r2);
        L10:
            ProhibitData r3 = (ProhibitData) r2;
            Long r14 = r12.BanLeftTime;
            Intrinsics.checkNotNullExpressionValue(r14, "it.BanLeftTime");
            if (r14.longValue() <= 0) goto L13;
            boolean r15 = true;
        L14:
            r3.setBanned(r15);
            goto L6
        L13:
            r15 = false;
            goto L14
        L19:
            return;
        }
    }

    static {
        r = new b(null);
    }

    public SpaceRoomProfileOnlineView(@NotNull Context r5, @NotNull String r6, @NotNull i r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "mCid");
        Intrinsics.checkNotNullParameter(r7, "mListener");
        super(r5);
        this.a = r6;
        this.b = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        t5 r10 = t5.c(r9, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Vie…leOnlineBinding::inflate)");
        this.c = r10;
        this.d = kotlin.collections.r.m();
        this.f = kotlin.collections.r.m();
        this.g = kotlin.collections.r.m();
        this.h = kotlin.collections.r.m();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.p = new f(this);
        setOrientation(1);
        com.yy.hiyo.channel.base.service.j r11 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a);
        if (r11 == null) goto L16;
        com.yy.hiyo.channel.base.service.y r12 = r11.x();
        if (r12 == null) goto L16;
        ChannelDetailInfo r13 = r12.a1();
        if (r13 == null) goto L16;
        ChannelInfo r14 = r13.baseInfo;
        if (r14 == null) goto L16;
        long r15 = r14.ownerUid;
    L17:
        this.j = r15;
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a);
        if (r0 == null) goto L22;
        d1 r1 = r0.t3();
        if (r1 == null) goto L22;
        int r2 = r1.d4();
    L23:
        this.k = r2;
        com.yy.base.logger.m.l("SpaceRoomProfileOnlineView", "init owner uid: " + r15 + ", mRole: " + r2 + " cid: " + this.a, new Object[0]);
        com.yy.appbase.unifyconfig.config.a r16 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEFAULT_GENDER_DRESS);
        if ((r16 instanceof c3) == false) goto L26;
        c3 r17 = (c3) r16;
    L27:
        a r18 = new a(this, r17);
        this.i = r18;
        r10.b.setAdapter(r18);
        U();
        this.q = new a0(this);
        return;
    L26:
        r17 = null;
    L22:
        r2 = 0;
    L16:
        r15 = 0;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r19 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r19, "from(context)");
        r10 = t5.c(r19, this, true);
        goto L7
    }

    public static final /* synthetic */ i A(SpaceRoomProfileOnlineView r0) {
        return r0.b;
    }

    public static final /* synthetic */ Map B(SpaceRoomProfileOnlineView r0) {
        return r0.n;
    }

    public static final /* synthetic */ long C(SpaceRoomProfileOnlineView r2) {
        return r2.j;
    }

    public static final /* synthetic */ Map D(SpaceRoomProfileOnlineView r0) {
        return r0.m;
    }

    public static final /* synthetic */ int E(SpaceRoomProfileOnlineView r0) {
        return r0.k;
    }

    public static final /* synthetic */ List F(SpaceRoomProfileOnlineView r0) {
        return r0.d;
    }

    public static final /* synthetic */ List H(SpaceRoomProfileOnlineView r0) {
        return r0.f;
    }

    public static final /* synthetic */ Map J(SpaceRoomProfileOnlineView r0) {
        return r0.l;
    }

    public static final /* synthetic */ f K(SpaceRoomProfileOnlineView r0) {
        return r0.p;
    }

    public static final /* synthetic */ void L(SpaceRoomProfileOnlineView r0, List r1, List r2) {
        r0.P(r1, r2);
    }

    public static final /* synthetic */ void M(SpaceRoomProfileOnlineView r0, List r1) {
        r0.V(r1);
    }

    public static final /* synthetic */ void N(SpaceRoomProfileOnlineView r0, List r1) {
        r0.X(r1);
    }

    public static final /* synthetic */ void O(SpaceRoomProfileOnlineView r0, boolean r1) {
        r0.o = r1;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void P(List<Long> r9, List<Long> r10) {
        com.yy.appbase.account.b.n();
        ArrayList r0 = new ArrayList();
        Iterator<T> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L8;
        Object r1 = r11.next();
        if ((true ^ r9.contains(Long.valueOf(((Number) r1).longValue()))) == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        List<Long> r12 = kotlin.collections.r.X0(r0);
        Y(r12);
        this.g = r12;
        if (r12.isEmpty() == false) goto L11;
        List<String> r13 = kotlin.collections.r.m();
    L12:
        this.h = r13;
        ArrayList r14 = new ArrayList();
        Iterator<T> r15 = r9.iterator();
    L14:
        if (r15.hasNext() == false) goto L21;
        Object r2 = r15.next();
        if (((Number) r2).longValue() <= 0) goto L18;
        boolean r3 = true;
    L19:
        if (r3 == false) goto L14;
        r14.add(r2);
        goto L14
    L18:
        r3 = false;
        goto L19
    L21:
        List<Long> r16 = kotlin.collections.r.X0(r14);
        Y(r16);
        this.d = r16;
        com.yy.hiyo.channel.base.service.j r17 = getChannel();
        if (r17 == null) goto L34;
        h1 r18 = r17.T2();
        if (r18 == null) goto L34;
        List<m1> r19 = r18.E();
        if (r19 == null) goto L34;
        ArrayList r110 = new ArrayList();
        Iterator<T> r20 = r19.iterator();
    L29:
        if (r20.hasNext() == false) goto L33;
        Object r4 = r20.next();
        if ((!com.yy.hiyo.channel.base.e0.c(((m1) r4).c)) == false) goto L29;
        r110.add(r4);
        goto L29
    L33:
        int r21 = r110.size();
    L36:
        if (this.d.isEmpty() == false) goto L38;
        List<String> r22 = kotlin.collections.r.m();
    L39:
        this.f = r22;
        this.i.notifyDataSetChanged();
        return;
    L38:
        r22 = kotlin.collections.r.e(x0.l(R.string.text_space_room_profile_top_member, new Object[]{String.valueOf(this.d.size()), Integer.valueOf(r21)}));
    L34:
        r21 = 0;
        goto L36
    L11:
        r13 = kotlin.collections.r.e(x0.l(R.string.text_space_room_profile_online_member, new Object[]{String.valueOf(this.g.size())}));
        goto L12
    }

    private static final void T(SpaceRoomProfileOnlineView r13, List r14) {
        Intrinsics.checkNotNullParameter(r13, "this$0");
        if (r14 == null) goto L9;
        com.yy.base.logger.m.l("SpaceRoomProfileOnlineView", "mSeatUpdateListener " + kotlin.collections.r.r0(r14, ",", null, null, 0, null, SpaceRoomProfileOnlineView$mSeatUpdateListener$1$1.INSTANCE, 30, null), new Object[0]);
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r14, 10));
        Iterator r1 = r14.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        r0.add(Long.valueOf(((m1) r1.next()).b));
        goto L6
    L8:
        r13.P(r0, r13.g);
        r13.V(r0);
        r13.X(r0);
        r13.b0(r14);
        return;
    L9:
        com.yy.base.logger.m.d("SpaceRoomProfileOnlineView", "ISeatUpdateListener list is null", new Object[0]);
    }

    private final void V(List<Long> r10) {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IDressApiService::class.java)");
        com.duowan.hiyo.dress.base.b.a.a((com.duowan.hiyo.dress.base.b) r0, this.a, r10, false, new SpaceRoomProfileOnlineView$reqUserDressGender$1(this), 4, null);
    }

    private final void X(List<Long> r4) {
        GetBannedStatusReq r5 = new GetBannedStatusReq.Builder().cid(this.a).uids(r4).build();
        com.yy.hiyo.proto.r.o().N(this.a, r5, new h(this));
    }

    private final void Y(List<Long> r9) {
        long r0 = com.yy.appbase.account.b.n();
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r9.iterator();
    L4:
        if (r3.hasNext() == false) goto L18;
        long r4 = ((Number) r3.next()).longValue();
        com.yy.hiyo.channel.base.service.j r6 = getChannel();
        if (r6 == null) goto L10;
        d1 r7 = r6.t3();
        if (r7 == null) goto L10;
        Integer r8 = Integer.valueOf(r7.H1(r4));
    L12:
        if (r8 == null) goto L4;
        if (r8.intValue() != 10) goto L4;
        r2.add(Long.valueOf(r4));
    L10:
        r8 = null;
        goto L12
    L18:
        if ((!r2.isEmpty()) == false) goto L25;
        Iterator r5 = r2.iterator();
    L21:
        if (r5.hasNext() == false) goto L25;
        long r10 = ((Number) r5.next()).longValue();
        int r11 = r9.indexOf(Long.valueOf(r10));
        if (r11 < 0) goto L21;
        r9.remove(r11);
        r9.add(0, Long.valueOf(r10));
    L25:
        int r12 = r9.indexOf(Long.valueOf(r0));
        if (r12 < 0) goto L28;
        r9.remove(r12);
        r9.add(0, Long.valueOf(r0));
    L28:
        int r1 = r9.indexOf(Long.valueOf(this.j));
        if (r1 < 0) goto L44;
        r9.remove(r1);
        r9.add(0, Long.valueOf(this.j));
        return;
    }

    private final void b0(List<? extends m1> r5) {
        Iterator<Map.Entry<Long, MicStatusData>> r0 = this.n.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<Long, MicStatusData> r1 = r0.next();
        r1.getKey().longValue();
        r1.getValue().setInMic(false);
        goto L4
    L6:
        Iterator<T> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L13;
        m1 r2 = (m1) r6.next();
        Map<Long, MicStatusData> r3 = this.n;
        Long r4 = Long.valueOf(r2.b);
        MicStatusData r7 = r3.get(r4);
        if (r7 != null) goto L12;
        r7 = new MicStatusData();
        r3.put(r4, r7);
    L12:
        MicStatusData r8 = r7;
        r8.setMicStatus(r2.c);
        r8.setInMic(true);
        goto L8
    }

    private final com.yy.hiyo.channel.base.service.j getChannel() {
        return ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a);
    }

    public static /* synthetic */ void r(SpaceRoomProfileOnlineView r0, List r1) {
        T(r0, r1);
    }

    public static final /* synthetic */ List s(SpaceRoomProfileOnlineView r0) {
        return r0.g;
    }

    public static final /* synthetic */ List u(SpaceRoomProfileOnlineView r0) {
        return r0.h;
    }

    public static final /* synthetic */ String z(SpaceRoomProfileOnlineView r0) {
        return r0.a;
    }

    public final void U() {
        GetOnlinesReq r0 = new GetOnlinesReq.Builder().cid(this.a).page(new Page.Builder().limit(100L).build()).only_potential(Boolean.FALSE).build();
        com.yy.hiyo.proto.r.o().I(this.a, r0, new g(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.hiyo.channel.base.service.j r0 = getChannel();
        if (r0 == null) goto L8;
        h1 r1 = r0.T2();
        if (r1 == null) goto L9;
        r1.o2(this.q);
        return;
    L9:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.hiyo.channel.base.service.j r0 = getChannel();
        if (r0 == null) goto L8;
        h1 r1 = r0.T2();
        if (r1 == null) goto L9;
        r1.Q6(this.q);
        return;
    L9:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        if (this.o == false) goto L5;
        ArrayList r0 = new ArrayList();
        r0.addAll(this.d);
        r0.addAll(this.g);
        X(r0);
    L5:
        this.o = false;
    }
}
