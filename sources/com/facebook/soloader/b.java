package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import java.io.File;
import java.io.IOException;
import java.util.zip.ZipEntry;

/* JADX INFO: loaded from: classes2.dex */
public class b extends j {
    private final int k;

    protected class a extends j.c {
        private final File f;
        private final int g;
        final /* synthetic */ b h;

        a(b r2, j r3) throws IOException {
            this.h = r2;
            super(r2, r3);
            this.f = new File(r2.d.getApplicationInfo().nativeLibraryDir);
            this.g = b.y(r2);
        }

        @Override // com.facebook.soloader.j.c
        protected boolean g(ZipEntry r9, String r10) {
            String r0 = r9.getName();
            if (r10.equals(this.h.e) == false) goto L7;
            this.h.e = null;
            String.format("allowing consideration of corrupted lib %s", new Object[]{r10});
        L5:
            return true;
        L7:
            if ((this.g & 1) == 0) goto L5;
            File r1 = new File(this.f, r10);
        L15:
            e = move-exception;
            String.format("not allowing consideration of %s: %s, IOException when constructing path: %s", new Object[]{r0, r10, e.toString()});
        L17:
            boolean r6 = false;
        L18:
            if (r6 == true) goto L20;
            return false;
        L20:
            if (r1.isFile() == true) goto L22;
            String.format("allowing consideration of %s: %s not in system lib dir", new Object[]{r0, r10});
            goto L5
        L22:
            long r7 = r1.length();
            long r11 = r9.getSize();
            if (r7 == r11) goto L29;
            String.format("allowing consideration of %s: sysdir file length is %s, but the file is %s bytes long in the APK", new Object[]{r1, Long.valueOf(r7), Long.valueOf(r11)});
            goto L5
        L29:
            return false;
        L11:
            if (r1.getCanonicalPath().startsWith(this.f.getCanonicalPath()) == true) goto L14;
            String.format("not allowing consideration of %s: %s not in lib dir", new Object[]{r0, r10});     // Catch: IOException -> L15
            goto L17
        L14:
            r6 = true;
            goto L18
        }
    }

    public b(Context r2, File r3, String r4, int r5) {
        super(r2, r4, r3, "^lib/([^/]+)/([^/]+\\.so)$");
        this.k = r5;
    }

    static /* synthetic */ int y(b r0) {
        return r0.k;
    }

    @Override // com.facebook.soloader.t
    protected byte[] n() throws IOException {
        File r0 = this.i.getCanonicalFile();
        Parcel r1 = Parcel.obtain();
        r1.writeByte((byte) 2);     // Catch: Throwable -> L21
        r1.writeString(r0.getPath());     // Catch: Throwable -> L21
        r1.writeLong(r0.lastModified());     // Catch: Throwable -> L21
        r1.writeInt(q.g(this.d));     // Catch: Throwable -> L21
        if ((this.k & 1) != 0) goto L8;
        r1.writeByte((byte) 0);     // Catch: Throwable -> L21
        byte[] r2 = r1.marshall();     // Catch: Throwable -> L21
        r1.recycle();
        return r2;
    L8:
        String r3 = this.d.getApplicationInfo().nativeLibraryDir;     // Catch: Throwable -> L21
        if (r3 != null) goto L13;
        r1.writeByte((byte) 1);     // Catch: Throwable -> L21
        byte[] r4 = r1.marshall();     // Catch: Throwable -> L21
        r1.recycle();
        return r4;
    L13:
        File r5 = new File(r3).getCanonicalFile();     // Catch: Throwable -> L21
        if (r5.exists() == true) goto L18;
        r1.writeByte((byte) 1);     // Catch: Throwable -> L21
        byte[] r6 = r1.marshall();     // Catch: Throwable -> L21
        r1.recycle();
        return r6;
    L18:
        r1.writeByte((byte) 2);     // Catch: Throwable -> L21
        r1.writeString(r5.getPath());     // Catch: Throwable -> L21
        r1.writeLong(r5.lastModified());     // Catch: Throwable -> L21
        byte[] r7 = r1.marshall();     // Catch: Throwable -> L21
        r1.recycle();
        return r7;
    L21:
        th = move-exception;
        r1.recycle();
        throw th;
    }

    @Override // com.facebook.soloader.t
    protected t.g s(byte r1) throws IOException {
        return new a(this, this);
    }
}
