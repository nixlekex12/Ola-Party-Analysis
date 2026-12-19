package com.bykv.vk.openvk.preload.geckox.net;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Response {
    public final String body;
    public final int code;
    public final Map<String, String> headers;
    public final String msg;

    public Response(Map<String, String> r1, String r2, int r3, String r4) {
        this.headers = r1;
        this.body = r2;
        this.code = r3;
        this.msg = r4;
    }
}
