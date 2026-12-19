package com.inmobi.media;

import android.os.Build;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class w8 extends o8 {
    public final String x;

    @NotNull
    public final kotlin.j y;

    public static final class a extends Lambda implements Function0<u4> {
        public final /* synthetic */ String a;
        public final /* synthetic */ w8 b;

        public a(String r1, w8 r2) {
            this.a = r1;
            this.b = r2;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public u4 invoke() {
            f r0 = nc.a.a().b(this.a);
            u4 r1 = null;
            if (r0 == null) goto L21;
            w8 r2 = this.b;
            String r3 = r0.c;     // Catch: Exception -> L15
            if (r3 == null) goto L20;
            r2.getClass();     // Catch: Exception -> L15
            if (Build.VERSION.SDK_INT >= 28) goto L12;
            u4 r4 = new v4(r3);     // Catch: Exception -> L15
        L13:
            r1 = r4;
            Unit r5 = Unit.a;     // Catch: Exception -> L15
            return r1;
        L12:
            r4 = new r0(r3);     // Catch: Exception -> L15
            goto L13
        L20:
            return null;
        L15:
            e = move-exception;
            Intrinsics.checkNotNullExpressionValue(r2.x, "TAG");
            Intrinsics.o("Exception in decoding GIF : ", e.getMessage());
            w5.a.a(new g2(e));
            Unit r6 = Unit.a;
            return r1;
        L21:
            return null;
        }
    }

    public w8(@NotNull String r8, @NotNull String r9, @NotNull p8 r10, @NotNull final String r11, @NotNull List<? extends p9> r12, final byte r13, @Nullable final JSONObject r14) {
        Intrinsics.checkNotNullParameter(r8, "assetId");
        Intrinsics.checkNotNullParameter(r9, "assetName");
        Intrinsics.checkNotNullParameter(r10, "assetStyle");
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r12, "trackers");
        super(r8, r9, "GIF", r10, r12);
        this.x = w8.class.getSimpleName();
        this.y = kotlin.k.b(new a(r11, this));
        vc.a(new dm(r11, this, r14, r13));
    }

    public /* synthetic */ w8(String r10, String r11, p8 r12, String r13, List r14, byte r15, JSONObject r16, int r17) {
        if ((r17 & 16) == 0) goto L5;
        ArrayList r0 = new ArrayList();
    L6:
        this(r10, r11, r12, r13, r0, r15, r16);
        return;
    L5:
        r0 = null;
        goto L6
    }

    public static final void a(String r1, w8 r2, JSONObject r3, byte r4) {
        Intrinsics.checkNotNullParameter(r1, "$url");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        f r5 = nc.a.a().b(r1);
        if (r5 != null) goto L5;
        String r6 = null;
    L6:
        r2.e = r6;
        if (r3 == null) goto L10;
        r2.h = r4;
        return;
    L10:
        return;
    L5:
        r6 = r5.c;
        goto L6
    }
}
