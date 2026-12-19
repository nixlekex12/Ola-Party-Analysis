package androidx.multidex;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes.dex */
final class MultiDexExtractor implements Closeable {
    private final File a;
    private final long b;
    private final File c;
    private final RandomAccessFile d;
    private final FileChannel f;
    private final FileLock g;

    private static class ExtractedDex extends File {
        public long crc;

        public ExtractedDex(File r1, String r2) {
            super(r1, r2);
            this.crc = -1;
        }
    }

    class a implements FileFilter {
        final /* synthetic */ MultiDexExtractor a;

        a(MultiDexExtractor r1) {
            this.a = r1;
        }

        @Override // java.io.FileFilter
        public boolean accept(File r2) {
            return !r2.getName().equals("MultiDex.lock");
        }
    }

    MultiDexExtractor(File r5, File r6) throws IOException {
        Log.i("MultiDex", "MultiDexExtractor(" + r5.getPath() + ", " + r6.getPath() + ")");
        this.a = r5;
        this.c = r6;
        this.b = g(r5);
        File r7 = new File(r6, "MultiDex.lock");
        RandomAccessFile r8 = new RandomAccessFile(r7, "rw");
        this.d = r8;
        FileChannel r9 = r8.getChannel();     // Catch: Error -> L14 RuntimeException -> L16 Throwable -> L18
        this.f = r9;     // Catch: Error -> L14 RuntimeException -> L16 Throwable -> L18
        Log.i("MultiDex", "Blocking on lock " + r7.getPath());     // Catch: Error -> L7 RuntimeException -> L9 IOException -> L11
        this.g = r9.lock();     // Catch: Error -> L7 RuntimeException -> L9 IOException -> L11
        Log.i("MultiDex", r7.getPath() + " locked");     // Catch: Error -> L14 RuntimeException -> L16 Throwable -> L18
        return;
    L11:
        e = e;
    L12:
        b(this.f);     // Catch: Error -> L14 RuntimeException -> L16 Throwable -> L18
        throw e;     // Catch: Error -> L14 RuntimeException -> L16 Throwable -> L18
    L7:
        e = e;
    L9:
        e = e;
    L18:
        e = move-exception;
        b(this.d);
        throw e;
    }

    private void a() {
        File[] r0 = this.c.listFiles(new a(this));
        if (r0 != null) goto L6;
        Log.w("MultiDex", "Failed to list secondary dex dir content (" + this.c.getPath() + ").");
        return;
    L6:
        int r2 = r0.length;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L13;
        File r4 = r0[r3];
        Log.i("MultiDex", "Trying to delete old file " + r4.getPath() + " of size " + r4.length());
        if (r4.delete() == true) goto L11;
        Log.w("MultiDex", "Failed to delete old file " + r4.getPath());
    L12:
        r3 = r3 + 1;
        goto L7
    L11:
        Log.i("MultiDex", "Deleted old file " + r4.getPath());
        goto L12
    }

    private static void b(Closeable r2) {
        r2.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        Log.w("MultiDex", "Failed to close resource", e);
    }

