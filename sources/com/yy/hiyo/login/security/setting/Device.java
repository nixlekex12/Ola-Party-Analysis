package com.yy.hiyo.login.security.setting;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class Device extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String id;

    @KvoFieldAnnotation(name = "isMain")
    private boolean isMain;
    private long loginAt;

    @NotNull
    private String name;

    @NotNull
    private String type;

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

    public Device() {
        this(null, null, 0, null, 15, null);
    }

    public Device(@NotNull String r2, @NotNull String r3, long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r6, "type");
        this.id = r2;
        this.name = r3;
        this.loginAt = r4;
        this.type = r6;
    }

    public /* synthetic */ Device(String r5, String r6, long r7, String r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L5;
        String r12 = "";
    L7:
        if ((r10 & 2) == 0) goto L9;
        String r1 = "";
    L11:
        if ((r10 & 4) == 0) goto L13;
        r7 = 0;
    L13:
        long r2 = r7;
        if ((r10 & 8) == 0) goto L16;
        String r13 = "";
    L17:
        this(r12, r1, r2, r13);
        return;
    L16:
        r13 = r9;
        goto L17
    L9:
        r1 = r6;
        goto L11
    L5:
        r12 = r5;
        goto L7
    }

    public static /* synthetic */ Device copy$default(Device r3, String r4, String r5, long r6, String r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.id;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r5 = r3.name;
    L8:
        String r11 = r5;
        if ((r9 & 4) == 0) goto L11;
        r6 = r3.loginAt;
    L11:
        long r0 = r6;
        if ((r9 & 8) == 0) goto L14;
        r8 = r3.type;
    L14:
        String r7 = r4;
        return r3.copy(r7, r11, r0, r8);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final long component3() {
        return this.loginAt;
    }

    @NotNull
    public final String component4() {
        return this.type;
    }

    @NotNull
    public final Device copy(@NotNull String r8, @NotNull String r9, long r10, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r8, "id");
        Intrinsics.checkNotNullParameter(r9, "name");
        Intrinsics.checkNotNullParameter(r12, "type");
        return new Device(r8, r9, r10, r12);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Device) == true) goto L8;
        return false;
    L8:
        Device r9 = (Device) r8;
        if (Intrinsics.c(this.id, r9.id) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.name, r9.name) == true) goto L15;
        return false;
    L15:
        if (this.loginAt == r9.loginAt) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.type, r9.type) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final long getLoginAt() {
        return this.loginAt;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.loginAt)) * 31) + this.type.hashCode();
    }

    public final boolean isMain() {
        return this.isMain;
    }

    public final boolean isValid() {
        if (this.id.length() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void setId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.id = r2;
    }

    public final void setLoginAt(long r1) {
        this.loginAt = r1;
    }

    public final void setMain(boolean r2) {
        setValue("isMain", Boolean.valueOf(r2));
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.name = r2;
    }

    public final void setType(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.type = r2;
    }

    @NotNull
    public String toString() {
        return "Device(id=" + this.id + ", name=" + this.name + ", loginAt=" + this.loginAt + ", type=" + this.type + ')';
    }
}
