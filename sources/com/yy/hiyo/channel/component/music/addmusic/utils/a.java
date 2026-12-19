package com.yy.hiyo.channel.component.music.addmusic.utils;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import com.yy.base.logger.m;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class a implements MediaScannerConnection.MediaScannerConnectionClient {
    private MediaScannerConnection a;
    private File b;
    private InterfaceC1328a c;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.music.addmusic.utils.a$a, reason: collision with other inner class name */
    public interface InterfaceC1328a {
        void a();
    }

    public a(Context r1, File r2, InterfaceC1328a r3) {
        this.c = r3;
        this.b = r2;
        MediaScannerConnection r4 = new MediaScannerConnection(r1, this);
        this.a = r4;
        r4.connect();
    }

    public void a() {
        MediaScannerConnection r0 = this.a;
        if (r0 == null) goto L6;
        r0.disconnect();
        return;
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        File r0 = this.b;
        if (r0 == null) goto L8;
        m.l("SingleMediaScanner", "onMediaScannerConnected mFile.getAbsolutePath()=%s", new Object[]{r0.getAbsolutePath()});
        MediaScannerConnection r1 = this.a;
        if (r1 == null) goto L9;
        r1.scanFile(this.b.getAbsolutePath(), null);
        return;
    L9:
        return;
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String r2, Uri r3) {
        m.l("SingleMediaScanner", "onScanCompleted path=%s", new Object[]{r2});
        MediaScannerConnection r4 = this.a;
        if (r4 == null) goto L5;
        r4.disconnect();
    L5:
        InterfaceC1328a r5 = this.c;
        if (r5 == null) goto L9;
        r5.a();
        return;
    }
}
