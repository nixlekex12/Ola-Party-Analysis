package com.yy.hiyo.channel.service.request.cinfo;

import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    @Nullable
    public static final GroupChatClassificationData a(int r4, @NotNull List<GroupChatClassificationData> r5) {
        Intrinsics.checkNotNullParameter(r5, "classificationList");
        Iterator<GroupChatClassificationData> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L17;
        GroupChatClassificationData r0 = r6.next();
        if (r0.getId() == r4) goto L7;
        List<GroupChatClassificationData> r1 = r0.getSubClassification();
        boolean r2 = false;
        if (r1 != null) goto L11;
    L13:
        if (r2 == false) goto L4;
        GroupChatClassificationData r3 = a(r4, r1);
        if (r3 == null) goto L4;
        return r3;
    L11:
        if ((!r1.isEmpty()) != true) goto L13;
        r2 = true;
        goto L13
    L7:
        return r0;
    L17:
        return null;
    }
}
