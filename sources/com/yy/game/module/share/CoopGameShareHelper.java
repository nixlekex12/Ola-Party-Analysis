package com.yy.game.module.share;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.helper.ShortUrlUtil_CoroutineKt;
import com.yy.hiyo.share.base.g;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class CoopGameShareHelper {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final j d;

    @NotNull
    private final j e;

    @NotNull
    private final com.yy.appbase.cache.a<String, String> f;

    @NotNull
    private final j g;

    @NotNull
    private final a h;

    public static final class a implements g {
        a() {
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NotNull g.a r2) {
            Intrinsics.checkNotNullParameter(r2, "result");
            if (r2.a() != 1) goto L6;
            ToastUtils.j(R.string.tips_share_success);
            return;
        }
    }

    public CoopGameShareHelper(@NotNull final c0 r11) {
        Intrinsics.checkNotNullParameter(r11, "serviceManager");
        this.a = "CoopGameShareHelper";
        if (com.yy.appbase.envsetting.a.j().k() == false) goto L5;
        String r0 = "https://www.olaparty.com";
    L6:
        this.b = r0;
        this.c = r0 + "/a/lianyun-game-landing/index.html?title=%s&desc=%s&image=%s&gameId=%s&inviteUid=%s&" + UriProvider.e();
        LazyThreadSafetyMode r1 = LazyThreadSafetyMode.NONE;
        this.d = k.a(r1, CoopGameShareHelper$thirdShareTitle$2.INSTANCE);
        this.e = k.a(r1, CoopGameShareHelper$nativeShareTitle$2.INSTANCE);
        this.f = new com.yy.appbase.cache.b(0, null, null, null, null, 31, null).a();
        this.g = k.a(r1, new CoopGameShareHelper$shareService$2(r11));
        this.h = new a();
        return;
    L5:
        r0 = "https://test-outer.ihago.net";
        goto L6
    }

    private final String a(String r4) {
        return r4 + '_' + com.yy.appbase.account.b.n();
    }

    private final String b() {
        return (String) this.e.getValue();
    }

    private final com.yy.hiyo.share.base.c c() {
        return (com.yy.hiyo.share.base.c) this.g.getValue();
    }

    private final String e() {
        return (String) this.d.getValue();
    }

    private final void g(String r4, String r5) {
        c().iu(10, ShareData.builder().k(0).g(true).h(e() + '\n' + r4 + '\n' + r5).b());
    }

    private final void h(String r4, String r5) {
        ShareData r6 = ShareData.builder().k(2).g(false).i(e()).h(r4).c(r5).j(2).b();
        c().iu(5, r6);
    }

    private final void i(String r4, String r5, String r6) {
        c().iu(3, ShareData.builder().k(1).g(true).h(e() + '\n' + r4 + '\n' + r6).e(r5).j(2).b());
    }

    private final void j(String r4, String r5, String r6) {
        c().iu(1, ShareData.builder().k(0).g(true).h(e() + '\n' + r4 + '\n' + r6).j(1).b());
    }

    private final void k(String r3, String r4) {
        ShareData r5 = ShareData.builder().k(2).g(false).i(e()).h(r3).c(r4).j(1).b();
        c().iu(6, r5);
    }

    private final void l(String r25, String r26, String r27) {
        HagoShareData.c r0 = HagoShareData.Companion;
        long r3 = com.yy.appbase.account.b.n();
        String r1 = b();
        Intrinsics.checkNotNullExpressionValue(r1, "nativeShareTitle");
        c().IC(13, ShareData.builder().d(new HagoShareData.a(0, "image", r3, r27, r1, "", r25, "hago://game/jumpGame?gameId=" + r27, r26, 1, "", "", null, null, null, null, 0, 0, 258048, null).a()).b(), this.h);
    }

    private final void m(String r5, String r6) {
        c().iu(0, ShareData.builder().k(0).g(true).h(e() + '\n' + r5 + '\n' + r6).b());
    }

    private final void n(String r4, String r5) {
        ShareData r6 = ShareData.builder().k(2).g(false).i(e()).h(r4).c(r5).j(2).b();
        c().IC(7, r6, this.h);
    }

    private final void o(String r4, String r5, String r6) {
        ShareData r7 = ShareData.builder().k(2).g(false).i(e()).h(r4).e(r5).c(r6).j(2).b();
        c().iu(9, r7);
    }

    private final void p(String r4, String r5, String r6) {
        c().iu(2, ShareData.builder().k(1).g(true).h(e() + '\n' + r4 + '\n' + r6).e(r5).j(2).b());
    }

    private final void q(String r3, String r4) {
        ShareData r5 = ShareData.builder().k(2).g(false).i(e()).h(r3).c(r4).j(1).b();
        c().iu(11, r5);
    }

    @Nullable
    public final Object d(@NotNull String r9, @NotNull String r10, @NotNull String r11, @NotNull kotlin.coroutines.c<? super String> r12) {
        if ((r12 instanceof CoopGameShareHelper$getShortUrl$1) == false) goto L7;
        CoopGameShareHelper$getShortUrl$1 r0 = (CoopGameShareHelper$getShortUrl$1) r12;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r13 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        String r14 = (String) r0.L$2;
        String r15 = (String) r0.L$1;
        CoopGameShareHelper r16 = (CoopGameShareHelper) r0.L$0;
        n.b(r13);
        Object r17 = ((Result) r13).m835unboximpl();
    L28:
        if (Result.m832isFailureimpl(r17) == false) goto L30;
        r17 = r14;
    L30:
        String r18 = (String) r17;
        if (r18.equals(r14) == true) goto L33;
        com.yy.appbase.cache.a<String, String> r19 = r16.f;
        String r110 = r16.a(r15);
        Intrinsics.checkNotNullExpressionValue(r18, "shortUrl");
        r19.put(r110, r18);
    L33:
        Intrinsics.checkNotNullExpressionValue(r18, "shortUrl");
        return r18;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r13);
        String r111 = this.f.get(a(r9));
        if (r111 != null) goto L17;
    L20:
        boolean r4 = true;
    L21:
        if (r4 == true) goto L23;
        return r111;
    L23:
        String r112 = p1.p(this.c, new Object[]{e(), r10, r11, r9, kotlin.coroutines.jvm.internal.a.c(com.yy.appbase.account.b.n())});
        Intrinsics.checkNotNullExpressionValue(r112, RemoteMessageConst.Notification.URL);
        r0.L$0 = this;
        r0.L$1 = r9;
        r0.L$2 = r112;
        r0.label = 1;
        r17 = ShortUrlUtil_CoroutineKt.awaitShortUrl(r112, r0);
        if (r17 != r2) goto L26;
        return r2;
    L26:
        r16 = this;
        r15 = r9;
        r14 = r112;
        goto L28
    L17:
        if (r111.length() == 0) goto L20;
        r4 = false;
    L7:
        r0 = new CoopGameShareHelper$getShortUrl$1(this, r12);
        goto L8
    }

    public final void f(@NotNull com.yy.hiyo.share.base.a r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "desc");
        Intrinsics.checkNotNullParameter(r4, "image");
        Intrinsics.checkNotNullParameter(r5, "link");
        Intrinsics.checkNotNullParameter(r6, "gameId");
        switch(r2.b()) {
            case 0: goto L15;
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L12;
            case 4: goto L4;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L4;
            case 9: goto L8;
            case 10: goto L7;
            case 11: goto L6;
            case 12: goto L4;
            case 13: goto L5;
            default: goto L4;
        };
    L4:
        m.d(this.a, "not support share channel: " + r2.b(), new Object[0]);
        return;
    L5:
        l(r3, r4, r6);
        return;
    L6:
        q(r3, r5);
        return;
    L7:
        g(r3, r5);
        return;
    L8:
        o(r3, r4, r5);
        return;
    L9:
        n(r3, r5);
        return;
    L10:
        k(r3, r5);
        return;
    L11:
        h(r3, r5);
        return;
    L12:
        i(r3, r4, r5);
        return;
    L13:
        p(r3, r4, r5);
        return;
    L14:
        j(r3, r4, r5);
        return;
    L15:
        m(r3, r5);
    }
}
