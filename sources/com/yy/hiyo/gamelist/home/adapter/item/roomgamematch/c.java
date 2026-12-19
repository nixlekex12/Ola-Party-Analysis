package com.yy.hiyo.gamelist.home.adapter.item.roomgamematch;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.yylite.commonbase.hiido.i;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends com.yy.hiyo.gamelist.home.adapter.item.b<RoomGameMatchItem> {

    @NotNull
    private final DecimalFormat f;

    @NotNull
    private final YYButton g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final RoundedImageView j;

    @NotNull
    private final YYTextView k;

    @NotNull
    private final YYTextView l;

    public c(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7);
        this.f = new DecimalFormat("#.##");
        View r0 = r7.findViewById(R.id.joinBtn);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.joinBtn)");
        YYButton r1 = (YYButton) r0;
        this.g = r1;
        View r2 = r7.findViewById(R.id.maleTv);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.maleTv)");
        YYTextView r3 = (YYTextView) r2;
        this.h = r3;
        View r4 = r7.findViewById(R.id.femaleTv);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.femaleTv)");
        YYTextView r5 = (YYTextView) r4;
        this.i = r5;
        View r6 = r7.findViewById(R.id.userAvatar);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.userAvatar)");
        this.j = (RoundedImageView) r6;
        View r8 = r7.findViewById(R.id.userName);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.userName)");
        this.k = (YYTextView) r8;
        View r9 = r7.findViewById(R.id.distanceAndGameName);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.distanceAndGameName)");
        this.l = (YYTextView) r9;
        r1.setOnClickListener(new b(this));
        Drawable r10 = x0.e(R.drawable.ic_male_room_match_label);
        r10.setBounds(0, 0, CommonExtensionsKt.d(8).intValue(), CommonExtensionsKt.d(8).intValue());
        r3.setCompoundDrawablesRelative(r10, null, null, null);
        Drawable r11 = x0.e(R.drawable.ic_female_room_match_lable);
        r11.setBounds(0, 0, CommonExtensionsKt.d(8).intValue(), CommonExtensionsKt.d(8).intValue());
        r5.setCompoundDrawablesRelative(r11, null, null, null);
    }

    public static /* synthetic */ void I(c r0, View r1) {
        J(r0, r1);
    }

    private static final void J(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.C(r0.w());
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        K((RoomGameMatchItem) r1);
    }

    protected void K(@NotNull RoomGameMatchItem r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.A(r10);
        com.yy.hiyo.gamelist.home.roogamematch.bean.c r0 = r10.getRoomGamePlayerItem();
        g.R(this.j, r0.j(), R.drawable.icon_avatar_default_female);
        this.k.setText(r0.k());
        int r1 = r0.f();
        if (r1 == 0) goto L7;
        if (r1 == 1) goto L6;
        this.h.setVisibility(8);
        this.i.setVisibility(8);
    L10:
        if (r0.c() < 0.01d) goto L12;
        String r2 = x0.l(R.string.title_channel_same_city_distance_km, new Object[]{this.f.format(Float.valueOf(r0.c()))}) + " | " + r0.e();
    L13:
        this.l.setText(r2);
        int r3 = getAdapterPosition();
        int r4 = -1;
        if (r3 == (-1)) goto L17;
        r4 = r3 + 1;
    L17:
        r10.setAdapterPos(r4);
        if (r10.isExpose() == true) goto L21;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "player_avatar_show").p("roomid", r10.getRoomGamePlayerItem().b()).p("playeruid", String.valueOf(r10.getRoomGamePlayerItem().i())).p("playerplace", String.valueOf(r4)).p("playergid", r10.getRoomGamePlayerItem().g()));
        r10.setExpose(true);
        return;
    L21:
        return;
    L12:
        r2 = r0.e();
        goto L13
    L6:
        this.h.setVisibility(0);
        this.i.setVisibility(8);
        YYTextView r5 = this.h;
    L8:
        r5.setText(String.valueOf(r0.a()));
        goto L10
    L7:
        this.h.setVisibility(8);
        this.i.setVisibility(0);
        r5 = this.i;
        goto L8
    }
}
