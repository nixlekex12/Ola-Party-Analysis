package com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank;

import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class TagCreatorHolder {

    @NotNull
    private final YYPlaceHolderView a;
    private final String b;

    @Nullable
    private RecycleImageView c;

    @Nullable
    private YYTextView d;

    @NotNull
    private final kotlin.j e;

    public TagCreatorHolder(@NotNull YYPlaceHolderView r2) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        this.a = r2;
        this.b = x1.s(75);
        this.e = kotlin.k.b(new TagCreatorHolder$holderBinding$2(this));
    }

    public static /* synthetic */ void a(Function1 r0, long r1, View r3) {
        e(r0, r1, r3);
    }

    public static final /* synthetic */ YYPlaceHolderView b(TagCreatorHolder r0) {
        return r0.a;
    }

    private final com.yy.hiyo.bbs.databinding.b c() {
        return (com.yy.hiyo.bbs.databinding.b) this.e.getValue();
    }

    private static final void e(Function1 r0, long r1, View r3) {
        Intrinsics.checkNotNullParameter(r0, "$onAvatarClick");
        r0.invoke(Long.valueOf(r1));
    }

    public final void d(int r3, final long r4, @Nullable String r6, @Nullable String r7, @NotNull final Function1<? super Long, Unit> r8) {
        Intrinsics.checkNotNullParameter(r8, "onAvatarClick");
        if (r4 > 0) goto L5;
        View r5 = this.a.getContentView();
        if (r5 == null) goto L29;
        com.yy.weight.extensions.k.E(r5);
        return;
    L29:
        return;
    L5:
        if (this.a.f() == true) goto L7;
        YYLinearLayout r9 = c().b();
        Intrinsics.checkNotNullExpressionValue(r9, "holderBinding.root");
        this.a.c(r9);
        this.c = c().b;
        this.d = c().c;
    L7:
        com.yy.weight.extensions.k.J(this.a);
        if (r6 == null) goto L12;
        RecycleImageView r10 = this.c;
        if (r10 == null) goto L12;
        com.yy.weight.extensions.k.t(r10, r6 + this.b, R.drawable.icon_avatar_default_female);
    L12:
        if (r7 == null) goto L17;
        YYTextView r11 = this.d;
        if (r11 == null) goto L17;
        r11.setText(r7);
    L17:
        View r12 = this.a.getContentView();
        if (r12 == null) goto L20;
        r12.setOnClickListener(new c(r8, r4));
    L20:
        View r13 = this.a.getContentView();
        if (r13 == null) goto L27;
        com.yy.weight.extensions.k.Y(r13);
        return;
    }
}
