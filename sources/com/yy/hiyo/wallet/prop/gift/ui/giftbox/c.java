package com.yy.hiyo.wallet.prop.gift.ui.giftbox;

import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.dres.ResDownloadUtils;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.f;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.prop.gift.ui.bigeffect.l;
import com.yy.hiyo.wallet.prop.gift.ui.bigeffect.o;
import com.yy.hiyo.wallet.prop.gift.ui.bigeffect.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.j;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends com.yy.hiyo.wallet.prop.gift.ui.bigeffect.d {

    @NotNull
    public static final a q = null;

    @NotNull
    private final ViewGroup k;

    @NotNull
    private final com.yy.hiyo.wallet.base.revenue.gift.event.d l;

    @NotNull
    private final com.yy.hiyo.wallet.base.revenue.gift.event.a m;

    @NotNull
    private final GiftHandlerParam n;

    @NotNull
    private final d o;

    @Nullable
    private ResDownloadUtils p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ Set<String> a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.base.callback.a<Boolean> c;

        b(Set<String> r1, String r2, com.yy.base.callback.a<Boolean> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @NotNull String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.l("GiftBoxPresenter", "fetchFile onFail  errCode " + r2 + " msg " + r3, new Object[0]);
            this.a.remove(this.b);
            if (this.a.isEmpty() == false) goto L6;
            this.c.onResponse(Boolean.FALSE);
            return;
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.l("GiftBoxPresenter", "fetchFile onSuccess " + r2, new Object[0]);
            this.a.remove(this.b);
            if (this.a.isEmpty() == false) goto L6;
            this.c.onResponse(Boolean.TRUE);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.giftbox.c$c, reason: collision with other inner class name */
    public static final class C2531c implements e<List<? extends GiftItemInfo>> {
        final /* synthetic */ c a;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.bean.d b;
        final /* synthetic */ e<GiftItemInfo> c;

        C2531c(c r1, com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, e<GiftItemInfo> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable List<? extends GiftItemInfo> r3) {
            GiftItemInfo r4 = c.R(this.a, r3);
            com.yy.hiyo.wallet.base.revenue.gift.bean.d r0 = this.b;
            if (r4 == null) goto L5;
            int r1 = r4.getPropsId();
        L6:
            r0.D(r1);
            this.a.T().a(this.b);
            e<GiftItemInfo> r2 = this.c;
            if (r2 == null) goto L10;
            r2.b(r4);
            return;
        L10:
            return;
        L5:
            r1 = 0;
            goto L6
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            e<GiftItemInfo> r0 = this.c;
            if (r0 == null) goto L6;
            r0.onFailed(r2, r3);
            return;
        }
    }

    static {
        q = new a(null);
    }

    public c(@NotNull ViewGroup r2, @NotNull com.yy.hiyo.wallet.base.revenue.gift.event.d r3, @NotNull com.yy.hiyo.wallet.base.revenue.gift.event.a r4, @NotNull GiftHandlerParam r5, @NotNull d r6) {
        Intrinsics.checkNotNullParameter(r2, "layer");
        Intrinsics.checkNotNullParameter(r3, "mGiftBehavior");
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "handlerParam");
        Intrinsics.checkNotNullParameter(r6, "giftBoxCallback");
        super(r2, r3, r4);
        this.k = r2;
        this.l = r3;
        this.m = r4;
        this.n = r5;
        this.o = r6;
    }

    public static /* synthetic */ void P(com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r0, String r1, c r2, com.yy.base.callback.a r3, Boolean r4) {
        W(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void Q(c r0, com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r1, com.yy.base.callback.a r2, Boolean r3) {
        X(r0, r1, r2, r3);
    }

    public static final /* synthetic */ GiftItemInfo R(c r0, List r1) {
        return r0.V(r1);
    }

    private final void S(com.yy.base.callback.a<Boolean> r5, String... r6) {
        Set r0 = j.m0(r6);
        Iterator r7 = j.m0(r6).iterator();
    L4:
        if (r7.hasNext() == false) goto L12;
        String r1 = (String) r7.next();
        if (r1.length() != 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == true) goto L10;
        U().v(r1, new b(r0, r1, r5));
        goto L4
    L10:
        r0.remove(r1);
        goto L4
    L8:
        r2 = false;
        goto L9
    }

    private final ResDownloadUtils U() {
        if (this.p != null) goto L5;
        String r0 = ResPersistUtils.h(ResPersistUtils.Dir.GIFT_VIDEO);
        ResDownloadUtils.a r1 = ResDownloadUtils.d;
        Intrinsics.checkNotNullExpressionValue(r0, "path");
        this.p = r1.a(r0);
    L5:
        ResDownloadUtils r2 = this.p;
        Intrinsics.e(r2);
        return r2;
    }

    private final GiftItemInfo V(List<? extends GiftItemInfo> r8) {
        boolean r0 = false;
        if (r8 == null) goto L24;
        Iterator<T> r3 = r8.iterator();
    L6:
        if (r3.hasNext() == false) goto L22;
        Object r4 = r3.next();
        GiftItemInfo r5 = (GiftItemInfo) r4;
        if (r5 == null) goto L10;
        String r6 = r5.getVideo();
    L12:
        if (CommonExtensionsKt.k(r6) == false) goto L19;
        if (r5 == null) goto L15;
        String r7 = r5.getVideoReplaceSvga();
    L17:
        if (CommonExtensionsKt.k(r7) == false) goto L19;
        boolean r9 = true;
    L20:
        if (r9 == false) goto L6;
    L23:
        GiftItemInfo r10 = (GiftItemInfo) r4;
    L25:
        if (r10 != null) goto L29;
        if (r8 == null) goto L28;
        r10 = (GiftItemInfo) r.j0(r8);
        goto L29
    L28:
        r10 = null;
    L29:
        if (r10 == null) goto L31;
        String r11 = r10.getVideo();
    L32:
        if (r11 != null) goto L34;
    L35:
        r0 = true;
    L36:
        if (r0 == false) goto L38;
        return null;
    L38:
        return r10;
    L34:
        if (r11.length() != 0) goto L36;
    L31:
        r11 = null;
        goto L32
    L15:
        r7 = null;
    L19:
        r9 = false;
        goto L20
    L10:
        r6 = null;
        goto L12
    L22:
        r4 = null;
        goto L23
    L24:
        r10 = null;
        goto L25
    }

    private static final void W(final com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r18, String r19, final c r20, final com.yy.base.callback.a r21, Boolean r22) {
        Intrinsics.checkNotNullParameter(r19, "$url");
        Intrinsics.checkNotNullParameter(r20, "this$0");
        m.l("GiftBoxPresenter", "play onSuccess " + r22, new Object[0]);
        super.J(new o(((o) r18).w, "", -1, null, 0, "", new l(r19, "full", "", new GiftItemInfo.ReplaceConfig()), null, TJ.FLAG_FORCESSE3, null), new com.yy.hiyo.wallet.prop.gift.ui.giftbox.b(r20, r18, r21));
    }

    private static final void X(c r0, com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r1, com.yy.base.callback.a r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        super.J(r1, r2);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.d
    @NotNull
    public com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a C(@Nullable com.yy.hiyo.wallet.base.revenue.gift.bean.d r12, @Nullable String r13, @Nullable l r14, @Nullable p r15, int r16, @Nullable f r17) {
        if (r17 == null) goto L5;
        long r0 = r17.b();
    L6:
        long r5 = r0;
        GiftItemInfo.GiftBoxInfo r1 = null;
        if (r17 == null) goto L9;
        String r2 = r17.a();
    L10:
        if (r2 != null) goto L12;
        r2 = "";
    L12:
        String r7 = r2;
        if (r12 == null) goto L18;
        GiftItemInfo r3 = r12.g();
        if (r3 == null) goto L18;
        r1 = r3.getGiftBoxInfo();
    L18:
        return new o(r12, r13, r16, r15, r5, r7, r14, r1);
    L9:
        r2 = null;
        goto L10
    L5:
        r0 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.d
    public void D(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r6, @Nullable e<GiftItemInfo> r7) {
        Intrinsics.checkNotNullParameter(r6, "result");
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r0 = r6.e();
        boolean r1 = false;
        if (r0 == null) goto L9;
        List<com.yy.hiyo.wallet.base.revenue.prop.bean.a> r2 = r0.n;
        if (r2 == null) goto L9;
        if (r2.isEmpty() == true) goto L9;
        r1 = true;
    L9:
        if (r1 == false) goto L15;
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r3 = r6.e();
        Intrinsics.e(r3);
        List<com.yy.hiyo.wallet.base.revenue.prop.bean.a> r4 = r3.n;
        Intrinsics.checkNotNullExpressionValue(r4, "result.expand!!.mBoxPropInfoList");
        ArrayList r5 = new ArrayList(r.w(r4, 10));
        Iterator<T> r8 = r4.iterator();
    L12:
        if (r8.hasNext() == false) goto L14;
        r5.add(Integer.valueOf(((com.yy.hiyo.wallet.base.revenue.prop.bean.a) r8.next()).a));
        goto L12
    L14:
        ((k) ServiceManagerProxy.getService(k.class)).Hz(this.n.getChannelId(), r5, this.n.getCurrencyType(), new C2531c(this, r6, r7));
        return;
    L15:
        super.D(r6, r7);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.d
    public void J(@Nullable final com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r7, @Nullable final com.yy.base.callback.a<Boolean> r8) {
        if ((r7 instanceof o) == true) goto L5;
    L29:
        super.J(r7, r8);
        return;
    L5:
        if (AlphaVideoPlayer.i.a() == false) goto L29;
        o r0 = (o) r7;
        if (r0.t.d().length() != 0) goto L9;
        boolean r1 = true;
    L10:
        final String r4 = null;
        String r5 = "";
        if (r1 == false) goto L17;
        GiftItemInfo.GiftBoxInfo r2 = r0.b();
        if (r2 == null) goto L15;
        r4 = r2.getNormalMp4();
    L15:
        if (r4 == null) goto L21;
    L22:
        com.yy.base.callback.a<Boolean> r3 = new com.yy.hiyo.wallet.prop.gift.ui.giftbox.a(r7, r4, this, r8);
        String[] r9 = new String[2];
        r9[0] = r4;
        l r10 = r0.t;
        if (r10 == null) goto L28;
        String r11 = r10.b();
        if (r11 == null) goto L28;
        r5 = r11;
    L28:
        r9[1] = r5;
        S(r3, r9);
        return;
    L21:
        r4 = "";
        goto L22
    L17:
        GiftItemInfo.GiftBoxInfo r6 = r0.b();
        if (r6 == null) goto L20;
        r4 = r6.getSpecialMp4();
    L20:
        if (r4 != null) goto L22;
    L9:
        r1 = false;
        goto L10
    }

    @NotNull
    public final d T() {
        return this.o;
    }
}
