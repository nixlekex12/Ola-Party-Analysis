package com.yy.hiyo.channel.module.recommend.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.DrawableRes;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.k1;
import com.yy.base.utils.p;
import com.yy.hiyo.channel.module.recommend.databinding.l2;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class SmallCardView extends AbstractCardView {

    @NotNull
    private final l2 i;

    @JvmOverloads
    public SmallCardView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public SmallCardView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        l2 r8 = l2.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…mallCardBinding::inflate)");
        this.i = r8;
        s3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = l2.b(r9, this);
        goto L7
    }

    public /* synthetic */ SmallCardView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.widget.AbstractCardView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.widget.AbstractCardView
    public void r3(@NotNull com.yy.appbase.recommend.bean.f r7) {
        Intrinsics.checkNotNullParameter(r7, "channel");
        super.r3(r7);
        String r0 = getParseChannelTypeUseCase().a(r7.getPluginType(), r7.getGid());
        if (CommonExtensionsKt.k(r0) == false) goto L5;
        YYTextView r1 = this.i.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvTitle");
        k.Y(r1);
        this.i.f.setText(k1.a(new k1.b[]{new k1.c(p.a(R.drawable.ic_channel_list_channel_member)), new k1.c(' ' + r7.getPlayerNum() + " · " + r0, -1)}));
        return;
    L5:
        YYTextView r8 = this.i.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvTitle");
        k.E(r8);
    }

    public void s3() {
        CircleImageView r0 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivAnchorAvatar");
        setOwnerAvatarView(r0);
        YYTextView r1 = this.i.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvTitle");
        k.H(r1);
    }

    public final void t3(@DrawableRes int r2) {
        this.i.d.setBackgroundResource(r2);
    }

    public final void u3(@DrawableRes int r2) {
        this.i.c.setBackgroundResource(r2);
    }
}
