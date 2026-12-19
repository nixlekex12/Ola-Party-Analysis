package com.yy.hiyo.channel.module.recommend.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractCardView extends YYConstraintLayout {
    protected CircleImageView d;
    protected YYTextView f;

    @Nullable
    private YYTextView g;

    @NotNull
    private final j h;

    public AbstractCardView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.h = k.a(LazyThreadSafetyMode.NONE, AbstractCardView$parseChannelTypeUseCase$2.INSTANCE);
    }

    @Nullable
    protected final YYTextView getChannelNameView() {
        return this.g;
    }

    @NotNull
    protected final YYTextView getNumView() {
        YYTextView r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("numView");
        return null;
    }

    @NotNull
    protected final CircleImageView getOwnerAvatarView() {
        CircleImageView r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("ownerAvatarView");
        return null;
    }

    @NotNull
    protected final com.yy.hiyo.channel.module.recommend.v2.domain.a getParseChannelTypeUseCase() {
        return (com.yy.hiyo.channel.module.recommend.v2.domain.a) this.h.getValue();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void r3(@NotNull com.yy.appbase.recommend.bean.f r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        if (r4.getOwnerAvatar().length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L11;
        if (this.d == null) goto L11;
        com.yy.base.imageloader.g.Q(getOwnerAvatarView(), r4.getOwnerAvatar() + x1.s(70));
    L11:
        if (this.f == null) goto L13;
        getNumView().setText(String.valueOf(r4.getPlayerNum()));
    L13:
        YYTextView r1 = this.g;
        if (r1 == null) goto L18;
        r1.setText(r4.getName());
        return;
    L18:
        return;
    L5:
        r0 = false;
        goto L6
    }

    protected final void setChannelNameView(@Nullable YYTextView r1) {
        this.g = r1;
    }

    protected final void setNumView(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    protected final void setOwnerAvatarView(@NotNull CircleImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }
}
