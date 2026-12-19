package com.yy.mediaframework.gpuimage.custom;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageBeautyControl {
    private IGPUProcess mGPUImageProcess;

    public GPUImageBeautyControl() {
    }

    public IGPUProcess getGPUImageBeautyFilter() {
        return this.mGPUImageProcess;
    }

    public void setGPUImageBeautyFilter(IGPUProcess r1) {
        this.mGPUImageProcess = r1;
    }
}
