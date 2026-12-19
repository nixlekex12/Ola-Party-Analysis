package com.yy.base.imageloader;

import android.app.Application;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static final ArrayList<u.i> a = null;
    private static volatile boolean b;
    private static volatile int c;
    private static c d;
    private static InterfaceC0807a e;

    /* JADX INFO: renamed from: com.yy.base.imageloader.a$a, reason: collision with other inner class name */
    public interface InterfaceC0807a {
        View a(ViewGroup r1);
    }

    static {
        a = new ArrayList(12);
        b = false;
        c = 5;
    }

    public static void a(Application r0, c r1) {
        d = r1;
    }

    public static void b(ViewGroup r4) {
        if (b == false) goto L29;
        if (r4 == null) goto L37;
        InterfaceC0807a r0 = e;
        if (r0 == null) goto L17;
        View r1 = r0.a(r4);
        if (r1 == r4) goto L17;
        if ((r1 instanceof ViewGroup) == false) goto L14;
        b((ViewGroup) r1);
        return;
    L14:
        if ((r1 instanceof ImageView) == false) goto L36;
        c((ImageView) r1);
        return;
    L36:
        return;
    L17:
        int r2 = r4.getChildCount();
        int r3 = 0;
    L18:
        if (r3 >= r2) goto L38;
        View r5 = r4.getChildAt(r3);
        if (r5 == null) goto L28;
        if ((r5 instanceof ViewGroup) == false) goto L26;
        b((ViewGroup) r5);
        goto L28
    L26:
        if ((r5 instanceof ImageView) == false) goto L28;
        c((ImageView) r5);
    L28:
        r3 = r3 + 1;
        goto L18
    L38:
        return;
    L37:
        return;
    }

    private static void c(ImageView r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if ((r5 instanceof RecycleImageView) == false) goto L26;
        RecycleImageView r0 = (RecycleImageView) r5;
        if (r0.getImageDrawableInner() != null) goto L22;
        Object r2 = r0.getTag(R.id.yy_bigpic_recycled);
        if ((r2 instanceof Boolean) == false) goto L11;
        boolean r3 = ((Boolean) r2).booleanValue();
    L12:
        if (r3 == true) goto L14;
        return;
    L14:
        if (r0.closeAutoRecycleDrawables() == false) goto L16;
    L17:
        c r4 = d;
        if (r4 == null) goto L25;
        r4.a(r0);
        r5.setTag(R.id.yy_bigpic_recycled, Boolean.FALSE);
        com.yy.base.logger.m.l("ImageAuto_BigPicRecycler", "recovery imageView:" + r0.toString(), new Object[0]);
        return;
    L25:
        return;
    L16:
        if (ViewCompat.a0(r0) == true) goto L17;
        return;
    L11:
        r3 = false;
        goto L12
    L22:
        return;
    }

    public static void d(InterfaceC0807a r0) {
        e = r0;
    }

    public static void e(boolean r2, int r3) {
        b = r2;
        c = r3;
        com.yy.base.logger.m.b("ImageAuto_BigPicRecycler", "recycleBigPic switch:%d,multiplier:%d", new Object[]{Integer.valueOf(r2 ? 1 : 0), Integer.valueOf(r3)});
    }
}
