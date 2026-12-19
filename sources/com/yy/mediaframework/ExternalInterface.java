package com.yy.mediaframework;

import com.yy.mediaframework.model.ExternalYYMediaSample;

/* JADX INFO: loaded from: classes8.dex */
public class ExternalInterface {

    public interface IExternalCameraData {
        void onCameraDataProcessCallback(ExternalYYMediaSample r1);
    }

    public interface IExternalDecode {
        void onExternalDecodeCallback(ExternalYYMediaSample r1);
    }

    public ExternalInterface() {
    }
}
