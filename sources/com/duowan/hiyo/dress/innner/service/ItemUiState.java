package com.duowan.hiyo.dress.innner.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemUiState extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "collected")
    private boolean collected;

    @KvoFieldAnnotation(name = "openAutoRenewal")
    private boolean openAutoRenewal;

    @NotNull
    private final SelectState select;

    @KvoFieldAnnotation(name = "kvo_selectPrice")
    private long selectPrice;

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

    public ItemUiState() {
        this.select = new SelectState();
        this.openAutoRenewal = true;
    }

    public final boolean getCollected() {
        return this.collected;
    }

    public final boolean getOpenAutoRenewal() {
        return this.openAutoRenewal;
    }

    @NotNull
    public final SelectState getSelect() {
        return this.select;
    }

    public final long getSelectPrice() {
        return this.selectPrice;
    }

    public final void setCollected(boolean r2) {
        if (r2 == this.collected) goto L6;
        setValue("collected", Boolean.valueOf(r2));
        return;
    }

    public final void setOpenAutoRenewal(boolean r2) {
        setValue("openAutoRenewal", Boolean.valueOf(r2));
    }

    public final void setSelectPrice(long r4) {
        if (r4 == this.selectPrice) goto L6;
        setValue("kvo_selectPrice", Long.valueOf(r4));
        return;
    }
}
