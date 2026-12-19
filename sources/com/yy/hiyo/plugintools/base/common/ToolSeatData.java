package com.yy.hiyo.plugintools.base.common;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ToolSeatData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "key_select_all")
    private boolean selectAll;

    @KvoFieldAnnotation(name = "key_select_seat_index")
    @NotNull
    private com.yy.base.event.kvo.list.a<Integer> selectSeatList;

    @KvoFieldAnnotation(name = "key_select_seat_up")
    private boolean selectedSeatUp;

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

    public ToolSeatData() {
        this.selectSeatList = new com.yy.base.event.kvo.list.a(this, "key_select_seat_index");
        this.selectedSeatUp = true;
    }

    public final boolean getSelectAll() {
        return this.selectAll;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Integer> getSelectSeatList() {
        return this.selectSeatList;
    }

    public final boolean getSelectedSeatUp() {
        return this.selectedSeatUp;
    }

    public final void reset() {
        setSelectAll(false);
        this.selectSeatList.clear();
    }

    public final void setSelectAll(boolean r2) {
        setValue("key_select_all", Boolean.valueOf(r2));
    }

    public final void setSelectSeatList(@NotNull com.yy.base.event.kvo.list.a<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.selectSeatList = r2;
    }

    public final void setSelectedSeatUp(boolean r2) {
        setValue("key_select_seat_up", Boolean.valueOf(r2));
    }

    @NotNull
    public String toString() {
        return "selectAll = " + this.selectAll + ", selectSeatList = " + this.selectSeatList + ", ";
    }
}
