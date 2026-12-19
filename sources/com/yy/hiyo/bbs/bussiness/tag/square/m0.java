package com.yy.hiyo.bbs.bussiness.tag.square;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.TopicMarkType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 {

    @NotNull
    public static final m0 a = null;

    @Nullable
    private static com.yy.hiyo.bbs.me.l b;

    static {
        a = new m0();
        b = new com.yy.hiyo.bbs.me.l(TopicMarkType.TOPIC_MARK_TYPE_HOT, true);
    }

    private m0() {
    }

    @Nullable
    public final com.yy.hiyo.bbs.me.l a(@NotNull TopicMarkType r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        com.yy.hiyo.bbs.me.l r0 = b;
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
