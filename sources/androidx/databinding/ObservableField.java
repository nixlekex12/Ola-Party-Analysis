package androidx.databinding;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableField<T> extends b implements Serializable {
    static final long serialVersionUID = 1;
    private T mValue;

    public ObservableField() {
    }

    public ObservableField(T r1) {
        this.mValue = r1;
    }

    public ObservableField(j... r1) {
        super(r1);
    }

    @Nullable
    public T get() {
        return this.mValue;
    }

    public void set(T r2) {
        if (r2 == this.mValue) goto L6;
        this.mValue = r2;
        notifyChange();
        return;
    }
}
