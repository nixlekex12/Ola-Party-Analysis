package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class TicketContent {

    @NotNull
    private final String cid;
    private final long share_uid;
    private final long time;

    public TicketContent() {
        this(null, 0, 0, 7, null);
    }

    public TicketContent(@NotNull String r2, long r3, long r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.cid = r2;
        this.share_uid = r3;
        this.time = r5;
    }

    public /* synthetic */ TicketContent(String r5, long r6, long r8, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L6;
        r5 = "";
    L6:
        if ((r10 & 2) == 0) goto L8;
        long r2 = 0;
    L10:
        if ((r10 & 4) == 0) goto L12;
        long r12 = 0;
    L13:
        this(r5, r2, r12);
        return;
    L12:
        r12 = r8;
        goto L13
    L8:
        r2 = r6;
        goto L10
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    public final long getShare_uid() {
        return this.share_uid;
    }

    public final long getTime() {
        return this.time;
    }
}
