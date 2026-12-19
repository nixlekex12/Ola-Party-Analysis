package com.yy.im.module.room.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.DrawableRes;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class UserProfileTagLayout extends YYLinearLayout {

    @NotNull
    private final RecycleImageView a;

    @NotNull
    private final YYTextView b;

    @JvmOverloads
    public UserProfileTagLayout(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public UserProfileTagLayout(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View.inflate(r2, R.layout.view_im_user_profile_tag, this);
        setOrientation(0);
        setGravity(17);
        float r5 = 2;
        setPadding(w0.d(r5), w0.d(r5), w0.d(3), w0.d(r5));
        View r6 = findViewById(R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.iv_icon)");
        this.a = (RecycleImageView) r6;
        View r7 = findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.tv_desc)");
        this.b = (YYTextView) r7;
    }

    public /* synthetic */ UserProfileTagLayout(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r(@DrawableRes int r2, @DrawableRes int r3, boolean r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "desc");
        setBackgroundResource(r2);
        this.a.setImageResource(r3);
        YYTextView r6 = this.b;
        if (r4 == false) goto L5;
        com.yy.weight.extensions.k.D(r6, FontUtils.FontType.ROBOTO_BOLD);
        YYTextView r7 = this.b;
        float r8 = 9.0f;
    L6:
        r7.setTextSize(2, r8);
        this.b.setText(r5);
        return;
    L5:
        com.yy.weight.extensions.k.D(r6, FontUtils.FontType.ROBOTO_MEDIUM);
        r7 = this.b;
        r8 = 8.0f;
        goto L6
    }
}
