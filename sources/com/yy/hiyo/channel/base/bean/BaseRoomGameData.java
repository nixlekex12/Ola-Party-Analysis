package com.yy.hiyo.channel.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseRoomGameData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final Map<String, String> bgMap;

    @KvoFieldAnnotation(name = "game_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<Object> mGameList;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {

        @Nullable
        private final Object a;

        @NotNull
        private final String b;

        public b(@Nullable Object r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.ICON);
            this.a = r2;
            this.b = r3;
        }

        @Nullable
        public final Object a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            Object r0 = this.a;
            if (r0 != null) goto L5;
            int r1 = 0;
        L7:
            return (r1 * 31) + this.b.hashCode();
        L5:
            r1 = r0.hashCode();
            goto L7
        }

        @NotNull
        public String toString() {
            return "GameData(gInfo=" + this.a + ", icon=" + this.b + ')';
        }
    }

    static {
        Companion = new a(null);
    }

    public BaseRoomGameData() {
        this.mGameList = new com.yy.base.event.kvo.list.a(this, "game_list");
        this.bgMap = new LinkedHashMap();
    }

    @NotNull
    public final Map<String, String> getBgMap() {
        return this.bgMap;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Object> getMGameList() {
        return this.mGameList;
    }

    public final void reset() {
        this.mGameList.d(new ArrayList());
    }
}
