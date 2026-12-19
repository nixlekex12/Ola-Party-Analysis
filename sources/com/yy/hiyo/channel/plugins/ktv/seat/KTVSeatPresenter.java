package com.yy.hiyo.channel.plugins.ktv.seat;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.cbase.e;
import com.yy.hiyo.channel.plugins.ktv.KTVPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.normal.VoiceRoomSeatPresenter;
import com.yy.hiyo.mvp.base.h;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class KTVSeatPresenter extends VoiceRoomSeatPresenter {

    @Nullable
    private com.yy.hiyo.channel.plugins.ktv.guide.b L;
    private long M;

    @Nullable
    private Runnable N;

    @Nullable
    private Runnable O;

    public KTVSeatPresenter() {
    }

    public static /* synthetic */ void Wg(KTVSeatPresenter r0) {
        eh(r0);
    }

    public static /* synthetic */ void Xg(KTVSeatPresenter r0) {
        gh(r0);
    }

    public static /* synthetic */ void Yg(KTVSeatPresenter r0) {
        ah(r0);
    }

    private static final void ah(KTVSeatPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.dh();
        r1.N = null;
    }

    private final void bh() {
        Runnable r0 = this.N;
        if (r0 == null) goto L5;
        u.Z(r0);
        this.N = null;
    L5:
        Runnable r1 = this.O;
        if (r1 == null) goto L9;
        u.Z(r1);
        this.O = null;
        return;
    }

    private final void ch() {
        com.yy.hiyo.channel.plugins.ktv.guide.b r0 = this.L;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        r0.b();
        this.L = null;
        return;
    }

    private final void dh() {
        View r0 = ((KTVPresenter) getPresenter(KTVPresenter.class)).getSongLibView();
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.L != null) goto L7;
        Context r2 = r0.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        this.L = new com.yy.hiyo.channel.plugins.ktv.guide.b(r2);
    L7:
        com.yy.hiyo.channel.plugins.ktv.guide.b r1 = this.L;
        Intrinsics.e(r1);
        r1.c(r0, new b(this));
        e.b.putBoolean("key_ktv_show_select_song", true);
        Runnable r3 = this.O;
        if (r3 == null) goto L10;
        u.Z(r3);
    L10:
        Runnable r4 = new c(this);
        this.O = r4;
        u.X(r4, 10000);
    }

    private static final void eh(KTVSeatPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.bh();
    }

    private static final void gh(KTVSeatPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.ch();
        r1.O = null;
    }

    public final void Zg(@Nullable List<m1> r7) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.cbase.module.ktv.room.b r0 = ((KTVPresenter) getPresenter(KTVPresenter.class)).Ff();
        if (r0 == null) goto L8;
        Boolean r1 = Boolean.valueOf(r0.hasWhiteRoomConfig());
    L10:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L12;
        return;
    L12:
        Runnable r2 = this.N;
        if (r2 == null) goto L16;
        u.Z(r2);
        this.N = null;
    L16:
        if (e.b.getBoolean("key_ktv_show_select_song", false) == false) goto L18;
        return;
    L18:
        if (this.M == 0) goto L43;
        if (r7 != null) goto L22;
        return;
    L22:
        Iterator<T> r8 = r7.iterator();
    L24:
        if (r8.hasNext() == false) goto L30;
        m1 r3 = (m1) r8.next();
        if (e0.c(r3.c) == true) goto L24;
        if (r3.b > 0) goto L24;
        return;
    L30:
        long r4 = SystemClock.elapsedRealtime() - this.M;
        if (r4 < 10000) goto L33;
        dh();
        return;
    L33:
        Runnable r9 = new a(this);
        this.N = r9;
        u.X(r9, 10000 - r4);
        return;
    L43:
        return;
    L8:
        r1 = null;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@Nullable com.yy.hiyo.channel.cbase.context.c<?> r3) {
        super.mo751if(r3);
        this.M = SystemClock.elapsedRealtime();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        ch();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        bh();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(@Nullable List<m1> r1) {
        super.onSeatUpdate(r1);
        Zg(r1);
    }
}
