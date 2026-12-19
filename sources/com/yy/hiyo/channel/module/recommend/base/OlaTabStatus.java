package com.yy.hiyo.channel.module.recommend.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class OlaTabStatus extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "focusTabEvent")
    @Nullable
    private d focusTabEvent;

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

    public OlaTabStatus() {
    }

    @Nullable
    public final d getFocusTabEvent() {
        return this.focusTabEvent;
    }

    public final void setFocusTabEvent(@Nullable d r2) {
        setValue("focusTabEvent", r2);
    }
}
