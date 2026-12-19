package com.duowan.hiyo.dress.innner.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.n1;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressGenderView extends YYFrameLayout {

    @NotNull
    private final n1 a;

    @Nullable
    private Function0<Unit> b;

    @JvmOverloads
    public DressGenderView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public DressGenderView(@NotNull Context r7, @Nullable AttributeSet r8, int r9) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, r8, r9);
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r11 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");     // Catch: Exception -> L5
        n1 r12 = n1.b(r11, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(this, Lay…nderViewBinding::inflate)");
        this.a = r12;
        k.k(this, 0, new AnonymousClass1(this), 1, null);
        return;
    L5:
        e = move-exception;
        c.b.a(r10, e);
        LayoutInflater r13 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r12 = n1.b(r13, this);
        goto L7
    }

    public /* synthetic */ DressGenderView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public final void gc(boolean r2, boolean r3) {
        if (r2 == false) goto L4;
        this.a.getRoot().setBackgroundResource(R.drawable.bg_dress_gender_selected);
        YYImageView r4 = this.a.c;
        int r0 = R.drawable.icon_gender_selected;
    L5:
        r4.setImageResource(r0);
        YYImageView r5 = this.a.b;
        if (r3 == false) goto L8;
        int r6 = R.drawable.icon_male_dress;
    L9:
        r5.setImageResource(r6);
        return;
    L8:
        r6 = R.drawable.icon_female_dress;
        goto L9
    L4:
        this.a.getRoot().setBackgroundResource(R.drawable.bg_dress_gender_unselect);
        r4 = this.a.c;
        r0 = 0;
        goto L5
    }

    @Nullable
    public final Function0<Unit> getOnClicked() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setOnClicked(@Nullable Function0<Unit> r1) {
        this.b = r1;
    }
}
