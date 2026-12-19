package androidx.print;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.pdf.PdfDocument;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.PrintManager;
import android.print.pdf.PrintedPdfDocument;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    static final boolean f = false;
    static final boolean g = false;
    final Context a;
    final Object b;
    int c;
    int d;
    int e;

    class a extends AsyncTask<Void, Void, Throwable> {
        final /* synthetic */ CancellationSignal a;
        final /* synthetic */ PrintAttributes b;
        final /* synthetic */ Bitmap c;
        final /* synthetic */ PrintAttributes d;
        final /* synthetic */ int e;
        final /* synthetic */ ParcelFileDescriptor f;
        final /* synthetic */ PrintDocumentAdapter.WriteResultCallback g;
        final /* synthetic */ c h;

        a(c r1, CancellationSignal r2, PrintAttributes r3, Bitmap r4, PrintAttributes r5, int r6, ParcelFileDescriptor r7, PrintDocumentAdapter.WriteResultCallback r8) {
            this.h = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
        }

        protected Throwable a(Void... r9) {
        L42:
            th = move-exception;
            return th;
        L3:
            if (this.a.isCanceled() == false) goto L5;
            return null;
        L5:
            PrintedPdfDocument r10 = new PrintedPdfDocument(this.h.a, this.b);     // Catch: Throwable -> L42
            Bitmap r1 = c.a(this.c, this.b.getColorMode());     // Catch: Throwable -> L42
            if (this.a.isCanceled() == false) goto L47;
            return null;
        L47:
            PdfDocument.Page r3 = r10.startPage(1);     // Catch: Throwable -> L34
            boolean r4 = c.g;     // Catch: Throwable -> L34
            if (r4 == false) goto L12;
            RectF r2 = new RectF(r3.getInfo().getContentRect());     // Catch: Throwable -> L34
        L13:
            Matrix r5 = c.c(r1.getWidth(), r1.getHeight(), r2, this.e);     // Catch: Throwable -> L34
            if (r4 == true) goto L17;
            r5.postTranslate(r2.left, r2.top);     // Catch: Throwable -> L34
            r3.getCanvas().clipRect(r2);     // Catch: Throwable -> L34
        L17:
            r3.getCanvas().drawBitmap(r1, r5, null);     // Catch: Throwable -> L34
            r10.finishPage(r3);     // Catch: Throwable -> L34
            if (this.a.isCanceled() == false) goto L26;
            r10.close();     // Catch: Throwable -> L42
            ParcelFileDescriptor r11 = this.f;     // Catch: Throwable -> L42
            if (r11 == null) goto L23;
            r11.close();     // Catch: IOException -> L44 Throwable -> L42
        L23:
            if (r1 == this.c) goto L25;
            r1.recycle();     // Catch: Throwable -> L42
        L25:
            return null;
        L26:
            r10.writeTo(new FileOutputStream(this.f.getFileDescriptor()));     // Catch: Throwable -> L34
            r10.close();     // Catch: Throwable -> L42
            ParcelFileDescriptor r12 = this.f;     // Catch: Throwable -> L42
            if (r12 == null) goto L31;
            r12.close();     // Catch: IOException -> L45 Throwable -> L42
        L31:
            if (r1 == this.c) goto L33;
            r1.recycle();     // Catch: Throwable -> L42
        L33:
            return null;
        L12:
            PrintedPdfDocument r6 = new PrintedPdfDocument(this.h.a, this.d);     // Catch: Throwable -> L34
            PdfDocument.Page r7 = r6.startPage(1);     // Catch: Throwable -> L34
            RectF r8 = new RectF(r7.getInfo().getContentRect());     // Catch: Throwable -> L34
            r6.finishPage(r7);     // Catch: Throwable -> L34
            r6.close();     // Catch: Throwable -> L34
            r2 = r8;
        L34:
            th = move-exception;
            r10.close();     // Catch: Throwable -> L42
            ParcelFileDescriptor r13 = this.f;     // Catch: Throwable -> L42
            if (r13 == null) goto L39;
            r13.close();     // Catch: IOException -> L46 Throwable -> L42
        L39:
            if (r1 == this.c) goto L56;
            r1.recycle();     // Catch: Throwable -> L42
            throw th;     // Catch: Throwable -> L42
        L56:
            throw th;     // Catch: Throwable -> L42
        }

        protected void b(Throwable r4) {
            if (this.a.isCanceled() == false) goto L5;
            this.g.onWriteCancelled();
            return;
        L5:
            if (r4 != null) goto L7;
            this.g.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
            return;
        L7:
            Log.e("PrintHelper", "Error writing printed content", r4);
            this.g.onWriteFailed(null);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Throwable doInBackground(Void[] r1) {
            return a(r1);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(Throwable r1) {
            b(r1);
        }
    }

    public interface b {
        void onFinish();
    }

    /* JADX INFO: renamed from: androidx.print.c$c, reason: collision with other inner class name */
    @RequiresApi
    private class C0075c extends PrintDocumentAdapter {
        private final String a;
        private final int b;
        private final Bitmap c;
        private final b d;
        private PrintAttributes e;
        final /* synthetic */ c f;

        C0075c(c r1, String r2, int r3, Bitmap r4, b r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            b r0 = this.d;
            if (r0 == null) goto L6;
            r0.onFinish();
            return;
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes r1, PrintAttributes r2, CancellationSignal r3, PrintDocumentAdapter.LayoutResultCallback r4, Bundle r5) {
            this.e = r2;
            r4.onLayoutFinished(new PrintDocumentInfo.Builder(this.a).setContentType(1).setPageCount(1).build(), !r2.equals(r1));
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] r8, ParcelFileDescriptor r9, CancellationSignal r10, PrintDocumentAdapter.WriteResultCallback r11) {
            this.f.i(this.e, this.b, this.c, r9, r10, r11);
        }
    }

    static {
        int r0 = Build.VERSION.SDK_INT;
        boolean r1 = false;
        if (r0 <= 23) goto L5;
        boolean r4 = true;
    L6:
        f = r4;
        if (r0 == 23) goto L9;
        r1 = true;
    L9:
        g = r1;
        return;
    L5:
        r4 = false;
        goto L6
    }

    public c(@NonNull Context r2) {
        this.b = new Object();
        this.c = 2;
        this.d = 2;
        this.e = 1;
        this.a = r2;
    }

    static Bitmap a(Bitmap r5, int r6) {
        if (r6 == 1) goto L5;
        return r5;
    L5:
        Bitmap r7 = Bitmap.createBitmap(r5.getWidth(), r5.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas r0 = new Canvas(r7);
        Paint r1 = new Paint();
        ColorMatrix r2 = new ColorMatrix();
        r2.setSaturation(0.0f);
        r1.setColorFilter(new ColorMatrixColorFilter(r2));
        r0.drawBitmap(r5, 0.0f, 0.0f, r1);
        r0.setBitmap(null);
        return r7;
    }

    @RequiresApi
    private static PrintAttributes.Builder b(PrintAttributes r3) {
        PrintAttributes.Builder r0 = new PrintAttributes.Builder().setMediaSize(r3.getMediaSize()).setResolution(r3.getResolution()).setMinMargins(r3.getMinMargins());
        if (r3.getColorMode() == 0) goto L6;
        r0.setColorMode(r3.getColorMode());
    L6:
        if (Build.VERSION.SDK_INT >= 23) goto L8;
    L10:
        return r0;
    L8:
        if (androidx.print.a.a(r3) == 0) goto L10;
        androidx.print.b.a(r0, androidx.print.a.a(r3));
        goto L10
    }

    static Matrix c(int r3, int r4, RectF r5, int r6) {
        Matrix r0 = new Matrix();
        float r7 = r3;
        float r1 = r5.width() / r7;
        if (r6 != 2) goto L5;
        float r8 = Math.max(r1, r5.height() / r4);
    L6:
        r0.postScale(r8, r8);
        r0.postTranslate((r5.width() - (r7 * r8)) / 2.0f, (r5.height() - (r4 * r8)) / 2.0f);
        return r0;
    L5:
        r8 = Math.min(r1, r5.height() / r4);
        goto L6
    }

    static boolean d(Bitmap r1) {
        if (r1.getWidth() > r1.getHeight()) goto L5;
        return true;
    L5:
        return false;
    }

    public void e(@NonNull String r2, @NonNull Bitmap r3) {
        f(r2, r3, null);
    }

    public void f(@NonNull String r10, @NonNull Bitmap r11, @Nullable b r12) {
        if (r11 != null) goto L4;
        return;
    L4:
        PrintManager r0 = (PrintManager) this.a.getSystemService("print");
        if (d(r11) == false) goto L7;
        PrintAttributes.MediaSize r1 = PrintAttributes.MediaSize.UNKNOWN_PORTRAIT;
    L8:
        PrintAttributes r2 = new PrintAttributes.Builder().setMediaSize(r1).setColorMode(this.d).build();
        r0.print(r10, new C0075c(this, r10, this.c, r11, r12), r2);
        return;
    L7:
        r1 = PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE;
        goto L8
    }

    public void g(int r1) {
        this.e = r1;
    }

    public void h(int r1) {
        this.c = r1;
    }

    @RequiresApi
    void i(PrintAttributes r12, int r13, Bitmap r14, ParcelFileDescriptor r15, CancellationSignal r16, PrintDocumentAdapter.WriteResultCallback r17) {
        if (g == false) goto L5;
        PrintAttributes r5 = r12;
    L6:
        new a(this, r16, r5, r14, r12, r13, r15, r17).execute(new Void[0]);
        return;
    L5:
        r5 = b(r12).setMinMargins(new PrintAttributes.Margins(0, 0, 0, 0)).build();
        goto L6
    }
}
