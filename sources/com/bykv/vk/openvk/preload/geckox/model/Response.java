package com.bykv.vk.openvk.preload.geckox.model;

import com.bykv.vk.openvk.preload.a.a.c;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes.dex */
public class Response<T> {

    @c(a = RemoteMessageConst.DATA)
    public T data;

    @c(a = "status")
    public int status;

    public Response() {
    }
}
