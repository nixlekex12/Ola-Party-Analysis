package com.yy.hiyo.bbs.bussiness.discovery.bean;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    private final GameInfo a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    public d(@NotNull GameInfo r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "game");
        Intrinsics.checkNotNullParameter(r3, "desc");
        Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final GameInfo b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.c;
    }
}
