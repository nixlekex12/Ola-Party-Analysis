package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import biz.PluginType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends AbsChannelSpecialView {

    @NotNull
    public static final a o = null;

    @NotNull
    private final CardView f;

    @NotNull
    private final RecycleImageView g;

    @NotNull
    private final RecycleImageView h;

    @NotNull
    private final RecycleImageView i;

    @NotNull
    private final TextView j;

    @NotNull
    private final RecycleImageView k;

    @NotNull
    private final Group l;

    @NotNull
    private final TextView m;

    @NotNull
    private final TextView n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        o = new a(null);
    }

    public l(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8, null, 0, 6, null);
        X2CUtils.mergeInflate(r8, R.layout.layout_home_party_item_special, this);
        View r9 = findViewById(R.id.cvItemBg);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById<CardView>(R.id.cvItemBg)");
        this.f = (CardView) r9;
        View r10 = findViewById(R.id.ivItemBg);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById<RecycleImageView>(R.id.ivItemBg)");
        this.g = (RecycleImageView) r10;
        View r11 = findViewById(R.id.ivItemType);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById<RecycleImageView>(R.id.ivItemType)");
        this.h = (RecycleImageView) r11;
        View r12 = findViewById(R.id.ivItemAvatar);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById<RecycleImageView>(R.id.ivItemAvatar)");
        this.i = (RecycleImageView) r12;
        View r13 = findViewById(R.id.tvItemLabel);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById<TextView>(R.id.tvItemLabel)");
        this.j = (TextView) r13;
        View r14 = findViewById(R.id.ivItemLabel);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById<RecycleImageView>(R.id.ivItemLabel)");
        this.k = (RecycleImageView) r14;
        View r15 = findViewById(R.id.groupItemLabel);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById<Group>(R.id.groupItemLabel)");
        this.l = (Group) r15;
        View r16 = findViewById(R.id.tvItemName);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById<TextView>(R.id.tvItemName)");
        this.m = (TextView) r16;
        View r17 = findViewById(R.id.tvItemOnline);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById<TextView>(R.id.tvItemOnline)");
        this.n = (TextView) r17;
    }

    private final void u3(long r3, boolean r5) {
        int r4 = (int) r3;
        if (r4 != PluginType.PT_KTV.getValue()) goto L9;
        this.n.setBackgroundResource(R.drawable.bg_home_channel_online_ktv);
        RecycleImageView r6 = this.h;
        if (r5 == false) goto L7;
        int r7 = R.drawable.bg_home_channel_ktv_single;
    L8:
        r6.setImageResource(r7);
        return;
    L7:
        r7 = R.drawable.bg_home_channel_ktv;
        goto L8
    L9:
        boolean r0 = false;
        if (r4 != PluginType.PT_MAKEFRIENDS.getValue()) goto L13;
    L11:
        boolean r8 = true;
    L16:
        if (r8 == false) goto L22;
        this.n.setBackgroundResource(R.drawable.bg_home_channel_online_date);
        r6 = this.h;
        if (r5 == false) goto L20;
        r7 = R.drawable.bg_home_channel_date_single;
        goto L8
    L20:
        r7 = R.drawable.bg_home_channel_date;
        goto L8
    L22:
        if (r4 != PluginType.PT_MULTIVIDEO.getValue()) goto L25;
    L23:
        r0 = true;
    L27:
        TextView r9 = this.n;
        if (r0 == false) goto L33;
        r9.setBackgroundResource(R.drawable.bg_home_channel_online_video);
        r6 = this.h;
        if (r5 == false) goto L32;
        r7 = R.drawable.bg_home_channel_multivideo_single;
        goto L8
    L32:
        r7 = R.drawable.bg_home_channel_multivideo;
        goto L8
    L33:
        r9.setBackgroundResource(R.drawable.bg_home_channel_online_chat);
        r6 = this.h;
        if (r5 == false) goto L36;
        r7 = R.drawable.bg_home_channel_chat_single;
        goto L8
    L36:
        r7 = R.drawable.bg_home_channel_chat;
        goto L8
    L25:
        if (r4 != PluginType.PT_RADIO.getValue()) goto L27;
    L13:
        if (r4 == PluginType.PT_MICUP.getValue()) goto L11;
        r8 = false;
        goto L16
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.AbsChannelSpecialView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.AbsChannelSpecialView
    public void r3(@NotNull ChannelSpecialItemData r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.r3(r7);
        if (r7.getLabelId() == 0) goto L13;
        String r0 = r7.getLabelContent();
        if (r0 != null) goto L7;
    L10:
        boolean r1 = true;
    L11:
        if (r1 == true) goto L13;
        com.yy.weight.extensions.k.Y(this.l);
        this.j.setText(r7.getLabelContent());
        com.yy.base.imageloader.g.Q(this.k, ChannelLabelBox.a.g(r7.getLabelId()));
    L14:
        Pair<Integer, Integer> r2 = s3(false, r7);
        int r3 = com.yy.appbase.ui.utils.b.a(r7.getOwnerSex());
        String r4 = r7.avatar + x1.v(r2.getFirst().intValue(), r2.getSecond().intValue(), true);
        com.yy.base.imageloader.g.R(this.g, r4, r3);
        com.yy.base.imageloader.g.R(this.i, r4, r3);
        com.yy.weight.extensions.k.H(this.n);
        this.n.setText(String.valueOf(r7.playNum));
        this.n.setBackgroundResource(R.drawable.bg_home_channel_online_chat);
        this.m.setText(r7.name);
        u3(r7.pluginType, t3(r7));
        ViewGroup.LayoutParams r8 = this.f.getLayoutParams();
        if (r8 == null) goto L18;
        r8.width = r2.getFirst().intValue();
    L18:
        if (r8 == null) goto L21;
        r8.height = r2.getSecond().intValue();
    L21:
        this.f.setLayoutParams(r8);
        return;
    L7:
        if (r0.length() == 0) goto L10;
        r1 = false;
    L13:
        com.yy.weight.extensions.k.E(this.l);
        goto L14
    }
}
