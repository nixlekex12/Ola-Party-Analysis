package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TeamUpSeatConfig extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_gid_seat_count")
    private int count;

    @NotNull
    private final String gid;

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

    public TeamUpSeatConfig(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        this.gid = r2;
        this.count = -1;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    public final void setCount(int r2) {
        setValue("kvo_gid_seat_count", Integer.valueOf(r2));
    }
}
