package com.yy.hiyo.relation.addfriend;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.yy.architecture.LifecycleWindow;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NewAddFriendsWindow extends LifecycleWindow {

    @NotNull
    public static final a f = null;

    @NotNull
    private c c;

    @NotNull
    private final kotlin.j d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public NewAddFriendsWindow(@NotNull final AppCompatActivity r7, @NotNull c r8, @NotNull final com.yy.hiyo.mvp.base.h r9, @NotNull final com.yy.framework.core.ui.dialog.frame.h r10, final int r11, @Nullable String r12) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "mCallback");
        Intrinsics.checkNotNullParameter(r9, "mvpContext");
        Intrinsics.checkNotNullParameter(r10, "mDialogLinkManager");
        super(r9, r8, r12);
        this.c = r8;
        this.d = kotlin.k.a(LazyThreadSafetyMode.NONE, new NewAddFriendsWindow$mPage$2(r7, r9, r10, this, r11));
        getBaseLayer().addView(getMPage());
    }

    public /* synthetic */ NewAddFriendsWindow(AppCompatActivity r8, c r9, com.yy.hiyo.mvp.base.h r10, com.yy.framework.core.ui.dialog.frame.h r11, int r12, String r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 32) == 0) goto L5;
        r13 = "NewAddFriends";
    L5:
        this(r8, r9, r10, r11, r12, r13);
    }

    private final NewAddFriendsPage getMPage() {
        return (NewAddFriendsPage) this.d.getValue();
    }

    @NotNull
    public final c getMCallback() {
        return this.c;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return getMPage().getTitleBar();
    }

    @NotNull
    public final NewAddFriendsPage getPage() {
        return getMPage();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    public final void setMCallback(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }
}
