package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.text.style.TextAppearanceSpan;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.h;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.relation.findfriend.v2.data.a;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class BaseFindFriendChannelViewHolder<DATA extends com.yy.hiyo.relation.findfriend.v2.data.a> extends com.yy.hiyo.relation.findfriend.v2.ui.viewholder.a<DATA> {
    private final CircleImageView b;
    private final YYSvgaImageView c;
    private final YYTextView d;
    private final YYTextView f;
    private final HagoOfficialLabel g;

    public static final class a implements com.yy.appbase.service.callback.d {
        final /* synthetic */ BaseFindFriendChannelViewHolder<DATA> a;

        a(BaseFindFriendChannelViewHolder<DATA> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            HagoOfficialLabel r0 = BaseFindFriendChannelViewHolder.v(this.a);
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
            HagoOfficialLabel r0 = BaseFindFriendChannelViewHolder.v(this.a);
            if (r0 == null) goto L7;
            r0.setVisibility(8);
            return;
        }
    }

    public BaseFindFriendChannelViewHolder(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        super(r8);
        this.b = (CircleImageView) r8.findViewById(R.id.iv_avatar);
        this.c = (YYSvgaImageView) r8.findViewById(R.id.iv_svga);
        this.d = (YYTextView) r8.findViewById(R.id.tv_nick);
        this.f = (YYTextView) r8.findViewById(R.id.tv_desc);
        this.g = (HagoOfficialLabel) r8.findViewById(R.id.hagoOfficialIv);
        k.k(r8, 0, new AnonymousClass1(this), 1, null);
    }

    private final void A(long r3) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new a(this));
    }

    public static final /* synthetic */ YYTextView u(BaseFindFriendChannelViewHolder r0) {
        return r0.f;
    }

    public static final /* synthetic */ HagoOfficialLabel v(BaseFindFriendChannelViewHolder r0) {
        return r0.g;
    }

    private final void w() {
        String r1 = getData().m();
        int r2 = r1.hashCode();
        String r6 = "#00C96A";
        if (r2 == (-60660937)) goto L19;
        if (r2 == 106541) goto L14;
        if (r2 == 3052376) goto L10;
    L20:
        i r3 = (i) ServiceManagerProxy.getService(i.class);
        if (r3 == null) goto L23;
        GameInfo r4 = r3.getGameInfoByGid(getData().m());
    L24:
        i r0 = (i) ServiceManagerProxy.getService(i.class);
        if (r0 == null) goto L38;
        List<GameInfo> r5 = r0.getInVoiceRoomGameInfoList();
        if (r5 == null) goto L38;
        Iterator<T> r7 = r5.iterator();
        boolean r8 = false;
    L30:
        if (r7.hasNext() == false) goto L39;
        String r9 = ((GameInfo) r7.next()).getGname();
        if (r4 == null) goto L34;
        String r10 = r4.getGname();
    L36:
        if (Intrinsics.c(r9, r10) == false) goto L30;
        r8 = true;
        goto L30
    L34:
        r10 = null;
    L39:
        int r11 = R.drawable.icon_find_friend_in_game;
        if (r8 == false) goto L42;
        int r12 = R.string.tips_find_friend_party_game_label;
    L43:
        if (r4 == null) goto L45;
        String r13 = r4.getGname();
    L46:
        int r14 = r12;
        String r15 = String.valueOf(r13);
        int r16 = r14;
    L48:
        float r17 = 14;
        IChainSpan r18 = ChainSpan.b.c(ChainSpan.h, null, 1, null).q(r11, com.yy.weight.span.d.a(w0.d(r17), w0.d(r17)), com.yy.weight.span.c.f().h(w0.d(5.0f)));
        TextAppearanceSpan r19 = com.yy.weight.span.f.d().c(com.yy.base.utils.i.e(r6)).e(12).b();
        Intrinsics.checkNotNullExpressionValue(r19, "of().color(ColorUtils.pa…lorStr)).size(12).build()");
        TextAppearanceSpan r20 = com.yy.weight.span.f.d().c(com.yy.base.utils.i.e("#999999")).e(12).b();
        Intrinsics.checkNotNullExpressionValue(r20, "of().color(ColorUtils.pa…99999\")).size(12).build()");
        r18.m(r16, r19).w(' ' + r15, new Object[]{r20}).a(new BaseFindFriendChannelViewHolder$buildSpannableString$2(this)).build();
        return;
    L45:
        r13 = null;
        goto L46
    L42:
        r12 = R.string.tips_find_friend_game_label;
    L38:
        r8 = false;
        goto L39
    L23:
        r4 = null;
        goto L24
    L10:
        if (r1.equals("chat") == false) goto L20;
        r11 = R.drawable.icon_find_friend_in_chat;
        r16 = R.string.tips_find_friend_chat_label;
    L17:
        r15 = getData().k();
        goto L48
    L14:
        if (r1.equals("ktv") == false) goto L20;
        r11 = R.drawable.icon_find_friend_in_ktv;
        r16 = R.string.tips_find_friend_ktv_label;
        goto L17
    L19:
        if (r1.equals("radio_video") == false) goto L20;
        r11 = R.drawable.icon_find_friend_in_live;
        r16 = R.string.tips_find_friend_live_label;
        r15 = getData().k();
        r6 = "#FFC102";
        goto L48
    }

    private final void z() {
        if (this.c.m() == false) goto L6;
        return;
    L6:
        if (Intrinsics.c(getData().m(), "radio_video") == false) goto L8;
        com.yy.hiyo.dyres.inner.d r0 = h.d;
    L9:
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r2 = this.c;
        Intrinsics.checkNotNullExpressionValue(r0, "svgaResource");
        r1.m(r2, r0, true);
        return;
    L8:
        r0 = h.c;
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.relation.findfriend.v2.data.a) r1);
    }

    protected final void x() {
        EnterParam r0 = EnterParam.of(getData().j()).Z(177).a0(new EntryInfo(FirstEntType.PLAY_WITH_FRIENDS, null, null, 6, null)).e0(false).V();
        Intrinsics.checkNotNullExpressionValue(r0, "of(data.cid)\n           …lse)\n            .build()");
        t r1 = (t) ServiceManagerProxy.getService(t.class);
        if (r1 == null) goto L5;
        r1.zd(r0);
    L5:
        com.yy.hiyo.relation.findfriend.v2.a.a.c(getData().n());
    }

    public void y(@NotNull DATA r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        g.R(this.b, CommonExtensionsKt.C(r8.i(), 48, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        this.d.setText(r8.l());
        w();
        z();
        A(r8.n());
    }
}
