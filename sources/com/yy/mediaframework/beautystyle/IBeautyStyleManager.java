package com.yy.mediaframework.beautystyle;

/* JADX INFO: loaded from: classes8.dex */
public interface IBeautyStyleManager {
    IBeautyStyle changeStyle(Class<? extends IBeautyStyle> r1);

    IBeautyStyle getCurrentStyle();

    void registerStyle(IBeautyStyle r1);
}
