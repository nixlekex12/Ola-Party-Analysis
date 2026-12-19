package com.yy.hiyo.plugintools.common.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SeatIndexHolderData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "key_play_tools_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.cbase.plugintools.a> list;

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

    public SeatIndexHolderData() {
        this.list = new com.yy.base.event.kvo.list.a(this, "key_play_tools_list");
    }

    public final void clean() {
        this.list.clear();
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.cbase.plugintools.a> getList() {
        return this.list;
    }
}
