package com.duowan.hago.virtualscenelist.base.data;

import android.view.View;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.yy.framework.core.ui.dialog.frame.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: com.duowan.hago.virtualscenelist.base.data.a$a, reason: collision with other inner class name */
    public interface InterfaceC0263a {

        /* JADX INFO: renamed from: com.duowan.hago.virtualscenelist.base.data.a$a$a, reason: collision with other inner class name */
        public static final class C0264a {
            public static void a(@NotNull InterfaceC0263a r0, @NotNull Function1<? super Boolean, Unit> r1) {
                Intrinsics.checkNotNullParameter(r1, "callback");
                r1.invoke(Boolean.FALSE);
            }
        }

        @NotNull
        h W();

        void X(@NotNull String r1, @NotNull VirtualSceneListItemInfo r2);

        void Y(@NotNull Function1<? super Boolean, Unit> r1);
    }

    @NotNull
    View getView();
}
