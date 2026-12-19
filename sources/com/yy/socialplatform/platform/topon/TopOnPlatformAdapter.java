package com.yy.socialplatform.platform.topon;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.socialplatform.platform.topon.ad.TopOnAdManager;
import com.yy.socialplatformbase.a;
import com.yy.socialplatformbase.callback.c;
import com.yy.socialplatformbase.callback.i;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TopOnPlatformAdapter extends a {

    @NotNull
    private final j d;

    public TopOnPlatformAdapter(@NotNull final Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.d = k.b(new TopOnPlatformAdapter$topOnAdManager$2(r2));
    }

    private final TopOnAdManager B() {
        return (TopOnAdManager) this.d.getValue();
    }

    @Override // com.yy.socialplatformbase.a
    public void a(@Nullable String r2, int r3, @Nullable a.b r4, @Nullable com.yy.socialplatformbase.callback.a r5) {
        B().f(r2, r3, r4, r5);
    }

    @Override // com.yy.socialplatformbase.a
    @NotNull
    public String g() {
        return "com.anythink.sdk";
    }

    @Override // com.yy.socialplatformbase.a
    public boolean n(@Nullable com.yy.socialplatformbase.data.a r2) {
        return B().i(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public void o(@Nullable String r9, @Nullable com.yy.socialplatformbase.data.a r10, int r11, @Nullable ViewGroup r12, @Nullable c r13, int r14, @Nullable a.b r15) {
        B().j(r9, r10, r11, r12, r13, r14, r15);
    }

    @Override // com.yy.socialplatformbase.a
    public void p(@Nullable i r1) {
    }

    @Override // com.yy.socialplatformbase.a
    public void q() {
    }
}
