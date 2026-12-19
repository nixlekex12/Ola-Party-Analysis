package com.yy.game.module.share;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.service.c0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.proto.i0;
import com.yy.hiyo.proto.j0;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.n;
import kotlin.o;
import net.ihago.game.api.lianyunshare.GetConfigReq;
import net.ihago.game.api.lianyunshare.GetConfigRes;
import net.ihago.game.api.lianyunshare.ShareConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CoopGameShareDataProvider {

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @NotNull
    private final com.yy.appbase.cache.a<String, Pair<String, String>> d;

    public CoopGameShareDataProvider(@NotNull final c0 r9) {
        Intrinsics.checkNotNullParameter(r9, "serviceManager");
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.NONE;
        this.a = k.a(r0, new CoopGameShareDataProvider$gameInfoService$2(r9));
        this.b = k.a(r0, CoopGameShareDataProvider$shareRpcService$2.INSTANCE);
        this.c = k.a(r0, new CoopGameShareDataProvider$shareService$2(r9));
        this.d = new com.yy.appbase.cache.b(0, null, null, null, null, 31, null).a();
    }

    public static /* synthetic */ String a() {
        return c();
    }

    private static final String c() {
        return "coop_game_share_page";
    }

    private final i f() {
        return (i) this.a.getValue();
    }

    private final net.ihago.game.api.lianyunshare.a g() {
        return (net.ihago.game.api.lianyunshare.a) this.b.getValue();
    }

    private final com.yy.hiyo.share.base.c h() {
        return (com.yy.hiyo.share.base.c) this.c.getValue();
    }

    @NotNull
    public final List<com.yy.hiyo.share.base.a> b() {
        List<com.yy.hiyo.share.base.a> r0 = h().r0(new a());
        Intrinsics.checkNotNullExpressionValue(r0, "shareService.getChannels…ME_COOP_GAME_SHARE_PAGE }");
        return r0;
    }

    @Nullable
    public final Object d(@NotNull String r7, @NotNull kotlin.coroutines.c<? super Pair<String, String>> r8) {
        if ((r8 instanceof CoopGameShareDataProvider$getGameConfig$1) == false) goto L7;
        CoopGameShareDataProvider$getGameConfig$1 r0 = (CoopGameShareDataProvider$getGameConfig$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        boolean r4 = true;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        r7 = (String) r0.L$1;
        CoopGameShareDataProvider r5 = (CoopGameShareDataProvider) r0.L$0;
        n.b(r9);
    L21:
        GetConfigRes r10 = (GetConfigRes) ((i0) r9).getRes();
        if (r10 == null) goto L26;
        ShareConfig r6 = r10.config;
        if (r6 == null) goto L26;
        String r11 = r6.pic;
    L27:
        String r12 = "";
        if (r11 != null) goto L30;
        r11 = "";
    L30:
        if (r10 == null) goto L34;
        ShareConfig r13 = r10.config;
        if (r13 == null) goto L34;
        String r14 = r13.text;
    L35:
        if (r14 == null) goto L39;
        r12 = r14;
    L39:
        if (r11.length() <= 0) goto L41;
        boolean r15 = true;
    L42:
        if (r15 == true) goto L44;
    L50:
        return null;
    L44:
        if (r12.length() > 0) goto L47;
        r4 = false;
    L47:
        if (r4 == false) goto L50;
        Pair<String, String> r16 = o.a(r11, r12);
        r5.d.put(r7, r16);
        return r16;
    L41:
        r15 = false;
    L34:
        r14 = null;
    L26:
        r11 = null;
        goto L27
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r9);
        Pair<String, String> r17 = this.d.get(r7);
        if (r17 == null) goto L17;
        return r17;
    L17:
        GetConfigReq r18 = new GetConfigReq.Builder().game_id(r7).build();
        net.ihago.game.api.lianyunshare.a r19 = g();
        Intrinsics.checkNotNullExpressionValue(r18, HiAnalyticsConstant.Direction.REQUEST);
        j0<GetConfigReq, GetConfigRes> r20 = r19.a(r18);
        r0.L$0 = this;
        r0.L$1 = r7;
        r0.label = 1;
        r9 = r20.c(r0);
        if (r9 != r2) goto L20;
        return r2;
    L20:
        r5 = this;
    L7:
        r0 = new CoopGameShareDataProvider$getGameConfig$1(this, r8);
        goto L8
    }

    @Nullable
    public final GameInfo e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        return f().getGameInfoByGid(r2);
    }
}
