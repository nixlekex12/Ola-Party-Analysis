package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;

/* JADX INFO: loaded from: assets/audience_network.dex */
public interface RZ {
    boolean ABU(RX r1);

    HttpURLConnection ADo(String r1, Proxy r2) throws IOException;

    InputStream ADp(HttpURLConnection r1) throws IOException;

    OutputStream ADq(HttpURLConnection r1) throws IOException;

    void AE6(HttpURLConnection r1, RV r2, String r3) throws IOException;

    byte[] AEO(InputStream r1) throws IOException;

    void AHG(OutputStream r1, byte[] r2) throws IOException;
}
