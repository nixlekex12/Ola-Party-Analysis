package tv.athena.util.toast;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public class a extends Toast {
    public static final C2888a b = null;
    private final String a;

    /* JADX INFO: renamed from: tv.athena.util.toast.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2888a {
        private C2888a() {
        }

        public /* synthetic */ C2888a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ boolean a(C2888a r0) {
            return r0.c();
        }

        private final boolean c() {
            if (Build.VERSION.SDK_INT != 25) goto L5;
            return true;
        L5:
            return false;
        }

        @NotNull
        public final Toast b(@NotNull Context r7, @NotNull CharSequence r8, int r9) {
            Intrinsics.g(r7, "context");
            Intrinsics.g(r8, "text");
            if (c() == false) goto L13;
            Object r0 = r7.getSystemService("layout_inflater");
            if (r0 == null) goto L12;
            Resources r2 = r7.getResources();
            View r1 = ((LayoutInflater) r0).inflate(r2.getIdentifier("transient_notification", "layout", "android"), null);
            View r3 = r1.findViewById(r2.getIdentifier(CrashHianalyticsData.MESSAGE, "id", "android"));
            if (r3 == null) goto L10;
            ((TextView) r3).setText(r8);
            a r10 = new a(r7);
            r10.setView(r1);
            r10.setDuration(r9);
            return r10;
        L10:
            throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
        L12:
            throw new TypeCastException("null cannot be cast to non-null type android.view.LayoutInflater");
        L13:
            Toast r11 = Toast.makeText(r7, null, r9);
            r11.setText(r8);
            Intrinsics.d(r11, "toast");
            return r11;
        }
    }

    @Metadata
    private final class b implements Handler.Callback {
        private final Handler a;
        final /* synthetic */ a b;

        public b(@NotNull a r2, Handler r3) {
            Intrinsics.g(r3, "mHandler");
            this.b = r2;
            this.a = r3;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NotNull Message r2) {
            Intrinsics.g(r2, RemoteMessageConst.MessageBody.MSG);
            this.a.handleMessage(r2);     // Catch: Throwable -> L6
            return true;
        L9:
            return true;
        }
    }

    static {
        b = new C2888a(null);
    }

    public a(@Nullable Context r1) {
        super(r1);
        this.a = "ToastCompat";
    }

    private final Field a(Object r2, String r3) {
        Class<?> r4 = r2.getClass();
    L4:
        if ((!Intrinsics.c(r4, Object.class)) == false) goto L8;
        return r4.getDeclaredField(r3);
    L7:
        r4 = r4.getSuperclass();
        Intrinsics.d(r4, "superClass.getSuperclass()");
        goto L4
    L8:
        return null;
    }

    private final Object b(Object r1, String r2) {
        return c(r1, a(r1, r2));
    }

    private final Object c(Object r2, Field r3) {
        if (r3 == null) goto L14;
    L8:
        e = move-exception;
        e.printStackTrace();
        return null;
    L4:
        if (r3.isAccessible() == true) goto L6;
        r3.setAccessible(true);     // Catch: Exception -> L8
    L6:
        return r3.get(r2);
    L14:
        return null;
    }

    private final boolean d(Object r4, String r5, Object r6) {
        Field r7 = a(r4, r5);
        if (r7 == null) goto L18;
    L12:
        e = move-exception;
        e.printStackTrace();
        return false;
    L5:
        if (Modifier.isFinal(r7.getModifiers()) == false) goto L8;
        Field r0 = Field.class.getDeclaredField("accessFlags");     // Catch: Exception -> L12
        Intrinsics.d(r0, "modifiersField");     // Catch: Exception -> L12
        r0.setAccessible(true);     // Catch: Exception -> L12
        r0.setInt(r7, r7.getModifiers() & (-17));     // Catch: Exception -> L12
    L8:
        if (r7.isAccessible() == true) goto L10;
        r7.setAccessible(true);     // Catch: Exception -> L12
    L10:
        r7.set(r4, r6);     // Catch: Exception -> L12
        return true;
    L18:
        return false;
    }

    private final void e() {
        Object r0 = b(this, "mTN");     // Catch: Throwable -> L12
        if (r0 == null) goto L15;
        boolean r1 = false;
        Object r2 = b(r0, "mHandler");     // Catch: Throwable -> L12
        if (r2 != null) goto L7;
    L9:
        if (r1 == true) goto L16;
        Log.e(this.a, "tryToHook Toast error.");     // Catch: Throwable -> L12
        return;
    L16:
        return;
    L7:
        if ((r2 instanceof Handler) == false) goto L9;
        r1 = d(r2, "mCallback", new b(this, (Handler) r2));     // Catch: Throwable -> L12
        goto L9
    L15:
        return;
    }

    @Override // android.widget.Toast
    public void show() {
        if (C2888a.a(b) == false) goto L5;
        e();
    L5:
        super.show();
    }
}
