package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
class g implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, l.a {
    private f a;
    private androidx.appcompat.app.b b;
    d c;
    private l.a d;

    public g(f r1) {
        this.a = r1;
    }

    @Override // androidx.appcompat.view.menu.l.a
    public boolean a(@NonNull f r2) {
        l.a r0 = this.d;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.a(r2);
    }

    public void b() {
        androidx.appcompat.app.b r0 = this.b;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    public void c(IBinder r6) {
        f r0 = this.a;
        androidx.appcompat.app.b.a r1 = new androidx.appcompat.app.b.a(r0.getContext());
        d r2 = new d(r1.getContext(), R.layout.abc_list_menu_item_layout);
        this.c = r2;
        r2.setCallback(this);
        this.a.addMenuPresenter(this.c);
        r1.setAdapter(this.c.a(), this);
        View r3 = r0.getHeaderView();
        if (r3 == null) goto L5;
        r1.setCustomTitle(r3);
    L6:
        r1.setOnKeyListener(this);
        androidx.appcompat.app.b r4 = r1.create();
        this.b = r4;
        r4.setOnDismissListener(this);
        WindowManager.LayoutParams r5 = this.b.getWindow().getAttributes();
        r5.type = 1003;
        if (r6 == null) goto L9;
        r5.token = r6;
    L9:
        r5.flags |= 131072;
        this.b.show();
        return;
    L5:
        r1.setIcon(r0.getHeaderIcon()).setTitle(r0.getHeaderTitle());
        goto L6
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface r2, int r3) {
        this.a.performItemAction((h) this.c.a().getItem(r3), 0);
    }

    @Override // androidx.appcompat.view.menu.l.a
    public void onCloseMenu(@NonNull f r2, boolean r3) {
        if (r3 == false) goto L4;
    L5:
        b();
    L6:
        l.a r0 = this.d;
        if (r0 == null) goto L10;
        r0.onCloseMenu(r2, r3);
        return;
    L10:
        return;
    L4:
        if (r2 != this.a) goto L6;
        goto L5
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface r3) {
        this.c.onCloseMenu(this.a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface r3, int r4, KeyEvent r5) {
        if (r4 == 82) goto L7;
        if (r4 == 4) goto L7;
    L33:
        return this.a.performShortcut(r4, r5, 0);
    L7:
        if (r5.getAction() != 0) goto L19;
        if (r5.getRepeatCount() != 0) goto L19;
        Window r6 = this.b.getWindow();
        if (r6 == null) goto L33;
        View r7 = r6.getDecorView();
        if (r7 == null) goto L33;
        KeyEvent.DispatcherState r8 = r7.getKeyDispatcherState();
        if (r8 == null) goto L33;
        r8.startTracking(r5, this);
        return true;
    L19:
        if (r5.getAction() != 1) goto L33;
        if (r5.isCanceled() == true) goto L33;
        Window r0 = this.b.getWindow();
        if (r0 == null) goto L33;
        View r1 = r0.getDecorView();
        if (r1 == null) goto L33;
        KeyEvent.DispatcherState r2 = r1.getKeyDispatcherState();
        if (r2 == null) goto L33;
        if (r2.isTracking(r5) == false) goto L33;
        this.a.close(true);
        r3.dismiss();
        return true;
    }
}
