package com.yy.mediaframework;

/* JADX INFO: loaded from: classes8.dex */
public class GetAnchorStatInfoInterface {

    public interface IGetCurrentCameraEncodeStatInfo {
        int onGetAnchorCurrentBitRate();

        String onGetAnchorCurrentDIPRate();

        int onGetAnchorCurrentFrameRate();
    }

    public interface IGetImageFilterInfo {
        float onGetBeautyLevel();

        float onGetFaceLiftLevel();

        boolean onGetHasBeauty();

        boolean onGetHasDynamicSticker();

        boolean onGetHasFaceLift();

        boolean onGetHasSticker();
    }

    public GetAnchorStatInfoInterface() {
    }
}
