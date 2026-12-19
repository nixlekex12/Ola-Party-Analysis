package androidx.appcompat.view.menu;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public interface m {

    public interface a {
        h getItemData();

        void initialize(h r1, int r2);

        boolean prefersCondensedTitle();
    }

    void initialize(f r1);
}
