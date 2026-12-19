package com.yy.hiyo.channel.module.recommend.v2.main;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.module.recommend.base.bean.d1;
import com.yy.hiyo.channel.module.recommend.base.bean.e1;
import com.yy.hiyo.channel.module.recommend.base.bean.h0;
import com.yy.hiyo.channel.module.recommend.base.bean.i0;
import com.yy.hiyo.channel.module.recommend.base.bean.i1;
import com.yy.hiyo.channel.module.recommend.base.bean.j0;
import com.yy.hiyo.channel.module.recommend.base.bean.j1;
import com.yy.hiyo.channel.module.recommend.base.bean.l0;
import com.yy.hiyo.channel.module.recommend.base.bean.s0;
import com.yy.hiyo.channel.module.recommend.base.bean.t0;
import com.yy.hiyo.channel.module.recommend.base.bean.u0;
import com.yy.hiyo.channel.module.recommend.base.bean.x0;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import com.yy.hiyo.channel.module.recommend.base.vh.BannerVH;
import com.yy.hiyo.channel.module.recommend.friendbroadcast.FriendBroadcastVH;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.AmongUsGroupVH;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.H5DetailGroupVH;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.LudoGroupVH;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.MultiPlayerVideoMatchVH;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.RadioLiveChannelCommonVH;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.RadioLiveChannelVH;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.TeamUpHallVH;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.d2;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.g1;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.k2;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.o0;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.p1;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.q0;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.s1;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.t2;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.v2;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.x1;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.z0;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.z1;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.z2;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelGuidanceVH;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelMultiVideoAnchorVH;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelMultiVideoVH;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelRecommendGameVH;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelRecommendKTVVH;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelRecommendMultiVideo;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelTopDateVH;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.GroupStyle8VH;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.MultiQuickJoinVH;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.SpecialModuleCPVH;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.f0;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.h1;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.BizStrategyType;
import net.ihago.room.api.rrec.ECategory;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelListViewManager extends RecyclerView.l {

    @NotNull
    private final List<Object> a;

    @NotNull
    private final com.yy.appbase.common.event.c b;
    private final int c;

    @NotNull
    private final kotlin.j d;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;

    @NotNull
    private final Map<Integer, c0> k;

    public static final class a extends GridLayoutManager.b {
        final /* synthetic */ ChannelListViewManager a;

        a(ChannelListViewManager r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r2) {
            return this.a.h(r2);
        }
    }

    public ChannelListViewManager(@NotNull List<? extends Object> r2, @NotNull com.yy.appbase.common.event.c r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "handlerProvider");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = kotlin.k.b(ChannelListViewManager$listHolderService$2.INSTANCE);
        this.f = w0.d(3.0f);
        this.g = w0.d(5.0f);
        this.h = w0.d(6.0f);
        this.i = w0.d(10.0f);
        this.j = w0.d(15.0f);
        this.k = new LinkedHashMap();
    }

    public static /* synthetic */ int b(int r0, com.yy.appbase.recommend.bean.g r1) {
        return o(r0, r1);
    }

    public static /* synthetic */ int d(int r0, t0 r1) {
        return r(r0, r1);
    }

    public static /* synthetic */ int e(int r0, y0 r1) {
        return q(r0, r1);
    }

    public static /* synthetic */ int f(int r0, com.yy.appbase.recommend.bean.l r1) {
        return p(r0, r1);
    }

    private final int g(int r5, int r6) {
        Object r0 = this.a.get(r5);
        if (r5 != kotlin.collections.r.o(this.a)) goto L6;
    L4:
        boolean r7 = true;
    L13:
        if ((r0 instanceof com.yy.appbase.recommend.bean.d) == false) goto L15;
        boolean r8 = true;
    L16:
        if (r8 == false) goto L18;
        boolean r9 = true;
    L19:
        if (r9 == false) goto L21;
        boolean r10 = true;
    L22:
        if (r10 == false) goto L24;
        boolean r11 = true;
    L25:
        if (r11 == false) goto L27;
        boolean r12 = true;
    L28:
        if (r12 == false) goto L30;
        boolean r13 = true;
    L31:
        if (r13 == false) goto L33;
        boolean r14 = true;
    L34:
        if (r14 == false) goto L36;
        boolean r15 = true;
    L37:
        if (r15 == false) goto L39;
        boolean r16 = true;
    L40:
        if (r16 == false) goto L42;
        boolean r17 = true;
    L43:
        if (r17 == false) goto L45;
        boolean r18 = true;
    L46:
        if (r18 == false) goto L48;
        boolean r19 = true;
    L49:
        if (r19 == false) goto L51;
        boolean r20 = true;
    L52:
        if (r20 == false) goto L54;
        boolean r21 = true;
    L55:
        if (r21 == false) goto L57;
        boolean r22 = true;
    L58:
        if (r22 == false) goto L60;
        boolean r23 = true;
    L61:
        if (r23 == false) goto L63;
        boolean r24 = true;
    L64:
        if (r7 == false) goto L68;
        if (r24 == true) goto L68;
        return 0;
    L68:
        if ((r0 instanceof l0) == false) goto L71;
        return this.j;
    L71:
        if (this.c != 1) goto L74;
        return this.h;
    L74:
        return this.i;
    L63:
        r24 = r0 instanceof i1;
        goto L64
    L60:
        r23 = r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.m;
        goto L61
    L57:
        r22 = r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.y;
        goto L58
    L54:
        r21 = r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.b0;
        goto L55
    L51:
        r20 = r0 instanceof s0;
        goto L52
    L48:
        r19 = r0 instanceof e1;
        goto L49
    L45:
        r18 = r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.w0;
        goto L46
    L42:
        r17 = r0 instanceof j0;
        goto L43
    L39:
        r16 = r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.x;
        goto L40
    L36:
        r15 = r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.w;
        goto L37
    L33:
        r14 = r0 instanceof z0;
        goto L34
    L30:
        r13 = r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.s;
        goto L31
    L27:
        r12 = r0 instanceof h0;
        goto L28
    L24:
        r11 = r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.r;
        goto L25
    L21:
        r10 = r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.z0;
        goto L22
    L18:
        r9 = r0 instanceof com.yy.appbase.recommend.bean.a;
        goto L19
    L15:
        r8 = r0 instanceof com.yy.appbase.recommend.bean.g;
        goto L16
    L6:
        if (r5 != (kotlin.collections.r.o(this.a) - 1)) goto L11;
        if (r6 != 0) goto L11;
        if (h(kotlin.collections.r.o(this.a)) == 1) goto L4;
    L11:
        r7 = false;
        goto L13
    }

    private final int i(int r4, int r5) {
        Object r6 = this.a.get(r4);
        boolean r1 = true;
        if (r4 == 0) goto L8;
        if (r4 == 1) goto L7;
    L5:
        boolean r7 = false;
    L10:
        if ((r6 instanceof com.yy.appbase.recommend.bean.d) == false) goto L12;
        boolean r2 = true;
    L13:
        if (r2 == false) goto L15;
        boolean r3 = true;
    L16:
        if (r3 == false) goto L18;
        boolean r8 = true;
    L19:
        if (r8 == false) goto L21;
        boolean r9 = true;
    L22:
        if (r9 == false) goto L24;
        boolean r10 = true;
    L25:
        if (r10 == false) goto L27;
        boolean r11 = true;
    L28:
        if (r11 == false) goto L30;
        boolean r12 = true;
    L31:
        if (r12 == false) goto L33;
        boolean r13 = true;
    L34:
        if (r13 == false) goto L36;
        boolean r14 = true;
    L37:
        if (r14 == false) goto L39;
        boolean r15 = true;
    L40:
        if (r15 == false) goto L42;
        boolean r16 = true;
    L43:
        if (r16 == false) goto L45;
        boolean r17 = true;
    L46:
        if (r17 == false) goto L48;
        boolean r18 = true;
    L49:
        if (r18 == false) goto L51;
        boolean r19 = true;
    L52:
        if (r19 == false) goto L54;
        boolean r20 = true;
    L55:
        if (r20 == true) goto L58;
        r1 = r6 instanceof com.yy.hiyo.channel.module.recommend.base.bean.e;
    L58:
        if (r1 == false) goto L62;
        if (r7 == true) goto L61;
        return 0;
    L61:
        return this.j;
    L62:
        return 0;
    L54:
        r20 = r6 instanceof i1;
        goto L55
    L51:
        r19 = r6 instanceof com.yy.hiyo.channel.module.recommend.base.bean.m;
        goto L52
    L48:
        r18 = r6 instanceof com.yy.hiyo.channel.module.recommend.base.bean.d0;
        goto L49
    L45:
        r17 = r6 instanceof com.yy.hiyo.channel.module.recommend.base.bean.y;
        goto L46
    L42:
        r16 = r6 instanceof com.yy.hiyo.channel.module.recommend.base.bean.b0;
        goto L43
    L39:
        r15 = r6 instanceof s0;
        goto L40
    L36:
        r14 = r6 instanceof e1;
        goto L37
    L33:
        r13 = r6 instanceof h0;
        goto L34
    L30:
        r12 = r6 instanceof x0;
        goto L31
    L27:
        r11 = r6 instanceof com.yy.hiyo.channel.module.recommend.base.bean.s;
        goto L28
    L24:
        r10 = r6 instanceof com.yy.hiyo.channel.module.recommend.base.bean.r;
        goto L25
    L21:
        r9 = r6 instanceof com.yy.hiyo.channel.module.recommend.base.bean.z0;
        goto L22
    L18:
        r8 = r6 instanceof com.yy.appbase.recommend.bean.a;
        goto L19
    L15:
        r3 = r6 instanceof y0;
        goto L16
    L12:
        r2 = r6 instanceof com.yy.appbase.recommend.bean.g;
        goto L13
    L7:
        if (h(0) == 2) goto L5;
    L8:
        r7 = true;
        goto L10
    }

    private final com.yy.hiyo.newchannellist.g m() {
        return (com.yy.hiyo.newchannellist.g) this.d.getValue();
    }

    private static final int o(int r7, com.yy.appbase.recommend.bean.g r8) {
        Intrinsics.checkNotNullParameter(r8, "t");
        int r9 = r8.getTabCatId();
        if (r9 != ECategory.ERecommend.getValue()) goto L6;
    L4:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L12;
    L10:
        boolean r1 = true;
    L16:
        if (r1 == false) goto L32;
        if (r8.getPluginType() != 11) goto L21;
        return 1;
    L21:
        if (r8.getPluginType() != 12) goto L23;
    L30:
        return 2;
    L23:
        if (r8.getPluginType() >= 100) goto L30;
        if (r8.getPluginType() != 16) goto L28;
    L29:
        return 11;
    L28:
        if (r8.getPluginType() == 17) goto L29;
        return 0;
    L32:
        if (r9 != ECategory.EFamilyChannel.getValue()) goto L35;
        return 10;
    L35:
        if (r8.getPluginType() != 13) goto L41;
        if (r8.getStyle() != 1) goto L39;
        return 8;
    L39:
        return 4;
    L41:
        if (r8.getPluginType() != 11) goto L47;
        if (r8.getStyle() != 1) goto L45;
        return 9;
    L45:
        return 5;
    L47:
        if (r8.getPluginType() == 12) goto L59;
        if (r8.getPluginType() >= 100) goto L59;
        if (r8.getPluginType() == 16) goto L29;
        if (r8.getStyle() != 1) goto L57;
        return 7;
    L57:
        return 3;
    L59:
        if (r8.getRoomStyle() != 0) goto L61;
        return 6;
    L61:
        return 12;
    L12:
        if (r9 == ECategory.EGlobalChannel.getValue()) goto L10;
        r1 = false;
        goto L16
    L6:
        if (r9 == ECategory.GCC.getValue()) goto L4;
        r0 = false;
        goto L9
    }

    private static final int p(int r3, com.yy.appbase.recommend.bean.l r4) {
        Intrinsics.checkNotNullParameter(r4, "t");
        if (r4.getTopTabType() != 1) goto L5;
        return 4;
    L5:
        int r5 = r4.getTabCatId();
        if (r5 != ECategory.ERecommend.getValue()) goto L9;
    L7:
        boolean r2 = true;
    L12:
        if (r2 == false) goto L15;
    L13:
        boolean r6 = true;
    L18:
        if (r6 == false) goto L21;
        return 1;
    L21:
        if (r5 != ECategory.EFamilyChannel.getValue()) goto L24;
        return 3;
    L24:
        if (r4.a() != BizStrategyType.MULTIVIDEO_LOCATION_AGE.getValue()) goto L30;
        return 2;
    L30:
        return 0;
    L15:
        if (r5 == ECategory.EGlobalChannel.getValue()) goto L13;
        r6 = false;
        goto L18
    L9:
        if (r5 == ECategory.GCC.getValue()) goto L7;
        r2 = false;
        goto L12
    }

    private static final int q(int r2, y0 r3) {
        Intrinsics.checkNotNullParameter(r3, "t");
        int r4 = r3.getTabCatId();
        if (r4 != ECategory.ERadio.getValue()) goto L6;
    L4:
        boolean r5 = true;
    L9:
        if (r5 == false) goto L12;
    L10:
        boolean r6 = true;
    L15:
        if (r6 == false) goto L18;
    L16:
        boolean r7 = true;
    L21:
        if (r7 == false) goto L24;
    L22:
        boolean r8 = true;
    L27:
        if (r8 == false) goto L30;
        return 1;
    L30:
        if (r4 != ECategory.EFamilyChannel.getValue()) goto L34;
        return 2;
    L34:
        return 0;
    L24:
        if (r4 == ECategory.EGlobalChannel.getValue()) goto L22;
        r8 = false;
        goto L27
    L18:
        if (r4 == ECategory.EShowGlobalLive.getValue()) goto L16;
        r7 = false;
        goto L21
    L12:
        if (r4 == ECategory.EShowRrecTag.getValue()) goto L10;
        r6 = false;
        goto L15
    L6:
        if (r4 == ECategory.ERadioVideo.getValue()) goto L4;
        r5 = false;
        goto L9
    }

    private static final int r(int r0, t0 r1) {
        Intrinsics.checkNotNullParameter(r1, "t");
        if (r1.r() == 0) goto L5;
        return 0;
    L5:
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r4, @NotNull View r5, @NotNull RecyclerView r6, @NotNull RecyclerView.x r7) {
        Intrinsics.checkNotNullParameter(r4, "outRect");
        Intrinsics.checkNotNullParameter(r5, "view");
        Intrinsics.checkNotNullParameter(r6, "parent");
        Intrinsics.checkNotNullParameter(r7, "state");
        int r8 = r6.getChildAdapterPosition(r5);
        RecyclerView.a0 r9 = r6.getChildViewHolder(r5);
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.partymaster.viewholder.e) == false) goto L5;
        return;
    L5:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.partymaster.viewholder.i) == true) goto L34;
        if (r8 < 0) goto L38;
        ViewGroup.LayoutParams r10 = r5.getLayoutParams();
        Intrinsics.f(r10, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
        int r11 = ((GridLayoutManager.LayoutParams) r10).c();
        int r12 = i(r8, r11);
        int r0 = g(r8, r11);
        if (h(r8) == 1) goto L11;
        Object r13 = this.a.get(r8);
        if ((r13 instanceof y0) == false) goto L29;
        if (((y0) r13).d() == false) goto L29;
    L30:
        int r14 = this.j;
    L31:
        r4.set(r14, r12, r14, r0);
        return;
    L29:
        if ((r13 instanceof com.yy.hiyo.channel.module.recommend.base.bean.d0) == true) goto L30;
        r14 = 0;
        goto L31
    L11:
        if (this.c != 1) goto L13;
        int r15 = this.f;
    L15:
        if (com.yy.base.utils.e0.i() == false) goto L20;
        if (r11 == 0) goto L19;
        if (r11 != 1) goto L39;
    L23:
        r4.set(this.j, r12, r15, r0);
        return;
    L39:
        return;
    L19:
        r4.set(r15, r12, this.j, r0);
        return;
    L20:
        if (r11 == 0) goto L23;
        if (r11 == 1) goto L19;
        return;
    L13:
        r15 = this.g;
        goto L15
    L38:
        return;
    }

    public final int h(int r4) {
        if (r4 >= 0) goto L4;
        return 0;
    L4:
        if (r4 > kotlin.collections.r.o(this.a)) goto L52;
        Object r5 = this.a.get(r4);
        if (m().c(r5) == false) goto L10;
        return 1;
    L10:
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.r) == false) goto L12;
        boolean r0 = true;
    L13:
        if (r0 == false) goto L15;
        boolean r1 = true;
    L16:
        if (r1 == false) goto L18;
        boolean r2 = true;
    L19:
        if (r2 == false) goto L21;
        boolean r3 = true;
    L22:
        if (r3 == false) goto L24;
        boolean r6 = true;
    L25:
        if (r6 == false) goto L27;
        boolean r7 = true;
    L29:
        if (r7 == false) goto L32;
        return 1;
    L32:
        if ((r5 instanceof com.yy.appbase.recommend.bean.d) == false) goto L34;
        boolean r8 = true;
    L35:
        if (r8 == false) goto L37;
        boolean r9 = true;
    L38:
        if (r9 == true) goto L40;
    L46:
        return 2;
    L40:
        if ((r5 instanceof y0) == true) goto L42;
    L44:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.recommend.bean.Channel");
        if (((com.yy.appbase.recommend.bean.c) r5).getStyle() == 1) goto L46;
        return 1;
    L42:
        if (((y0) r5).d() == false) goto L44;
    L37:
        r9 = r5 instanceof y0;
        goto L38
    L34:
        r8 = r5 instanceof com.yy.appbase.recommend.bean.g;
        goto L35
    L27:
        r7 = r5 instanceof i1;
        goto L29
    L24:
        r6 = r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.m;
        goto L25
    L21:
        r3 = r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.y;
        goto L22
    L18:
        r2 = r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.b0;
        goto L19
    L15:
        r1 = r5 instanceof s0;
        goto L16
    L12:
        r0 = r5 instanceof e1;
        goto L13
    L52:
        return 0;
    }

    public final int j(int r4) {
        int r0 = 0;
        if (r4 >= 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L10;
        return 0;
    L10:
        if (r4 < 0) goto L15;
        int r2 = 0;
    L12:
        r0 = r0 + h(r2);
        if (r2 == r4) goto L15;
        r2 = r2 + 1;
    L15:
        return r0;
    L5:
        if (r4 > kotlin.collections.r.o(this.a)) goto L7;
        r1 = true;
        goto L8
    }

    public final void k() {
        this.k.clear();
    }

    @NotNull
    public final c0 l(int r6) {
        c0 r0 = this.k.get(Integer.valueOf(r6));
        if (r0 == null) goto L5;
        return r0;
    L5:
        int r1 = h(r6);
        if (r6 <= 0) goto L14;
        c0 r2 = l(r6 - 1);
        if (r2.a() == 0) goto L10;
    L13:
        c0 r3 = new c0(r2.b() + 1, 0, r1);
    L15:
        this.k.put(Integer.valueOf(r6), r3);
        return r3;
    L10:
        if (r2.c() != 1) goto L13;
        if (r1 != 1) goto L13;
        r3 = new c0(r2.b(), 1, r1);
        goto L15
    L14:
        r3 = new c0(0, 0, r1);
        goto L15
    }

    public final void n(@NotNull RecyclerView r13, @NotNull me.drakeet.multitype.f r14) {
        Intrinsics.checkNotNullParameter(r13, "recyclerView");
        Intrinsics.checkNotNullParameter(r14, "adapter");
        r13.setRecycledViewPool(v.a());
        r14.w(com.yy.appbase.recommend.bean.d.class, com.yy.hiyo.channel.module.recommend.v2.viewholder.g.s.a(this.b));
        me.drakeet.multitype.j r0 = r14.v(com.yy.appbase.recommend.bean.g.class);
        com.yy.hiyo.channel.module.recommend.v6.viewholder.h.a r2 = com.yy.hiyo.channel.module.recommend.v6.viewholder.h.i;
        r0.c(new me.drakeet.multitype.d[]{com.yy.hiyo.channel.module.recommend.v6.viewholder.e1.y.a(this.b), ChannelRecommendKTVVH.G.a(this.b), ChannelRecommendGameVH.k.a(this.b), com.yy.hiyo.channel.module.recommend.v6.viewholder.d.E.a(this.b), com.yy.hiyo.channel.module.recommend.v6.viewholder.e.E.a(this.b), com.yy.hiyo.channel.module.recommend.v6.viewholder.o.E.a(this.b), com.yy.hiyo.channel.module.recommend.v6.viewholder.k.a.b(com.yy.hiyo.channel.module.recommend.v6.viewholder.k.i, this.b, false, 2, null), com.yy.hiyo.channel.module.recommend.v6.viewholder.a0.j.a(this.b), ChannelTopDateVH.m.a(this.b), f0.l.a(this.b), r2.a(this.b), com.yy.hiyo.channel.module.recommend.v6.viewholder.i1.E.a(this.b), com.yy.hiyo.channel.module.recommend.v6.viewholder.m.a.b(com.yy.hiyo.channel.module.recommend.v6.viewholder.m.m, this.b, false, 2, null)}).a(new r());
        r14.v(com.yy.appbase.recommend.bean.l.class).c(new me.drakeet.multitype.d[]{ChannelMultiVideoVH.o.a(this.b), ChannelRecommendMultiVideo.k.a(this.b), ChannelMultiVideoAnchorVH.k.a(this.b), r2.a(this.b), com.yy.hiyo.channel.module.recommend.v6.viewholder.s.h.a(this.b)}).a(new s());
        r14.v(y0.class).c(new me.drakeet.multitype.d[]{RadioLiveChannelCommonVH.l.a(this.b), RadioLiveChannelVH.l.a(this.b), r2.a(this.b)}).a(new t());
        r14.v(t0.class).c(new me.drakeet.multitype.d[]{com.yy.hiyo.channel.module.recommend.partymaster.viewholder.i.f.a(this.b), com.yy.hiyo.channel.module.recommend.partymaster.viewholder.e.f.a(this.b)}).a(new u());
        r14.w(com.yy.appbase.recommend.bean.a.class, BannerVH.h.a(this.b));
        r14.w(u0.class, d2.h.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.h.class, com.yy.hiyo.channel.module.recommend.v2.viewholder.w.j.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.k.class, com.yy.hiyo.channel.module.recommend.v2.viewholder.a0.i.a(this.b));
        r14.w(d1.class, t2.j.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.z0.class, k2.h.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.q.class, o0.i.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.r.class, q0.f.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.s.class, com.yy.hiyo.channel.module.recommend.v2.viewholder.s0.f.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.t.class, com.yy.hiyo.channel.module.recommend.v2.viewholder.w0.i.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.u.class, com.yy.hiyo.channel.module.recommend.v2.viewholder.y0.i.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.x.class, com.yy.hiyo.channel.module.recommend.v6.viewholder.s0.i.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.v.class, z0.i.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.w.class, GroupStyle8VH.k.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.f.class, SpecialModuleCPVH.k.a(this.b));
        r14.w(x0.class, s1.i.a(this.b));
        r14.w(j1.class, z2.f.a());
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.o0.class, x1.m.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.g.class, com.yy.hiyo.channel.module.recommend.v2.viewholder.s.g.a(this.b));
        r14.w(h0.class, p1.g.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.w0.class, h1.f.a(this.b));
        r14.w(j0.class, MultiQuickJoinVH.i.a(this.b));
        r14.w(l0.class, com.yy.hiyo.channel.module.recommend.v6.viewholder.z0.i.a(this.b));
        r14.w(com.yy.appbase.recommend.bean.e.class, ChannelGuidanceVH.h.a(this.b));
        r14.w(i0.class, MultiPlayerVideoMatchVH.f.a(this.b));
        r14.w(e1.class, v2.g.a(this.b));
        r14.w(s0.class, z1.k.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.b0.class, com.yy.hiyo.channel.module.recommend.v2.viewholder.e1.k.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.y.class, H5DetailGroupVH.m.c(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.j.class, FriendBroadcastVH.n.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.e0.class, LudoGroupVH.m.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.b.class, AmongUsGroupVH.l.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.d0.class, g1.j.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.m.class, com.yy.hiyo.channel.module.recommend.v2.viewholder.c0.l.a(this.b));
        r14.w(com.yy.hiyo.channel.module.recommend.base.bean.e.class, com.yy.hiyo.channel.module.recommend.v2.viewholder.m.l.a(this.b));
        r14.w(i1.class, TeamUpHallVH.h.a(this.b));
        r13.setAdapter(r14);
        GridLayoutManager r15 = new GridLayoutManager(r13.getContext(), 2);
        r15.t(new a(this));
        r13.setLayoutManager(r15);
        r13.addItemDecoration(this);
    }

    public final void s(int r2) {
        this.k.remove(Integer.valueOf(r2));
    }
}
