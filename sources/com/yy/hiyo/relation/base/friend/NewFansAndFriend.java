package com.yy.hiyo.relation.base.friend;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class NewFansAndFriend extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_cp")
    private int cp;

    @KvoFieldAnnotation(name = "fans")
    private int fans;

    @KvoFieldAnnotation(name = "friend")
    private int friend;

    @KvoFieldAnnotation(name = "total")
    private int total;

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

    public NewFansAndFriend(int r1, int r2) {
        this.fans = r1;
        this.friend = r2;
        this.cp = r2;
        setTotal((r1 + r2) + r2);
    }

    private final void setTotal(int r2) {
        setValue("total", Integer.valueOf(r2));
    }

    public final int getCp() {
        return this.cp;
    }

    public final int getFans() {
        return this.fans;
    }

    public final int getFriend() {
        return this.friend;
    }

    public final int getTotal() {
        return this.total;
    }

    public final void setCp(int r2) {
        setValue("kvo_cp", Integer.valueOf(r2));
        setTotal((this.fans + this.friend) + this.cp);
    }

    public final void setFans(int r2) {
        setValue("fans", Integer.valueOf(r2));
        setTotal((this.fans + this.friend) + this.cp);
    }

    public final void setFriend(int r2) {
        setValue("friend", Integer.valueOf(r2));
        setTotal((this.fans + this.friend) + this.cp);
    }
}
