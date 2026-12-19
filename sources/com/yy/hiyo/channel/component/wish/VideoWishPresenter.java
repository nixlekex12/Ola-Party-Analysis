package com.yy.hiyo.channel.component.wish;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.component.wish.data.WishItemInfo;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.giftwish.EUri;
import net.ihago.money.api.giftwish.GetWishReq;
import net.ihago.money.api.giftwish.GiftWishItem;
import net.ihago.money.api.giftwish.Notify;
import net.ihago.money.api.giftwish.ThankItem;
import net.ihago.money.api.giftwish.WishItem;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class VideoWishPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements e, com.yy.hiyo.channel.component.wish.callback.a {

    @NotNull
    public static final a n = null;

    @NotNull
    private final net.ihago.money.api.giftwish.a h;

    @Nullable
    private VideoWishContainer i;

    @NotNull
    private String j;

    @NotNull
    private final List<com.yy.hiyo.channel.component.wish.data.b> k;

    @NotNull
    private final List<Integer> l;

    @NotNull
    private b m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements f<Notify> {
        final /* synthetic */ VideoWishPresenter a;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[EUri.values().length];
                r0[EUri.URI_WISH_ACHIEVE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
            L11:
                r0[EUri.URI_WISH_OPEN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
            L15:
                r0[EUri.URI_WISH_UPDATE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
            L6:
                a = r0;
            }
        }

        b(VideoWishPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull Notify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            m.l("VideoWishPresenter", "onNotify " + r4.uri, new Object[0]);
            EUri r0 = r4.uri;
            if (r0 != null) goto L5;
            int r1 = -1;
        L7:
            if (r1 != 1) goto L9;
            VideoWishPresenter r2 = this.a;
            WishItem r3 = r4.wish_achieve.wish;
            Intrinsics.checkNotNullExpressionValue(r3, "notify.wish_achieve.wish");
            Boolean r5 = r4.wish_achieve.valid;
            String r6 = "notify.wish_achieve.valid";
        L16:
            Intrinsics.checkNotNullExpressionValue(r5, r6);
            VideoWishPresenter.nf(r2, r3, r5.booleanValue());
            return;
        L9:
            if (r1 != 2) goto L11;
            r2 = this.a;
            r3 = r4.wish_open.wish;
            Intrinsics.checkNotNullExpressionValue(r3, "notify.wish_open.wish");
            r5 = r4.wish_open.valid;
            r6 = "notify.wish_open.valid";
            goto L16
        L11:
            if (r1 != 3) goto L19;
            VideoWishPresenter r7 = this.a;
            GiftWishItem r8 = r4.wish_update;
            Intrinsics.checkNotNullExpressionValue(r8, "notify.wish_update");
            VideoWishPresenter.mf(r7, r8);
            return;
        L19:
            return;
        L5:
            r1 = a.a[r0.ordinal()];
            goto L7
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.giftwish";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((Notify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class c implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<? extends GiftItemInfo>> {
        final /* synthetic */ VideoWishPresenter a;
        final /* synthetic */ WishItem b;

        c(VideoWishPresenter r1, WishItem r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable List<? extends GiftItemInfo> r3) {
            VideoWishPresenter.lf(this.a, this.b, r3);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            VideoWishPresenter.lf(this.a, this.b, r.m());
        }
    }

    static {
        n = new a(null);
    }

    public VideoWishPresenter() {
        this.h = (net.ihago.money.api.giftwish.a) p0.a.a(net.ihago.money.api.giftwish.a.class);
        this.j = "";
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new b(this);
    }

    public static final /* synthetic */ String jf(VideoWishPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ void kf(VideoWishPresenter r0, String r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void lf(VideoWishPresenter r0, WishItem r1, List r2) {
        r0.uf(r1, r2);
    }

    public static final /* synthetic */ void mf(VideoWishPresenter r0, GiftWishItem r1) {
        r0.vf(r1);
    }

    public static final /* synthetic */ void nf(VideoWishPresenter r0, WishItem r1, boolean r2) {
        r0.wf(r1, r2);
    }

    private final void pf(com.yy.hiyo.channel.component.wish.data.b r4) {
        m.l("VideoWishPresenter", "addItemQueue offer info " + r4, new Object[0]);
        this.k.add(r4);
    }

    private final void qf() {
        U4(null);
    }

    private final void rf() {
        this.h.a(new GetWishReq(Long.valueOf(getChannel().getOwnerUid()))).a().a(new VideoWishPresenter$reqWishData$1(this)).a(VideoWishPresenter$reqWishData$2.INSTANCE);
    }

    private final com.yy.hiyo.channel.component.wish.data.a sf(ThankItem r8) {
        Long r0 = r8.id;
        Intrinsics.checkNotNullExpressionValue(r0, "id");
        long r1 = r0.longValue();
        String r3 = r8.content;
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.Notification.CONTENT);
        Long r9 = r8.ts;
        Intrinsics.checkNotNullExpressionValue(r9, "ts");
        return new com.yy.hiyo.channel.component.wish.data.a(r1, r3, r9.longValue());
    }

    private final WishItemInfo tf(GiftWishItem r7) {
        Long r1 = r7.id;
        Intrinsics.checkNotNullExpressionValue(r1, "id");
        long r2 = r1.longValue();
        Reward r3 = r7.reward;
        Intrinsics.checkNotNullExpressionValue(r3, "reward");
        Boolean r4 = r7.finished;
        Intrinsics.checkNotNullExpressionValue(r4, "finished");
        WishItemInfo r0 = new WishItemInfo(r2, r3, r4.booleanValue());
        Long r5 = r7.target;
        Intrinsics.checkNotNullExpressionValue(r5, "target");
        r0.setTarget(r5.longValue());
        Long r6 = r7.current;
        Intrinsics.checkNotNullExpressionValue(r6, "current");
        r0.setCurrent(r6.longValue());
        r0.setUser(r7.sponsor);
        Long r8 = r7.thank_id;
        Intrinsics.checkNotNullExpressionValue(r8, "thank_id");
        r0.setThanksId(r8.longValue());
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void uf(WishItem r21, List<? extends GiftItemInfo> r22) {
        List<GiftWishItem> r2 = r21.giftwish_list;
        Intrinsics.checkNotNullExpressionValue(r2, "wish.giftwish_list");
        Iterator r3 = r2.iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L64;
        Object r5 = r3.next();
        int r6 = r4 + 1;
        if (r4 >= 0) goto L8;
        r.v();
    L8:
        GiftWishItem r7 = (GiftWishItem) r5;
        Boolean r8 = r7.finished;
        Intrinsics.checkNotNullExpressionValue(r8, "giftWishItem.finished");
        Object r9 = null;
        if (r8.booleanValue() == false) goto L18;
        List<ThankItem> r10 = r21.thank_list;
        Intrinsics.checkNotNullExpressionValue(r10, "wish.thank_list");
        Iterator<T> r11 = r10.iterator();
    L12:
        if (r11.hasNext() == false) goto L16;
        Object r12 = r11.next();
        if (Intrinsics.c(((ThankItem) r12).id, r7.thank_id) == false) goto L12;
    L17:
        ThankItem r13 = (ThankItem) r12;
    L19:
        Intrinsics.checkNotNullExpressionValue(r7, "giftWishItem");
        WishItemInfo r14 = tf(r7);
        if (r13 == null) goto L22;
        com.yy.hiyo.channel.component.wish.data.a r15 = sf(r13);
    L23:
        Integer r16 = r14.getReward().reward_id;
        Intrinsics.checkNotNullExpressionValue(r16, "wishItem.reward.reward_id");
        if (r16.intValue() <= 0) goto L40;
        if (r22 == null) goto L40;
        Iterator<T> r17 = r22.iterator();
    L28:
        if (r17.hasNext() == false) goto L38;
        Object r18 = r17.next();
        int r19 = ((GiftItemInfo) r18).getPropsId();
        Integer r110 = r14.getReward().reward_id;
        if (r110 != null) goto L33;
    L35:
        boolean r111 = false;
    L36:
        if (r111 == false) goto L28;
        r9 = r18;
        goto L38
    L33:
        if (r19 != r110.intValue()) goto L35;
        r111 = true;
    L38:
        r9 = (GiftItemInfo) r9;
    L40:
        if (this.l.contains(r14.getReward().reward_id) == true) goto L49;
        if (r14.getFinished() == false) goto L49;
        if (r15 == null) goto L45;
        long r20 = r15.b();
    L46:
        Long r112 = r21.now;
        Intrinsics.checkNotNullExpressionValue(r112, "wish.now");
        if (r20 <= r112.longValue()) goto L49;
    L50:
        int r113 = com.yy.hiyo.channel.component.wish.data.c.a.a();
        Long r23 = r7.finish_ts;
        Intrinsics.checkNotNullExpressionValue(r23, "giftWishItem.finish_ts");
        pf(new com.yy.hiyo.channel.component.wish.data.b(r14, r15, r113, r9, r23.longValue()));
    L53:
        if (r14.getFinished() == false) goto L63;
        if (getChannel().t3().N() == false) goto L62;
        if (r15 == null) goto L62;
        if (this.l.contains(r14.getReward().reward_id) == true) goto L62;
        long r24 = r15.b();
        Long r25 = r21.now;
        Intrinsics.checkNotNullExpressionValue(r25, "wish.now");
        if (r24 <= r25.longValue()) goto L62;
        int r114 = com.yy.hiyo.channel.component.wish.data.c.a.b();
        Long r26 = r7.finish_ts;
        Intrinsics.checkNotNullExpressionValue(r26, "giftWishItem.finish_ts");
        pf(new com.yy.hiyo.channel.component.wish.data.b(r14, r15, r114, r9, r26.longValue()));
    L62:
        int r115 = com.yy.hiyo.channel.component.wish.data.c.a.c();
        Long r27 = r7.finish_ts;
        Intrinsics.checkNotNullExpressionValue(r27, r15);
        pf(new com.yy.hiyo.channel.component.wish.data.b(r14, r15, r115, r9, r27.longValue()));
    L63:
        r3 = r3;
        r4 = r6;
        goto L4
    L45:
        r20 = 0;
    L49:
        if (r14.getFinished() == true) goto L53;
    L22:
        r15 = null;
        goto L23
    L16:
        r12 = null;
        goto L17
    L18:
        r13 = null;
        goto L19
    L64:
        r.z(this.k, new com.yy.hiyo.channel.component.wish.a());
        qf();
    }

    private final void vf(GiftWishItem r5) {
        Iterator<T> r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((com.yy.hiyo.channel.component.wish.data.b) r1).c().getReward().reward_id, r5.reward.reward_id) == false) goto L4;
    L9:
        com.yy.hiyo.channel.component.wish.data.b r2 = (com.yy.hiyo.channel.component.wish.data.b) r1;
        if (r2 == null) goto L16;
        WishItemInfo r3 = r2.c();
        Long r4 = r5.target;
        Intrinsics.checkNotNullExpressionValue(r4, "wishUpdate.target");
        r3.setTarget(r4.longValue());
        WishItemInfo r6 = r2.c();
        Long r7 = r5.current;
        Intrinsics.checkNotNullExpressionValue(r7, "wishUpdate.current");
        r6.setCurrent(r7.longValue());
        return;
    L16:
        return;
    L8:
        r1 = null;
        goto L9
    }

    private final void wf(WishItem r5, boolean r6) {
        this.k.clear();
        if (r6 == false) goto L5;
        List<GiftWishItem> r7 = r5.giftwish_list;
        Intrinsics.checkNotNullExpressionValue(r7, "wish.giftwish_list");
        ArrayList r0 = new ArrayList(r.w(r7, 10));
        Iterator<T> r8 = r7.iterator();
    L15:
        if (r8.hasNext() == false) goto L17;
        r0.add(((GiftWishItem) r8.next()).reward.reward_id);
        goto L15
    L17:
        ArrayList r9 = new ArrayList();
        Iterator r1 = r0.iterator();
    L19:
        if (r1.hasNext() == false) goto L26;
        Object r2 = r1.next();
        Integer r3 = (Integer) r2;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        if (r3.intValue() <= 0) goto L23;
        boolean r4 = true;
    L24:
        if (r4 == false) goto L19;
        r9.add(r2);
        goto L19
    L23:
        r4 = false;
        goto L24
    L26:
        ((k) ServiceManagerProxy.getService(k.class)).PF(r9, new c(this, r5));
        return;
    L5:
        if (getChannel().t3().N() == false) goto L9;
        VideoWishContainer r10 = this.i;
        if (r10 == null) goto L34;
        r10.jc(this);
        return;
    L34:
        return;
    L9:
        VideoWishContainer r11 = this.i;
        if (r11 == null) goto L36;
        r11.gc(this);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        com.yy.hiyo.proto.r.o().B(this.m);
        rf();
        return;
    }

    @Override // com.yy.hiyo.channel.component.wish.callback.a
    public void U4(@Nullable com.yy.hiyo.channel.component.wish.data.b r8) {
        if (this.k.isEmpty() == false) goto L9;
        VideoWishContainer r9 = this.i;
        if (r9 == null) goto L7;
        r9.gc(this);
    L7:
        m.l("VideoWishPresenter", "onNext destroy", new Object[0]);
        return;
    L9:
        int r0 = r.m0(this.k, r8);
        boolean r3 = true;
        if (r0 < 0) goto L26;
        if (r8 == null) goto L17;
        WishItemInfo r4 = r8.c();
        if (r4 == null) goto L17;
        if (r4.getFinished() != true) goto L17;
        boolean r5 = true;
    L18:
        if (r5 == false) goto L26;
        int r6 = r8.d();
        com.yy.hiyo.channel.component.wish.data.c r7 = com.yy.hiyo.channel.component.wish.data.c.a;
        if (r6 != r7.a()) goto L22;
    L23:
        this.k.remove(r0);
        if (this.l.contains(r8.c().getReward().reward_id) == true) goto L30;
        List<Integer> r10 = this.l;
        Integer r11 = r8.c().getReward().reward_id;
        Intrinsics.checkNotNullExpressionValue(r11, "data.giftWishItem.reward.reward_id");
        r10.add(r11);
    L30:
        if (r0 < this.k.size()) goto L32;
        r0 = 0;
    L32:
        com.yy.hiyo.channel.component.wish.data.b r12 = this.k.get(r0);
        StringBuilder r1 = new StringBuilder();
        r1.append("onNext wishItem ");
        r1.append(r12);
        r1.append("  wishContainer ");
        if (this.i == null) goto L36;
        r3 = false;
    L36:
        r1.append(r3);
        m.l("VideoWishPresenter", r1.toString(), new Object[0]);
        VideoWishContainer r2 = this.i;
        if (r2 == null) goto L40;
        r2.lc(r12, this);
        return;
    L40:
        return;
    L22:
        if (r8.d() != r7.b()) goto L26;
    L17:
        r5 = false;
    L26:
        if (r0 >= 0) goto L28;
        r0 = 0;
        goto L30
    L28:
        r0 = r0 + 1;
        goto L30
    }

    @Override // com.yy.hiyo.channel.component.wish.callback.a
    public void onClick() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.J3();
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(this.j);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        VideoWishContainer r0 = this.i;
        if (r0 == null) goto L5;
        r0.gc(this);
    L5:
        com.yy.hiyo.proto.r.o().S(this.m);
    }

    public final void setVisible(boolean r2) {
        VideoWishContainer r0 = this.i;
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

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == false) goto L8;
        YYPlaceHolderView r0 = (YYPlaceHolderView) r4;
        if (r0.f() == true) goto L8;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        VideoWishContainer r5 = new VideoWishContainer(r1);
        this.i = r5;
        Intrinsics.e(r5);
        r0.c(r5);
    L12:
        StringBuilder r6 = new StringBuilder();
        r6.append("setContainer wishContainer ");
        if (this.i != null) goto L15;
        boolean r2 = true;
    L16:
        r6.append(r2);
        m.b("VideoWishPresenter", r6.toString(), new Object[0]);
        qf();
        return;
    L15:
        r2 = false;
    L8:
        if ((r4 instanceof VideoWishContainer) == false) goto L10;
        VideoWishContainer r7 = (VideoWishContainer) r4;
    L11:
        this.i = r7;
        goto L12
    L10:
        r7 = null;
        goto L11
    }

    @Override // com.yy.hiyo.channel.component.wish.callback.a
    public void zd() {
        if (ChannelDefine.n(getChannel().R2().yf().mode) == true) goto L5;
        return;
    L5:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(IRadioModulePresenter.class) == true) goto L7;
        return;
    L7:
        if (isDestroyed() == true) goto L20;
        ((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).Lf();
        StringBuilder r0 = new StringBuilder();
        r0.append("checkUpdatePkMargeTop   ");
        VideoWishContainer r1 = this.i;
        if (r1 != null) goto L11;
        Boolean r2 = null;
    L16:
        r0.append(r2);
        m.l("VideoWishPresenter", r0.toString(), new Object[0]);
        return;
    L11:
        if (r1.getVisibility() != 0) goto L13;
        boolean r3 = true;
    L14:
        r2 = Boolean.valueOf(r3);
        goto L16
    L13:
        r3 = false;
        goto L14
    }
}
