package com.duowan.hiyo.dress.innner;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final enum DressMonitor extends Enum<DressMonitor> {
    private static final /* synthetic */ DressMonitor[] $VALUES = null;
    public static final DressMonitor INSTANCE = null;

    private static final /* synthetic */ DressMonitor[] $values() {
        return new DressMonitor[]{INSTANCE};
    }

    static {
        INSTANCE = new DressMonitor("INSTANCE", 0);
        $VALUES = $values();
    }

    private DressMonitor(String r1, int r2) {
        super(r1, r2);
    }

    public static DressMonitor valueOf(String r1) {
        return (DressMonitor) Enum.valueOf(DressMonitor.class, r1);
    }

    public static DressMonitor[] values() {
        return (DressMonitor[]) $VALUES.clone();
    }

    public final void dressResourceDownloadFail(int r4, @NotNull String r5, @NotNull String r6, long r7, long r9) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        i.J("dress/resourceDownload", r7, String.valueOf(r4), j0.k(new Pair[]{o.a("resource_url", r5), o.a(RemoteMessageConst.MessageBody.MSG, r6), o.a("totalSize", String.valueOf(r9))}));
    }

    public final void dressResourceDownloadSuccess(int r3, @NotNull String r4, long r5, long r7) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        i.J("dress/resourceDownload", r5, String.valueOf(r3), j0.k(new Pair[]{o.a("resource_url", r4), o.a("totalSize", String.valueOf(r7))}));
    }

    public final void dressResourceFail(int r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        i.J("dress/resourceFail", 0, String.valueOf(r4), j0.k(new Pair[]{o.a("resource_url", r5), o.a(RemoteMessageConst.MessageBody.MSG, r6)}));
    }
}
