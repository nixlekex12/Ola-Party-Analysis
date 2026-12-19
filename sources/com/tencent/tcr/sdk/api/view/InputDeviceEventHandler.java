package com.tencent.tcr.sdk.api.view;

import android.util.Pair;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.google.android.gms.location.LocationRequest;
import com.tencent.component.utils.d;
import com.tencent.tcr.sdk.api.Gamepad;
import com.tencent.tcr.sdk.api.Keyboard;
import com.tencent.tcr.sdk.api.Mouse;
import com.tencent.tcr.sdk.api.TcrSession;
import com.tencent.tcr.sdk.hide.h;
import java.util.HashMap;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
class InputDeviceEventHandler {
    public static final HashMap<Integer, Integer> GAMEPAD_MAP = null;
    public static final HashMap<Integer, Integer> KEYBOARD_MAP = null;
    public static final HashMap<Integer, Mouse.KeyType> MOUSE_MAP = null;
    private float mAxisLX;
    private float mAxisLY;
    private float mAxisRX;
    private float mAxisRY;
    private float mDpadX;
    private float mDpadY;
    private float mLTrigger;
    private int mMouseButtonState;
    private PcTouchListener mPcTouchListener;
    private float mRTrigger;
    private final TcrSession mSession;

    static {
        HashMap<Integer, Mouse.KeyType> r0 = new HashMap();
        MOUSE_MAP = r0;
        HashMap<Integer, Integer> r1 = new HashMap();
        KEYBOARD_MAP = r1;
        HashMap<Integer, Integer> r2 = new HashMap();
        GAMEPAD_MAP = r2;
        r0.put(1, Mouse.KeyType.LEFT);
        r0.put(2, Mouse.KeyType.RIGHT);
        r0.put(4, Mouse.KeyType.MIDDLE);
        r0.put(16, Mouse.KeyType.FORWARD);
        r0.put(8, Mouse.KeyType.BACKWARD);
        r2.put(109, 32);
        r2.put(108, 16);
        r2.put(96, 4096);
        r2.put(97, Integer.valueOf(Segment.SIZE));
        r2.put(99, 16384);
        r2.put(100, 32768);
        Integer r11 = Integer.valueOf(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        r2.put(r11, 256);
        r2.put(103, 512);
        r2.put(106, Integer.valueOf(TJ.FLAG_FORCESSE3));
        r2.put(107, 64);
        r1.put(7, 48);
        r1.put(8, 49);
        r1.put(9, 50);
        r1.put(10, 51);
        r1.put(11, 52);
        r1.put(12, 53);
        r1.put(13, 54);
        r1.put(14, 55);
        r1.put(15, 56);
        r1.put(16, 57);
        r1.put(29, 65);
        r1.put(30, 66);
        r1.put(31, 67);
        r1.put(32, 68);
        r1.put(33, 69);
        r1.put(34, 70);
        r1.put(35, 71);
        r1.put(36, 72);
        r1.put(38, 74);
        r1.put(37, 73);
        r1.put(39, 75);
        r1.put(40, 76);
        r1.put(41, 77);
        r1.put(42, 78);
        r1.put(43, 79);
        r1.put(44, 80);
        r1.put(45, 81);
        r1.put(46, 82);
        r1.put(47, 83);
        r1.put(48, 84);
        r1.put(49, 85);
        r1.put(50, 86);
        r1.put(51, 87);
        r1.put(52, 88);
        r1.put(53, 89);
        r1.put(54, 90);
        r1.put(70, 187);
        r1.put(55, 188);
        r1.put(69, 189);
        r1.put(56, 190);
        r1.put(76, 191);
        r1.put(68, 192);
        r1.put(71, 219);
        r1.put(72, 221);
        r1.put(73, 220);
        r1.put(75, 222);
        r1.put(131, 112);
        r1.put(132, 113);
        r1.put(133, 114);
        r1.put(134, 115);
        r1.put(135, 116);
        r1.put(136, 117);
        r1.put(137, 118);
        r1.put(138, 119);
        r1.put(139, 120);
        r1.put(140, 121);
        r1.put(141, 122);
        r1.put(142, 123);
        r1.put(144, 96);
        r1.put(146, 98);
        r1.put(145, 97);
        r1.put(147, 99);
        r1.put(148, 100);
        r1.put(149, 101);
        r1.put(150, r11);
        r1.put(151, 103);
        r1.put(152, Integer.valueOf(LocationRequest.PRIORITY_LOW_POWER));
        r1.put(153, Integer.valueOf(LocationRequest.PRIORITY_NO_POWER));
        r1.put(158, 110);
        r1.put(157, 107);
        r1.put(154, 111);
        r1.put(155, 106);
        r1.put(160, 108);
        r1.put(156, 109);
        r1.put(143, 144);
        r1.put(67, 8);
        r1.put(112, 46);
        r1.put(61, 9);
        r1.put(115, 20);
        r1.put(59, 16);
        r1.put(60, 16);
        r1.put(66, 13);
        r1.put(124, 45);
        r1.put(93, 34);
        r1.put(92, 33);
        r1.put(123, 35);
        r1.put(122, 36);
        r1.put(111, 27);
        r1.put(62, 32);
        r1.put(21, 37);
        r1.put(22, 39);
        r1.put(19, 38);
        r1.put(20, 40);
        r1.put(57, 18);
        r1.put(58, 18);
        r1.put(113, 17);
        r1.put(114, 17);
        r1.put(74, 186);
    }

    public InputDeviceEventHandler(TcrSession r1) {
        this.mSession = r1;
    }

    private boolean handleGamePadInputEvent(MotionEvent r10) {
        Gamepad r0 = this.mSession.getGamepad();
        if (r0 != null) goto L6;
        d.l("InputDeviceEventHandler", "handleGamePadInputEvent() gamePad=null");
        return false;
    L6:
        float r2 = r10.getAxisValue(15);
        float r3 = r10.getAxisValue(16);
        Pair<Integer, Boolean> r4 = judgeDirection(this.mDpadX, r2);
        if (((Integer) r4.first).intValue() != 1) goto L11;
        boolean r5 = ((Boolean) r4.second).booleanValue();
        int r6 = 4;
    L9:
        r0.onGamepadKey(r6, r5);
    L13:
        this.mDpadX = r2;
        Pair<Integer, Boolean> r7 = judgeDirection(this.mDpadY, r3);
        if (((Integer) r7.first).intValue() != 1) goto L17;
        r0.onGamepadKey(1, ((Boolean) r7.second).booleanValue());
    L19:
        this.mDpadY = r3;
        float r1 = r10.getAxisValue(0);
        float r8 = r10.getAxisValue(1);
        if (this.mAxisLX == r1) goto L22;
    L23:
        r0.onGamepadStick(Gamepad.KeyType.LS, (int) (r1 * 32767.0f), (int) ((r8 * 32767.0f) * (-1.0f)));
        this.mAxisLX = r1;
        this.mAxisLY = r8;
    L24:
        float r9 = r10.getAxisValue(11);
        float r11 = r10.getAxisValue(14);
        if (this.mAxisRX == r9) goto L27;
    L28:
        r0.onGamepadStick(Gamepad.KeyType.RS, (int) (r9 * 32767.0f), (int) ((32767.0f * r11) * (-1.0f)));
        this.mAxisRX = r9;
        this.mAxisRY = r11;
    L29:
        float r12 = r10.getAxisValue(23);
        float r13 = r10.getAxisValue(22);
        if (this.mLTrigger == r12) goto L33;
        r0.onGamepadTrigger(Gamepad.KeyType.LT, (int) (r12 * 255.0f), true);
        this.mLTrigger = r12;
    L33:
        if (this.mRTrigger == r13) goto L35;
        r0.onGamepadTrigger(Gamepad.KeyType.RT, (int) (255.0f * r13), true);
        this.mRTrigger = r13;
    L35:
        return true;
    L27:
        if (this.mAxisRY == r11) goto L29;
    L22:
        if (this.mAxisLY == r8) goto L24;
    L17:
        if (((Integer) r7.first).intValue() != 2) goto L19;
        r0.onGamepadKey(2, ((Boolean) r7.second).booleanValue());
        goto L19
    L11:
        if (((Integer) r4.first).intValue() != 2) goto L13;
        r5 = ((Boolean) r4.second).booleanValue();
        r6 = 8;
        goto L9
    }

    private Pair<Integer, Boolean> judgeDirection(float r3, float r4) {
        if (r3 == r4) goto L15;
        boolean r0 = true;
        if ((r4 + r3) <= 0.0f) goto L7;
        int r5 = 2;
    L9:
        if (r3 == 0.0f) goto L13;
        r0 = false;
    L13:
        return new Pair(Integer.valueOf(r5), Boolean.valueOf(r0));
    L7:
        r5 = 1;
        goto L9
    L15:
        return new Pair(3, Boolean.FALSE);
    }

    private boolean mouseClickDown(MotionEvent r6) {
        Mouse r0 = this.mSession.getMouse();
        if (r0 != null) goto L6;
        d.l("InputDeviceEventHandler", "mouseClickDown() mouse=null");
        return false;
    L6:
        Mouse.KeyType r3 = MOUSE_MAP.get(Integer.valueOf(r6.getButtonState()));
        if (r3 != null) goto L10;
        d.l("InputDeviceEventHandler", "do not handle mouse click down for button state:" + r6.getButtonState());
        return false;
    L10:
        d.a("InputDeviceEventHandler", "mouse click down:" + r6.getButtonState());
        r0.onMouseKey(r3, true);
        this.mMouseButtonState = r6.getButtonState();
        return true;
    }

    private boolean mouseClickUp() {
        Mouse r0 = this.mSession.getMouse();
        if (r0 != null) goto L7;
        String r1 = "mouseClickUp() mouse=null";
    L5:
        d.l("InputDeviceEventHandler", r1);
        return false;
    L7:
        Mouse.KeyType r3 = MOUSE_MAP.get(Integer.valueOf(this.mMouseButtonState));
        if (r3 != null) goto L10;
        r1 = "do not handle mouse click up for state:" + this.mMouseButtonState;
        goto L5
    L10:
        d.a("InputDeviceEventHandler", "mouse click down:" + this.mMouseButtonState);
        r0.onMouseKey(r3, false);
        return true;
    }

    private boolean sendGamePadKey(KeyEvent r5) {
        Integer r0 = GAMEPAD_MAP.get(Integer.valueOf(r5.getKeyCode()));
        boolean r2 = false;
        if (r0 != null) goto L7;
        String r6 = "sendGamePadKey() gamePadKeyCode=null,keycode=" + r5.getKeyCode();
    L5:
        d.l("InputDeviceEventHandler", r6);
        return false;
    L7:
        Gamepad r3 = this.mSession.getGamepad();
        if (r3 != null) goto L10;
        r6 = "sendGamePadKey() gamePad=null";
        goto L5
    L10:
        int r1 = r0.intValue();
        if (r5.getAction() != 0) goto L13;
        r2 = true;
    L13:
        r3.onGamepadKey(r1, r2);
        return true;
    }

    private boolean sendKeyboardKey(KeyEvent r7) {
        Integer r0 = KEYBOARD_MAP.get(Integer.valueOf(r7.getKeyCode()));
        boolean r2 = false;
        if (r0 != null) goto L7;
        String r8 = "sendKeyboardKey() keyboardKeyCode=null,keycode=" + r7.getKeyCode();
    L5:
        d.l("InputDeviceEventHandler", r8);
        return false;
    L7:
        Keyboard r3 = this.mSession.getKeyboard();
        if (r3 != null) goto L10;
        r8 = "sendKeyboardKey() keyboard=null";
        goto L5
    L10:
        int r1 = r7.getKeyCode();
        if (r1 != 57) goto L13;
    L33:
        int r4 = r0.intValue();
        if (r7.getAction() != 0) goto L36;
        r2 = true;
    L36:
        r3.onKeyboard(r4, r2, true);
    L37:
        return true;
    L13:
        if (r1 == 113) goto L33;
        if (r1 == 59) goto L33;
        if (r1 != 58) goto L20;
    L28:
        int r5 = r0.intValue();
        if (r7.getAction() != 0) goto L31;
        boolean r9 = true;
    L32:
        r3.onKeyboard(r5, r9, false);
        goto L37
    L31:
        r9 = false;
        goto L32
    L20:
        if (r1 == 114) goto L28;
        if (r1 == 60) goto L28;
        int r6 = r0.intValue();
        if (r7.getAction() != 0) goto L27;
        r2 = true;
    L27:
        r3.onKeyboard(r6, r2);
        goto L37
    }

    private boolean sendMouseKey(KeyEvent r5) {
        Mouse.KeyType r0 = MOUSE_MAP.get(Integer.valueOf(r5.getKeyCode()));
        boolean r2 = false;
        if (r0 != null) goto L7;
        String r6 = "sendMouseKey() mouseKeyCode=null,keycode=" + r5.getKeyCode();
    L5:
        d.l("InputDeviceEventHandler", r6);
        return false;
    L7:
        Mouse r3 = this.mSession.getMouse();
        if (r3 != null) goto L11;
        r6 = "sendMouseKey() mouse=null";
        goto L5
    L11:
        if (r5.getAction() != 0) goto L13;
        r2 = true;
    L13:
        r3.onMouseKey(r0, r2);
        return true;
    }

    public boolean handleGenericMotionEvent(MotionEvent r6) {
        InputDevice r0 = r6.getDevice();
        if (r0 != null) goto L6;
        return false;
    L6:
        if (this.mSession != null) goto L10;
        d.b("InputDeviceEventHandler", "handleGenericMotionEvent() mSession=null");
        return false;
    L10:
        if ((r0.getSources() & 1025) == 1025) goto L21;
        if ((r0.getSources() & 16777232) == 16777232) goto L21;
        if ((r0.getSources() & 8194) == 8194) goto L17;
        d.l("InputDeviceEventHandler", "handleGenericMotionEvent() failed，event is not from mouse or gamepad");
        return false;
    L17:
        return handleMouseInputEvent(r6);
    L21:
        return handleGamePadInputEvent(r6);
    }

    public boolean handleKeyEvent(KeyEvent r5) {
        if (r5.getSource() == 8194) goto L7;
        if (r5.getSource() == 131076) goto L7;
    L10:
        if (this.mSession != null) goto L14;
        d.b("InputDeviceEventHandler", "handleKeyEvent() session=null");
        return false;
    L14:
        if (KeyEvent.isGamepadButton(r5.getKeyCode()) == false) goto L18;
        return sendGamePadKey(r5);
    L18:
        if (h.a.getResources().getConfiguration().keyboard == 2) goto L20;
        d.l("InputDeviceEventHandler", "dispatchKeyEvent()->" + r5 + "\n" + r5.getRepeatCount());
        return false;
    L20:
        return sendKeyboardKey(r5);
    L7:
        if (r5.getKeyCode() != 4) goto L10;
        return false;
    }

    public boolean handleMouseInputEvent(MotionEvent r6) {
        int r0 = r6.getAction();
        if (r0 != 2) goto L5;
    L23:
        PcTouchListener r1 = this.mPcTouchListener;
        if (r1 != null) goto L27;
        d.b("InputDeviceEventHandler", "handleGenericMotionEvent() mouse move failed,mPcTouchListener=null");
        return false;
    L27:
        r1.processMoveEvent(r6);
        return true;
    L5:
        if (r0 == 7) goto L23;
        if (r0 != 8) goto L9;
        Mouse r2 = this.mSession.getMouse();
        if (r2 != null) goto L21;
        d.l("InputDeviceEventHandler", "handleMouseInputEvent() mouse=null");
        return false;
    L21:
        r2.onMouseScroll(r6.getAxisValue(9) * (-1.0f));
        return true;
    L9:
        if (r0 == 11) goto L16;
        if (r0 == 12) goto L14;
        return false;
    L14:
        return mouseClickUp();
    L16:
        return mouseClickDown(r6);
    }

    public void setPcTouchListener(@NonNull PcTouchListener r1) {
        this.mPcTouchListener = r1;
    }
}
