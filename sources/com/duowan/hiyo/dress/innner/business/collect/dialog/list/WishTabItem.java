package com.duowan.hiyo.dress.innner.business.collect.dialog.list;

import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class WishTabItem extends MallBaseItem {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final c key;

    @NotNull
    private final String tabName;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final WishTabItem a(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "name");
            return new WishTabItem(new c(0, r6), r5);
        }
    }

    static {
        Companion = new a(null);
    }

    public WishTabItem(@NotNull c r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "tabName");
        super(r2);
        this.key = r2;
        this.tabName = r3;
    }

    @Override // com.duowan.hiyo.dress.innner.service.MallBaseItem
    @NotNull
    public c getKey() {
        return this.key;
    }

    @NotNull
    public final String getTabName() {
        return this.tabName;
    }
}
