package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelToolsBean extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "toolsList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<e> list;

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

    public ChannelToolsBean() {
        this.list = new com.yy.base.event.kvo.list.a(this, "toolsList");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<e> getList() {
        return this.list;
    }
}
