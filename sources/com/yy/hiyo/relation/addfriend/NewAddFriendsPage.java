package com.yy.hiyo.relation.addfriend;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView;
import com.yy.hiyo.im.m;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class NewAddFriendsPage extends ConstraintLayout implements e {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h b;

    @NotNull
    private final c c;

    @Nullable
    private d d;

    @Nullable
    private com.yy.appbase.recommend.base.a f;

    @NotNull
    private final com.yy.hiyo.relation.databinding.f g;

    @NotNull
    private final kotlin.j h;

    public static final class a implements HomeNestedScrollView.a {
        final /* synthetic */ NewAddFriendsPage a;

        a(NewAddFriendsPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView.a
        public void Na(boolean r1) {
            HomeNestedScrollView.a.C1494a.a(this, r1);
        }

        @Override // com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView.a
        public void c5(boolean r2) {
            NewAddFriendsPage.t3(this.a).g.L(r2);
        }
    }

    public static final class b implements com.yy.hiyo.relation.addfriend.callback.a {
        final /* synthetic */ NewAddFriendsPage a;

        b(NewAddFriendsPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.addfriend.callback.a
        public void a(int r2) {
            d r0 = NewAddFriendsPage.u3(this.a);
            if (r0 == null) goto L6;
            r0.P7(r2);
            return;
        }
    }

    public NewAddFriendsPage(@NotNull Context r4, @NotNull com.yy.hiyo.mvp.base.h r5, @NotNull com.yy.framework.core.ui.dialog.frame.h r6, @NotNull c r7, int r8) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        Intrinsics.checkNotNullParameter(r6, "mDialogLinkManager");
        Intrinsics.checkNotNullParameter(r7, "callback");
        super(r4);
        this.a = r5;
        this.b = r6;
        this.c = r7;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.relation.databinding.f r11 = com.yy.hiyo.relation.databinding.f.c(r10, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, ImL…iendPageBinding::inflate)");
        this.g = r11;
        this.h = kotlin.k.b(new NewAddFriendsPage$mRefreshCallback$2(this));
        this.d = (d) this.a.getPresenter(NewAddFriendsPresenter.class);
        v3();
        d r12 = this.d;
        if (r12 == null) goto L10;
        r12.setSource(r8);
    L10:
        d r13 = this.d;
        if (r13 == null) goto L13;
        r13.i4(this);
    L13:
        d r14 = this.d;
        if (r14 == null) goto L16;
        r14.Q6(this.b);
    L16:
        d r15 = this.d;
        if (r15 == null) goto L22;
        r15.g2();
        return;
    L22:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r16 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r11 = com.yy.hiyo.relation.databinding.f.c(r16, this, true);
        goto L7
    }

    private final NewAddFriendsPage$mRefreshCallback$2.a getMRefreshCallback() {
        return (NewAddFriendsPage$mRefreshCallback$2.a) this.h.getValue();
    }

    public static /* synthetic */ void p3(NewAddFriendsPage r0, View r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void r3(NewAddFriendsPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void s3(View r0) {
        z3(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.relation.databinding.f t3(NewAddFriendsPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ d u3(NewAddFriendsPage r0) {
        return r0.d;
    }

    private final void v3() {
        this.g.h.setOuterCallback(new a(this));
        this.g.i.C3(R.drawable.icon_nav_back, new h(this));
        this.g.i.setLeftTitle(x0.k(R.string.title_add_new_friends));
        this.g.g.T(new i(this));
        this.g.c.setOnClickListener(new j());
        this.g.b.setAddFriendEntranceCallback(new b(this));
        Object r0 = v.r().m(m.y, this.a);
        if ((r0 instanceof com.yy.appbase.recommend.base.a) == false) goto L5;
        com.yy.appbase.recommend.base.a r1 = (com.yy.appbase.recommend.base.a) r0;
    L6:
        this.f = r1;
        if (r1 == null) goto L13;
        YYPlaceHolderView r2 = com.yy.weight.extensions.k.m(this, R.id.friendHolderView);
        if (r2 == null) goto L11;
        r2.c(r1.getView());
    L11:
        r1.setRefreshCallback(getMRefreshCallback());
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void w3(NewAddFriendsPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.onBack();
    }

    private static final void y3(NewAddFriendsPage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        com.yy.appbase.recommend.base.a r4 = r2.f;
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.base.a.C0758a.e(r4, false, 1, null);
        return;
    }

    private static final void z3(View r2) {
        v.r().b(com.yy.appbase.a.F, 8);
    }

    @NotNull
    public final View getTitleBar() {
        SimpleTitleBar r0 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleBar");
        return r0;
    }

    public final void hide() {
        com.yy.appbase.recommend.base.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.onPageHide();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d r0 = this.d;
        if (r0 == null) goto L5;
        r0.onDetach();
    L5:
        this.d = null;
    }

    @Override // com.yy.hiyo.relation.addfriend.e
    public void setFriendRedPoint(@NotNull com.yy.hiyo.relation.base.addfriend.b r2) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        this.g.b.setFriendRedPoint(r2);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((d) r1);
    }

    public void setPresenter(@NotNull d r1) {
        e.a.a(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    public final void show() {
        com.yy.appbase.recommend.base.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.onPageShow();
        return;
    }
}
