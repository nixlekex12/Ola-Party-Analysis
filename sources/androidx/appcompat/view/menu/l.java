package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public interface l {

    public interface a {
        boolean a(@NonNull f r1);

        void onCloseMenu(@NonNull f r1, boolean r2);
    }

    boolean collapseItemActionView(f r1, h r2);

    boolean expandItemActionView(f r1, h r2);

    boolean flagActionItems();

    int getId();

    void initForMenu(Context r1, f r2);

    void onCloseMenu(f r1, boolean r2);

    void onRestoreInstanceState(Parcelable r1);

    Parcelable onSaveInstanceState();

    boolean onSubMenuSelected(q r1);

    void setCallback(a r1);

    void updateMenuView(boolean r1);
}
