package com.yy.hiyo.im.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.base.f;
import com.yy.hiyo.im.h;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MiniPostView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.im.base.databinding.a d;

    public MiniPostView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.im.base.databinding.a r8 = com.yy.hiyo.im.base.databinding.a.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…PostviewBinding::inflate)");
        this.d = r8;
        r3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.im.base.databinding.a.b(r9, this);
        goto L7
    }

    public MiniPostView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.im.base.databinding.a r9 = com.yy.hiyo.im.base.databinding.a.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Vie…PostviewBinding::inflate)");
        this.d = r9;
        r3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.im.base.databinding.a.b(r10, this);
        goto L7
    }

    private final void r3() {
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@Nullable h r6) {
        if (r6 == null) goto L23;
        int r0 = r6.g();
        if (r0 != 1) goto L6;
        this.d.d.setVisibility(8);
        this.d.b.setText(r6.a());
        this.d.f.setText(f.a.b(r6.h()));
        this.d.c.setImageResource(R.drawable.icon_mini_postview_text);
        return;
    L6:
        if (r0 != 2) goto L8;
        this.d.d.setVisibility(8);
        if (r.e(r6.a()) == false) goto L18;
        YYTextView r1 = this.d.b;
        String r2 = x0.k(R.string.title_im_post_no_content_image);
    L19:
        r1.setText(r2);
        this.d.f.setText(f.a.b(r6.h()));
        RoundImageView r3 = this.d.c;
        StringBuilder r4 = new StringBuilder();
    L20:
        r4.append(r6.c());
        r4.append(x1.t(75, true));
        g.Q(r3, r4.toString());
        return;
    L18:
        r1 = this.d.b;
        r2 = r6.a();
        goto L19
    L8:
        if (r0 != 3) goto L25;
        this.d.d.setVisibility(0);
        if (r.e(r6.a()) == false) goto L13;
        YYTextView r5 = this.d.b;
        String r7 = x0.k(R.string.title_im_post_no_content_video);
    L14:
        r5.setText(r7);
        this.d.f.setText(f.a.b(r6.h()));
        r3 = this.d.c;
        r4 = new StringBuilder();
        goto L20
    L13:
        r5 = this.d.b;
        r7 = r6.a();
        goto L14
    L25:
        return;
    }

    public final void setTitleColor(int r2) {
        this.d.b.setTextColor(r2);
    }
}
