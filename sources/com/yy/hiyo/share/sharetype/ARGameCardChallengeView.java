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
public final class ARGameCardChallengeView extends YYConstraintLayout implements m {
    private boolean d;
    private boolean f;
    private boolean g;

    @Nullable
    private n h;

    @NotNull
    private final com.yy.hiyo.share.databinding.g i;

    public static final class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ ARGameCardChallengeView a;

        a(ARGameCardChallengeView r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            ARGameCardChallengeView.w3(this.a, true);
            ARGameCardChallengeView.u3(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            ARGameCardChallengeView.w3(this.a, true);
            ARGameCardChallengeView.u3(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public static final class b implements com.yy.base.imageloader.g.f {
        final /* synthetic */ ARGameCardChallengeView a;

        b(ARGameCardChallengeView r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            ARGameCardChallengeView.v3(this.a, true);
            ARGameCardChallengeView.u3(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            ARGameCardChallengeView.v3(this.a, true);
            ARGameCardChallengeView.u3(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public ARGameCardChallengeView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.share.databinding.g r6 = com.yy.hiyo.share.databinding.g.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…ardGuestBinding::inflate)");
        this.i = r6;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.share.databinding.g.b(r7, this);
        goto L7
    }

    public ARGameCardChallengeView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.share.databinding.g r7 = com.yy.hiyo.share.databinding.g.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ardGuestBinding::inflate)");
        this.i = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.share.databinding.g.b(r8, this);
        goto L7
    }

    public ARGameCardChallengeView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.share.databinding.g r8 = com.yy.hiyo.share.databinding.g.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…ardGuestBinding::inflate)");
        this.i = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.share.databinding.g.b(r9, this);
        goto L7
    }

    private static final void B3(ARGameCardChallengeView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        n r2 = r1.h;
        if (r2 == null) goto L6;
        r2.a("");
        return;
    }

    private static final void C3(ARGameCardChallengeView r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        n r3 = r1.h;
        if (r3 == null) goto L6;
        r3.a(r2);
        return;
    }

    private final void D3() {
        if (this.h != null) goto L5;
        return;
    L5:
        if (this.f == true) goto L7;
        return;
    L7:
        if (this.d == true) goto L9;
        return;
    L9:
        if (this.g == true) goto L15;
        this.g = true;
        y3();
        return;
    }

    public static /* synthetic */ void r3(ARGameCardChallengeView r0, String r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void s3(ARGameCardChallengeView r0) {
        z3(r0);
    }

    public static /* synthetic */ void t3(ARGameCardChallengeView r0) {
        B3(r0);
    }

    public static final /* synthetic */ void u3(ARGameCardChallengeView r0) {
        r0.D3();
    }

    public static final /* synthetic */ void v3(ARGameCardChallengeView r0, boolean r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void w3(ARGameCardChallengeView r0, boolean r1) {
        r0.d = r1;
    }

    private final void y3() {
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.share.sharetype.a(this));
    }

    private static final void z3(final ARGameCardChallengeView r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Bitmap r0 = com.yy.base.imageloader.q.b(r4);
        if (r0 != null) goto L6;
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.share.sharetype.b(r4));
        return;
    L6:
        final String r1 = com.yy.base.imageloader.q.h(r0, "gameCardShare", w1.d0(), Bitmap.CompressFormat.JPEG);
        com.yy.base.taskexecutor.u.W(new c(r4, r1));
    }

    @Override // com.yy.hiyo.share.sharetype.m
    public void P1(@NotNull UserInfoKS r7, @NotNull com.yy.hiyo.share.base.bean.a r8, @Nullable n r9) {
        Intrinsics.checkNotNullParameter(r7, "userInfo");
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.PARAM);
        this.g = false;
        this.h = r9;
        this.i.g.setText(r8.e());
        this.i.i.setBackgroundResource(R.drawable.icon_bg_game_share_card);
        this.i.d.setBackgroundResource(R.drawable.vs);
        YYTextView r10 = this.i.h;
        kotlin.jvm.internal.d0 r1 = kotlin.jvm.internal.d0.a;
        String r2 = x0.k(R.string.desc_challenge_number);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.desc_challenge_number)");
        String r0 = String.format(r2, Arrays.copyOf(new Object[]{Long.valueOf(r8.f())}, 1));
        Intrinsics.checkNotNullExpressionValue(r0, "format(format, *args)");
        r10.setText(r0);
        String r11 = r7.avatar + x1.s(75);
        com.yy.base.imageloader.g.T(this.i.c, r8.d() + x1.s(75), R.drawable.icon_default_photo, R.drawable.icon_default_photo, new a(this));
        com.yy.base.imageloader.g.T(this.i.b, r11, R.drawable.icon_default_photo, R.drawable.icon_default_photo, new b(this));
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
