package com.yy.hiyo.relation.addfriend;

import android.os.Message;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends r implements c {

    @Nullable
    private NewAddFriendsWindow b;

    public f(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r12) {
        boolean r1 = false;
        if (r12 != null) goto L5;
    L7:
        if (r1 == false) goto L20;
        FragmentActivity r2 = getContext();
        if ((r2 instanceof AppCompatActivity) == false) goto L11;
        AppCompatActivity r3 = (AppCompatActivity) r2;
    L12:
        AppCompatActivity r4 = r3;
        if (r4 != null) goto L16;
        return;
    L16:
        if (this.b != null) goto L18;
        com.yy.hiyo.mvp.base.h r5 = vO();
        Intrinsics.checkNotNullExpressionValue(r5, "mvpContext");
        com.yy.framework.core.ui.dialog.frame.h r6 = this.mDialogLinkManager;
        Intrinsics.checkNotNullExpressionValue(r6, "mDialogLinkManager");
        this.b = new NewAddFriendsWindow(r4, this, r5, r6, r12.arg1, null, 32, null);
    L18:
        this.mWindowMgr.r(this.b, true);
        return;
    L11:
        r3 = null;
        goto L12
    L20:
        return;
    L5:
        if (r12.what != com.yy.hiyo.relation.base.addfriend.a.b) goto L7;
        r1 = true;
        goto L7
    }

    @Override // com.yy.hiyo.relation.addfriend.c
    public void onBack() {
        NewAddFriendsWindow r0 = this.b;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.b, r2) == false) goto L6;
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r1) {
        super.onWindowHidden(r1);
        NewAddFriendsWindow r2 = this.b;
        if (r2 == null) goto L8;
        NewAddFriendsPage r3 = r2.getPage();
        if (r3 == null) goto L9;
        r3.hide();
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        NewAddFriendsWindow r2 = this.b;
        if (r2 == null) goto L8;
        NewAddFriendsPage r3 = r2.getPage();
        if (r3 == null) goto L9;
        r3.show();
        return;
    L9:
        return;
    }
}
