package com.yy.hiidostatis.message;

import com.yy.hiidostatis.api.StatisContent;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface i {

    public interface a<K extends c> {
        K e(String r1, K r2);
    }

    public interface b<K extends c, T> {
        K a(K r1, String r2, T r3);
    }

    public interface c {
        List<StatisContent> a(String r1, String r2);
    }

    void a(String r1, String r2, b r3, a r4);

    void b(String r1);

    boolean c(String r1, String r2);

    boolean d(String r1, Set<String> r2);

    boolean e(String r1, String r2, Object r3);
}
