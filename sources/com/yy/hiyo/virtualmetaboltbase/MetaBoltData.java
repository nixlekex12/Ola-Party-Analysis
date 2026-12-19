package com.yy.hiyo.virtualmetaboltbase;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class MetaBoltData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_data_manager_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<c> managerList;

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

    public MetaBoltData() {
        this.managerList = new com.yy.base.event.kvo.list.a(this, "kvo_data_manager_list");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<c> getManagerList() {
        return this.managerList;
    }

    public final void setManagerList(@NotNull com.yy.base.event.kvo.list.a<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.managerList = r2;
    }
}
