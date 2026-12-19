package com.yy.appbase.roomfloat;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.floatingmsg.ReplaceElement;
import net.ihago.money.api.giftpanel.ElementType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class b {
    @NotNull
    public static final a.c a(@NotNull ReplaceElement r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Integer r0 = r5.type;
        int r1 = ElementType.Text.getValue();
        if (r0 != null) goto L6;
    L8:
        int r2 = ElementType.Img.getValue();
        if (r0 != null) goto L12;
    L14:
        int r3 = -1;
    L15:
        String r4 = r5.key;
        Intrinsics.checkNotNullExpressionValue(r4, "key");
        String r6 = r5.value;
        Intrinsics.checkNotNullExpressionValue(r6, "value");
        String r7 = r5.color;
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.Notification.COLOR);
        return new a.c(r3, r4, r6, r7);
    L12:
        if (r0.intValue() != r2) goto L14;
        r3 = 1;
        goto L15
    L6:
        if (r0.intValue() != r1) goto L8;
        r3 = 0;
        goto L15
    }

    @NotNull
    public static final List<a.c> b(@NotNull List<ReplaceElement> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        ArrayList r0 = new ArrayList();
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0.add(a((ReplaceElement) r3.next()));
        goto L4
    L6:
        return r0;
    }
}
