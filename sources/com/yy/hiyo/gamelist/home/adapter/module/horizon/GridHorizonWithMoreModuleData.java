package com.yy.hiyo.gamelist.home.adapter.module.horizon;

import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class GridHorizonWithMoreModuleData extends AModuleData {
    private final boolean enableMoreOverDrag;
    private final int row;

    /* JADX WARN: Multi-variable type inference failed */
    public GridHorizonWithMoreModuleData() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(0, r0, 3, null);
    }

    public GridHorizonWithMoreModuleData(int r1, boolean r2) {
        this.row = r1;
        this.enableMoreOverDrag = r2;
    }

    public /* synthetic */ GridHorizonWithMoreModuleData(int r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 3;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = false;
    L8:
        this(r1, r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        return this.row;
    }

    public final boolean getEnableMoreOverDrag() {
        return this.enableMoreOverDrag;
    }

    public final int getRow() {
        return this.row;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    @Nullable
    public AModuleData morePageData() {
        return null;
    }
}
