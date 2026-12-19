package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
final class l0 {

    @NonNull
    private TextView a;

    @Nullable
    private TextClassifier b;

    l0(@NonNull TextView r1) {
        this.a = (TextView) androidx.core.util.h.g(r1);
    }

    @NonNull
    @RequiresApi
    public TextClassifier a() {
        TextClassifier r0 = this.b;
        if (r0 != null) goto L10;
        TextClassificationManager r1 = (TextClassificationManager) j0.a(this.a.getContext(), TextClassificationManager.class);
        if (r1 == null) goto L9;
        return k0.a(r1);
    L9:
        return TextClassifier.NO_OP;
    L10:
        return r0;
    }

    @RequiresApi
    public void b(@Nullable TextClassifier r1) {
        this.b = r1;
    }
}
