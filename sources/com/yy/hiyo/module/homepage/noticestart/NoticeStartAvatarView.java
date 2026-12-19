package com.yy.hiyo.module.homepage.noticestart;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x1;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class NoticeStartAvatarView extends YYConstraintLayout {
    private RoundImageView d;

    public NoticeStartAvatarView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public NoticeStartAvatarView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View r5 = View.inflate(r2, R.layout.notice_start_avatar_layout, this).findViewById(R.id.avatarIv);
        Intrinsics.checkNotNullExpressionValue(r5, "mView.findViewById(R.id.avatarIv)");
        this.d = (RoundImageView) r5;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setAvatar(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "avatar");
        RoundImageView r0 = this.d;
        if (r0 != null) goto L5;
        Intrinsics.x("avatarIv");
        r0 = null;
    L5:
        g.Q(r0, r3 + x1.s(75));
    }
}
