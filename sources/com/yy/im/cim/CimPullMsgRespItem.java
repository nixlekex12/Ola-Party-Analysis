package com.yy.im.cim;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class CimPullMsgRespItem {
    private final boolean hasMore;

    @NotNull
    private final List<BaseImMsg> msgs;

    @Nullable
    private final CIMProxy.n nextAnchor;

    public CimPullMsgRespItem(boolean r2, @Nullable CIMProxy.n r3, @NotNull List<BaseImMsg> r4) {
        Intrinsics.checkNotNullParameter(r4, "msgs");
        this.hasMore = r2;
        this.nextAnchor = r3;
        this.msgs = r4;
    }

    public /* synthetic */ CimPullMsgRespItem(boolean r1, CIMProxy.n r2, List r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = new ArrayList();
    L5:
        this(r1, r2, r3);
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @NotNull
    public final List<BaseImMsg> getMsgs() {
        return this.msgs;
    }

    @Nullable
    public final CIMProxy.n getNextAnchor() {
        return this.nextAnchor;
    }
}
