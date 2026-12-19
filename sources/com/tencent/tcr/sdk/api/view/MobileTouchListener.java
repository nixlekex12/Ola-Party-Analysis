package com.tencent.tcr.sdk.api.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.tencent.component.utils.d;
import com.tencent.tcr.sdk.api.TcrSession;
import com.tencent.tcr.sdk.hide.i;
import com.tencent.tcr.sdk.hide.l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class MobileTouchListener implements View.OnTouchListener {

    @NonNull
    private final i mTcrSession;
    private final ArrayList<Integer> touchIds;

    /* JADX INFO: renamed from: com.tencent.tcr.sdk.api.view.MobileTouchListener$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$tencent$tcr$sdk$api$view$TcrRenderView$VideoRotation = null;

        static {
            int[] r0 = new int[TcrRenderView.VideoRotation.values().length];
            $SwitchMap$com$tencent$tcr$sdk$api$view$TcrRenderView$VideoRotation = r0;
            r0[TcrRenderView.VideoRotation.ROTATION_0.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$tencent$tcr$sdk$api$view$TcrRenderView$VideoRotation[TcrRenderView.VideoRotation.ROTATION_90.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$tencent$tcr$sdk$api$view$TcrRenderView$VideoRotation[TcrRenderView.VideoRotation.ROTATION_180.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$tencent$tcr$sdk$api$view$TcrRenderView$VideoRotation[TcrRenderView.VideoRotation.ROTATION_270.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public MobileTouchListener(@NonNull TcrSession r2) {
        this.touchIds = new ArrayList();
        this.mTcrSession = (i) r2;
    }

    private boolean onTouchTcrJ(MotionEvent r10) {
        int r0 = r10.getActionIndex();
        ArrayList<Integer> r4 = new ArrayList();
        ArrayList<Integer> r5 = new ArrayList();
        ArrayList<Integer> r6 = new ArrayList();
        int r1 = r10.getActionMasked();
        if (r1 == 0) goto L21;
        if (r1 != 1) goto L6;
    L20:
        r4.add(Integer.valueOf((int) r10.getX(r0)));
        r5.add(Integer.valueOf((int) r10.getY(r0)));
        r6.add(Integer.valueOf(r10.getPointerId(r0)));
        this.touchIds.remove(Integer.valueOf(r10.getPointerId(r0)));
        int r2 = 81;
    L22:
        send(r2, (byte) r4.size(), r4, r5, r6, (byte) (r10.getPressure() * 255.0f));
        return true;
    L6:
        if (r1 != 2) goto L8;
        int r3 = 0;
    L14:
        if (r3 >= this.touchIds.size()) goto L19;
        int r7 = r10.findPointerIndex(this.touchIds.get(r3).intValue());
        if (r7 == (-1)) goto L17;
        r4.add(Integer.valueOf((int) r10.getX(r7)));
        r5.add(Integer.valueOf((int) r10.getY(r7)));
        r6.add(this.touchIds.get(r3));
        r3 = r3 + 1;
        goto L14
    L17:
        return true;
    L19:
        r2 = 82;
        goto L22
    L8:
        if (r1 == 5) goto L21;
        if (r1 == 6) goto L20;
        return true;
    L21:
        r4.add(Integer.valueOf((int) r10.getX(r0)));
        r5.add(Integer.valueOf((int) r10.getY(r0)));
        r6.add(Integer.valueOf(r10.getPointerId(r0)));
        this.touchIds.add(Integer.valueOf(r10.getPointerId(r0)));
        r2 = 80;
        goto L22
    }

    private boolean onTouchTcrO(MotionEvent r19) {
        int r1 = r19.getActionIndex();
        int r2 = r19.getActionMasked();
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L6;
    L13:
        send(2, r19.getPointerId(r1), r19.getX(r1), r19.getY(r1), r19.getEventTime());
    L15:
        return true;
    L6:
        if (r2 != 2) goto L8;
        sendMove(r19);
        goto L15
    L8:
        if (r2 == 5) goto L14;
        if (r2 == 6) goto L13;
        d.a("MobileTouchListener", "do not handle on touch event:" + r19);
    L14:
        send(0, r19.getPointerId(r1), r19.getX(r1), r19.getY(r1), r19.getEventTime());
        goto L15
    }

    private void send(int r25, int r26, float r27, float r28, long r29) {
        TcrRenderView r1 = this.mTcrSession.c();
        if (r1 != null) goto L6;
        d.l("MobileTouchListener", "send() renderView=null");
        return;
    L6:
        int r3 = l.h;
        l r4 = l.b.a;
        Rect r5 = r4.g;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        if (r5 != null) goto L12;
        int r7 = 0;
    L14:
        if (r6 == 0) goto L31;
        if (r7 == 0) goto L31;
        int r8 = r1.getWidth();
        int r2 = r1.getHeight();
        int r9 = (r6 - r8) / 2;
        int r10 = (r7 - r2) / 2;
        float r14 = r6;
        float r11 = Math.min(Math.max(0.0f, r27 + r9), r14);
        float r13 = r7;
        float r12 = Math.min(Math.max(0.0f, r28 + r10), r13);
        TcrRenderView.VideoRotation r15 = r4.e;
        int r16 = AnonymousClass1.$SwitchMap$com$tencent$tcr$sdk$api$view$TcrRenderView$VideoRotation[r15.ordinal()];
        if (r16 == 1) goto L29;
        if (r16 != 2) goto L21;
        int r22 = r6;
        r6 = (int) r13;
        r7 = r22;
        r12 = r14 - r11;
        r11 = r12;
        goto L29
    L21:
        if (r16 != 3) goto L23;
        r11 = r14 - r11;
        r12 = r13 - r12;
        goto L29
    L23:
        if (r16 != 4) goto L26;
        float r17 = r13 - r12;
        r12 = r11;
        r11 = r17;
        r7 = r6;
        r6 = (int) r13;
        goto L29
    L26:
        throw new IllegalStateException("rotation is illegal:" + r15);
    L29:
        this.mTcrSession.getTouchScreen().touch(r11, r12, r25, r26, r6, r7, r29);
        d.k("MobileTouchListener", "type:" + r25 + " x:" + r11 + ",y:" + r12 + " offset[" + r9 + "," + r10 + "],local[" + r6 + "," + r7 + "],parent[" + r8 + "," + r2 + "] rotation:" + r15);
        return;
    L31:
        d.b("MobileTouchListener", String.format(Locale.ENGLISH, "Cannot calculate remote coordinate! local[%d,%d]", new Object[]{Integer.valueOf(r6), Integer.valueOf(r7)}));
        return;
    L12:
        r7 = r5.bottom;
        goto L14
    L9:
        r6 = r5.right;
        goto L10
    }

    private void send(int r20, int r21, ArrayList<Integer> r22, ArrayList<Integer> r23, ArrayList<Integer> r24, int r25) {
        TcrRenderView r4 = this.mTcrSession.c();
        if (r4 != null) goto L6;
        d.l("MobileTouchListener", "send() renderView=null");
        return;
    L6:
        int r7 = 0;
    L7:
        int r9 = 2;
        if (r7 >= r22.size()) goto L22;
        int r8 = l.h;
        Rect r10 = l.b.a.g;
        if (r10 != null) goto L12;
        int r11 = 0;
    L13:
        if (r10 != null) goto L15;
        int r12 = 0;
    L16:
        if (r11 == 0) goto L20;
        if (r12 == 0) goto L20;
        int r13 = r4.getWidth();
        int r14 = (r12 - r4.getHeight()) / 2;
        int r15 = r22.get(r7).intValue();
        int r16 = r23.get(r7).intValue() + r14;
        int r17 = Math.min(Math.max(0, r15 + ((r11 - r13) / 2)), r11);
        int r18 = (int) ((Math.min(Math.max(0, r16), r12) / r12) * 65536.0f);
        r22.set(r7, Integer.valueOf((int) (((((double) (r17 / r11)) - 0.5d) + 0.5d) * 65536.0d)));
        r23.set(r7, Integer.valueOf(r18));
        r7 = r7 + 1;
    L20:
        d.b("MobileTouchListener", String.format(Locale.ENGLISH, "Cannot calculate remote coordinate! local[%d,%d]", new Object[]{Integer.valueOf(r11), Integer.valueOf(r12)}));
        return;
    L15:
        r12 = r10.bottom;
        goto L16
    L12:
        r11 = r10.right;
        goto L13
    L22:
        byte[] r5 = new byte[(r21 * 14) + 2];
        r5[0] = (byte) (r20 & 255);
        r5[1] = (byte) r21;
        int r6 = 0;
    L23:
        if (r6 >= r21) goto L28;
        int r19 = r9 + 1;
        r5[r9] = (byte) (r22.get(r6).intValue() & 255);
        int r26 = r19 + 1;
        int r110 = 8;
        r5[r19] = (byte) ((r22.get(r6).intValue() >> 8) & 255);
        int r27 = r26 + 1;
        r5[r26] = (byte) (r23.get(r6).intValue() & 255);
        int r28 = r27 + 1;
        r5[r27] = (byte) ((r23.get(r6).intValue() >> 8) & 255);
        int r29 = r28 + 1;
        r5[r28] = (byte) (r24.get(r6).intValue() & 255);
        int r30 = r29 + 1;
        r5[r29] = (byte) (r25 & 255);
        long r111 = System.currentTimeMillis();
        int r31 = 0;
    L25:
        if (r31 >= r110) goto L27;
        r5[r30] = (byte) ((r111 >> (r31 * 8)) & 255);
        r31 = r31 + 1;
        r30 = r30 + 1;
        r110 = 8;
        goto L25
    L27:
        r6 = r6 + 1;
        r9 = r30;
        goto L23
    L28:
        this.mTcrSession.a(ByteBuffer.wrap(r5));
    }

    private void sendMove(MotionEvent r13) {
        if (r13.getActionMasked() != 2) goto L11;
        int r0 = r13.getPointerCount();
        MotionEvent.PointerProperties r1 = new MotionEvent.PointerProperties();
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L15;
        r13.getPointerProperties(r2, r1);
        int r3 = r1.id;
        if (r0 <= r3) goto L9;
        float r4 = r13.getX(r3);
        float r5 = r13.getY(r1.id);
    L10:
        int r7 = r1.id;
        send(1, r7, r4, r5, r13.getEventTime());
        r2 = r2 + 1;
        goto L5
    L9:
        r4 = r13.getX();
        r5 = r13.getY();
        goto L10
    L15:
        return;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View r2, MotionEvent r3) {
    L7:
        e = move-exception;
        d.a("MobileTouchListener", "trySendTouchEvent() failed:" + e.getMessage());
        return false;
    L3:
        if (this.mTcrSession.b() == false) goto L6;
        return onTouchTcrJ(r3);
    L6:
        return onTouchTcrO(r3);
    }
}
