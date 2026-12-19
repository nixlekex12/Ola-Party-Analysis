package com.yy.game.module.share;

import android.content.Context;
import com.yy.appbase.service.c0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.g;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.h0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class CoopGameShareController extends k {

    @NotNull
    private final String a;

    @NotNull
    private final g0 b;

    @NotNull
    private final CoopGameShareDataProvider c;

    @NotNull
    private final CoopGameShareHelper d;

    @NotNull
    private final CoopGameShareAdHelper f;

    public CoopGameShareController(@NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        super(r3);
        this.a = "CoopGameShareController";
        this.b = h0.b();
        c0 r0 = getServiceManager();
        Intrinsics.checkNotNullExpressionValue(r0, "serviceManager");
        this.c = new CoopGameShareDataProvider(r0);
        c0 r1 = getServiceManager();
        Intrinsics.checkNotNullExpressionValue(r1, "serviceManager");
        this.d = new CoopGameShareHelper(r1);
        c0 r2 = getServiceManager();
        Intrinsics.checkNotNullExpressionValue(r2, "serviceManager");
        this.f = new CoopGameShareAdHelper(r2);
    }

    public static final /* synthetic */ CoopGameShareAdHelper tO(CoopGameShareController r0) {
        return r0.f;
    }

    public static final /* synthetic */ CoopGameShareDataProvider uO(CoopGameShareController r0) {
        return r0.c;
    }

    public static final /* synthetic */ Context vO(CoopGameShareController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ h wO(CoopGameShareController r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ CoopGameShareHelper xO(CoopGameShareController r0) {
        return r0.d;
    }

    public static final /* synthetic */ String yO(CoopGameShareController r0) {
        return r0.a;
    }

    public final void zO(@NotNull String r10) {
        Intrinsics.checkNotNullParameter(r10, "reqJson");
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L5
        Object r11 = Result.m826constructorimpl(com.yy.base.utils.json.a.f(r10).optString("gameId", ""));     // Catch: Throwable -> L5
    L8:
        if (Result.m832isFailureimpl(r11) == false) goto L10;
        r11 = null;
    L10:
        String r2 = (String) r11;
        if (r2 != null) goto L13;
    L16:
        boolean r1 = true;
    L17:
        if (r1 == false) goto L20;
        com.yy.base.logger.m.d(this.a, "gameId is invalid", new Object[0]);
        return;
    L20:
        GameInfo r3 = this.c.e(r2);
        if (r3 != null) goto L24;
        com.yy.base.logger.m.d(this.a, "gameInfo is null", new Object[0]);
        return;
    L24:
        List<com.yy.hiyo.share.base.a> r4 = this.c.b();
        if (r4.isEmpty() == false) goto L28;
        com.yy.base.logger.m.d(this.a, "channels is empty", new Object[0]);
        return;
    L28:
        g.d(this.b, null, null, new CoopGameShareController$openShareDialog$1(this, r2, r3, r4, null), 3, null);
        return;
    L13:
        if (r2.length() == 0) goto L16;
        r1 = false;
    L5:
        th = move-exception;
        Result.a r5 = Result.Companion;
        r11 = Result.m826constructorimpl(n.a(th));
        goto L8
    }
}
