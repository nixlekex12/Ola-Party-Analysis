package com.yy.hiyo.record.imageedit;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends k {

    @NotNull
    public static final C2269a b = null;

    @Nullable
    private ImageEditWindow a;

    /* JADX INFO: renamed from: com.yy.hiyo.record.imageedit.a$a, reason: collision with other inner class name */
    public static final class C2269a {
        private C2269a() {
        }

        public /* synthetic */ C2269a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C2269a(null);
    }

    public a(@Nullable m r1) {
        super(r1);
    }

    private final void tO(int r5, String r6, String r7) {
        if (this.a != null) goto L5;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        this.a = new ImageEditWindow(r2, this, "ImageEditController", 1);
    L5:
        ImageEditWindow r0 = this.a;
        if (r0 == null) goto L8;
        this.mWindowMgr.n(r0, false);
    L8:
        ImageEditWindow r1 = this.a;
        Intrinsics.e(r1);
        if (Intrinsics.c(r7, "6") == false) goto L11;
        double r3 = Double.MAX_VALUE;
    L12:
        r1.Ec(r5, r6, r3);
        this.mWindowMgr.r(this.a, true);
        return;
    L11:
        r3 = 0.0d;
        goto L12
    }

    private final void uO(List<String> r5, String r6) {
        if (this.a != null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.a = new ImageEditWindow(r1, this, "ImageEditController", r5.size());
    L5:
        ImageEditWindow r0 = this.a;
        if (r0 == null) goto L8;
        this.mWindowMgr.n(r0, false);
    L8:
        ImageEditWindow r2 = this.a;
        Intrinsics.e(r2);
        if (Intrinsics.c(r6, "6") == false) goto L11;
        double r3 = Double.MAX_VALUE;
    L12:
        r2.Fc(r5, r3);
        this.mWindowMgr.r(this.a, true);
        return;
    L11:
        r3 = 0.0d;
        goto L12
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r7);
        int r0 = r7.what;
        String r2 = null;
        if (r0 != com.yy.appbase.a.N) goto L33;
        Object r1 = r7.obj;
        String r3 = "";
        if ((r1 instanceof String) == false) goto L19;
        Bundle r4 = r7.getData();
        if (r4 == null) goto L9;
        Object r5 = r4.get("extra_page_source");
    L11:
        if ((r5 instanceof String) == false) goto L13;
        r2 = (String) r5;
    L13:
        if (r2 == null) goto L16;
        r3 = r2;
    L16:
        int r6 = r7.arg1;
        Object r8 = r7.obj;
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.String");
        tO(r6, (String) r8, r3);
    L17:
        com.yy.hiyo.videorecord.utils.a.a.f("edit_page_show");
        return;
    L9:
        r5 = null;
        goto L11
    L19:
        if ((r1 instanceof List) == false) goto L31;
        Bundle r9 = r7.getData();
        if (r9 == null) goto L23;
        Object r10 = r9.get("extra_page_source");
    L25:
        if ((r10 instanceof String) == false) goto L27;
        r2 = (String) r10;
    L27:
        if (r2 == null) goto L30;
        r3 = r2;
    L30:
        Object r11 = r7.obj;
        Intrinsics.f(r11, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        uO((List) r11, r3);
        goto L17
    L23:
        r10 = null;
        goto L25
    L31:
        com.yy.base.logger.m.d("NewRecordController", "ERROR PARAMS", new Object[0]);
        return;
    L33:
        if (r0 != com.yy.appbase.a.O) goto L40;
        ImageEditWindow r12 = this.a;
        if (r12 == null) goto L41;
        this.mWindowMgr.p(true, r12);
        this.a = null;
        return;
    L41:
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        ImageEditWindow r0 = this.a;
        if (r0 == null) goto L6;
        r0.xc();
    L6:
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
