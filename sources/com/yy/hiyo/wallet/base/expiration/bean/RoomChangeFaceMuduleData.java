package com.yy.hiyo.wallet.base.expiration.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class RoomChangeFaceMuduleData extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String jumpUrl;
    private long localLastMillis;

    @KvoFieldAnnotation(name = "key_select_user")
    @Nullable
    private ChangeFaceUserData selectUserData;
    private long serviceLastSecond;

    @NotNull
    private Map<Long, ChangeFaceUserData> userMap;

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

    public RoomChangeFaceMuduleData() {
        this.userMap = new LinkedHashMap();
        this.jumpUrl = "";
    }

    public final void clean() {
        this.serviceLastSecond = 0;
        this.localLastMillis = 0;
        this.userMap.clear();
        setSelectUserData(null);
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final long getLocalLastMillis() {
        return this.localLastMillis;
    }

    @Nullable
    public final ChangeFaceUserData getSelectUserData() {
        return this.selectUserData;
    }

    public final long getServiceLastSecond() {
        return this.serviceLastSecond;
    }

    @NotNull
    public final Map<Long, ChangeFaceUserData> getUserMap() {
        return this.userMap;
    }

    public final void setJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.jumpUrl = r2;
    }

    public final void setLocalLastMillis(long r1) {
        this.localLastMillis = r1;
    }

    public final void setSelectUserData(@Nullable ChangeFaceUserData r2) {
        setValue("key_select_user", r2);
    }

    public final void setServiceLastSecond(long r1) {
        this.serviceLastSecond = r1;
    }

    public final void setUserMap(@NotNull Map<Long, ChangeFaceUserData> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.userMap = r2;
    }
}
