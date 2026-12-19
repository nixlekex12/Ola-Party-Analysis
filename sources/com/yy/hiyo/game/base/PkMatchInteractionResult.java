package com.yy.hiyo.game.base;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class PkMatchInteractionResult {

    @NotNull
    public static final Companion Companion = null;

    @Nullable
    private Integer action;

    @Nullable
    private Integer panelOpenType;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public PkMatchInteractionResult() {
    }

    @Nullable
    public final Integer getAction() {
        return this.action;
    }

    @Nullable
    public final Integer getPanelOpenType() {
        return this.panelOpenType;
    }

    public final void setAction(@Nullable Integer r1) {
        this.action = r1;
    }

    public final void setPanelOpenType(@Nullable Integer r1) {
        this.panelOpenType = r1;
    }
}
