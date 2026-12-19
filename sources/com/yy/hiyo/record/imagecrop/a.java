package com.yy.hiyo.record.imagecrop;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends k {

    @NotNull
    public static final C2268a b = null;

    @Nullable
    private ImageScaleCropWindow a;

    /* JADX INFO: renamed from: com.yy.hiyo.record.imagecrop.a$a, reason: collision with other inner class name */
    public static final class C2268a {
        private C2268a() {
        }

        public /* synthetic */ C2268a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C2268a(null);
    }

    public a(@Nullable m r1) {
        super(r1);
    }

    private final void tO(Map<?, ?> r9) {
        if (this.a != null) goto L5;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        String r4 = "ImageScaleCropWindow";
        this.a = new ImageScaleCropWindow(r2, this, r4, 0, 8, null);
    L5:
        ImageScaleCropWindow r0 = this.a;
        if (r0 == null) goto L8;
        this.mWindowMgr.n(r0, false);
    L8:
        ImageScaleCropWindow r1 = this.a;
        Intrinsics.e(r1);
        r1.setDataPath(r9);
        this.mWindowMgr.r(this.a, true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != com.yy.appbase.a.S) goto L8;
        Object r4 = r3.obj;
        if ((r4 instanceof Map) == false) goto L13;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        tO((Map) r4);
        return;
    L13:
        return;
    L8:
        if (r0 != com.yy.appbase.a.T) goto L15;
        ImageScaleCropWindow r5 = this.a;
        if (r5 == null) goto L16;
        this.mWindowMgr.p(true, r5);
        this.a = null;
        return;
    L16:
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        ImageScaleCropWindow r0 = this.a;
        if (r0 == null) goto L7;
        if (r0 == null) goto L7;
        r0.ad();
    L7:
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(r2, this.a) == false) goto L6;
        this.a = null;
        return;
    }
}
