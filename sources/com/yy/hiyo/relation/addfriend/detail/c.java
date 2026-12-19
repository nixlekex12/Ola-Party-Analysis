package com.yy.hiyo.relation.addfriend.detail;

import android.os.Message;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.mvp.base.r;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends r implements a {

    @Nullable
    private NewAddFriendDetailWindow b;

    @Nullable
    private d c;
    private int d;

    public c(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
    }

    public static /* synthetic */ void xO(c r0, List r1) {
        yO(r0, r1);
    }

    private static final void yO(c r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        NewAddFriendDetailWindow r3 = r1.b;
        if (r3 == null) goto L8;
        h r4 = r3.getPage();
        if (r4 == null) goto L9;
        r4.setData(r2);
        return;
    L9:
        return;
    }

    private final void zO() {
        NewAddFriendDetailWindow r0 = this.b;
        if (r0 == null) goto L17;
        h r1 = r0.getPage();
        if (r1 == null) goto L18;
        int r2 = this.d;
        if (r2 != 1) goto L9;
        com.yy.hiyo.relation.addfriend.hiido.a.a.i(r1.getDataSize(), r1.getShowLength());
        return;
    L9:
        if (r2 != 2) goto L11;
        com.yy.hiyo.relation.addfriend.hiido.a.a.e(r1.getDataSize(), r1.getShowLength());
        return;
    L11:
        if (r2 != 3) goto L21;
        com.yy.hiyo.relation.addfriend.hiido.a.a.l(r1.getDataSize(), r1.getShowLength());
        return;
    L21:
        return;
    L18:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r10) {
        if (r10 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L21;
        NewAddFriendDetailWindow r3 = this.b;
        if (r3 == null) goto L12;
        this.mWindowMgr.p(false, r3);
    L12:
        this.d = r10.arg1;
        FragmentActivity r11 = getContext();
        if ((r11 instanceof AppCompatActivity) == false) goto L15;
        AppCompatActivity r12 = (AppCompatActivity) r11;
    L16:
        AppCompatActivity r4 = r12;
        if (r4 == null) goto L19;
        com.yy.hiyo.mvp.base.h r5 = vO();
        Intrinsics.checkNotNullExpressionValue(r5, "mvpContext");
        NewAddFriendDetailWindow r13 = new NewAddFriendDetailWindow(r4, this, r5, this.d, null, 16, null);
        this.b = r13;
        this.mWindowMgr.r(r13, true);
    L19:
        d r14 = new d();
        r14.a().j(vO().G2(), new b(this));
        r14.b(this.d);
        this.c = r14;
        ((com.yy.hiyo.relation.base.addfriend.c) getServiceManager().U(com.yy.hiyo.relation.base.addfriend.c.class)).H9(this.d);
        return;
    L15:
        r12 = null;
        goto L16
    L21:
        return;
    L5:
        if (r10.what != com.yy.hiyo.relation.base.addfriend.a.c) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.relation.addfriend.detail.a
    public void onBack() {
        NewAddFriendDetailWindow r0 = this.b;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        zO();
        this.b = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r1) {
        super.onWindowHidden(r1);
        NewAddFriendDetailWindow r2 = this.b;
        if (r2 == null) goto L8;
        h r3 = r2.getPage();
        if (r3 == null) goto L9;
        r3.onPageHide();
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        NewAddFriendDetailWindow r2 = this.b;
        if (r2 == null) goto L8;
        h r3 = r2.getPage();
        if (r3 == null) goto L9;
        r3.onPageShow();
        return;
    L9:
        return;
    }
}
