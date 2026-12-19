package com.yy.hiyo.pk.video.business;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.f;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout {
    @JvmOverloads
    public d(@NotNull Context r2, @Nullable AttributeSet r3, int r4, @NotNull final View.OnClickListener r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r5, "listener");
        super(r2, r3, r4);
        View.inflate(r2, R.layout.layout_pk_video_page, this);
        findViewById(R.id.videoViewSize).setOnClickListener(new c(r5));
    }

    public /* synthetic */ d(Context r1, AttributeSet r2, int r3, View.OnClickListener r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3, r4);
    }

    public static /* synthetic */ void r3(View.OnClickListener r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(View.OnClickListener r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$listener");
        r1.onClick(r2);
    }

    @NotNull
    public final View getFollowPlaceHolder() {
        View r0 = findViewById(R.id.followContainer);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.followContainer)");
        return r0;
    }

    @NotNull
    public final View getPkGiftPlaceHolder() {
        View r0 = findViewById(R.id.pk_bg_container);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.pk_bg_container)");
        return r0;
    }

    @NotNull
    public final View getPkInviteContainer() {
        View r0 = findViewById(R.id.pk_invite_container);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.pk_invite_container)");
        return r0;
    }

    @NotNull
    public final View getPkNationContainer() {
        View r0 = findViewById(R.id.pkNationContainer);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.pkNationContainer)");
        return r0;
    }

    @NotNull
    public final View getPkProgressContainer() {
        View r0 = findViewById(R.id.pk_progress_container);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.pk_progress_container)");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void t3(boolean r3) {
        View r0 = findViewById(R.id.bottomArea);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById<View>(R.id.bottomArea)");
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L10;
        if (r3 == false) goto L6;
        int r4 = CommonExtensionsKt.d(54).intValue();
    L7:
        r1.height = r4;
        r0.setLayoutParams(r1);
        return;
    L6:
        r4 = f.a;
        goto L7
    L10:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }
}
