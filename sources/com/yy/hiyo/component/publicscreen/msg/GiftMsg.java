package com.yy.hiyo.component.publicscreen.msg;

import android.text.Spannable;
import android.text.style.TextAppearanceSpan;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GiftMsg extends PureTextMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d, com.yy.hiyo.component.publicscreen.msg.protocol.contentparse.b {
    private boolean isParty3d;
    private boolean isRadioVideo;

    @NotNull
    private final com.yy.hiyo.wallet.base.revenue.gift.param.a msgItem;
    private int receiveSeatIndex;
    private int senderSeatIndex;
    private final int userIndex;

    public static final class GiftContentParse extends com.yy.hiyo.component.publicscreen.msg.protocol.contentparse.a {

        @NotNull
        private final GiftMsg b;

        @NotNull
        private final com.yy.hiyo.component.publicscreen.msg.protocol.contentparse.b c;
        private final boolean d;
        private final boolean e;

        @NotNull
        private final com.yy.hiyo.wallet.base.revenue.gift.param.a f;
        private final int g;

        public GiftContentParse(@NotNull GiftMsg r2, @NotNull com.yy.hiyo.component.publicscreen.msg.protocol.contentparse.b r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r3, "holder");
            super(r3);
            this.b = r2;
            this.c = r3;
            this.d = r2.isRadioVideo();
            this.e = r2.isParty3d();
            this.f = r2.getMsgItem();
            this.g = r2.getUserIndex();
        }

        public static final /* synthetic */ com.yy.hiyo.component.publicscreen.msg.protocol.contentparse.b a(GiftContentParse r0) {
            return r0.c;
        }

        public static final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.param.a b(GiftContentParse r0) {
            return r0.f;
        }

        public static final /* synthetic */ void c(GiftContentParse r0, com.yy.hiyo.wallet.base.revenue.gift.param.a r1, IChainSpan r2) {
            r0.h(r1, r2);
        }

        private final void d(final com.yy.hiyo.wallet.base.revenue.gift.param.a r17, IChainSpan r18, int r19) {
            String r1 = null;
            if (r17 == null) goto L5;
            Integer r2 = Integer.valueOf(r17.l());
        L6:
            if (r2 != null) goto L9;
        L10:
            TextAppearanceSpan r5 = com.yy.weight.span.f.d().e(13).c(-1).b();
            Intrinsics.checkNotNullExpressionValue(r5, "of().size(13).color(Color.WHITE).build()");
            IChainSpan r4 = r18.w(",", new Object[]{r5});
            String r3 = x0.l(R.string.tips_gift_send_upgrade_gift_msg, new Object[]{r2, "[gift]"});
            TextAppearanceSpan r6 = com.yy.weight.span.f.d().e(13).c(x0.b(R.color.color_white)).b();
            Intrinsics.checkNotNullExpressionValue(r6, "of().size(13).color(\n   …                ).build()");
            IChainSpan r9 = r4.w(r3, new Object[]{r6});
            StringBuilder r7 = new StringBuilder();
            com.yy.hiyo.wallet.base.revenue.gift.param.a r8 = this.f;
            if (r8 == null) goto L13;
            r1 = r8.d();
        L13:
            r7.append(r1);
            r7.append(x1.s(75));
            r9.b("[gift]", r7.toString(), r19, r19, R.drawable.icon_gift_box, com.yy.weight.span.c.f()).d().e().append(x0.k(R.string.tips_gift_send_upgrade_btn_msg)).u(true, com.yy.base.utils.i.e("#ffec86"), new GiftMsg$GiftContentParse$appendSendBtn$1(r17)).g();
            return;
        L9:
            if (r2.intValue() != 0) goto L10;
            return;
        L5:
            r2 = null;
            goto L6
        }

        private final void f(boolean r13) {
            boolean r1 = true;
            String r2 = null;
            if (e0.f() == false) goto L9;
            Object[] r4 = new Object[1];
            com.yy.hiyo.wallet.base.revenue.gift.param.a r5 = this.f;
            if (r5 == null) goto L7;
            Integer r6 = Integer.valueOf(r5.c());
        L8:
            r4[0] = String.valueOf(r6);
            String r0 = x0.l(R.string.short_tips_gift_combo, r4);
        L14:
            int r7 = R.string.short_tips_gift_send;
            if (r13 == true) goto L17;
            int r8 = x0.b(R.color.color_ffc102);
        L18:
            com.yy.hiyo.wallet.base.revenue.gift.param.a r9 = this.f;
            if (r9 == null) goto L21;
            int r10 = r9.q;
        L22:
            if (r10 <= 0) goto L25;
            r7 = R.string.short_tips_gift_box;
        L25:
            if (this.b.getReceiveSeatIndex() <= 0) goto L32;
            if (r13 == true) goto L32;
            StringBuilder r11 = new StringBuilder();
            r11.append(x0.l(R.string.tips_no, new Object[]{Integer.valueOf(this.b.getReceiveSeatIndex())}));
            r11.append(' ');
            com.yy.hiyo.wallet.base.revenue.gift.param.a r12 = this.f;
            if (r12 == null) goto L30;
            String r14 = r12.h();
        L31:
            r11.append(r14);
            String r15 = r11.toString();
        L36:
            if (r13 == false) goto L38;
            float r16 = 19.0f;
        L39:
            int r17 = w0.d(r16);
            ChainSpan r18 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
            com.yy.weight.span.f r19 = com.yy.weight.span.f.d();
            if (r13 == true) goto L42;
            int r20 = x0.b(R.color.color_ffc102);
        L43:
            TextAppearanceSpan r21 = r19.c(r20).b();
            Intrinsics.checkNotNullExpressionValue(r21, "of().color(\n            …                ).build()");
            IChainSpan r22 = r18.m(r7, r21).d();
            Object[] r23 = new Object[1];
            com.yy.weight.span.f r110 = com.yy.weight.span.f.d();
            if (r13 == true) goto L46;
            int r111 = x0.b(R.color.color_white);
        L47:
            TextAppearanceSpan r112 = r110.c(r111).b();
            Intrinsics.checkNotNullExpressionValue(r112, "of()\n                   …                 .build()");
            r23[0] = r112;
            IChainSpan r113 = r22.w(r15, r23).d();
            StringBuilder r24 = new StringBuilder();
            com.yy.hiyo.wallet.base.revenue.gift.param.a r25 = this.f;
            if (r25 == null) goto L50;
            r2 = r25.d();
        L50:
            r24.append(r2);
            r24.append(x1.s(75));
            IChainSpan r114 = r113.x(r24.toString(), r17, r17, R.drawable.public_screen_gift);
            TextAppearanceSpan r26 = com.yy.weight.span.f.d().c(r8).b();
            Intrinsics.checkNotNullExpressionValue(r26, "of().color(countTextColor).build()");
            IChainSpan r115 = r114.w(r0, new Object[]{r26});
            h(this.f, r115);
            com.yy.hiyo.wallet.base.revenue.gift.param.a r3 = this.f;
            if (r3 != null) goto L53;
        L55:
            r1 = false;
        L56:
            if (r1 == false) goto L63;
            com.yy.hiyo.wallet.base.revenue.gift.param.a r27 = this.f;
            if (r27 == null) goto L60;
            int r28 = r27.l();
        L61:
            if (r28 < 0) goto L63;
            d(this.f, r115, r17);
            goto L63
        L60:
            r28 = -1;
        L63:
            r115.a(new GiftMsg$GiftContentParse$buildNormalContent$1(this)).build();
            return;
        L53:
            if (r3.k() != 31) goto L55;
        L46:
            r111 = com.yy.base.utils.i.e("#ffec86");
            goto L47
        L42:
            r20 = com.yy.base.utils.i.e("#ffec86");
            goto L43
        L38:
            r16 = 25.0f;
            goto L39
        L30:
            r14 = null;
        L32:
            com.yy.hiyo.wallet.base.revenue.gift.param.a r29 = this.f;
            if (r29 == null) goto L35;
            r15 = r29.h();
            goto L36
        L35:
            r15 = null;
            goto L36
        L21:
            r10 = 0;
            goto L22
        L17:
            r8 = com.yy.base.utils.i.e("#ffec86");
            goto L18
        L7:
            r6 = null;
            goto L8
        L9:
            StringBuilder r30 = new StringBuilder();
            com.yy.hiyo.wallet.base.revenue.gift.param.a r31 = this.f;
            if (r31 == null) goto L12;
            Integer r32 = Integer.valueOf(r31.c());
        L13:
            r30.append(r32);
            r30.append(" x");
            r0 = r30.toString();
            goto L14
        L12:
            r32 = null;
            goto L13
        }

        private final void g() {
            String r3 = null;
            if (e0.f() == false) goto L9;
            Object[] r4 = new Object[1];
            com.yy.hiyo.wallet.base.revenue.gift.param.a r5 = this.f;
            if (r5 == null) goto L7;
            Integer r6 = Integer.valueOf(r5.c());
        L8:
            r4[0] = String.valueOf(r6);
            String r0 = x0.l(R.string.short_tips_gift_combo, r4);
        L14:
            ChainSpan r7 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
            Object[] r2 = new Object[1];
            com.yy.hiyo.wallet.base.revenue.gift.param.a r8 = this.f;
            if (r8 == null) goto L17;
            String r9 = r8.f();
        L18:
            if (r9 != null) goto L20;
            r9 = "";
        L20:
            r2[0] = r9;
            IChainSpan r1 = r7.append(x0.l(R.string.short_tips_gift_combo_in_radio, r2)).d();
            StringBuilder r10 = new StringBuilder();
            com.yy.hiyo.wallet.base.revenue.gift.param.a r11 = this.f;
            if (r11 == null) goto L23;
            r3 = r11.d();
        L23:
            r10.append(r3);
            r10.append(x1.s(75));
            r1.x(r10.toString(), w0.d(18.0f), w0.d(18.0f), R.drawable.public_screen_gift).append(r0).j(new GiftMsg$GiftContentParse$buildRadioContent$1(this)).a(new GiftMsg$GiftContentParse$buildRadioContent$2(this)).build();
            return;
        L17:
            r9 = null;
            goto L18
        L7:
            r6 = null;
            goto L8
        L9:
            StringBuilder r12 = new StringBuilder();
            com.yy.hiyo.wallet.base.revenue.gift.param.a r13 = this.f;
            if (r13 == null) goto L12;
            Integer r14 = Integer.valueOf(r13.c());
        L13:
            r12.append(r14);
            r12.append(" x");
            r0 = r12.toString();
            goto L14
        L12:
            r14 = null;
            goto L13
        }

        private final void h(com.yy.hiyo.wallet.base.revenue.gift.param.a r10, IChainSpan r11) {
            String r0 = null;
            if (r10 == null) goto L5;
            Integer r1 = Integer.valueOf(r10.a());
        L6:
            if (r1 != null) goto L9;
        L10:
            TextAppearanceSpan r4 = com.yy.weight.span.f.d().e(13).c(-1).b();
            Intrinsics.checkNotNullExpressionValue(r4, "of().size(13).color(Color.WHITE).build()");
            IChainSpan r12 = r11.w(",", new Object[]{r4});
            if (r10 == null) goto L13;
            r0 = r10.h();
        L13:
            TextAppearanceSpan r3 = com.yy.weight.span.f.d().e(13).c(x0.b(R.color.color_white)).b();
            Intrinsics.checkNotNullExpressionValue(r3, "of().size(13).color(\n   …                ).build()");
            IChainSpan r13 = r12.w(r0, new Object[]{r3});
            String r14 = x0.l(R.string.short_summary_gift_charm, new Object[]{r1});
            TextAppearanceSpan r2 = com.yy.weight.span.f.d().e(13).c(-1).b();
            Intrinsics.checkNotNullExpressionValue(r2, "of().size(13).color(Color.WHITE).build()");
            r13.w(r14, new Object[]{r2});
            return;
        L9:
            if (r1.intValue() != 0) goto L10;
            return;
        L5:
            r1 = null;
            goto L6
        }

        public void e() {
            if (this.d == false) goto L5;
            g();
            return;
        L5:
            f(this.e);
        }
    }

    public GiftMsg(@NotNull com.yy.hiyo.wallet.base.revenue.gift.param.a r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "msgItem");
        this.msgItem = r2;
        this.userIndex = r3;
    }

    public final void buildContent(boolean r1, boolean r2) {
        this.isRadioVideo = r1;
        this.isParty3d = r2;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @NotNull
    public final com.yy.hiyo.wallet.base.revenue.gift.param.a getMsgItem() {
        return this.msgItem;
    }

    public final int getReceiveSeatIndex() {
        return this.receiveSeatIndex;
    }

    public final int getSenderSeatIndex() {
        return this.senderSeatIndex;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg, com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    public final int getUserIndex() {
        return this.userIndex;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg, com.yy.hiyo.channel.publicscreen.BaseImMsg
    public boolean isDisposable(boolean r8) {
        if (com.yy.appbase.account.b.n() == getFrom()) goto L40;
        com.yy.hiyo.wallet.base.revenue.gift.param.a r0 = this.msgItem;
        if (r0 == null) goto L14;
        if (r0 != null) goto L8;
    L10:
        boolean r1 = false;
    L11:
        if (r1 == false) goto L14;
    L8:
        if (r0.i() != com.yy.appbase.account.b.n()) goto L10;
        r1 = true;
    L14:
        if (this.msgItem != null) goto L17;
        return true;
    L17:
        if (p1.G(getCid()) == false) goto L30;
        l r2 = (l) ServiceManagerProxy.getService(l.class);
        if (r2 == null) goto L25;
        j r3 = r2.tm(getCid());
        if (r3 == null) goto L25;
        y r4 = r3.x();
        if (r4 == null) goto L25;
        ChannelDetailInfo r5 = r4.a1();
    L26:
        if (r5 == null) goto L30;
        if (r5.baseInfo.ownerUid != com.yy.appbase.account.b.n()) goto L30;
        return false;
    L25:
        r5 = null;
    L30:
        com.yy.hiyo.wallet.base.revenue.gift.param.a r6 = this.msgItem;
        Intrinsics.e(r6);
        if (r6.g() > 0) goto L34;
        if (r8 == false) goto L34;
        return true;
    L34:
        com.yy.hiyo.wallet.base.revenue.gift.param.a r7 = this.msgItem;
        Intrinsics.e(r7);
        if (r7.b() <= 0) goto L40;
        com.yy.hiyo.wallet.base.revenue.gift.param.a r9 = this.msgItem;
        Intrinsics.e(r9);
        if (r9.m() == true) goto L40;
        if (r8 == false) goto L40;
        return true;
    L40:
        return false;
    }

    public final boolean isParty3d() {
        return this.isParty3d;
    }

    public final boolean isRadioVideo() {
        return this.isRadioVideo;
    }

    @Override // com.yy.hiyo.component.publicscreen.msg.protocol.contentparse.b
    public void setContent(@NotNull Spannable r2) {
        Intrinsics.checkNotNullParameter(r2, "span");
        setMsgText("");
    }

    public final void setReceiveSeatIndex(int r1) {
        this.receiveSeatIndex = r1;
    }

    public final void setSenderSeatIndex(int r1) {
        this.senderSeatIndex = r1;
    }
}
