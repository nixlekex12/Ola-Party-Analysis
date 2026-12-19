package com.yy.hiyo.channel.base.service;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class RecommendChannel {

    @Nullable
    private String channelId;

    @Nullable
    private Long uid;

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendChannel() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public RecommendChannel(@Nullable String r1, @Nullable Long r2) {
        this.channelId = r1;
        this.uid = r2;
    }

    public /* synthetic */ RecommendChannel(String r1, Long r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = "";
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = 0L;
    L8:
        this(r1, r2);
    }

    @Nullable
    public final String getChannelId() {
        return this.channelId;
    }

    @Nullable
    public final Long getUid() {
        return this.uid;
    }

    public final void setChannelId(@Nullable String r1) {
        this.channelId = r1;
    }

    public final void setUid(@Nullable Long r1) {
        this.uid = r1;
    }
}
