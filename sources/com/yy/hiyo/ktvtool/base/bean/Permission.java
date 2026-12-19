package com.yy.hiyo.ktvtool.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class Permission extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_has_choose_song_permission")
    private boolean hasChoose;

    @KvoFieldAnnotation(name = "kvo_has_skip_permission")
    private boolean hasSkip;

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

    public Permission() {
    }

    public final boolean getHasChoose() {
        return this.hasChoose;
    }

    public final boolean getHasSkip() {
        return this.hasSkip;
    }

    public final void setHasChoose(boolean r2) {
        setValue("kvo_has_choose_song_permission", Boolean.valueOf(r2));
    }

    public final void setHasSkip(boolean r2) {
        setValue("kvo_has_skip_permission", Boolean.valueOf(r2));
    }
}
