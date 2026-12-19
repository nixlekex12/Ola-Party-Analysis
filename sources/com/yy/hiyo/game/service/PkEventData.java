package com.yy.hiyo.game.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ymicro.api.pkgameactivity.DanInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class PkEventData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;
    private int coinsForPk;

    @KvoFieldAnnotation(name = "levels")
    @NotNull
    private Map<Integer, DanInfo> levels;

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

    public PkEventData() {
        this.levels = j0.h();
    }

    public final int getCoinsForPk() {
        return this.coinsForPk;
    }

    @NotNull
    public final Map<Integer, DanInfo> getLevels() {
        return this.levels;
    }

    public final void setCoinsForPk(int r1) {
        this.coinsForPk = r1;
    }

    public final void setLevels(@NotNull Map<Integer, DanInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("levels", r2);
    }
}
