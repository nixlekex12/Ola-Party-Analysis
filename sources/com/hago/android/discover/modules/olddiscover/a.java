package com.hago.android.discover.modules.olddiscover;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends l {

    @NotNull
    public static final C0400a b = null;

    @Nullable
    private OldDiscoverWindow a;

    /* JADX INFO: renamed from: com.hago.android.discover.modules.olddiscover.a$a, reason: collision with other inner class name */
    public static final class C0400a {
        private C0400a() {
        }

        public /* synthetic */ C0400a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C0400a(null);
    }

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (r3.what != com.yy.appbase.a.i.a) goto L9;
        com.yy.base.logger.m.l("OldDiscoverController", "OPEN_DRIFT_BOTTLE_PAGE", new Object[0]);
        if (this.a != null) goto L7;
        Context r0 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r0, "mContext");
        this.a = new OldDiscoverWindow(r0, this);
    L7:
        this.mWindowMgr.r(this.a, true);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }
}
