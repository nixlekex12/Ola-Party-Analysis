package com.hiyo.grace.components.dispatcher;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final enum DispatchType extends Enum<DispatchType> {
    private static final /* synthetic */ DispatchType[] $VALUES = null;
    public static final DispatchType DEFAULT = null;
    public static final DispatchType DOWNLOADER = null;
    public static final DispatchType GENERAL = null;
    public static final DispatchType HTTP = null;
    public static final DispatchType HTTP_RPC = null;
    public static final DispatchType IMAGELOADER = null;
    public static final DispatchType LOGIN = null;
    public static final DispatchType UPLOAD = null;
    public static final DispatchType VIDEODOWNLOADER = null;
    public static final DispatchType WEB = null;
    public static final DispatchType WEBSOCKET = null;

    @NotNull
    private final String desc;

    private static final /* synthetic */ DispatchType[] $values() {
        return new DispatchType[]{DOWNLOADER, IMAGELOADER, VIDEODOWNLOADER, WEBSOCKET, LOGIN, UPLOAD, HTTP, HTTP_RPC, GENERAL, WEB, DEFAULT};
    }

    static {
        DOWNLOADER = new DispatchType("DOWNLOADER", 0, "Downloader");
        IMAGELOADER = new DispatchType("IMAGELOADER", 1, "Imageloader");
        VIDEODOWNLOADER = new DispatchType("VIDEODOWNLOADER", 2, "VideoDownloader");
        WEBSOCKET = new DispatchType("WEBSOCKET", 3, "WebSocket");
        LOGIN = new DispatchType("LOGIN", 4, "LOGIN");
        UPLOAD = new DispatchType("UPLOAD", 5, "UPLOAD");
        HTTP = new DispatchType("HTTP", 6, "HTTP");
        HTTP_RPC = new DispatchType("HTTP_RPC", 7, "HTTP_RPC");
        GENERAL = new DispatchType("GENERAL", 8, "General");
        WEB = new DispatchType("WEB", 9, "Web");
        DEFAULT = new DispatchType("DEFAULT", 10, "DEFAULT");
        $VALUES = $values();
    }

    private DispatchType(String r1, int r2, String r3) {
        super(r1, r2);
        this.desc = r3;
    }

    public static DispatchType valueOf(String r1) {
        return (DispatchType) Enum.valueOf(DispatchType.class, r1);
    }

    public static DispatchType[] values() {
        return (DispatchType[]) $VALUES.clone();
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }
}
