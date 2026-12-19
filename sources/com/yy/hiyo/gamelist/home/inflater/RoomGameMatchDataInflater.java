package com.yy.hiyo.gamelist.home.inflater;

import android.os.Handler;
import android.os.SystemClock;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.inflater.core.AbsModuleDataInflater;
import com.yy.hiyo.gamelist.home.roogamematch.model.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.rec.srv.home.TabTypeEnum;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomGameMatchDataInflater extends AbsModuleDataInflater {
    private volatile boolean c;

    @NotNull
    private final j d;

    @NotNull
    private final List<AItemData> e;
    private long f;

    @NotNull
    private final j g;

    @NotNull
    private final Object h;

    public RoomGameMatchDataInflater() {
        this.d = k.b(RoomGameMatchDataInflater$roomGameMatchModel$2.INSTANCE);
        this.e = new ArrayList();
        this.g = k.b(RoomGameMatchDataInflater$handler$2.INSTANCE);
        this.h = new Object();
    }

    public static /* synthetic */ void k(RoomGameMatchDataInflater r0) {
        t(r0);
    }

    public static final /* synthetic */ List l(RoomGameMatchDataInflater r0) {
        return r0.e;
    }

    public static final /* synthetic */ void m(RoomGameMatchDataInflater r0, List r1) {
        r0.j(r1);
    }

    public static final /* synthetic */ void n(RoomGameMatchDataInflater r0, long r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void o(RoomGameMatchDataInflater r0, boolean r1) {
        r0.c = r1;
    }

    private final Handler p() {
        return (Handler) this.g.getValue();
    }

    private final c q() {
        return (c) this.d.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void r() {
        if (this.c == true) goto L6;
        this.c = true;
        q().g(new RoomGameMatchDataInflater$inflateNewData$1(this), new Object[0]);
        return;
    }

    private final void s(long r6) {
        p().removeCallbacksAndMessages(this.h);
        p().postAtTime(new a(this), this.h, SystemClock.uptimeMillis() + r6);
    }

    private static final void t(RoomGameMatchDataInflater r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.i() == false) goto L6;
        r2.r();
        r2.s(180000);
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.inflater.core.a
    public boolean a(@NotNull AModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, "moduleData");
        if (r2.typeEnum != TabTypeEnum.TabFindPlayedUsers) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.inflater.core.AbsModuleDataInflater, com.yy.hiyo.gamelist.home.inflater.core.a
    public void c(@NotNull AModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, "moduleData");
        super.c(r2);
        r();
    }

    @Override // com.yy.hiyo.gamelist.home.inflater.core.AbsModuleDataInflater, com.yy.hiyo.gamelist.home.inflater.core.a
    public void d() {
        super.d();
        p().removeCallbacksAndMessages(this.h);
    }

    @Override // com.yy.hiyo.gamelist.home.inflater.core.AbsModuleDataInflater, com.yy.hiyo.gamelist.home.inflater.core.a
    public void e() {
        super.e();
        s(Math.max((this.f + 180000) - System.currentTimeMillis(), 0));
    }

    @Override // com.yy.hiyo.gamelist.home.inflater.core.AbsModuleDataInflater, com.yy.hiyo.gamelist.home.inflater.core.a
    public void f(@NotNull AModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, "moduleData");
        super.f(r2);
        List<AItemData> r3 = r2.itemList;
        r3.clear();
        r3.addAll(this.e);
    }
}
