package com.yy.hiyo.cactivity.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class Theme extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final String id;

    @KvoFieldAnnotation(name = "kvo_is_select")
    private boolean isSelect;

    @KvoFieldAnnotation(name = "kvo_is_name")
    @NotNull
    private final String name;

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

    public Theme(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "name");
        this.id = r2;
        this.name = r3;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setSelect(boolean r2) {
        setValue("kvo_is_select", Boolean.valueOf(r2));
    }
}
