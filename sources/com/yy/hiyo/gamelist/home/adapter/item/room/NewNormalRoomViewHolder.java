package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import biz.PluginType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class NewNormalRoomViewHolder extends com.yy.hiyo.gamelist.home.adapter.item.b<RoomCategoryItemData> {

    @NotNull
    public static final a k = null;

    @NotNull
    private static final kotlin.j<Integer> l = null;

    @NotNull
    private final View f;

    @NotNull
    private final ImageView g;

    @NotNull
    private final RecycleImageView h;

    @NotNull
    private final TextView i;

    @NotNull
    private final TextView j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return ((Number) NewNormalRoomViewHolder.I().getValue()).intValue();
        }
    }

    static {
        k = new a(null);
        l = kotlin.k.b(NewNormalRoomViewHolder$Companion$BG_SIZE$2.INSTANCE);
    }

    public NewNormalRoomViewHolder(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4);
        View r0 = r4.findViewById(R.id.clRoot);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById<Re…leImageView>(R.id.clRoot)");
        this.f = r0;
        View r1 = r4.findViewById(R.id.ivMark);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById<Re…leImageView>(R.id.ivMark)");
        ImageView r2 = (ImageView) r1;
        this.g = r2;
        View r3 = r4.findViewById(R.id.ivItemBg);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById<Re…ImageView>(R.id.ivItemBg)");
        this.h = (RecycleImageView) r3;
        View r5 = r4.findViewById(R.id.tvItemName);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById<TextView>(R.id.tvItemName)");
        this.i = (TextView) r5;
        View r6 = r4.findViewById(R.id.tvItemOnline);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById<TextView>(R.id.tvItemOnline)");
        this.j = (TextView) r6;
        com.yy.weight.press.d.d(r4, true);
        r2.setVisibility(0);
    }

    public static final /* synthetic */ kotlin.j I() {
        return l;
    }

    private final void K(long r2) {
        int r3 = (int) r2;
        if (r3 != PluginType.PT_CHAT.getValue()) goto L6;
    L4:
        this.j.setBackgroundResource(R.drawable.bg_home_channel_online_chat);
        return;
    L6:
        if (r3 != PluginType.PT_KTV.getValue()) goto L10;
        TextView r4 = this.j;
        int r5 = R.drawable.bg_home_channel_online_ktv;
    L8:
        r4.setBackgroundResource(r5);
        return;
    L10:
        if (r3 != PluginType.PT_MAKEFRIENDS.getValue()) goto L13;
        r4 = this.j;
        r5 = R.drawable.bg_home_channel_online_date;
        goto L8
    L13:
        if (r3 != PluginType.PT_MULTIVIDEO.getValue()) goto L4;
        r4 = this.j;
        r5 = R.drawable.bg_home_channel_online_video;
        goto L8
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        J((RoomCategoryItemData) r1);
    }

    protected void J(@NotNull RoomCategoryItemData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.A(r6);
        int r0 = com.yy.appbase.ui.utils.b.a(r6.getOwnerSex());
        StringBuilder r1 = new StringBuilder();
        r1.append(r6.avatar);
        a r2 = k;
        r1.append(x1.v(r2.a(), r2.a(), true));
        String r3 = r1.toString();
        com.yy.base.imageloader.g.R(this.h, r3, r0);
        com.yy.weight.extensions.k.H(this.j);
        this.j.setText(String.valueOf(r6.playNum));
        this.j.setBackgroundResource(R.drawable.bg_home_channel_online_chat);
        this.i.setText(r6.name);
        K(r6.pluginType);
    }
}
