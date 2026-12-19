package com.yy.hiyo.plugintools.base.budredhead;

import biz.UserInfo;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class BudRedheadPunishmentData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "key_punishment_content")
    @NotNull
    private String content;

    @KvoFieldAnnotation(name = "key_punishment_type")
    private int punishmentType;

    @KvoFieldAnnotation(name = "key_punishment_user")
    @Nullable
    private UserInfo user;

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

    public BudRedheadPunishmentData() {
        this.punishmentType = -1;
        this.content = "";
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final int getPunishmentType() {
        return this.punishmentType;
    }

    @Nullable
    public final UserInfo getUser() {
        return this.user;
    }

    public final void reset() {
        setUser(null);
        setPunishmentType(-1);
        setContent("");
    }

    public final void setContent(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_punishment_content", r2);
    }

    public final void setPunishmentType(int r2) {
        setValue("key_punishment_type", Integer.valueOf(r2));
    }

    public final void setUser(@Nullable UserInfo r2) {
        setValue("key_punishment_user", r2);
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("user = ");
        UserInfo r1 = this.user;
        if (r1 == null) goto L5;
        Long r2 = r1.uid;
    L6:
        r0.append(r2);
        r0.append(", punishmentType = ");
        r0.append(this.punishmentType);
        r0.append(", content = ");
        r0.append(this.content);
        r0.append(", ");
        return r0.toString();
    L5:
        r2 = null;
        goto L6
    }
}
