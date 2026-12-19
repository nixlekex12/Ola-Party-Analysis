package com.yy.hiyo.camera.base.ablum_select;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AlbumConfig implements Serializable {
    public long groupVideoPermissionDays;
    public boolean isDirToolPage;
    public int mFocusMediaTab;
    public int mMediaMode;
    public int maxCount;
    public int originalMaxSize;
    public boolean singleSelectMode;
    public int styleType;
    public Map<String, Object> toolMap;
    public int type;
    public boolean videoDisable;

    public AlbumConfig() {
        this.type = 2;
        this.mFocusMediaTab = 4;
        this.originalMaxSize = 25;
        this.groupVideoPermissionDays = 3;
        this.toolMap = new HashMap();
    }

    public static AlbumConfig getDefault() {
        AlbumConfig r0 = new AlbumConfig();
        r0.maxCount = 3;
        r0.type = 2;
        r0.styleType = 0;
        r0.mMediaMode = 0;
        r0.mFocusMediaTab = 4;
        return r0;
    }
}
