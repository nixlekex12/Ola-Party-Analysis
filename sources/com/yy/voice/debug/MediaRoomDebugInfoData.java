package com.yy.voice.debug;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class MediaRoomDebugInfoData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "debugInfoList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<HashMap<MediaDebugInfoKey, String>> debugInfoList;

    @KvoFieldAnnotation(name = "mediaRoomCid")
    @NotNull
    private final String mediaRoomCid;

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

    public MediaRoomDebugInfoData() {
        this.mediaRoomCid = "";
        this.debugInfoList = new com.yy.base.event.kvo.list.a(this, "debugInfoList");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<HashMap<MediaDebugInfoKey, String>> getDebugInfoList() {
        return this.debugInfoList;
    }

    @NotNull
    public final String getMediaRoomCid() {
        return this.mediaRoomCid;
    }
}
