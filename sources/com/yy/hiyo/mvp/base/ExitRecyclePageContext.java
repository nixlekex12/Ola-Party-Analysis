package com.yy.hiyo.mvp.base;

import android.view.View;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ExitRecyclePageContext extends PageMvpContext {

    @NotNull
    public static final a l = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final PageMvpContext a(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            return new ExitRecyclePageContext(r2);
        }
    }

    static {
        l = new a(null);
    }

    public ExitRecyclePageContext(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2, true);
    }

    @Override // com.yy.hiyo.mvp.base.PageMvpContext, com.yy.hiyo.mvp.base.h
    public void onDestroy() {
        super.onDestroy();
        d().k();
    }
}
