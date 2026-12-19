package com.duowan.hiyo.dress.innner.service.pay;

import java.util.List;
import kotlin.collections.r;
import net.ihago.money.api.dressup.PurchaseResInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class DressPayServiceKt {
    public static final /* synthetic */ String a(List r0) {
        return b(r0);
    }

    private static final String b(List<PurchaseResInfo> r9) {
        if (r9 != null) goto L6;
        return "";
    L6:
        return r.r0(r9, null, null, null, 0, null, DressPayServiceKt$toHGString$1.INSTANCE, 31, null);
    }
}
