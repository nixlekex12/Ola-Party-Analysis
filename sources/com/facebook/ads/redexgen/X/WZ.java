package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class WZ extends DownloadAction.Deserializer {
    public WZ(String r1, int r2) {
        super(r1, r2);
    }

    private final WY A00(int r6, DataInputStream r7) throws IOException {
        Uri r4 = Uri.parse(r7.readUTF());
        boolean r3 = r7.readBoolean();
        byte[] r2 = new byte[r7.readInt()];
        r7.readFully(r2);
        if (r7.readBoolean() == false) goto L7;
        String r1 = r7.readUTF();
    L6:
        return new WY(r4, r3, r2, r1);
    L7:
        r1 = null;
        goto L6
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction.Deserializer
    public final /* bridge */ /* synthetic */ DownloadAction A01(int r2, DataInputStream r3) throws IOException {
        return A00(r2, r3);
    }
}
