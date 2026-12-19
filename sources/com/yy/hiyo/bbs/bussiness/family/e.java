package com.yy.hiyo.bbs.bussiness.family;

import android.os.Message;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends com.yy.hiyo.mvp.base.r {

    public static final class a {

        @NotNull
        private final String a;

        public a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "gid");
            this.a = r2;
        }

        @NotNull
        public final String a() {
            return this.a;
        }
    }

    public e(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        if (r4 == null) goto L5;
        Integer r0 = Integer.valueOf(r4.what);
    L6:
        int r1 = com.yy.appbase.a.d.v;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.intValue() != r1) goto L13;
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.family.MyFamilyOnlineController.Param");
        com.yy.hiyo.mvp.base.h r2 = vO();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext");
        MyFamilyOnlineWindow r3 = new MyFamilyOnlineWindow(r2, this, (a) r5);
        this.mWindowMgr.r(r3, true);
        return;
    L13:
        return;
    L5:
        r0 = null;
        goto L6
    }
}
