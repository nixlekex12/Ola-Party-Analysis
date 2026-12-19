package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.text.style.TextAppearanceSpan;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.relation.findfriend.v2.data.b;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class BaseFindFriendGameViewHolder<DATA extends com.yy.hiyo.relation.findfriend.v2.data.b> extends a<DATA> {
    private final CircleImageView b;
    private final YYTextView c;
    private final YYTextView d;

    public BaseFindFriendGameViewHolder(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = (CircleImageView) r2.findViewById(R.id.iv_avatar);
        this.c = (YYTextView) r2.findViewById(R.id.tv_nick);
        this.d = (YYTextView) r2.findViewById(R.id.tv_desc);
    }

    public static final /* synthetic */ YYTextView u(BaseFindFriendGameViewHolder r0) {
        return r0.d;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((com.yy.hiyo.relation.findfriend.v2.data.b) r1);
    }

    public void v(@NotNull DATA r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        g.R(this.b, CommonExtensionsKt.C(r8.i(), 48, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        this.c.setText(r8.k());
        i r0 = (i) ServiceManagerProxy.getService(i.class);
        if (r0 == null) goto L7;
        GameInfo r9 = r0.getGameInfoByGid(r8.j());
        if (r9 == null) goto L7;
        String r10 = r9.getGname();
    L8:
        if (r10 != null) goto L10;
        r10 = "";
    L10:
        float r3 = 14;
        IChainSpan r1 = ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.icon_find_friend_in_game, com.yy.weight.span.d.a(w0.d(r3), w0.d(r3)), com.yy.weight.span.c.f().h(w0.d(5.0f)));
        TextAppearanceSpan r4 = com.yy.weight.span.f.d().c(com.yy.base.utils.i.e("#00C96A")).e(12).b();
        Intrinsics.checkNotNullExpressionValue(r4, "of().color(ColorUtils.pa…0C96A\")).size(12).build()");
        TextAppearanceSpan r5 = com.yy.weight.span.f.d().c(com.yy.base.utils.i.e("#999999")).e(12).b();
        Intrinsics.checkNotNullExpressionValue(r5, "of().color(ColorUtils.pa…99999\")).size(12).build()");
        r1.m(R.string.tips_find_friend_game_label, r4).w(' ' + r10, new Object[]{r5}).a(new AnonymousClass1(this)).build();
        return;
    L7:
        r10 = null;
        goto L8
    }
}
