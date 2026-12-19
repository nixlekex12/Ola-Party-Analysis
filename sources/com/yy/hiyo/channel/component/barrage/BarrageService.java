package com.yy.hiyo.channel.component.barrage;

import androidx.lifecycle.t;
import com.yy.hiyo.channel.base.service.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class BarrageService implements k {

    @NotNull
    private final t<com.yy.hiyo.channel.base.bean.video.a> a;

    @NotNull
    private final List<k.a> b;

    @NotNull
    private final j c;

    public BarrageService(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = new t();
        this.b = new ArrayList();
        this.c = kotlin.k.b(new BarrageService$barrageModel$2(this));
    }

    public static final /* synthetic */ t f(BarrageService r0) {
        return r0.a;
    }

    public static final /* synthetic */ List g(BarrageService r0) {
        return r0.b;
    }

    private final c h() {
        return (c) this.c.getValue();
    }

    @Override // com.yy.hiyo.channel.base.service.k
    public void a() {
        h().b();
    }

    @Override // com.yy.hiyo.channel.base.service.k
    public void b(@Nullable k.a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.b.contains(r2) == true) goto L8;
        this.b.add(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.k
    public void c(@Nullable k.a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.b.contains(r2) == false) goto L8;
        this.b.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.k
    public void d(@NotNull String r2, @Nullable String r3, @Nullable com.yy.appbase.callback.b<Long> r4) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        if (r3 == null) goto L6;
        h().d(r2, r3, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.k
    @Nullable
    public t<com.yy.hiyo.channel.base.bean.video.a> e(@Nullable com.yy.appbase.callback.b<com.yy.hiyo.channel.base.bean.video.a> r1, boolean r2) {
        if (r2 == false) goto L5;
        h().c(r1);
    L5:
        return this.a;
    }

    @Override // com.yy.hiyo.channel.base.service.k
    public void onDestroy() {
        this.b.clear();
        h().e();
    }
}
