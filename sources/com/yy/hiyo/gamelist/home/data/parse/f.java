package com.yy.hiyo.gamelist.home.data.parse;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.GameItemDynamic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class f {
    private static final void a(e r4, AGameItemData r5, com.yy.hiyo.gamelist.home.data.t r6) {
        r5.squareCover = r6.m();
        r5.rectangleCover = r6.l();
        r5.bgColor = com.yy.base.utils.i.b(r6.d());
        r5.title = r6.j();
        r5.desc = r6.e();
        r5.itemId = r6.f();
        r5.keyNoteDesc = r6.i();
        r5.player = r6.k();
        r5.setBiggerBgUrl(r6.c());
        if ((!r6.n().isEmpty()) == false) goto L17;
        HashMap r7 = new HashMap();
        Map<String, String> r8 = r6.n();
        Iterator<String> r0 = r8.keySet().iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        String r1 = r0.next();
        String r2 = r8.get(r1);
        if (com.yy.base.utils.r.e(r2) == true) goto L6;
        Intrinsics.e(r2);
        r7.put(r1, new com.yy.hiyo.gamelist.home.tag.m(r1, r2));
        goto L6
    L10:
        r5.tag = r7;
        return;
    }

    public static final void b(@NotNull e r2, @NotNull AGameItemData r3, @Nullable com.yy.hiyo.gamelist.home.data.t r4, @Nullable GameItemDynamic r5) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if (r4 != null) goto L5;
        return;
    L5:
        a(r2, r3, r4);
        if (r5 == null) goto L9;
        r3.player = (int) r5.NPCount.longValue();
        r3.gameSvgaUrl = r5.ActSVGA;
        return;
    }

    public static /* synthetic */ void c(e r0, AGameItemData r1, com.yy.hiyo.gamelist.home.data.t r2, GameItemDynamic r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        b(r0, r1, r2, r3);
    }
}
