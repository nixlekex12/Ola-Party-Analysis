package com.yy.hiyo.channel.plugins.voiceroom.seat.virtualgame;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.tools.c;
import com.yy.hiyo.channel.component.seat.b;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.i;
import com.yy.hiyo.channel.component.seat.k;
import com.yy.hiyo.mvp.base.e;
import com.yy.hiyo.mvp.base.f;
import com.yy.weight.YYPlaceHolderView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements b {

    @NotNull
    public static final C1671a c = null;

    @NotNull
    private final k.a a;

    @Nullable
    private i b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.voiceroom.seat.virtualgame.a$a, reason: collision with other inner class name */
    public static final class C1671a {
        private C1671a() {
        }

        public /* synthetic */ C1671a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new C1671a(null);
    }

    public a(@NotNull k.a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = r2;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @NotNull
    public Map<Long, Point> F2(boolean r1) {
        return new LinkedHashMap();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void P5(int r1, int r2, @Nullable String r3) {
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void Q4(int r3) {
        m.l("Party3dSeatViewWrapper", "startSpeakingAnimation:" + r3, new Object[0]);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void W7(int r1, @Nullable SeatItem r2) {
    }

    public void a(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.b = r2;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void a1(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void createView(@Nullable Context r1, @Nullable ViewGroup r2) {
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void destroy() {
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ j getChannel() {
        return com.yy.hiyo.channel.component.seat.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        return w0.d(50.0f);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public int getVisibility() {
        return 8;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    @Nullable
    public View k6() {
        return null;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(@NotNull List<SeatItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "seatItems");
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ c m3(YYPlaceHolderView r1) {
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
    public /* bridge */ /* synthetic */ void setPresenter(e r1) {
        a((i) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(e r1) {
        f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r1) {
        return null;
    }
}
