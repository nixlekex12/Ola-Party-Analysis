package com.yy.hiyo.festival.screen.setting.text;

import androidx.annotation.ColorInt;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class TextColorBean extends e {

    @NotNull
    public static final a Companion = null;
    private final int color;

    @KvoFieldAnnotation(name = "kvo_is_locked")
    private boolean isLocked;

    @KvoFieldAnnotation(name = "kvo_is_selected")
    private boolean isSelected;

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

    public TextColorBean(@ColorInt int r1) {
        this.color = r1;
    }

    public final int getColor() {
        return this.color;
    }

    public final boolean isLocked() {
        return this.isLocked;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setLocked(boolean r2) {
        setValue("kvo_is_locked", Boolean.valueOf(r2));
    }

    public final void setSelected(boolean r2) {
        setValue("kvo_is_selected", Boolean.valueOf(r2));
    }
}
