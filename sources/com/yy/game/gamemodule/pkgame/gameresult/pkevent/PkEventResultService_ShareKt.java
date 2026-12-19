package com.yy.game.gamemodule.pkgame.gameresult.pkevent;

import android.net.Uri;
import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.hiyo.proto.p0;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.api.pkgameactivity.GetUserActivityInfoReq;
import net.ihago.ymicro.api.pkgameactivity.GetUserActivityInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkEventResultService_ShareKt {

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ f b;
        final /* synthetic */ int c;
        final /* synthetic */ ShareData.b d;
        final /* synthetic */ Function0 f;

        public a(String r1, f r2, int r3, ShareData.b r4, Function0 r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
            Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
            Pair[] r1 = new Pair[9];
            r1[0] = kotlin.o.a("title", this.a);
            r1[1] = kotlin.o.a("desc", this.a);
            r1[2] = kotlin.o.a("nick", r0.nick);
            r1[3] = kotlin.o.a("avatar", r0.avatar);
            r1[4] = kotlin.o.a("imgTypeKey", PkEventResultService_ShareKt.c(this.c));
            r1[5] = kotlin.o.a("imgLangKey", SystemUtils.f());
            String r2 = this.b.c().icon;
            String r3 = "";
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            r1[6] = kotlin.o.a("segmentsIcon", r2);
            String r4 = this.b.c().name;
            if (r4 == null) goto L9;
            r3 = r4;
        L9:
            r1[7] = kotlin.o.a("segmentsName", r3);
            r1[8] = kotlin.o.a("tab_id", PkEventResultService_ShareKt.d());
            Map r5 = j0.k(r1);
            ArrayList r6 = new ArrayList(r5.size());
            Iterator r7 = r5.entrySet().iterator();
        L11:
            if (r7.hasNext() == false) goto L13;
            Map.Entry r8 = (Map.Entry) r7.next();
            r6.add(((String) r8.getKey()) + '=' + Uri.encode((String) r8.getValue()));
            goto L11
        L13:
            String r9 = kotlin.collections.r.r0(r6, ContainerUtils.FIELD_DELIMITER, null, null, 0, null, null, 62, null);
            StringBuilder r10 = new StringBuilder();
            if (com.yy.appbase.envsetting.a.j().k() == false) goto L16;
            String r11 = "https://www.ihago.net/a/game-platform-tab/landing.html";
        L17:
            r10.append(r11);
            r10.append('?');
            r10.append(UriProvider.e());
            r10.append('&');
            r10.append(r9);
            String r12 = r10.toString();
            final ShareData.b r13 = this.d;
            final String r14 = this.a;
            final Function0 r15 = this.f;
            PkEventResultService_ShareKt.f(r12, new PkEventResultService_ShareKt$addOuterShareDataASync$1$1(r13, r14, r15));
            return;
        L16:
            r11 = "https://test-outer.ihago.net/a/game-platform-tab/landing.html";
            goto L17
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ ShareData.b a;
        final /* synthetic */ Function1 b;

        public b(ShareData.b r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ShareData r0 = this.a.b();
            Function1 r1 = this.b;
            Intrinsics.checkNotNullExpressionValue(r0, "shareData");
            r1.invoke(r0);
        }
    }

    public static final class c implements com.yy.hiyo.share.base.g {
        private boolean a;
        final /* synthetic */ Ref$IntRef b;
        final /* synthetic */ Ref$ObjectRef<String> c;

        c(Ref$IntRef r1, Ref$ObjectRef<String> r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NotNull com.yy.hiyo.share.base.g.a r9) {
            Intrinsics.checkNotNullParameter(r9, "result");
            if (this.a == false) goto L5;
            return;
        L5:
            if (this.b.element == 13) goto L7;
            return;
        L7:
            if (r9.a() != 4) goto L9;
        L10:
            this.a = true;
            com.yy.game.module.matchgame.service.a r0 = com.yy.game.module.matchgame.service.a.a;
            Pair[] r1 = new Pair[2];
            r1[0] = kotlin.o.a("share_channel", this.c.element);
            if (CommonExtensionsKt.p(Long.valueOf(r9.d())) <= 0) goto L13;
            String r10 = String.valueOf(r9.d());
        L14:
            r1[1] = kotlin.o.a("share_object", r10);
            r0.b("pk_result_page_share_click", j0.k(r1));
            return;
        L13:
            r10 = r9.c();
            goto L14
        L9:
            if (r9.a() == 1) goto L10;
        }
    }

    public static final class d implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ Function1<String, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super String, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(@Nullable String r2, int r3, @Nullable String r4) {
            com.yy.base.logger.m.d("PkEventResultService", "getShortUrl error, code: " + r3 + ", msg: " + r4, new Object[0]);
            this.a.invoke("");
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(@Nullable String r3, @Nullable String r4) {
            com.yy.base.logger.m.l("PkEventResultService", "getShortUrl success, input: " + r3 + ", shortUrl: " + r4, new Object[0]);
            Function1<String, Unit> r5 = this.a;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r5.invoke(r4);
        }
    }

    public static /* synthetic */ String a() {
        return m();
    }

    public static final /* synthetic */ void b(int r0, String r1, f r2, ShareData.b r3, Function0 r4) {
        h(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ String c(int r0) {
        return i(r0);
    }

    public static final /* synthetic */ String d() {
        return j();
    }

    public static final /* synthetic */ void e(com.yy.game.gamemodule.pkgame.gameresult.l r0, int r1, String r2, ShareData.b r3, Function1 r4, String r5) {
        k(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void f(String r0, Function1 r1) {
        n(r0, r1);
    }

    private static final void g(com.yy.game.gamemodule.pkgame.gameresult.l r28, String r29, ShareData.b r30) {
        GameInfo r0 = r28.xa().getGameInfo();
        String r1 = r0.getImIconUrl();
        if (r1.length() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        r1 = r28.xa().getGameInfo().getIconUrl();
    L8:
        String r15 = r1;
        Iterator<T> r3 = ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M().getTabs().iterator();
    L10:
        if (r3.hasNext() == false) goto L14;
        Object r4 = r3.next();
        if (((com.yy.hiyo.gamelist.base.service.e) r4).f() == false) goto L10;
    L15:
        com.yy.hiyo.gamelist.base.service.e r5 = (com.yy.hiyo.gamelist.base.service.e) r4;
        if (r5 == null) goto L19;
        String r6 = r5.d();
        if (r6 == null) goto L19;
    L20:
        com.yy.base.logger.m.l("PkEventResultService", "share native, tabId: " + r6, new Object[0]);
        String r7 = Uri.encode("from=naive&invite_uid=" + com.yy.appbase.account.b.n());
        HagoShareData.c r8 = HagoShareData.Companion;
        long r9 = com.yy.appbase.account.b.n();
        String r10 = r0.gid;
        Intrinsics.checkNotNullExpressionValue(r10, "gameInfo.gid");
        Intrinsics.checkNotNullExpressionValue(r15, "imageUrl");
        r30.j(1).d(new HagoShareData.a(0, "image", r9, r10, r29, r29, r29, "hago://game/tab?tab_id=" + r6 + "&h5_param=" + r7, r15, 1, "", "", null, null, null, null, 0, 0, 258048, null).a());
        return;
    L19:
        r6 = "";
        goto L20
    L14:
        r4 = null;
        goto L15
    L5:
        r2 = false;
        goto L6
    }

    private static final void h(int r8, String r9, f r10, ShareData.b r11, Function0<Unit> r12) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(r9, r10, r8, r11, r12), 0, r0.a());
    }

    private static final String i(int r2) {
        if (r2 != 1) goto L5;
        return "line";
    L5:
        if (r2 != 2) goto L11;
        return "wa";
    L11:
        return "fb";
    }

    private static final String j() {
        StringBuilder r0 = new StringBuilder();
        r0.append("");
        p0.a r1 = p0.a;
        Object r2 = net.ihago.ymicro.api.pkgameactivity.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        GetUserActivityInfoRes r3 = (GetUserActivityInfoRes) ((net.ihago.ymicro.api.pkgameactivity.a) ((com.yy.hiyo.proto.l) r2)).d(new GetUserActivityInfoReq()).e().getRes();
        if (r3 == null) goto L5;
        Long r4 = r3.pkgame_tab_id;
    L6:
        if (r4 != null) goto L8;
        long r5 = 0;
    L9:
        r0.append(r5);
        return r0.toString();
    L8:
        r5 = r4.longValue();
        goto L9
    L5:
        r4 = null;
        goto L6
    }

    private static final void k(com.yy.game.gamemodule.pkgame.gameresult.l r6, int r7, String r8, ShareData.b r9, Function1<? super ShareData, Unit> r10, String r11) {
        if (r7 == 1) goto L12;
        if (r7 != 2) goto L6;
        ShareData.b r12 = r9.j(2).h(r8);
    L13:
        r12.g(true);
    L14:
        u.X(new b(r9, r10), 0);
        if (r7 == 13) goto L18;
        com.yy.game.module.matchgame.service.a.a.b("pk_result_page_share_click", j0.k(new Pair[]{kotlin.o.a("share_channel", r11), kotlin.o.a("share_object", "")}));
        return;
    L18:
        return;
    L6:
        if (r7 == 5) goto L10;
        if (r7 == 13) goto L9;
        r12 = r9.j(2);
        goto L13
    L9:
        g(r6, r8, r9);
        goto L14
    L10:
        r9.j(2).k(2);
        goto L14
    L12:
        r12 = r9.j(1).k(0).e(r6.xa().getGameInfo().getIconUrl());
        goto L13
    }

    public static final void l(@NotNull PkEventResultService r15, @NotNull final com.yy.game.gamemodule.pkgame.gameresult.l r16, @NotNull final f r17, final boolean r18, final boolean r19, final int r20, @NotNull final String r21, final int r22) {
        Intrinsics.checkNotNullParameter(r15, "<this>");
        Intrinsics.checkNotNullParameter(r16, "uiCallbacks");
        Intrinsics.checkNotNullParameter(r17, "result");
        Intrinsics.checkNotNullParameter(r21, "level");
        com.yy.base.logger.m.l("PkEventResultService", "share", new Object[0]);
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = "";
        final Ref$IntRef r11 = new Ref$IntRef();
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).fH(new t(), new PkEventResultService_ShareKt$shareInternal$2(r11, r0, r19, r21, r18, r20, r22, r17, r16), new c(r11, r0));
        com.yy.game.module.matchgame.service.a.c(com.yy.game.module.matchgame.service.a.a, "pk_result_page_share_show", null, 2, null);
    }

    private static final String m() {
        return "pk_event_result";
    }

    private static final void n(String r1, Function1<? super String, Unit> r2) {
        ShortUrlUtil.getShortUrl(r1, new d(r2));
    }
}
