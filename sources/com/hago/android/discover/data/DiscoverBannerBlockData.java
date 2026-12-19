package com.hago.android.discover.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class DiscoverBannerBlockData extends com.yy.base.event.kvo.e implements m {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "discover_banner")
    @NotNull
    private final com.yy.base.event.kvo.list.a<b> items;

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

    public DiscoverBannerBlockData() {
        this.items = new com.yy.base.event.kvo.list.a(this, "discover_banner");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<b> getItems() {
        return this.items;
    }
}
