package com.yy.hiyo.emotion.base.container;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.emotion.base.container.page.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class EmotionBean extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "key_red_dot")
    private boolean isRedDot;

    @NotNull
    private final c pageEntity;

    @KvoFieldAnnotation(name = "key_selected_index")
    @Nullable
    private c selectedPageEntity;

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

    public EmotionBean(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "pageEntity");
        this.pageEntity = r2;
    }

    @NotNull
    public final c getPageEntity() {
        return this.pageEntity;
    }

    @Nullable
    public final c getSelectedPageEntity() {
        return this.selectedPageEntity;
    }

    public final boolean isRedDot() {
        return this.isRedDot;
    }

    public final void setRedDot(boolean r2) {
        setValue("key_red_dot", Boolean.valueOf(r2));
    }

    public final void setSelectedPageEntity(@Nullable c r2) {
        setValue("key_selected_index", r2);
    }
}
