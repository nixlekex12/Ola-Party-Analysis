package com.bykv.vk.openvk.preload.geckox.net;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface INetWork {
    Response doGet(String r1) throws Exception;

    Response doPost(String r1, String r2) throws Exception;

    Response doPost(String r1, List<Pair<String, String>> r2) throws Exception;

    void downloadFile(String r1, long r2, BufferOutputStream r4) throws Exception;

    void syncDoGet(String r1);
}
