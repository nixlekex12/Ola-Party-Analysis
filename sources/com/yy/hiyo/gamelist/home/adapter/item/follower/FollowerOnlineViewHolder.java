package com.yy.hiyo.gamelist.home.adapter.item.follower;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import biz.PluginType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class FollowerOnlineViewHolder extends com.yy.hiyo.gamelist.home.adapter.item.c<FollowerOnlineItemData> {

    @NotNull
    public static final b q = null;

    @NotNull
    private static final j<Integer> r = null;

    @NotNull
    private static final j<Integer> s = null;

    @NotNull
    private static final j<Integer> t = null;

    @NotNull
    private final View g;

    @NotNull
    private final ImageView h;

    @NotNull
    private final TextView i;

    @NotNull
    private final TextView j;

    @NotNull
    private final TextView k;

    @NotNull
    private final RecycleImageView l;

    @NotNull
    private final ImageView m;

    @NotNull
    private final YYSvgaImageView n;

    @NotNull
    private final ImageView o;
    private int p;

    public static final class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ FollowerOnlineViewHolder a;

        a(FollowerOnlineViewHolder r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "v");
            FollowerOnlineItemData r3 = (FollowerOnlineItemData) this.a.w();
            if (r3 == null) goto L6;
            FollowerOnlineViewHolder.N(this.a, r3);
            return;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "v");
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ int a(b r0) {
            return r0.d();
        }

        public static final /* synthetic */ int b(b r0) {
            return r0.e();
        }

        public static final /* synthetic */ int c(b r0) {
            return r0.f();
        }

        private final int d() {
            return ((Number) FollowerOnlineViewHolder.K().getValue()).intValue();
        }

        private final int e() {
            return ((Number) FollowerOnlineViewHolder.L().getValue()).intValue();
        }

        private final int f() {
            return ((Number) FollowerOnlineViewHolder.M().getValue()).intValue();
        }
    }

    static {
        q = new b(null);
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.NONE;
        r = k.a(r0, FollowerOnlineViewHolder$Companion$SMALL_WITH$2.INSTANCE);
        s = k.a(r0, FollowerOnlineViewHolder$Companion$MIDDLE_WITH$2.INSTANCE);
        t = k.a(r0, FollowerOnlineViewHolder$Companion$LARGE_WITH$2.INSTANCE);
    }

    public FollowerOnlineViewHolder(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.clRoot);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.clRoot)");
        this.g = r0;
        View r1 = r3.findViewById(R.id.ivItemBg);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.ivItemBg)");
        this.h = (ImageView) r1;
        View r2 = r3.findViewById(R.id.tvItemTag);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tvItemTag)");
        this.i = (TextView) r2;
        View r4 = r3.findViewById(R.id.tvItemOnline);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tvItemOnline)");
        this.j = (TextView) r4;
        View r5 = r3.findViewById(R.id.tvItemName);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tvItemName)");
        this.k = (TextView) r5;
        View r6 = r3.findViewById(R.id.ivItemAvatar);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.ivItemAvatar)");
        this.l = (RecycleImageView) r6;
        View r7 = r3.findViewById(R.id.ivItemShade);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.ivItemShade)");
        this.m = (ImageView) r7;
        View r8 = r3.findViewById(R.id.svgaItemStatus);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.svgaItemStatus)");
        this.n = (YYSvgaImageView) r8;
        View r9 = r3.findViewById(R.id.ivMark);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.ivMark)");
        ImageView r10 = (ImageView) r9;
        this.o = r10;
        com.yy.weight.press.d.d(r3, true);
        r10.setVisibility(0);
        r3.addOnAttachStateChangeListener(new a(this));
    }

    public static final /* synthetic */ j K() {
        return t;
    }

    public static final /* synthetic */ j L() {
        return s;
    }

    public static final /* synthetic */ j M() {
        return r;
    }

    public static final /* synthetic */ void N(FollowerOnlineViewHolder r0, FollowerOnlineItemData r1) {
        r0.Q(r1);
    }

    private final void P(FollowerOnlineItemData r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "friends_in_room_show").p("room_type", String.valueOf(this.p)).p("room_id", r4.roomId).p("friends_uid", String.valueOf(r4.getFollowerUid())));
    }

    private final void Q(FollowerOnlineItemData r5) {
        if (r5.getOnSeat() == false) goto L5;
        com.yy.weight.extensions.k.Y(this.n);
        com.yy.weight.extensions.k.Y(this.m);
        this.n.setLoops(0);
        this.n.clearAnimation();
        ViewExtensionsKt.m(this.n, "voice_game_room.svga", false, 2, null);
        return;
    L5:
        this.n.clearAnimation();
        com.yy.weight.extensions.k.E(this.m);
        com.yy.weight.extensions.k.E(this.n);
    }

    private final void R(FollowerOnlineItemData r8) {
        int r0 = CommonExtensionsKt.d(14).intValue();
        Context r1 = this.itemView.getContext();
        int r3 = (int) r8.pluginType;
        if (r3 != PluginType.PT_CHAT.getValue()) goto L11;
        this.p = 1;
        if (r8.isLargeStyle() == false) goto L7;
        ImageView r9 = this.h;
        int r2 = R.drawable.bg_follower_online_channel_chat_big;
    L8:
        r9.setImageResource(r2);
        this.m.setImageResource(R.drawable.bg_channel_avatar_online_shade_chat);
        this.i.setBackgroundColor(com.yy.appbase.recommend.data.a.a.c());
        Drawable r10 = x0.e(R.drawable.ic_channel_type_chat);
        r10.setBounds(0, 0, r0, r0);
        this.i.setCompoundDrawablesRelative(r10, null, null, null);
        TextView r11 = this.i;
        int r4 = R.string.home_channel_chat_title;
    L9:
        r11.setText(r1.getString(r4));
        return;
    L7:
        r9 = this.h;
        r2 = R.drawable.bg_follower_online_channel_chat;
        goto L8
    L11:
        if (r3 != PluginType.PT_KTV.getValue()) goto L18;
        this.p = 3;
        if (r8.isLargeStyle() == false) goto L15;
        ImageView r12 = this.h;
        int r5 = R.drawable.bg_follower_online_channel_ktv_big;
    L16:
        r12.setImageResource(r5);
        this.m.setImageResource(R.drawable.bg_channel_avatar_online_shade_ktv);
        this.i.setBackgroundColor(com.yy.appbase.recommend.data.a.a.g());
        Drawable r13 = x0.e(R.drawable.ic_channel_type_ktv);
        r13.setBounds(0, 0, r0, r0);
        this.i.setCompoundDrawablesRelative(r13, null, null, null);
        r11 = this.i;
        r4 = R.string.home_channel_ktv_title;
        goto L9
    L15:
        r12 = this.h;
        r5 = R.drawable.bg_follower_online_channel_ktv;
        goto L16
    L18:
        if (r3 != PluginType.PT_MAKEFRIENDS.getValue()) goto L25;
        this.p = 2;
        if (r8.isLargeStyle() == false) goto L22;
        ImageView r14 = this.h;
        int r6 = R.drawable.bg_follower_online_channel_date_big;
    L23:
        r14.setImageResource(r6);
        this.m.setImageResource(R.drawable.bg_channel_avatar_online_shade_date);
        this.i.setBackgroundColor(com.yy.appbase.recommend.data.a.a.e());
        Drawable r15 = x0.e(R.drawable.ic_channel_type_date);
        r15.setBounds(0, 0, r0, r0);
        this.i.setCompoundDrawablesRelative(r15, null, null, null);
        r11 = this.i;
        r4 = R.string.home_channel_date_title;
        goto L9
    L22:
        r14 = this.h;
        r6 = R.drawable.bg_follower_online_channel_date;
        goto L23
    L25:
        if (r3 != PluginType.PT_MULTIVIDEO.getValue()) goto L28;
        this.p = 5;
        this.h.setImageResource(R.drawable.bg_follower_online_channel_multivideo);
        this.m.setImageResource(R.drawable.bg_channel_avatar_online_shade_radio);
        this.i.setBackgroundColor(com.yy.appbase.recommend.data.a.a.h());
        Drawable r16 = x0.e(R.drawable.ic_channel_type_multivideo);
        r16.setBounds(0, 0, r0, r0);
        this.i.setCompoundDrawablesRelative(r16, null, null, null);
        r11 = this.i;
        r4 = R.string.home_channel_multivideo_title;
        goto L9
    L28:
        if (r3 != PluginType.PT_RADIO.getValue()) goto L34;
        this.p = 6;
        if (r8.isLargeStyle() == false) goto L32;
        ImageView r17 = this.h;
        int r7 = R.drawable.bg_follower_online_channel_live_big;
    L33:
        r17.setImageResource(r7);
        this.m.setImageResource(R.drawable.bg_channel_avatar_online_shade_radio);
        this.i.setBackgroundColor(com.yy.appbase.recommend.data.a.a.h());
        Drawable r18 = x0.e(R.drawable.ic_channel_type_live);
        r18.setBounds(0, 0, r0, r0);
        this.i.setCompoundDrawablesRelative(r18, null, null, null);
        r11 = this.i;
        r4 = R.string.home_channel_live_title;
        goto L9
    L32:
        r17 = this.h;
        r7 = R.drawable.bg_follower_online_channel_live;
        goto L33
    L34:
        this.p = 4;
        if (r8.isLargeStyle() == false) goto L37;
        ImageView r19 = this.h;
        int r20 = R.drawable.bg_follower_online_channel_game_big;
    L38:
        r19.setImageResource(r20);
        this.m.setImageResource(R.drawable.bg_channel_avatar_online_shade_game);
        this.i.setBackgroundColor(com.yy.appbase.recommend.data.a.a.f());
        Drawable r21 = x0.e(R.drawable.ic_channel_type_game);
        r21.setBounds(0, 0, r0, r0);
        this.i.setCompoundDrawablesRelative(r21, null, null, null);
        r11 = this.i;
        r4 = R.string.home_channel_game_title;
        goto L9
    L37:
        r19 = this.h;
        r20 = R.drawable.bg_follower_online_channel_game;
        goto L38
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        O((FollowerOnlineItemData) r1);
    }

    protected void O(@NotNull FollowerOnlineItemData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.A(r6);
        ViewGroup.LayoutParams r0 = this.itemView.getLayoutParams();
        if (r6.getViewType() != 20054) goto L7;
        int r1 = b.b(q);
    L5:
        r0.width = r1;
        this.itemView.setLayoutParams(r0);
        R(r6);
        this.k.setGravity(8388611);
        this.k.setText(r6.getFollowerNick());
        ViewGroup.LayoutParams r2 = this.l.getLayoutParams();
        g.R(this.l, r6.getFollowerAvatar() + x1.v(r2.width, r2.height, true), R.drawable.ico_profile_default_avatar);
        com.yy.weight.extensions.k.H(this.j);
        this.j.setText(String.valueOf(r6.playNum));
        Q(r6);
        P(r6);
        return;
    L7:
        if (r6.getViewType() != 20053) goto L9;
        r1 = b.c(q);
        goto L5
    L9:
        r1 = b.a(q);
        goto L5
    }
}
