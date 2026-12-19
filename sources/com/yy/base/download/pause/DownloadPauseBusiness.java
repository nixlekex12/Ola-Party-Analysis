package com.yy.base.download.pause;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final enum DownloadPauseBusiness extends Enum<DownloadPauseBusiness> {
    private static final /* synthetic */ DownloadPauseBusiness[] $VALUES = null;
    public static final DownloadPauseBusiness DressResourceManager = null;
    public static final DownloadPauseBusiness DyResDownloader = null;
    public static final DownloadPauseBusiness FaceResManager = null;
    public static final DownloadPauseBusiness ResourcePersist = null;
    public static final DownloadPauseBusiness WebResDownloader = null;

    @NotNull
    private final String key;

    private static final /* synthetic */ DownloadPauseBusiness[] $values() {
        return new DownloadPauseBusiness[]{ResourcePersist, DyResDownloader, WebResDownloader, FaceResManager, DressResourceManager};
    }

    static {
        ResourcePersist = new DownloadPauseBusiness("ResourcePersist", 0, "ResourcePersist");
        DyResDownloader = new DownloadPauseBusiness("DyResDownloader", 1, "DyResDownloader");
        WebResDownloader = new DownloadPauseBusiness("WebResDownloader", 2, "WebResDownloader");
        FaceResManager = new DownloadPauseBusiness("FaceResManager", 3, "FaceResManager");
        DressResourceManager = new DownloadPauseBusiness("DressResourceManager", 4, "DressResourceManager");
        $VALUES = $values();
    }

    private DownloadPauseBusiness(String r1, int r2, String r3) {
        super(r1, r2);
        this.key = r3;
    }

    public static DownloadPauseBusiness valueOf(String r1) {
        return (DownloadPauseBusiness) Enum.valueOf(DownloadPauseBusiness.class, r1);
    }

    public static DownloadPauseBusiness[] values() {
        return (DownloadPauseBusiness[]) $VALUES.clone();
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
