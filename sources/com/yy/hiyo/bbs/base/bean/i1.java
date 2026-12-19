package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.TopicMarkType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i1 extends d1 {

    @NotNull
    public static final a b = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public i1(@NotNull TopicMarkType r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        super(String.valueOf(r2.getValue()), null);
    }
}
