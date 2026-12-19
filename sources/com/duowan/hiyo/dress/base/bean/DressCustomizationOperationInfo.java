package com.duowan.hiyo.dress.base.bean;

import android.os.SystemClock;
import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class DressCustomizationOperationInfo {

    @Nullable
    private List<DressFaceBSInfo> faceBSList;
    private final long time;
    private int type;

    public DressCustomizationOperationInfo() {
        this(0, 1, null);
    }

    public DressCustomizationOperationInfo(long r1) {
        this.time = r1;
    }

    public /* synthetic */ DressCustomizationOperationInfo(long r1, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = SystemClock.elapsedRealtime();
    L5:
        this(r1);
    }

    @Nullable
    public final List<DressFaceBSInfo> getFaceBSList() {
        return this.faceBSList;
    }

    public final long getTime() {
        return this.time;
    }

    public final int getType() {
        return this.type;
    }

    public final void setFaceBSList(@Nullable List<DressFaceBSInfo> r1) {
        this.faceBSList = r1;
    }

    public final void setType(int r1) {
        this.type = r1;
    }

    @NotNull
    public String toString() {
        return "(time=" + this.time + ')';
    }
}
