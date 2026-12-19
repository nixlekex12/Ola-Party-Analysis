package com.yy.hiyo.driftbottlebase;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class DriftData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_unread_uid_lists")
    @NotNull
    private com.yy.base.event.kvo.list.a<Long> unreadUidList;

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

    public DriftData() {
        this.unreadUidList = new com.yy.base.event.kvo.list.a(this, "kvo_unread_uid_lists");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Long> getUnreadUidList() {
        return this.unreadUidList;
    }

    public final void setUnreadUidList(@NotNull com.yy.base.event.kvo.list.a<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.unreadUidList = r2;
    }
}
