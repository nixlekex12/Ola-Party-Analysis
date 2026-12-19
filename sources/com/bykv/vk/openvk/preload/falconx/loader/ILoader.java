package com.bykv.vk.openvk.preload.falconx.loader;

import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface ILoader {
    boolean exist(String r1) throws Exception;

    Map<String, Long> getChannelVersion();

    InputStream getInputStream(String r1) throws Exception;

    String getResRootDir();

    void release() throws Exception;
}
