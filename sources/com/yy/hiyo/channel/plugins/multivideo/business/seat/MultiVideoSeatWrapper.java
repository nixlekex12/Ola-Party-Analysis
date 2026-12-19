package com.yy.hiyo.channel.plugins.multivideo.business.seat;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.WorkerThread;
import com.live.party.R;
import com.yy.base.utils.e0;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.multivideo.MultiVideoWatchPresenter;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MultiVideoSeatWrapper implements com.yy.hiyo.channel.component.seat.b {

    @Nullable
    private View a;

    @Nullable
    private MultiVideoSeatPresenter b;

    @Nullable
    private List<com.yy.hiyo.voice.base.bean.i> c;

    @NotNull
    private final a d;

    public static final class a implements com.yy.hiyo.voice.base.channelvoice.g {
        final /* synthetic */ MultiVideoSeatWrapper a;

        a(MultiVideoSeatWrapper r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.voice.base.channelvoice.g
        public void a(@NotNull List<com.yy.hiyo.voice.base.bean.i> r4) {
            Intrinsics.checkNotNullParameter(r4, "layoutInfo");
            MultiVideoSeatWrapper.b(this.a, r4);
            MultiVideoSeatPresenter r5 = MultiVideoSeatWrapper.a(this.a);
            if (r5 == null) goto L6;
            r5.r3(this.a.F2(false), this.a.F2(true));
            return;
        }
    }

    public MultiVideoSeatWrapper() {
        this.d = new a(this);
    }

    public static final /* synthetic */ MultiVideoSeatPresenter a(MultiVideoSeatWrapper r0) {
        return r0.b;
    }

    public static final /* synthetic */ void b(MultiVideoSeatWrapper r0, List r1) {
        r0.c = r1;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @NotNull
    public Map<Long, Point> F2(boolean r7) {
        LinkedHashMap r8 = new LinkedHashMap();
        if (r.f(this.c) == true) goto L12;
        List<com.yy.hiyo.voice.base.bean.i> r0 = this.c;
        Intrinsics.e(r0);
        Iterator<com.yy.hiyo.voice.base.bean.i> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L12;
        com.yy.hiyo.voice.base.bean.i r2 = r1.next();
        if (e0.i() == false) goto L10;
        Long r3 = Long.valueOf(r2.d());
        Point r4 = new Point(r2.f() - (r2.e() / 2), r2.g() + (r2.a() / 2));
    L11:
        r8.put(r3, r4);
        goto L6
    L10:
        r3 = Long.valueOf(r2.d());
        r4 = new Point(r2.f() + (r2.e() / 2), r2.g() + (r2.a() / 2));
    L12:
        return r8;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ void P5(int r1, int r2, String r3) {
        com.yy.hiyo.channel.component.seat.a.c(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void Q4(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void W7(int r1, @Nullable SeatItem r2) {
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void a1(int r1) {
    }

    @Nullable
    public final ViewGroup c() {
        View r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return (ViewGroup) r0.findViewById(R.id.audioSeatContainer);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void createView(@Nullable Context r2, @Nullable ViewGroup r3) {
        this.a = View.inflate(r2, R.layout.view_multivideo_seat, r3);
        MultiVideoSeatPresenter r4 = this.b;
        if (r4 == null) goto L8;
        MultiVideoWatchPresenter r5 = (MultiVideoWatchPresenter) r4.getPresenter(MultiVideoWatchPresenter.class);
        if (r5 == null) goto L9;
        r5.Mf(this.d, false);
        return;
    L9:
        return;
    }

    @Nullable
    public final ViewGroup d() {
        View r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return (ViewGroup) r0.findViewById(R.id.coverContainer);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    @WorkerThread
    public void destroy() {
        MultiVideoSeatPresenter r0 = this.b;
        if (r0 == null) goto L7;
        MultiVideoWatchPresenter r1 = (MultiVideoWatchPresenter) r0.getPresenter(MultiVideoWatchPresenter.class);
        if (r1 == null) goto L7;
        r1.Vf(this.d);
    L7:
        k.w(this, new AnonymousClass1(this));
        this.b = null;
        this.a = null;
    }

    @Nullable
    public final ViewGroup e() {
        View r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return (ViewGroup) r0.findViewById(R.id.multiVideoContainer);
    }

    @Nullable
    public final List<com.yy.hiyo.voice.base.bean.i> f() {
        return this.c;
    }

    public void g(@NotNull com.yy.hiyo.channel.component.seat.i r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.b = (MultiVideoSeatPresenter) r2;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ j getChannel() {
        return com.yy.hiyo.channel.component.seat.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        return 0;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public int getVisibility() {
        return 0;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    @Nullable
    public View k6() {
        return null;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(@Nullable List<SeatItem> r1) {
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ com.yy.hiyo.channel.cbase.tools.c m3(YYPlaceHolderView r1) {
        return com.yy.hiyo.channel.component.seat.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ YYPlaceHolderView n2(int r1) {
        return com.yy.hiyo.channel.component.seat.a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void setOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r1) {
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        g((com.yy.hiyo.channel.component.seat.i) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r1) {
        return null;
    }
}
