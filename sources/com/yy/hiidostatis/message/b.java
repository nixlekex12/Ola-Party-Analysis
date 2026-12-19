package com.yy.hiidostatis.message;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import okhttp3.Call;

/* JADX INFO: loaded from: classes5.dex */
public interface b {
    void a(Call r1);

    String b(com.yy.hiidostatis.message.bean.a r1);

    List<InetAddress> lookup(String r1) throws UnknownHostException;

    void onFailure(Call r1, IOException r2);
}
