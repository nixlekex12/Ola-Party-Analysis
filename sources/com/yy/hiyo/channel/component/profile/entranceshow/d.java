package com.yy.hiyo.channel.component.profile.entranceshow;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends com.yy.hiyo.channel.base.service.v {

    @NotNull
    private final WeakReference<EntranceShowPresenter> c;

    @NotNull
    private final WeakReference<ArrayList<Runnable>> d;

    @NotNull
    private final WeakReference<LinkedList<com.yy.hiyo.channel.component.profile.entranceshow.data.a>> e;

    @NotNull
    private final com.yy.hiyo.channel.component.profile.entranceshow.data.a f;

    public d(@NotNull WeakReference<EntranceShowPresenter> r2, @NotNull WeakReference<ArrayList<Runnable>> r3, @NotNull WeakReference<LinkedList<com.yy.hiyo.channel.component.profile.entranceshow.data.a>> r4, @NotNull com.yy.hiyo.channel.component.profile.entranceshow.data.a r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        Intrinsics.checkNotNullParameter(r3, "composeQueueEndListener");
        Intrinsics.checkNotNullParameter(r4, "mEntranceShowQueue");
        Intrinsics.checkNotNullParameter(r5, "notify");
        super(r6);
        this.c = r2;
        this.d = r3;
        this.e = r4;
        this.f = r5;
    }

    public static /* synthetic */ void c(Function0 r0) {
        d(r0);
    }

    private static final void d(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$next");
        r1.invoke();
    }

    @Override // com.yy.hiyo.channel.base.service.v
    public void b(@NotNull final Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "next");
        ArrayList<Runnable> r0 = this.d.get();
        if (r0 == null) goto L5;
        r0.add(new c(r3));
    L5:
        LinkedList<com.yy.hiyo.channel.component.profile.entranceshow.data.a> r4 = this.e.get();
        if (r4 == null) goto L8;
        r4.remove(this.f);
    L8:
        EntranceShowPresenter r5 = this.c.get();
        if (r5 == null) goto L12;
        r5.Bg(this.f);
        return;
    }
}
