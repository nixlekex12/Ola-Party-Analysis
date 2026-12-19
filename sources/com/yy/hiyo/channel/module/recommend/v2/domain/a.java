package com.yy.hiyo.channel.module.recommend.v2.domain;

import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.module.recommend.v2.data.l;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public a() {
    }

    @NotNull
    public final String a(int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        if (r3 != 1) goto L6;
        String r0 = x0.k(R.string.title_pure_text_channel);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_pure_text_channel)");
        return r0;
    L6:
        if (CommonExtensionsKt.k(r4) == false) goto L16;
        GameInfo r5 = l.a.a(r4);
        if (r5 == null) goto L10;
        String r6 = r5.getGname();
    L11:
        if (r6 != null) goto L14;
        return "";
    L14:
        return r6;
    L10:
        r6 = null;
        goto L11
    L16:
        return "";
    }
}
