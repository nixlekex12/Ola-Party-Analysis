package com.yy.hiyo.record.videoedit;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends k {

    @NotNull
    public static final C2273a b = null;

    @Nullable
    private VideoEditWindow a;

    /* JADX INFO: renamed from: com.yy.hiyo.record.videoedit.a$a, reason: collision with other inner class name */
    public static final class C2273a {
        private C2273a() {
        }

        public /* synthetic */ C2273a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C2273a(null);
    }

    public a(@Nullable m r1) {
        super(r1);
    }

    private final void tO(Bundle r4) {
        if (this.a != null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.a = new VideoEditWindow(r1, this, "VideoEditWindow");
    L5:
        VideoEditWindow r0 = this.a;
        if (r0 == null) goto L8;
        r0.setBundles(r4);
    L8:
        VideoEditWindow r5 = this.a;
        if (r5 == null) goto L11;
        this.mWindowMgr.n(r5, false);
    L11:
        this.mWindowMgr.r(this.a, true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r3);
        if (r3.what != com.yy.appbase.a.H) goto L6;
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type android.os.Bundle");
        tO((Bundle) r4);
        com.yy.hiyo.videorecord.utils.a.a.t("editing");
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        VideoEditWindow r0 = this.a;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0.Ic();
    L6:
        return false;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if ((r2 instanceof VideoEditWindow) == false) goto L6;
        this.a = null;
        com.yy.hiyo.videorecord.utils.a.a.t("shooting");
        return;
    }
}
