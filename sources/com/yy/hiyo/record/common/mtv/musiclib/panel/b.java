package com.yy.hiyo.record.common.mtv.musiclib.panel;

import android.content.Context;
import android.widget.RelativeLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.i;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.record.common.mtv.presenter.MtvMusiclPresenter;
import com.yy.hiyo.record.common.music.b0;
import com.yy.hiyo.record.data.MusicInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends YYConstraintLayout implements c, com.yy.hiyo.record.common.mtv.musiclib.a {

    @NotNull
    public static final a j = null;

    @NotNull
    private final h d;

    @NotNull
    private final Context f;

    @NotNull
    private final com.yy.hiyo.record.common.mtv.musiclib.panel.a g;

    @Nullable
    private l h;

    @Nullable
    private DefaultWindow i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.record.common.mtv.musiclib.panel.b$b, reason: collision with other inner class name */
    public static final class C2261b extends l.f {
        C2261b() {
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r1) {
            super.o9(r1);
            b0.a.C();
        }
    }

    static {
        j = new a(null);
    }

    public b(@NotNull h r2, @NotNull Context r3, @NotNull com.yy.hiyo.record.common.mtv.musiclib.panel.a r4) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "mPresenter");
        super(r3);
        this.d = r2;
        this.f = r3;
        this.g = r4;
        r3();
    }

    private final void r3() {
        this.g.G8(this, this, this);
        setBackgroundColor(i.e("#ffffff"));
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.panel.c
    public void exit() {
        if (this.h == null) goto L8;
        DefaultWindow r0 = this.i;
        if (r0 == null) goto L9;
        Intrinsics.e(r0);
        r0.getPanelLayer().jc(this.h, true);
        this.h = null;
        return;
    L9:
        return;
    }

    @NotNull
    public final Context getMContext() {
        return this.f;
    }

    @NotNull
    public final com.yy.hiyo.record.common.mtv.musiclib.panel.a getMPresenter() {
        return this.g;
    }

    @NotNull
    public final h getMvpContext() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.a
    public void l(@NotNull MusicInfo r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "song");
        ((MtvMusiclPresenter) this.d.getPresenter(MtvMusiclPresenter.class)).xf(r2);
        exit();
    }

    public final void x(@NotNull DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        m.l("MusicLibShowPanel", "showMUSICLIbPANAL", new Object[0]);
        this.i = r4;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        r0.addRule(12);
        if (this.h != null) goto L5;
        l r1 = new l(getContext());
        this.h = r1;
        Intrinsics.e(r1);
        l r2 = this.h;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.h;
        Intrinsics.e(r3);
        l r5 = this.h;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
        l r6 = this.h;
        Intrinsics.e(r6);
        r6.setListener(new C2261b());
    L5:
        l r7 = this.h;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        r4.getPanelLayer().xc(this.h, true);
    }
}
