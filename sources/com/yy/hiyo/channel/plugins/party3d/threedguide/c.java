package com.yy.hiyo.channel.plugins.party3d.threedguide;

import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final d c;

    public static final class a implements d {
        final /* synthetic */ Dialog a;
        final /* synthetic */ c b;

        a(Dialog r1, c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.threedguide.d
        public void close() {
            this.a.dismiss();     // Catch: Exception -> L4
            c.a(this.b).close();     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            e.printStackTrace();
        }
    }

    public c(@NotNull String r2, @NotNull String r3, @NotNull d r4) {
        Intrinsics.checkNotNullParameter(r2, "mCid");
        Intrinsics.checkNotNullParameter(r3, "mPluginId");
        Intrinsics.checkNotNullParameter(r4, "mListener");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static final /* synthetic */ d a(c r0) {
        return r0.c;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.P0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r7) {
        Intrinsics.checkNotNullParameter(r7, "dialog");
        r7.setCancelable(false);
        r7.setCanceledOnTouchOutside(false);
        Window r0 = r7.getWindow();
        if (r0 == null) goto L6;
        String r2 = this.a;
        String r3 = this.b;
        Context r4 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "dialog.context");
        r0.setContentView(new EnterRoomGuideView(r2, r3, r4, new a(r7, this)));
        r0.setLayout(-1, -1);
        r0.setDimAmount(0.0f);
        return;
    }
}
