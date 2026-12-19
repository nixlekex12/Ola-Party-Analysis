package com.yy.game.gamerecom.domain;

import com.yy.appbase.data.RecommendGameRecordDbBean;
import com.yy.appbase.service.o;
import com.yy.base.logger.m;
import java.util.ArrayList;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class SaveGameRecordUseCase {

    @NotNull
    public static final SaveGameRecordUseCase a = null;

    @NotNull
    private static final j b = null;

    static {
        a = new SaveGameRecordUseCase();
        b = k.b(SaveGameRecordUseCase$dbService$2.INSTANCE);
    }

    private SaveGameRecordUseCase() {
    }

    public static /* synthetic */ void a(String r0, boolean r1, com.yy.appbase.data.j r2, ArrayList r3) {
        e(r0, r1, r2, r3);
    }

    private final o b() {
        return (o) b.getValue();
    }

    public static /* synthetic */ void d(SaveGameRecordUseCase r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.c(r1, r2);
    }

    private static final void e(String r3, boolean r4, com.yy.appbase.data.j r5, ArrayList r6) {
        Intrinsics.checkNotNullParameter(r3, "$gid");
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        RecommendGameRecordDbBean r7 = new RecommendGameRecordDbBean(r3, 1, r4);
    L11:
        r5.U(r7, true);
        return;
    L12:
        Object r8 = r6.get(0);
        if ((r8 instanceof RecommendGameRecordDbBean) == false) goto L15;
        RecommendGameRecordDbBean r9 = (RecommendGameRecordDbBean) r8;
    L16:
        if (r9 != null) goto L18;
        r7 = new RecommendGameRecordDbBean(r3, 1, r4);
        goto L11
    L18:
        if (r9.c() == false) goto L21;
        return;
    L21:
        if (r9.b() < 3) goto L24;
        if (r4 == true) goto L24;
        return;
    L24:
        RecommendGameRecordDbBean r10 = new RecommendGameRecordDbBean(r9.a(), r9.b() + 1, r4);
        r5.z(r9);
        r5.U(r10, true);
        return;
    L15:
        r9 = null;
        goto L16
    L5:
        if (r6.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    public final void c(@NotNull final String r3, final boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        final com.yy.appbase.data.j r0 = b().Pk(RecommendGameRecordDbBean.class);
        if (r0 != null) goto L6;
        m.d("SaveGameRecordUseCase", "DBService is not available.", new Object[0]);
        return;
    L6:
        r0.H(r3, new a(r3, r4, r0));
    }
}
