package com.yy.hiyo.share.hagoshare.selectpage;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.share.hagoshare.data.BigCardData;
import com.yy.hiyo.share.hagoshare.data.CardData;
import com.yy.hiyo.share.hagoshare.data.SmallCardData;
import com.yy.socialplatformbase.data.HagoShareData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@NotNull CardData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        int r0 = r3.getSource();
        if (r0 != 3) goto L5;
    L7:
        b.a.n();
        return;
    L5:
        if (r0 == 4) goto L7;
        b.a.b(r3.getSource());
    }

    public final void b(@NotNull CardData r9) {
        Intrinsics.checkNotNullParameter(r9, "cardData");
        int r0 = r9.getSource();
        if (r0 != 3) goto L5;
    L19:
        b.a.p();
        return;
    L5:
        if (r0 == 4) goto L19;
        if ((r9 instanceof BigCardData) == false) goto L11;
        b r1 = b.a;
        String r2 = null;
        String r3 = r9.getId();
        int r5 = r9.getSource();
        int r6 = 1;
        Object r7 = null;
        String r4 = "3";
    L9:
        b.i(r1, r2, r3, r4, r5, r6, r7);
        return;
    L11:
        if ((r9 instanceof SmallCardData) == true) goto L13;
        return;
    L13:
        if (Intrinsics.c("voice_channel", r9.getType()) == false) goto L15;
    L18:
        b.a.h(r9.getId(), ((SmallCardData) r9).getPluginId(), "2", r9.getSource());
        return;
    L15:
        if (Intrinsics.c("text_channel", r9.getType()) == true) goto L18;
        r1 = b.a;
        r2 = null;
        r3 = r9.getId();
        r5 = r9.getSource();
        r6 = 1;
        r7 = null;
        r4 = "2";
        goto L9
    }

    public final void c(@NotNull HagoShareData r10) {
        Intrinsics.checkNotNullParameter(r10, "shareData");
        if (r10.getSource() != 4) goto L5;
        return;
    L5:
        if (r10.getSource() != 3) goto L8;
        return;
    L8:
        if (Intrinsics.c(r10.getType(), "text_channel") == false) goto L12;
        b r0 = b.a;
        String r1 = r10.getId();
        String r11 = r10.getPluginId();
        String r2 = "1";
    L10:
        r0.d(r1, r11, r2);
        return;
    L12:
        if (Intrinsics.c(r10.getType(), "voice_channel") == false) goto L14;
        r0 = b.a;
        r1 = r10.getId();
        r11 = r10.getPluginId();
        r2 = "2";
        goto L10
    L14:
        b.e(b.a, null, r10.getId(), "3", 1, null);
    }
}
