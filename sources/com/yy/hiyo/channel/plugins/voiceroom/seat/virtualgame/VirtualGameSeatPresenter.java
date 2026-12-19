package com.yy.hiyo.channel.plugins.voiceroom.seat.virtualgame;

import android.view.View;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class VirtualGameSeatPresenter extends SeatPresenter<com.yy.hiyo.channel.plugins.voiceroom.seat.virtualgame.a> {

    @NotNull
    public static final a L = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        L = new a(null);
    }

    public VirtualGameSeatPresenter() {
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public /* bridge */ /* synthetic */ b If() {
        return Tg();
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.seat.virtualgame.a Tg() {
        return new com.yy.hiyo.channel.plugins.voiceroom.seat.virtualgame.a(this);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        super.ta(r2);
        r2.setVisibility(8);
        Fg(Tg());
    }
}
