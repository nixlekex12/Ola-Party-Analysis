package com.yy.hiyo.wallet.base.revenue.gift.bean;

import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class GiftExpandInfo {

    @NotNull
    public static final b b = null;

    @NotNull
    private final ArrayList<GiftPanelTabInfo> a;

    @DontProguardClass
    public static final class GiftPanelTabInfo {

        @Nullable
        private String tabId;

        @Nullable
        private String tabName;

        public GiftPanelTabInfo() {
            this.tabId = "0";
            this.tabName = "";
        }

        @Nullable
        public final String getTabId() {
            return this.tabId;
        }

        @Nullable
        public final String getTabName() {
            return this.tabName;
        }

        public final void setTabId(@Nullable String r1) {
            this.tabId = r1;
        }

        public final void setTabName(@Nullable String r1) {
            this.tabName = r1;
        }

        @NotNull
        public String toString() {
            return "tabId:" + this.tabId + ", tabName:" + this.tabName;
        }
    }

    @SourceDebugExtension
    public static final class a {

        @NotNull
        private ArrayList<GiftPanelTabInfo> a;

        public a() {
            this.a = new ArrayList();
        }

        @NotNull
        public final GiftExpandInfo a() {
            return new GiftExpandInfo(this.a);
        }

        @NotNull
        public final a b(@NotNull ArrayList<GiftPanelTabInfo> r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.a = r2;
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new b(null);
    }

    public GiftExpandInfo(@NotNull ArrayList<GiftPanelTabInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "giftTabList");
        this.a = r2;
    }

    @NotNull
    public final ArrayList<GiftPanelTabInfo> a() {
        return this.a;
    }
}
