package com.yy.hiyo.bbs.bussiness.tag.square;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.TopicMarkType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 {

    @NotNull
    public static final b1 a = null;

    @Nullable
    private static c1 b;

    static {
        a = new b1();
        b = new c1(TopicMarkType.TOPIC_MARK_TYPE_HOT, true);
    }

    private b1() {
    }

    public void a() {
        com.yy.base.logger.m.l("SquareNearbyTopicTypeDataCache", "clearData", new Object[0]);
        b = null;
    }

    @Nullable
    public final c1 b(@NotNull TopicMarkType r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        c1 r0 = b;
        if (r0 == null) goto L5;
        TopicMarkType r1 = r0.s();
    L6:
        if (r3 == r1) goto L8;
        return null;
    L8:
        return b;
    L5:
        r1 = null;
        goto L6
    }
}
