package com.yy.hiyo.game.framework.wight;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h a;

    public static final class a implements h0 {
        final /* synthetic */ g a;
        final /* synthetic */ IGameDialogCallback b;

        a(g r1, IGameDialogCallback r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.framework.core.ui.dialog.frame.h r0 = g.a(this.a);
            if (r0 == null) goto L5;
            r0.a();
        L5:
            IGameDialogCallback r1 = this.b;
            if (r1 == null) goto L9;
            r1.onCancel();
            return;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.framework.core.ui.dialog.frame.h r0 = g.a(this.a);
            if (r0 == null) goto L5;
            r0.a();
        L5:
            IGameDialogCallback r1 = this.b;
            if (r1 == null) goto L9;
            r1.onOk();
            return;
        }
    }

    public g() {
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h a(g r0) {
        return r0.a;
    }

    public final void b() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.a;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.a = null;
    }

    public final void c(@NotNull Context r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @Nullable com.yy.framework.core.ui.dialog.frame.f r6, @Nullable IGameDialogCallback r7) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r4, "confirm");
        Intrinsics.checkNotNullParameter(r5, "cancel");
        if (this.a != null) goto L14;
        this.a = new com.yy.framework.core.ui.dialog.frame.h(r2);
    L14:
        if (r6 != null) goto L7;
        f0 r8 = new f0(r3, r4, r5, new a(this, r7));     // Catch: Throwable -> L9
        com.yy.framework.core.ui.dialog.frame.h r9 = this.a;     // Catch: Throwable -> L9
        Intrinsics.e(r9);     // Catch: Throwable -> L9
        r9.x(r8);     // Catch: Throwable -> L9
    L13:
        return;
    L7:
        com.yy.framework.core.ui.dialog.frame.h r10 = this.a;     // Catch: Throwable -> L9
        Intrinsics.e(r10);     // Catch: Throwable -> L9
        r10.x(r6);     // Catch: Throwable -> L9
    L10:
        if (r7 == null) goto L17;
        r7.onOk();
        return;
    }
}
