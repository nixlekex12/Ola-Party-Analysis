package com.yy.hiyo.bbs.bussiness.post.postdetail.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.channel.base.h;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PostDetailGuideView extends YYLinearLayout {
    private int a;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.f b;

    @NotNull
    private final j c;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface Type {
    }

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ PostDetailGuideView a;

        a(PostDetailGuideView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            PostDetailGuideView.u(this.a).c.A();
            u.X(PostDetailGuideView.z(this.a), 5000);
        }
    }

    @JvmOverloads
    public PostDetailGuideView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.bbs.databinding.f r7 = com.yy.hiyo.bbs.databinding.f.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.b = r7;
        this.c = k.b(new PostDetailGuideView$mHideRunnable$2(this));
        setOnClickListener(new e(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.bbs.databinding.f.c(r8, this, true);
        goto L7
    }

    private final Runnable getMHideRunnable() {
        return (Runnable) this.c.getValue();
    }

    public static /* synthetic */ void r(PostDetailGuideView r0, View r1) {
        s(r0, r1);
    }

    private static final void s(PostDetailGuideView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.hide();
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.databinding.f u(PostDetailGuideView r0) {
        return r0.b;
    }

    public static final /* synthetic */ Runnable z(PostDetailGuideView r0) {
        return r0.getMHideRunnable();
    }

    public final void A(int r4) {
        this.a = r4;
        com.yy.weight.extensions.k.Y(this);
        com.yy.hiyo.dyres.inner.d r5 = e1.u;
        if (this.a != 0) goto L5;
        YYTextView r0 = this.b.b;
        int r1 = R.string.title_swipe_left_person;
    L6:
        r0.setText(x0.k(r1));
        DyResLoader r2 = DyResLoader.a;
        YYSvgaImageView r3 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r5, "resource");
        r2.k(r3, r5, new a(this));
        return;
    L5:
        r5 = h.k;
        r0 = this.b.b;
        r1 = R.string.bbs_post_detail_guide_slide_up_tips;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hide() {
        u.Z(getMHideRunnable());
        this.b.c.I();
        setVisibility(8);
    }
}
