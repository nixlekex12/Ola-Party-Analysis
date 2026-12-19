package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSONException;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.sql.Clob;
import java.sql.SQLException;

/* JADX INFO: loaded from: classes4.dex */
public class ClobSeriliazer implements ObjectSerializer {
    public static final ClobSeriliazer instance = null;

    static {
        instance = new ClobSeriliazer();
    }

    public ClobSeriliazer() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r3, Object r4, Object r5, Type r6, int r7) {
        if (r4 != null) goto L5;
        r3.writeNull();     // Catch: SQLException -> L17
        return;
    L5:
        Reader r8 = ((Clob) r4).getCharacterStream();     // Catch: SQLException -> L17
        StringBuilder r9 = new StringBuilder();     // Catch: SQLException -> L17
        char[] r10 = new char[2048];     // Catch: Exception -> L14
    L8:
        int r1 = r8.read(r10, 0, 2048);     // Catch: Exception -> L14
        if (r1 < 0) goto L10;
        r9.append(r10, 0, r1);     // Catch: Exception -> L14
    L10:
        String r11 = r9.toString();     // Catch: SQLException -> L17
        r8.close();     // Catch: SQLException -> L17
        r3.write(r11);     // Catch: SQLException -> L17
        return;
    L14:
        e = move-exception;
        throw new JSONException("read string from reader error", e);     // Catch: SQLException -> L17
    L17:
        e = move-exception;
        throw new IOException("write clob error", e);
    }
}
