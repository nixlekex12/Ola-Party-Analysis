package com.yy.hiyo.plugintools.base.budredhead;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.plugintools.base.common.ToolSeatData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class BudRedheadModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "key_bud_redhead_cp_type")
    private boolean isCpType;
    private boolean isManager;

    @NotNull
    private final BudRedheadPunishmentData punishmentData;

    @NotNull
    private final ToolSeatData seatData;

    @KvoFieldAnnotation(name = "key_bud_redhead_status")
    private int status;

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

    public BudRedheadModuleData() {
        this.status = STATUS.NONE.getValue();
        this.seatData = new ToolSeatData();
        this.punishmentData = new BudRedheadPunishmentData();
    }

    @NotNull
    public final BudRedheadPunishmentData getPunishmentData() {
        return this.punishmentData;
    }

    @NotNull
    public final ToolSeatData getSeatData() {
        return this.seatData;
    }

    public final int getStatus() {
        return this.status;
    }

    public final boolean isCpType() {
        return this.isCpType;
    }

    public final boolean isManager() {
        return this.isManager;
    }

    public final void reset() {
        this.isManager = false;
        setCpType(false);
        setStatus(STATUS.NONE.getValue());
        this.seatData.reset();
        this.punishmentData.reset();
    }

    public final void setCpType(boolean r2) {
        setValue("key_bud_redhead_cp_type", Boolean.valueOf(r2));
    }

    public final void setManager(boolean r1) {
        this.isManager = r1;
    }

    public final void setStatus(int r2) {
        setValue("key_bud_redhead_status", Integer.valueOf(r2));
    }

    @NotNull
    public String toString() {
        return "status = " + this.status + ", seatData = " + this.seatData + ", punishmentData = " + this.punishmentData + ", isCpType " + this.isCpType;
    }
}
