package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.v0;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class j0 implements v0 {

    @RequiresApi
    private static final class a {
        static CharSequence a(@NonNull Context r0, @NonNull ClipData.Item r1, int r2) {
            if ((r2 & 1) == 0) goto L9;
            CharSequence r3 = r1.coerceToText(r0);
            if ((r3 instanceof Spanned) == true) goto L7;
            return r3;
        L7:
            return r3.toString();
        L9:
            return r1.coerceToStyledText(r0);
        }
    }

    public j0() {
    }

    private static CharSequence b(@NonNull Context r0, @NonNull ClipData.Item r1, int r2) {
        return a.a(r0, r1, r2);
    }

    private static void c(@NonNull Editable r4, @NonNull CharSequence r5) {
        int r0 = Selection.getSelectionStart(r4);
        int r1 = Selection.getSelectionEnd(r4);
        int r2 = Math.max(0, Math.min(r0, r1));
        int r3 = Math.max(0, Math.max(r0, r1));
        Selection.setSelection(r4, r3);
        r4.replace(r2, r3, r5);
    }

    @Override // androidx.core.view.v0
    @Nullable
    public ContentInfoCompat a(@NonNull View r8, @NonNull ContentInfoCompat r9) {
        Log.isLoggable("ReceiveContent", 3);
        if (r9.d() != 2) goto L5;
        return r9;
    L5:
        ClipData r0 = r9.b();
        int r10 = r9.c();
        TextView r11 = (TextView) r8;
        Editable r1 = (Editable) r11.getText();
        Context r12 = r11.getContext();
        int r2 = 0;
        boolean r3 = false;
    L7:
        if (r2 >= r0.getItemCount()) goto L14;
        CharSequence r4 = b(r12, r0.getItemAt(r2), r10);
        if (r4 == null) goto L13;
        if (r3 == true) goto L12;
        c(r1, r4);
        r3 = true;
        goto L13
    L12:
        r1.insert(Selection.getSelectionEnd(r1), "\n");
        r1.insert(Selection.getSelectionEnd(r1), r4);
    L13:
        r2 = r2 + 1;
        goto L7
    L14:
        return null;
    }
}
