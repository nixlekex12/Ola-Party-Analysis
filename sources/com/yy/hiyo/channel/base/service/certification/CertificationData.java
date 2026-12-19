package com.yy.hiyo.channel.base.service.certification;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class CertificationData extends e {
    private boolean isCached;

    @NotNull
    private final List<CertificationItem> list;

    public CertificationData(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        this.list = new ArrayList();
    }

    @NotNull
    public final List<CertificationItem> getList() {
        return this.list;
    }

    public final boolean isCached() {
        return this.isCached;
    }

    public final void setCached(boolean r1) {
        this.isCached = r1;
    }
}
