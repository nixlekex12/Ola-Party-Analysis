package com.yy.hiyo.channel.module.recommend.friendbroadcast;

import android.view.View;
import biz.PluginType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.module.recommend.databinding.o1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.friendbcst.PublishedItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends BaseVH<PublishedItem> {

    @NotNull
    private final o1 d;

    public d(@NotNull o1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new b(this));
        this.itemView.setOnLongClickListener(new c(this));
        YYTextView r5 = r4.g;
        if (r5 == null) goto L6;
        com.yy.weight.extensions.k.H(r5);
        return;
    }

    public static /* synthetic */ void w(d r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ boolean x(d r0, View r1) {
        return z(r0, r1);
    }

    private static final void y(d r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        PublishedItem r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.o(r5), null, 2, null);
        return;
    }

    private static final boolean z(d r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L7;
        PublishedItem r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.p(r5), null, 2, null);
        return true;
    L7:
        return true;
    }

    public void A(@NotNull PublishedItem r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        com.yy.base.imageloader.g.K(this.d.b, r7.uinfo.avatar + x1.s(75), R.drawable.icon_default_photo);
        int r0 = com.yy.base.utils.m.e(r7.uinfo.birthday);
        YYTextView r1 = this.d.g;
        if (r0 <= 0) goto L5;
        String r2 = String.valueOf(r0);
    L6:
        r1.setText(r2);
        RecycleImageView r3 = this.d.c;
        Long r4 = r7.uinfo.sex;
        if (r4 != null) goto L10;
    L12:
        int r5 = R.drawable.icon_female;
    L13:
        r3.setImageResource(r5);
        YYTextView r6 = this.d.g;
        Long r8 = r7.uinfo.sex;
        if (r8 != null) goto L17;
    L19:
        int r9 = R.drawable.bg_channel_friend_broadcast_female;
    L20:
        r6.setBackgroundResource(r9);
        this.d.h.setText(r7.content);
        Integer r10 = r7.plugin_info.type;
        Intrinsics.checkNotNullExpressionValue(r10, "plugin_info.type");
        if (ChannelDefine.f(r10.intValue()) == false) goto L24;
        this.d.f.setBackgroundResource(R.drawable.bg_friend_broadcast_gradient_game);
        RecycleImageView r11 = this.d.d;
        int r12 = R.drawable.icon_friend_broadcast_game;
    L23:
        r11.setImageResource(r12);
        return;
    L24:
        Integer r13 = r7.plugin_info.type;
        int r14 = PluginType.PT_KTV.getValue();
        if (r13 != null) goto L28;
    L30:
        int r15 = PluginType.PT_MAKEFRIENDS.getValue();
        if (r13 != null) goto L34;
    L36:
        this.d.f.setBackgroundResource(R.drawable.bg_friend_broadcast_gradient_chat);
        r11 = this.d.d;
        r12 = R.drawable.icon_friend_broadcast_chat;
        goto L23
    L34:
        if (r13.intValue() != r15) goto L36;
        this.d.f.setBackgroundResource(R.drawable.bg_friend_broadcast_gradient_date);
        r11 = this.d.d;
        r12 = R.drawable.icon_friend_broadcast_date;
        goto L23
    L28:
        if (r13.intValue() != r14) goto L30;
        this.d.f.setBackgroundResource(R.drawable.bg_friend_broadcast_gradient_ktv);
        r11 = this.d.d;
        r12 = R.drawable.icon_friend_broadcast_ktv;
        goto L23
    L17:
        if (r8.longValue() != 1) goto L19;
        r9 = R.drawable.bg_channel_friend_broadcast_male;
        goto L20
    L10:
        if (r4.longValue() != 1) goto L12;
        r5 = R.drawable.icon_male;
        goto L13
    L5:
        r2 = "";
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((PublishedItem) r1);
    }
}
