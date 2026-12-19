package com.yy.appbase.service.home;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class PlayTabData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "tab")
    @Nullable
    private PlayTabType tab;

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

    public PlayTabData() {
    }

    @Nullable
    public final PlayTabType getTab() {
        return this.tab;
    }

    public final void setTab(@Nullable PlayTabType r2) {
        setValue("tab", r2);
    }
}
