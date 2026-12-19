package com.duowan.hiyo.virtualscene.gamevirtual;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class VirtualSceneGamePlayerData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "player_exit_type")
    private int gameExitType;

    @KvoFieldAnnotation(name = "player_life")
    private int mLife;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public VirtualSceneGamePlayerData() {
        this.mLife = -1;
    }

    public final int getGameExitType() {
        return this.gameExitType;
    }

    public final int getMLife() {
        return this.mLife;
    }

    public final void setGameExitType(int r2) {
        setValue("player_exit_type", Integer.valueOf(r2));
    }

    public final void setMLife(int r2) {
        setValue("player_life", Integer.valueOf(r2));
    }
}
