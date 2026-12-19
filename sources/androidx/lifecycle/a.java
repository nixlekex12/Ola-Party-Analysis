package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class a extends d0 {

    @SuppressLint({"StaticFieldLeak"})
    private Application a;

    public a(@NonNull Application r1) {
        this.a = r1;
    }

    @NonNull
    public <T extends Application> T Xe() {
        return (T) this.a;
    }
}
