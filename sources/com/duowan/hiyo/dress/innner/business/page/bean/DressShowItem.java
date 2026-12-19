package com.duowan.hiyo.dress.innner.business.page.bean;

import com.duowan.hiyo.dress.base.bean.DressUpItem;
import com.duowan.hiyo.dress.base.bean.i;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class DressShowItem extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final DressUpItem id;

    @NotNull
    private final i info;
    private final boolean owned;

    @KvoFieldAnnotation(name = "kvo_selected")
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

    public DressShowItem(@NotNull DressUpItem r2, @NotNull i r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "info");
        this.id = r2;
        this.owned = r4;
    }

    @NotNull
    public final DressUpItem getId() {
        return this.id;
    }

    @NotNull
    public final i getInfo() {
        return null;
    }

    public final boolean getOwned() {
        return this.owned;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final void setSelected(boolean r1) {
        this.selected = r1;
    }

    @NotNull
    public String toString() {
        return "(id=" + this.id + ", selected=" + this.selected + ')';
    }
}
