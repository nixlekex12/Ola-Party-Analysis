package com.yy.hiyo.bbs.bussiness.tag.square;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.TopicMarkType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m1 {

    @NotNull
    public static final m1 a = null;

    @Nullable
    private static n1 b;

    static {
        a = new m1();
        b = new n1(TopicMarkType.TOPIC_MARK_TYPE_HOT, true);
    }

    private m1() {
    }

    public void a() {
        com.yy.base.logger.m.l("TopicTypeDataCache", "clearData", new Object[0]);
        b = null;
    }

    @Nullable
    public final n1 b(@NotNull TopicMarkType r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        n1 r0 = b;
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

    public void c() {
        com.yy.base.logger.m.l("TopicTypeDataCache", "preloadData", new Object[0]);
        n1 r1 = b;
        if (r1 == null) goto L6;
        n1.w(r1, false, 1, null);
        return;
    }
}
