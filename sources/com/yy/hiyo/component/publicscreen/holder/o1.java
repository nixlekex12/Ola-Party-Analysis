package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.FansClubCommonMsg;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class o1 extends d<FansClubCommonMsg> {

    @NotNull
    private final CircleImageView r;

    @NotNull
    private final YYTextView s;

    @NotNull
    private final YYTextView t;

    public o1(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, false);
        View r0 = r3.findViewById(R.id.avatarIv);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.avatarIv)");
        this.r = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.joinTv);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.joinTv)");
        this.s = (YYTextView) r1;
        View r4 = r3.findViewById(R.id.descTv);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.descTv)");
        this.t = (YYTextView) r4;
    }

    public static /* synthetic */ void e0(FansClubCommonMsg r0, View r1) {
        g0(r0, r1);
    }

    private static final void g0(FansClubCommonMsg r1, View r2) {
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(r1.getJumpUrl());
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "screen_fans_group_direct_news_click"));
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        f0((FansClubCommonMsg) r1);
    }

    public void f0(@Nullable final FansClubCommonMsg r5) {
        super.P(r5);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "screen_fans_group_direct_news_show"));
        if (r5 == null) goto L24;
        boolean r1 = true;
        if (r5.getBtnName().length() <= 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == false) goto L11;
        this.s.setText(r5.getBtnName());
    L11:
        if (r5.getMsg().length() <= 0) goto L13;
        boolean r2 = true;
    L14:
        if (r2 == false) goto L17;
        this.t.setText(r5.getMsg());
    L17:
        if (r5.getJumpUrl().length() > 0) goto L20;
        r1 = false;
    L20:
        if (r1 == false) goto L22;
        this.s.setOnClickListener(new n1(r5));
    L22:
        com.yy.base.imageloader.g.R(this.r, r5.getAvatar(), R.drawable.icon_avatar_default_male);
        return;
    L13:
        r2 = false;
        goto L14
    L7:
        r0 = false;
        goto L8
    }
}
