package com.yy.hiyo.cp.base.bean;

import biz.UserInfo;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class CpSeatData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_cp_seat_index")
    @NotNull
    private Map<Long, Boolean> cpSeatIndex;

    @KvoFieldAnnotation(name = "jumpUrl")
    @NotNull
    private String jumpUrl;

    @KvoFieldAnnotation(name = "seatCpUser")
    @NotNull
    private List<UserInfo> list;

    @KvoFieldAnnotation(name = "test")
    @NotNull
    private String test;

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

    public CpSeatData() {
        this.cpSeatIndex = new LinkedHashMap();
        this.list = new ArrayList();
        this.test = "";
        this.jumpUrl = "";
    }

    @NotNull
    public final Map<Long, Boolean> getCpSeatIndex() {
        return this.cpSeatIndex;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final List<UserInfo> getList() {
        return this.list;
    }

    @NotNull
    public final String getTest() {
        return this.test;
    }

    public final void reset() {
        setTest("");
        setJumpUrl("");
        this.cpSeatIndex.clear();
    }

    public final void setCpSeatIndex(@NotNull Map<Long, Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_cp_seat_index", r2);
    }

    public final void setJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("jumpUrl", r2);
    }

    public final void setList(@NotNull List<UserInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("seatCpUser", r2);
    }

    public final void setTest(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("test", r2);
    }
}
