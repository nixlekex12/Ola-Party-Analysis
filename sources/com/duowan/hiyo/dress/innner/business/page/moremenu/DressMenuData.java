package com.duowan.hiyo.dress.innner.business.page.moremenu;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class DressMenuData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_menus")
    @NotNull
    private final com.yy.base.event.kvo.list.a<DressMenuItemData> menus;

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

    public DressMenuData() {
        this.menus = new com.yy.base.event.kvo.list.a(this, "kvo_menus");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<DressMenuItemData> getMenus() {
        return this.menus;
    }
}
