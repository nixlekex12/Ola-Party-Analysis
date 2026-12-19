package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ARGameCardInviteView extends YYConstraintLayout implements m {
    private boolean d;
    private boolean f;

    @Nullable
    private n g;

    @NotNull
    private final com.yy.hiyo.share.databinding.h h;

    public static final class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ ARGameCardInviteView a;

        a(ARGameCardInviteView r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            ARGameCardInviteView.v3(this.a, true);
            ARGameCardInviteView.u3(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            ARGameCardInviteView.v3(this.a, true);
            ARGameCardInviteView.u3(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public ARGameCardInviteView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.share.databinding.h r6 = com.yy.hiyo.share.databinding.h.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…CardHostBinding::inflate)");
        this.h = r6;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.share.databinding.h.b(r7, this);
        goto L7
    }

    public ARGameCardInviteView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.share.databinding.h r7 = com.yy.hiyo.share.databinding.h.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…CardHostBinding::inflate)");
        this.h = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.share.databinding.h.b(r8, this);
        goto L7
    }

    public ARGameCardInviteView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.share.databinding.h r8 = com.yy.hiyo.share.databinding.h.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…CardHostBinding::inflate)");
        this.h = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.share.databinding.h.b(r9, this);
        goto L7
    }

    private static final void B3(ARGameCardInviteView r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        n r3 = r1.g;
        if (r3 == null) goto L6;
        r3.a(r2);
        return;
    }

    private final void C3() {
        if (this.g != null) goto L5;
        return;
    L5:
        if (this.d == true) goto L7;
        return;
    L7:
        if (this.f == true) goto L12;
        this.f = true;
        w3();
        return;
    }

    public static /* synthetic */ void r3(ARGameCardInviteView r0) {
        y3(r0);
    }

    public static /* synthetic */ void s3(ARGameCardInviteView r0) {
        z3(r0);
    }

    public static /* synthetic */ void t3(ARGameCardInviteView r0, String r1) {
        B3(r0, r1);
    }

    public static final /* synthetic */ void u3(ARGameCardInviteView r0) {
        r0.C3();
    }

    public static final /* synthetic */ void v3(ARGameCardInviteView r0, boolean r1) {
        r0.d = r1;
    }

    private final void w3() {
        com.yy.base.taskexecutor.u.q(new d(this));
    }

    private static final void y3(final ARGameCardInviteView r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Bitmap r0 = com.yy.base.imageloader.q.b(r4);
        if (r0 != null) goto L6;
        com.yy.base.taskexecutor.u.W(new e(r4));
        return;
    L6:
        final String r1 = com.yy.base.imageloader.q.h(r0, "gameCardShare", w1.d0(), Bitmap.CompressFormat.JPEG);
        com.yy.base.taskexecutor.u.W(new f(r4, r1));
    }

    private static final void z3(ARGameCardInviteView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        n r2 = r1.g;
        if (r2 == null) goto L6;
        r2.a("");
        return;
    }

    @Override // com.yy.hiyo.share.sharetype.m
    public void P1(@NotNull UserInfoKS r7, @NotNull com.yy.hiyo.share.base.bean.a r8, @Nullable n r9) {
        Intrinsics.checkNotNullParameter(r7, "userInfo");
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.PARAM);
        this.f = false;
        this.g = r9;
        this.h.c.setText(r7.nick);
        this.h.f.setBackgroundResource(R.drawable.bg_share_ar_game_invite);
        YYTextView r10 = this.h.d;
        kotlin.jvm.internal.d0 r1 = kotlin.jvm.internal.d0.a;
        String r2 = x0.k(R.string.desc_challenge_number);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.desc_challenge_number)");
        String r11 = String.format(r2, Arrays.copyOf(new Object[]{Long.valueOf(r8.f())}, 1));
        Intrinsics.checkNotNullExpressionValue(r11, "format(format, *args)");
        r10.setText(r11);
        com.yy.base.imageloader.g.T(this.h.b, r7.avatar + x1.s(75), R.drawable.icon_default_photo, R.drawable.icon_default_photo, new a(this));
        invalidate();
    }

    @Override // com.yy.hiyo.share.sharetype.m
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
