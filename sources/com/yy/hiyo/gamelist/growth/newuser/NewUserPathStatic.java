package com.yy.hiyo.gamelist.growth.newuser;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class NewUserPathStatic {

    @NotNull
    public static final NewUserPathStatic a = null;

    public static final enum CloseType extends Enum<CloseType> {
        private static final /* synthetic */ CloseType[] $VALUES = null;
        public static final CloseType CLICK = null;
        public static final CloseType SLIDE = null;
        public static final CloseType TIMEOUT = null;

        @NotNull
        private final String value;

        private static final /* synthetic */ CloseType[] $values() {
            return new CloseType[]{SLIDE, CLICK, TIMEOUT};
        }

        static {
            SLIDE = new CloseType("SLIDE", 0, "1");
            CLICK = new CloseType("CLICK", 1, "2");
            TIMEOUT = new CloseType("TIMEOUT", 2, "3");
            $VALUES = $values();
        }

        private CloseType(String r1, int r2, String r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static CloseType valueOf(String r1) {
            return (CloseType) Enum.valueOf(CloseType.class, r1);
        }

        public static CloseType[] values() {
            return (CloseType[]) $VALUES.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    static {
        a = new NewUserPathStatic();
    }

    private NewUserPathStatic() {
    }

    public final void a(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "new_guide_layer_click").p("layer_type", "1").p("gid", r5));
    }

    public final void b(@NotNull String r5, @NotNull CloseType r6) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        Intrinsics.checkNotNullParameter(r6, "closeType");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "new_guide_layer_miss").p("layer_type", "1").p("gid", r5).p("close_type", r6.getValue()));
    }

    public final void c(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "new_guide_layer_show").p("layer_type", "1").p("gid", r5));
    }
}
