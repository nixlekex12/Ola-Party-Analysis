package com.yy.hiyo.game.framework.loader;

import androidx.lifecycle.t;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.GameDownloadPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class g extends BaseGameLoader {

    @NotNull
    private final BaseGameLoader.b l;

    public g(@Nullable com.yy.framework.core.m r2, @NotNull BaseGameLoader.b r3) {
        Intrinsics.checkNotNullParameter(r3, "iGameloaderCallback");
        super(r2);
        this.l = r3;
    }

    public static /* synthetic */ void VO(g r0, Integer r1) {
        XO(r0, r1);
    }

    private final void WO() {
        GameDownloadPresenter r0 = FO();
        if (r0 == null) goto L8;
        t<Integer> r1 = r0.l();
        if (r1 == null) goto L9;
        r1.j(this, new f(this));
        return;
    L9:
        return;
    }

    private static final void XO(g r3, Integer r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L17;
        if (r4.intValue() != 2) goto L17;
        GameInfo r5 = r3.GO();
        if (r5 == null) goto L10;
        r3.YO(r5);
    L10:
        Integer r6 = r3.LO().f();
        if (r6 != null) goto L14;
    L15:
        t<Integer> r7 = r3.LO();
        int r8 = 1;
    L22:
        r7.n(r8);
        return;
    L14:
        if (r6.intValue() != 1) goto L15;
        return;
    L17:
        if (r4 != null) goto L20;
        return;
    L20:
        if (r4.intValue() != 3) goto L25;
        BaseGameLoader.OO(r3, 1001, 0, 2, null);
        r7 = r3.LO();
        r8 = -1;
        goto L22
    }

    private final void YO(GameInfo r3) {
        String r4 = com.yy.hiyo.game.framework.download.j.h(r3);
        if (d1.g("key_game_local_dev", false) == false) goto L7;
        String r0 = d1.o("key_game_local_dev_path");
        if (p1.G(r0) == false) goto L7;
        r4 = r0;
    L7:
        Intrinsics.checkNotNullExpressionValue(r4, "path");
        QO(r4);
        TO(zO(yO()));
    }

    @NotNull
    public i Ao() {
        return new i();
    }

    @Override // com.yy.hiyo.game.framework.loader.BaseGameLoader
    public void MO(@Nullable String r2, @Nullable String r3, @NotNull GameInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "gameInfo");
        super.MO(r2, r3, r4);
        com.yy.hiyo.game.framework.core.base.b r5 = this.l.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r5.e(r2);
        WO();
        if (LO().f() != null) goto L8;
        LO().q(0);
    L8:
        YO(r4);
    }

    @Nullable
    public String co(long r1) {
        return "";
    }

    public boolean vC() {
        return false;
    }
}
