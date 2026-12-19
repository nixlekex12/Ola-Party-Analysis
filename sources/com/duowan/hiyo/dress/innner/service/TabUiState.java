package com.duowan.hiyo.dress.innner.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class TabUiState extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "redPoint")
    private boolean redPoint;

    @NotNull
    private final SelectState select;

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

    public TabUiState() {
        this.select = new SelectState();
    }

    public final boolean getRedPoint() {
        return this.redPoint;
    }

    @NotNull
    public final SelectState getSelect() {
        return this.select;
    }

    public final void setRedPoint(boolean r2) {
        if (r2 == this.redPoint) goto L6;
        setValue("redPoint", Boolean.valueOf(r2));
        return;
    }
}
