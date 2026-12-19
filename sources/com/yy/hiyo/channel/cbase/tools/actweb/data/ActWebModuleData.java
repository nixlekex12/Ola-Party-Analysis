package com.yy.hiyo.channel.cbase.tools.actweb.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.wallet.base.bean.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ActWebModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_all_act")
    @NotNull
    private final com.yy.base.event.kvo.list.a<c> allActWebData;

    @KvoFieldAnnotation(name = "kvo_room_right")
    @NotNull
    private final com.yy.base.event.kvo.list.a<c> roomRightData;

    @KvoFieldAnnotation(name = "kvo_scroll_act")
    @NotNull
    private final com.yy.base.event.kvo.list.a<c> scrollActData;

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

    public ActWebModuleData() {
        this.roomRightData = new com.yy.base.event.kvo.list.a(this, "kvo_room_right");
        this.scrollActData = new com.yy.base.event.kvo.list.a(this, "kvo_scroll_act");
        this.allActWebData = new com.yy.base.event.kvo.list.a(this, "kvo_all_act");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<c> getAllActWebData() {
        return this.allActWebData;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<c> getRoomRightData() {
        return this.roomRightData;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<c> getScrollActData() {
        return this.scrollActData;
    }
}
