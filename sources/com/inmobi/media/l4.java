package com.inmobi.media;

import com.google.android.gms.location.LocationRequest;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class l4 {

    @NotNull
    public static final l4 a = null;

    @NotNull
    public static final kotlin.j b = null;

    public static final class a extends Lambda implements Function0<ScheduledExecutorService> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public ScheduledExecutorService invoke() {
            l4 r1 = l4.a;
            Intrinsics.checkNotNullExpressionValue("l4", "TAG");
            return com.yy.base.taskexecutor.hook.a.k(new q5("l4"), "\u200bcom.inmobi.media.l4$a", "com.inmobi.media.l4$a#invoke");
        }
    }

    static {
        a = new l4();
        b = kotlin.k.b(a.a);
    }

    public l4() {
    }

    public static final void a(ea r10, int r11, j4 r12, String r13, int r14, long r15, ce r17, m4 r18, boolean r19) {
        Intrinsics.checkNotNullParameter(r10, "$request");
        Intrinsics.checkNotNullParameter(r12, "$eventPayload");
        Intrinsics.checkNotNullParameter(r18, "$listener");
        Intrinsics.checkNotNullParameter(r10, "mRequest");
        fa r0 = r10.b();
        if (r0.d() == true) goto L5;
        r18.a(r12);
        return;
    L5:
        if (r11 <= 1) goto L7;
        Intrinsics.checkNotNullExpressionValue("l4", "TAG");
        r0.b();
        a.a(r12, r13, r14, r11 - 1, r15, r17, r18, r19);
        return;
    L7:
        r18.a(r12, true);
    }

    public final void a(final j4 r17, final String r18, final int r19, final int r20, final long r21, final ce r23, final m4 r24, final boolean r25) {
        Intrinsics.checkNotNullExpressionValue("l4", "TAG");
        if (ha.a.a() == null) goto L5;
    L20:
        Intrinsics.checkNotNullExpressionValue("l4", "TAG");
        r24.a(r17, false);
        return;
    L5:
        if (vc.m() == false) goto L20;
        final ea r1 = new ea("POST", r18, r23, false, null, null, false, LocationRequest.PRIORITY_LOW_POWER);
        r1.b(kotlin.collections.j0.j(new Pair[]{kotlin.o.a("payload", r17.b)}));
        int r4 = r19 - r20;
        if (r4 <= 0) goto L10;
        r1.a(kotlin.collections.j0.j(new Pair[]{kotlin.o.a("X-im-retry-count", String.valueOf(r4))}));
    L10:
        r1.x = false;
        r1.t = false;
        r1.u = false;
        if (r25 == false) goto L14;
        if (r20 == r19) goto L16;
        long r6 = ((long) Math.pow(2.0d, r4)) * r21;
    L17:
        long r11 = r6;
    L18:
        Object r0 = b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mSubmissionCallback>(...)");
        ((ScheduledExecutorService) r0).schedule(new kh(r1, r20, r17, r18, r19, r21, r23, r24, r25), r11, TimeUnit.SECONDS);
        return;
    L16:
        r6 = 0;
        goto L17
    L14:
        if (r20 == r19) goto L16;
        r11 = r21;
        goto L18
    }
}
