package androidx.core.view.inputmethod;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public final class d {

    class a extends InputConnectionWrapper {
        final /* synthetic */ c a;

        a(InputConnection r1, boolean r2, c r3) {
            this.a = r3;
            super(r1, r2);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo r3, int r4, Bundle r5) {
            if (this.a.a(i.f(r3), r4, r5) == false) goto L7;
            return true;
        L7:
            return super.commitContent(r3, r4, r5);
        }
    }

    class b extends InputConnectionWrapper {
        final /* synthetic */ c a;

        b(InputConnection r1, boolean r2, c r3) {
            this.a = r3;
            super(r1, r2);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(String r2, Bundle r3) {
            if (d.e(r2, r3, this.a) == false) goto L7;
            return true;
        L7:
            return super.performPrivateCommand(r2, r3);
        }
    }

    public interface c {
        boolean a(@NonNull i r1, int r2, @Nullable Bundle r3);
    }

    public static /* synthetic */ boolean a(View r0, i r1, int r2, Bundle r3) {
        return f(r0, r1, r2, r3);
    }

    @NonNull
    private static c b(@NonNull final View r1) {
        androidx.core.util.h.g(r1);
        return new androidx.core.view.inputmethod.c(r1);
    }

    @NonNull
    public static InputConnection c(@NonNull View r0, @NonNull InputConnection r1, @NonNull EditorInfo r2) {
        return d(r1, r2, b(r0));
    }

    @NonNull
    @Deprecated
    public static InputConnection d(@NonNull InputConnection r3, @NonNull EditorInfo r4, @NonNull c r5) {
        androidx.core.util.c.d(r3, "inputConnection must be non-null");
        androidx.core.util.c.d(r4, "editorInfo must be non-null");
        androidx.core.util.c.d(r5, "onCommitContentListener must be non-null");
        if (Build.VERSION.SDK_INT < 25) goto L7;
        return new a(r3, false, r5);
    L7:
        if (androidx.core.view.inputmethod.b.a(r4).length != 0) goto L10;
        return r3;
    L10:
        return new b(r3, false, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    static boolean e(@Nullable String r7, @Nullable Bundle r8, @NonNull c r9) {
        ?? r0 = 0;
        r0 = 0;
        if (r8 != null) goto L6;
        return false;
    L6:
        if (TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", r7) == false) goto L9;
        boolean r10 = false;
    L12:
        if (r10 == false) goto L14;
        String r2 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
    L52:
        ResultReceiver r3 = (ResultReceiver) r8.getParcelable(r2);     // Catch: Throwable -> L44
        if (r10 == false) goto L18;
        String r4 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";
    L50:
        Uri r5 = (Uri) r8.getParcelable(r4);     // Catch: Throwable -> L42
        if (r10 == false) goto L22;
        String r6 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
    L23:
        ClipDescription r11 = (ClipDescription) r8.getParcelable(r6);     // Catch: Throwable -> L42
        if (r10 == false) goto L26;
        String r12 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
    L27:
        Uri r13 = (Uri) r8.getParcelable(r12);     // Catch: Throwable -> L42
        if (r10 == false) goto L30;
        String r14 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
    L31:
        int r15 = r8.getInt(r14);     // Catch: Throwable -> L42
        if (r10 == false) goto L34;
        String r16 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
    L35:
        Bundle r17 = (Bundle) r8.getParcelable(r16);     // Catch: Throwable -> L42
        if (r5 == null) goto L39;
        if (r11 == null) goto L39;
        r0 = r9.a(new i(r5, r11, r13), r15, r17);     // Catch: Throwable -> L42
    L39:
        if (r3 == 0) goto L41;
        r3.send(r0, null);
    L41:
        return r0;
    L34:
        r16 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
        goto L35
    L30:
        r14 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
        goto L31
    L26:
        r12 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
        goto L27
    L22:
        r6 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
    L42:
        th = th;
    L46:
        if (r3 == 0) goto L48;
        r3.send(0, null);
    L48:
        throw th;
    L18:
        r4 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
    L44:
        th = th;
        r3 = 0;
        goto L46
    L14:
        r2 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
        goto L52
    L9:
        if (TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", r7) == false) goto L49;
        r10 = true;
        goto L12
    L49:
        return false;
    }

    private static /* synthetic */ boolean f(View r5, i r6, int r7, Bundle r8) {
        if (Build.VERSION.SDK_INT < 25) goto L16;
        if ((r7 & 1) == 0) goto L16;
        r6.d();     // Catch: Exception -> L12
        InputContentInfo r9 = (InputContentInfo) r6.e();
        if (r8 != null) goto L10;
        r8 = new Bundle();
    L11:
        r8.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", r9);
        goto L16
    L10:
        r8 = new Bundle(r8);
    L12:
        e = move-exception;
        Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
        return false;
    L16:
        if (ViewCompat.n0(r5, new ContentInfoCompat.a(new ClipData(r6.b(), new ClipData.Item(r6.a())), 2).d(r6.c()).b(r8).a()) != null) goto L21;
        return true;
    L21:
        return false;
    }
}
