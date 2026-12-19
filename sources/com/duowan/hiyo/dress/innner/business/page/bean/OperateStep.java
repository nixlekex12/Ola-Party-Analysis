package com.duowan.hiyo.dress.innner.business.page.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class OperateStep<T> extends e {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private T lastSaveInfo;
    private final int limit;

    @KvoFieldAnnotation(name = "stepIndex")
    private int stepIndex;

    @NotNull
    private final List<T> stepList;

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

    public OperateStep() {
        this(0, 1, null);
    }

    public OperateStep(int r1) {
        this.limit = r1;
        this.stepList = new ArrayList();
        this.stepIndex = -1;
    }

    public /* synthetic */ OperateStep(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 10;
    L5:
        this(r1);
    }

    private final void checkLimitStep() {
        if (this.stepList.size() <= this.limit) goto L9;
        int r0 = this.stepList.size() - this.limit;
        removeInRange(-1, r0 - 1);
        int r1 = this.stepIndex;
        if (r1 >= r0) goto L7;
        setStepIndex(0);
        return;
    L7:
        setStepIndex(r1 - r0);
        return;
    }

    private final void removeInRange(int r2, int r3) {
        if (r2 <= r3) goto L4;
        return;
    L4:
        if (r3 >= 0) goto L6;
    L7:
        r3 = this.stepList.size() - 1;
    L9:
        if (r3 <= (-1)) goto L12;
        if (r3 <= r2) goto L16;
        this.stepList.remove(r3);
        r3 = r3 - 1;
        goto L9
    L16:
        return;
    L12:
        return;
    L6:
        if (r3 < this.stepList.size()) goto L9;
        goto L7
    }

    static /* synthetic */ void removeInRange$default(OperateStep r0, int r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = -1;
    L5:
        r0.removeInRange(r1, r2);
    }

    private final void setStepIndex(int r2) {
        setValue("stepIndex", Integer.valueOf(r2));
    }

    public final void addStep(T r5) {
        if (this.stepIndex >= (this.stepList.size() - 1)) goto L5;
        removeInRange$default(this, this.stepIndex, 0, 2, null);
    L5:
        this.stepList.add(r5);
        setStepIndex(this.stepList.size() - 1);
        checkLimitStep();
    }

    public final boolean back(T r4) {
        int r0 = this.stepIndex;
        if (r0 != 0) goto L5;
        return false;
    L5:
        setStepIndex(r0 - 1);
        this.stepList.set(this.stepIndex, r4);
        if (this.stepIndex <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    public final void clear() {
        this.stepList.clear();
        setStepIndex(-1);
    }

    @Nullable
    public final T getCurrent() {
        if (this.stepList.isEmpty() == false) goto L7;
        return null;
    L7:
        return (T) r.k0(this.stepList, this.stepIndex);
    }

    @Nullable
    public final T getLast() {
        int r0 = this.stepIndex;
        if (r0 > 0) goto L7;
        return null;
    L7:
        return this.stepList.get(r0 - 1);
    }

    @Nullable
    public final T getLastSaveInfo() {
        return this.lastSaveInfo;
    }

    @Nullable
    public final T getNext() {
        if (this.stepIndex < (this.stepList.size() - 1)) goto L7;
        return null;
    L7:
        return this.stepList.get(this.stepIndex + 1);
    }

    public final boolean hadChanged() {
        T r0 = getCurrent();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (Intrinsics.c(r0, this.lastSaveInfo) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean isEmpty() {
        return this.stepList.isEmpty();
    }

    public final void onSaveSuccess(T r1) {
        this.lastSaveInfo = r1;
    }

    public final boolean recover(T r5) {
        if (this.stepIndex != (this.stepList.size() - 1)) goto L5;
        return false;
    L5:
        setStepIndex(this.stepIndex + 1);
        this.stepList.set(this.stepIndex, r5);
        if (this.stepIndex < (this.stepList.size() - 1)) goto L10;
        return false;
    L10:
        return true;
    }

    public final void replaceCurrent(T r3) {
        if (this.stepIndex < 0) goto L8;
        int r0 = this.stepList.size() - 1;
        int r1 = this.stepIndex;
        if (r0 != r1) goto L9;
        this.stepList.set(r1, r3);
        return;
    L9:
        return;
    }

    public final void setLastSaveInfo(@Nullable T r1) {
        this.lastSaveInfo = r1;
    }
}
