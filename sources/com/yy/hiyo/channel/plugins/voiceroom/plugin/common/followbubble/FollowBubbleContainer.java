package com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.channel.component.common.dialog.Direction;
import com.yy.hiyo.channel.component.common.dialog.i;
import com.yy.hiyo.channel.component.common.dialog.j;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FollowBubbleContainer implements com.yy.hiyo.mvp.base.g {

    @NotNull
    private final ViewGroup a;

    @Nullable
    private com.yy.hiyo.channel.component.common.dialog.b b;

    public FollowBubbleContainer(@NotNull ViewGroup r2) {
        Intrinsics.checkNotNullParameter(r2, "topLayer");
        this.a = r2;
    }

    public static /* synthetic */ void a(c r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(FollowBubbleContainer r0, c r1, Triple r2) {
        e(r0, r1, r2);
    }

    private final void c() {
        com.yy.hiyo.channel.component.common.dialog.b r0 = this.b;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        this.b = null;
    }

    private static final void e(FollowBubbleContainer r18, final c r19, Triple r20) {
        Intrinsics.checkNotNullParameter(r18, "this$0");
        Intrinsics.checkNotNullParameter(r19, "$presenter");
        if (r20 == null) goto L5;
        View r2 = (View) r20.getFirst();
    L6:
        r18.c();
        if (r2 == null) goto L12;
        Context r4 = r18.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "topLayer.context");
        FollowBubble r3 = new FollowBubble(r4, null, 0, 6, null);
        final long r5 = ((Number) r20.getThird()).longValue();
        r3.gc(r19.getFollowText(), (LiveData) r20.getSecond(), new FollowBubbleContainer$setPresenter$1$1$1(r19, r5));
        r3.setOnClickListener(new b(r19));
        i.a r15 = i.d;
        ViewGroup r6 = r18.a;
        j r11 = new j(0, CommonExtensionsKt.d(-8).intValue());
        View r9 = (View) r20.getFirst();
        com.yy.hiyo.channel.component.common.dialog.b r1 = r15.a(new com.yy.hiyo.channel.component.common.dialog.a(r6, r3, false, true, r3.getBinding().f, r9, Direction.Companion.b(), r11, false, new FollowBubbleContainer$setPresenter$1$1$3(r19), null, 1280, null));
        r18.b = r1;
        if (r1 == null) goto L13;
        r1.show();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r2 = null;
        goto L6
    }

    private static final void f(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$presenter");
        r0.n3();
    }

    public void d(@NotNull final c r4) {
        Intrinsics.checkNotNullParameter(r4, "presenter");
        r4.E6().j(r4.mo770getLifeCycleOwner(), new a(this, r4));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
