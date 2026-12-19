package com.hago.android.discover.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class DiscoverRevenueBlockData extends com.yy.base.event.kvo.e implements m {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "revenue_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<i> revenueList;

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

    public DiscoverRevenueBlockData() {
        this.revenueList = new com.yy.base.event.kvo.list.a(this, "revenue_list");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<i> getRevenueList() {
        return this.revenueList;
    }
}
