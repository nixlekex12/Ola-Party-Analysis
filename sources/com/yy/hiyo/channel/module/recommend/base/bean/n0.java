package com.yy.hiyo.channel.module.recommend.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n0 extends com.yy.appbase.recommend.bean.d {

    @NotNull
    public static final a e = null;

    @NotNull
    private String d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public n0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        super(r2);
        this.d = "";
    }

    @NotNull
    public final String e() {
        return this.d;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    @Override // com.yy.appbase.recommend.bean.d, com.yy.appbase.recommend.bean.c
    @NotNull
    public String toString() {
        return "OfficialChannelBase(id='" + getId() + "', label=" + getLabel() + ", ownerUid=" + getOwnerUid() + ", playerNum=" + getPlayerNum() + ", pluginType=" + getPluginType() + ", officialIcon='" + this.d + "')";
    }
}