    private static void c(ZipFile r5, ZipEntry r6, File r7, String r8) throws IOException, FileNotFoundException {
        InputStream r9 = r5.getInputStream(r6);
        File r10 = File.createTempFile("tmp-" + r8, ".zip", r7.getParentFile());
        Log.i("MultiDex", "Extracting " + r10.getPath());
        ZipOutputStream r0 = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(r10)));     // Catch: Throwable -> L22
        ZipEntry r2 = new ZipEntry("classes.dex");     // Catch: Throwable -> L19
        r2.setTime(r6.getTime());     // Catch: Throwable -> L19
        r0.putNextEntry(r2);     // Catch: Throwable -> L19
        byte[] r11 = new byte[16384];     // Catch: Throwable -> L19
    L5:
        int r3 = r9.read(r11);     // Catch: Throwable -> L19
        if (r3 == (-1)) goto L8;
        r0.write(r11, 0, r3);     // Catch: Throwable -> L19
        goto L5
    L8:
        r0.closeEntry();     // Catch: Throwable -> L19
        r0.close();     // Catch: Throwable -> L22
        if (r10.setReadOnly() == false) goto L18;
        Log.i("MultiDex", "Renaming to " + r7.getPath());     // Catch: Throwable -> L22
        if (r10.renameTo(r7) == false) goto L16;
        b(r9);
        r10.delete();
        return;
    L16:
        throw new IOException("Failed to rename \"" + r10.getAbsolutePath() + "\" to \"" + r7.getAbsolutePath() + "\"");     // Catch: Throwable -> L22
    L18:
        throw new IOException("Failed to mark readonly \"" + r10.getAbsolutePath() + "\" (tmp of \"" + r7.getAbsolutePath() + "\")");     // Catch: Throwable -> L22
    L19:
        th = move-exception;
        r0.close();     // Catch: Throwable -> L22
        throw th;     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        b(r9);
        r10.delete();
        throw th;
    }

    private static SharedPreferences d(Context r2) {
        return r2.getSharedPreferences("multidex.version", 4);
    }

    private static long e(File r4) {
        long r0 = r4.lastModified();
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        return r0 - 1;
    }

    private static long g(File r4) throws IOException {
        long r0 = b.c(r4);
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        return r0 - 1;
    }

    private static boolean h(Context r7, File r8, long r9, String r11) {
        SharedPreferences r10 = d(r7);
        if (r10.getLong(r11 + "timestamp", -1) == e(r8)) goto L5;
    L8:
        return true;
    L5:
        if (r10.getLong(r11 + "crc", -1) != r9) goto L8;
        return false;
    }

    private List<ExtractedDex> j(Context r17, String r18) throws IOException {
        Log.i("MultiDex", "loading existing secondary dex files");
        String r2 = this.a.getName() + ".classes";
        SharedPreferences r3 = d(r17);
        int r4 = r3.getInt(r18 + "dex.number", 1);
        ArrayList r5 = new ArrayList(r4 + (-1));
        int r6 = 2;
    L3:
        if (r6 > r4) goto L15;
        ExtractedDex r8 = new ExtractedDex(this.c, r2 + r6 + ".zip");
        if (r8.isFile() == false) goto L14;
        r8.crc = g(r8);
        long r11 = r3.getLong(r18 + "dex.crc." + r6, -1);
        long r9 = r3.getLong(r18 + "dex.time." + r6, -1);
        long r13 = r8.lastModified();
        if (r9 != r13) goto L12;
        String r7 = r2;
        SharedPreferences r19 = r3;
        if (r11 != r8.crc) goto L12;
        r5.add(r8);
        r6 = r6 + 1;
        r3 = r19;
        r2 = r7;
    L12:
        throw new IOException("Invalid extracted dex: " + r8 + " (key \"" + r18 + "\"), expected modification time: " + r9 + ", modification time: " + r13 + ", expected crc: " + r11 + ", file crc: " + r8.crc);
    L14:
        throw new IOException("Missing extracted secondary dex file '" + r8.getPath() + "'");
    L15:
        return r5;
    }

    private List<ExtractedDex> k() throws IOException {
        String r6 = this.a.getName() + ".classes";
        a();
        ArrayList r7 = new ArrayList();
        ZipFile r8 = new ZipFile(this.a);
        ZipEntry r10 = r8.getEntry("classes2.dex");     // Catch: Throwable -> L33
        int r9 = 2;
    L4:
        if (r10 == null) goto L44;
        ExtractedDex r11 = new ExtractedDex(this.c, r6 + r9 + ".zip");     // Catch: Throwable -> L33
        r7.add(r11);     // Catch: Throwable -> L33
        Log.i("MultiDex", "Extraction is needed for file " + r11);     // Catch: Throwable -> L33
        int r0 = 0;
        boolean r13 = false;
    L7:
        if (r0 >= 3) goto L24;
        if (r13 == true) goto L24;
        int r14 = r0 + 1;     // Catch: Throwable -> L33
        c(r8, r10, r11, r6);     // Catch: Throwable -> L33
        r11.crc = g(r11);     // Catch: IOException -> L12 Throwable -> L33
        boolean r1 = true;
    L14:
        StringBuilder r15 = new StringBuilder();     // Catch: Throwable -> L33
        r15.append("Extraction ");     // Catch: Throwable -> L33
        if (r1 == false) goto L17;
        String r16 = "succeeded";
    L18:
        r15.append(r16);     // Catch: Throwable -> L33
        r15.append(" '");     // Catch: Throwable -> L33
        r15.append(r11.getAbsolutePath());     // Catch: Throwable -> L33
        r15.append("': length ");     // Catch: Throwable -> L33
        r15.append(r11.length());     // Catch: Throwable -> L33
        r15.append(" - crc: ");     // Catch: Throwable -> L33
        r15.append(r11.crc);     // Catch: Throwable -> L33
        Log.i("MultiDex", r15.toString());     // Catch: Throwable -> L33
        if (r1 == true) goto L23;
        r11.delete();     // Catch: Throwable -> L33
        if (r11.exists() == false) goto L23;
        Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + r11.getPath() + "'");     // Catch: Throwable -> L33
    L23:
        r13 = r1;
        r0 = r14;
        goto L7
    L17:
        r16 = "failed";
        goto L18
    L12:
        e = move-exception;
        Log.w("MultiDex", "Failed to read crc from " + r11.getAbsolutePath(), e);     // Catch: Throwable -> L33
        r1 = false;
    L24:
        if (r13 == false) goto L27;
        r9 = r9 + 1;     // Catch: Throwable -> L33
        r10 = r8.getEntry("classes" + r9 + ".dex");     // Catch: Throwable -> L33
        goto L4
    L27:
        throw new IOException("Could not create zip file " + r11.getAbsolutePath() + " for secondary dex (" + r9 + ")");     // Catch: Throwable -> L33
    L44:
        r8.close();     // Catch: IOException -> L30
    L32:
        return r7;
    L30:
        e = move-exception;
        Log.w("MultiDex", "Failed to close resource", e);
    L33:
        th = move-exception;
        r8.close();     // Catch: IOException -> L37
        throw th;
    L37:
        e = move-exception;
        Log.w("MultiDex", "Failed to close resource", e);
        throw th;
    }

    private static void m(Context r2, String r3, long r4, long r6, List<ExtractedDex> r8) {
        SharedPreferences.Editor r5 = d(r2).edit();
        r5.putLong(r3 + "timestamp", r4);
        r5.putLong(r3 + "crc", r6);
        r5.putInt(r3 + "dex.number", r8.size() + 1);
        Iterator<ExtractedDex> r7 = r8.iterator();
        int r9 = 2;
    L4:
        if (r7.hasNext() == false) goto L6;
        ExtractedDex r10 = r7.next();
        r5.putLong(r3 + "dex.crc." + r9, r10.crc);
        r5.putLong(r3 + "dex.time." + r9, r10.lastModified());
        r9 = r9 + 1;
        goto L4
    L6:
        r5.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.g.release();
        this.f.close();
        this.d.close();
    }

    List<? extends File> i(Context r10, String r11, boolean r12) throws IOException {
        Log.i("MultiDex", "MultiDexExtractor.load(" + this.a.getPath() + ", " + r12 + ", " + r11 + ")");
        if (this.g.isValid() == false) goto L19;
        if (r12 == false) goto L6;
    L11:
        if (r12 == false) goto L13;
        String r13 = "Forced extraction must be performed.";
    L14:
        Log.i("MultiDex", r13);
    L15:
        List<ExtractedDex> r14 = k();
        m(r10, r11, e(this.a), this.b, r14);
        List<ExtractedDex> r15 = r14;
    L16:
        Log.i("MultiDex", "load found " + r15.size() + " secondary dex files");
        return r15;
    L13:
        r13 = "Detected that extraction must be performed.";
        goto L14
    L6:
        if (h(r10, this.a, this.b, r11) == true) goto L11;
        r15 = j(r10, r11);     // Catch: IOException -> L9
    L9:
        e = move-exception;
        Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e);
        goto L15
    L19:
        throw new IllegalStateException("MultiDexExtractor was closed");
    }
}
