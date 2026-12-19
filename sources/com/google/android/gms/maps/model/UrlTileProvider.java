package com.google.android.gms.maps.model;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UrlTileProvider implements TileProvider {
    private final int height;
    private final int width;

    public UrlTileProvider(int r1, int r2) {
        this.width = r1;
        this.height = r2;
    }

    @Override // com.google.android.gms.maps.model.TileProvider
    public final Tile getTile(int r6, int r7, int r8) {
        URL r9 = getTileUrl(r6, r7, r8);
        if (r9 == null) goto L5;
        int r10 = this.width;     // Catch: IOException -> L12
        int r0 = this.height;     // Catch: IOException -> L12
        InputStream r11 = r9.openStream();     // Catch: IOException -> L12
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();     // Catch: IOException -> L12
        byte[] r2 = new byte[4096];     // Catch: IOException -> L12
    L7:
        int r3 = r11.read(r2);     // Catch: IOException -> L12
        if (r3 == (-1)) goto L10;
        r1.write(r2, 0, r3);     // Catch: IOException -> L12
        goto L7
    L10:
        return new Tile(r10, r0, r1.toByteArray());
    L12:
        return null;
    L5:
        return TileProvider.NO_TILE;
    }

    public abstract URL getTileUrl(int r1, int r2, int r3);
}
