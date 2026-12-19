package com.yy.hiyo.gamelist.home.adapter.item.gamegrowth;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.gamelist.base.bean.c;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameGrowthItemData extends AItemData {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "actData")
    @Nullable
    private com.yy.hiyo.gamelist.base.service.gamegrowth.a actData;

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

    public GameGrowthItemData() {
    }

    public final boolean canShowEntry() {
        com.yy.hiyo.gamelist.base.service.gamegrowth.a r0 = this.actData;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.g() != true) goto L7;
        return true;
    }

    @Nullable
    public final com.yy.hiyo.gamelist.base.service.gamegrowth.a getActData() {
        return this.actData;
    }

    public final void setActData(@Nullable com.yy.hiyo.gamelist.base.service.gamegrowth.a r2) {
        setValue("actData", r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20065;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return c.b(this);
    }
}
