package com.yy.hiyo.im.session.recommend;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.ImRecomType;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h {

    public static final class a extends h {

        @NotNull
        public static final a a = null;

        static {
            a = new a();
        }

        private a() {
            super(null);
        }
    }

    public static abstract class b extends h {

        @NotNull
        private final RoomTabItem a;

        @NotNull
        private final String b;
        private final int c;

        public static final class a extends b {
            public a(@NotNull RoomTabItem r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r3, "roomTabItem");
                Intrinsics.checkNotNullParameter(r4, "token");
                super(r3, r4, ImRecomType.IM_RECOM_TYPE_SOCIAL.getValue(), null);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.recommend.h$b$b, reason: collision with other inner class name */
        public static final class C1963b extends b {
            public C1963b(@NotNull RoomTabItem r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r3, "roomTabItem");
                Intrinsics.checkNotNullParameter(r4, "token");
                super(r3, r4, ImRecomType.IM_RECOM_TYPE_EDGE_BALL.getValue(), null);
            }
        }

        public static final class c extends b {
            public c(@NotNull RoomTabItem r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r3, "roomTabItem");
                Intrinsics.checkNotNullParameter(r4, "token");
                super(r3, r4, ImRecomType.IM_RECOM_TYPE_GANG_UP.getValue(), null);
            }
        }

        public static final class d extends b {
            public d(@NotNull RoomTabItem r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r3, "roomTabItem");
                Intrinsics.checkNotNullParameter(r4, "token");
                super(r3, r4, ImRecomType.IM_RECOM_TYPE_HOT.getValue(), null);
            }
        }

        public static final class e extends b {
            public e(@NotNull RoomTabItem r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r3, "roomTabItem");
                Intrinsics.checkNotNullParameter(r4, "token");
                super(r3, r4, ImRecomType.IM_RECOM_TYPE_3D.getValue(), null);
            }
        }

        private b(RoomTabItem r2, String r3, int r4) {
            super(null);
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public /* synthetic */ b(RoomTabItem r1, String r2, int r3, DefaultConstructorMarker r4) {
            this(r1, r2, r3);
        }

        @NotNull
        public final RoomTabItem a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }
    }

    private h() {
    }

    public /* synthetic */ h(DefaultConstructorMarker r1) {
        this();
    }
}
