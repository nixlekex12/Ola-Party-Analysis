package com.yy.hiyo.component.publicscreen.transform;

import biz.IMSecType;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.FamilyChannelRecDiamondMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class n extends d {
    public n() {
    }

    private final void g(FamilyChannelRecDiamondMsg r4) {
        List<MsgSection> r0 = r4.getSections();
        if (r0 == null) goto L18;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L17;
        MsgSection r2 = (MsgSection) r1.next();
        if (p1.G(r2.getContent()) == false) goto L6;
        if (r2 != null) goto L11;
        return;
    L11:
        if (r2.getType() != IMSecType.IST_SEND_DIAMOND.getValue()) goto L14;
        r4.setSendDiamondContent((com.yy.hiyo.channel.cbase.publicscreen.f) com.yy.base.utils.json.a.j(r2.getContent(), com.yy.hiyo.channel.cbase.publicscreen.f.class));
        return;
    L14:
        if (r2.getType() != IMSecType.IST_RECV_DIAMOND.getValue()) goto L24;
        r4.setReceDiamondContent((com.yy.hiyo.channel.cbase.publicscreen.e) com.yy.base.utils.json.a.j(r2.getContent(), com.yy.hiyo.channel.cbase.publicscreen.e.class));
        return;
    L24:
        return;
    L17:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @NotNull
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        FamilyChannelRecDiamondMsg r3 = new FamilyChannelRecDiamondMsg(r2);
        g(r3);
        return r3;
    }
}
