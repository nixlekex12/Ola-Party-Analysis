package com.duowan.hiyo.dress.innner.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class SelectState extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "selected")
    private boolean selected;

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

    public SelectState() {
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final void setSelected(boolean r2) {
        if (r2 == this.selected) goto L6;
        setValue("selected", Boolean.valueOf(r2));
        return;
    }

    @NotNull
    public String toString() {
        return "SelectState(selected=" + this.selected + ')';
    }
}
