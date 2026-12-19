package com.duowan.hago.virtualscene.list.module;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final com.yy.yylite.commonbase.hiido.a a(@NotNull String r3, @NotNull String r4, @Nullable Integer r5) {
            Intrinsics.checkNotNullParameter(r3, "functionId");
            Intrinsics.checkNotNullParameter(r4, "sceneId");
            com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("60131070").p("function_id", r3).p("game_id", r4);
            if (r5 == null) goto L5;
            r5.intValue();
            r6.p("source", r5.toString());
        L5:
            Intrinsics.checkNotNullExpressionValue(r6, "event");
            return r6;
        }
    }

    static {
        a = new a(null);
    }
}
