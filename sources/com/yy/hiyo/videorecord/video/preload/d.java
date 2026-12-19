package com.yy.hiyo.videorecord.video.preload;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.videorecord.w;
import com.yy.transvod.player.DataSource;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    @NotNull
    private String a;

    @NotNull
    private final w b;

    @NotNull
    private final DataSource c;

    @NotNull
    private final List<c> d;

    public d(@NotNull String r2, @NotNull w r3, @NotNull DataSource r4, @NotNull List<c> r5) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "videoInfo");
        Intrinsics.checkNotNullParameter(r4, "dataSource");
        Intrinsics.checkNotNullParameter(r5, "loadLevelS");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ d(String r2, w r3, DataSource r4, List r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 8) == 0) goto L5;
        r5 = r.p(new c[]{new c(10), new c(20), new c(100)});
    L5:
        this(r2, r3, r4, r5);
    }

    @NotNull
    public final DataSource a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }
}
