package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class s {
    private static boolean a;
    private static Method b;
    private static boolean c;
    private static Field d;

    public interface a {
        boolean superDispatchKeyEvent(@NonNull KeyEvent r1);
    }

    static {
    }

    private static boolean a(ActionBar r6, KeyEvent r7) {
        if (a == false) goto L16;
    L6:
        Method r0 = b;
        if (r0 != null) goto L18;
    L13:
        return false;
    L18:
        Object r8 = r0.invoke(r6, new Object[]{r7});     // Catch: Throwable -> L14
        if (r8 != null) goto L11;
        return false;
    L11:
        return ((Boolean) r8).booleanValue();
    L16:
        b = r6.getClass().getMethod("onMenuKeyEvent", new Class[]{KeyEvent.class});     // Catch: NoSuchMethodException -> L15
    L5:
        a = true;
        goto L6
    }

    private static boolean b(Activity r5, KeyEvent r6) {
        r5.onUserInteraction();
        Window r0 = r5.getWindow();
        if (r0.hasFeature(8) == false) goto L11;
        ActionBar r1 = r5.getActionBar();
        if (r6.getKeyCode() != 82) goto L11;
        if (r1 == null) goto L11;
        if (a(r1, r6) == false) goto L11;
        return true;
    L11:
        if (r0.superDispatchKeyEvent(r6) == false) goto L13;
        return true;
    L13:
        View r2 = r0.getDecorView();
        if (ViewCompat.k(r2, r6) == false) goto L16;
        return true;
    L16:
        if (r2 == null) goto L18;
        KeyEvent.DispatcherState r3 = r2.getKeyDispatcherState();
    L20:
        return r6.dispatch(r5, r3, r5);
    L18:
        r3 = null;
        goto L20
    }

    private static boolean c(Dialog r3, KeyEvent r4) {
        DialogInterface.OnKeyListener r0 = f(r3);
        if (r0 != null) goto L5;
    L7:
        Window r1 = r3.getWindow();
        if (r1.superDispatchKeyEvent(r4) == false) goto L10;
        return true;
    L10:
        View r2 = r1.getDecorView();
        if (ViewCompat.k(r2, r4) == false) goto L13;
        return true;
    L13:
        if (r2 == null) goto L15;
        KeyEvent.DispatcherState r5 = r2.getKeyDispatcherState();
    L17:
        return r4.dispatch(r3, r5, r3);
    L15:
        r5 = null;
        goto L17
    L5:
        if (r0.onKey(r3, r4.getKeyCode(), r4) == false) goto L7;
        return true;
    }

    public static boolean d(@NonNull View r0, @NonNull KeyEvent r1) {
        return ViewCompat.l(r0, r1);
    }

    @SuppressLint({"LambdaLast"})
    public static boolean e(@NonNull a r3, @Nullable View r4, @Nullable Window.Callback r5, @NonNull KeyEvent r6) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (Build.VERSION.SDK_INT < 28) goto L10;
        return r3.superDispatchKeyEvent(r6);
    L10:
        if ((r5 instanceof Activity) == false) goto L14;
        return b((Activity) r5, r6);
    L14:
        if ((r5 instanceof Dialog) == true) goto L16;
        if (r4 == null) goto L21;
        if (ViewCompat.k(r4, r6) == false) goto L21;
    L22:
        return true;
    L21:
        if (r3.superDispatchKeyEvent(r6) == true) goto L22;
        return false;
    L16:
        return c((Dialog) r5, r6);
    }

    private static DialogInterface.OnKeyListener f(Dialog r3) {
        if (c == false) goto L17;
    L7:
        Field r0 = d;
        if (r0 != null) goto L15;
        return null;
    L15:
        return (DialogInterface.OnKeyListener) r0.get(r3);
    L19:
        return null;
    L17:
        Field r1 = Dialog.class.getDeclaredField("mOnKeyListener");     // Catch: NoSuchFieldException -> L13
        d = r1;     // Catch: NoSuchFieldException -> L13
        r1.setAccessible(true);     // Catch: NoSuchFieldException -> L13
    L6:
        c = true;
        goto L7
    }
}
