package org.cocos2dx.lib.js;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.FrameLayout;
import com.live.party.R;
import java.lang.ref.WeakReference;
import org.cocos2dx.lib.Cocos2dxUtils;
import org.cocos2dx.lib.ICocos2dxLauncher;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.SoftKeyboardStateHelper;
import org.cocos2dx.lib.js.ar.Cocos2dxARLauncher;
import org.cocos2dx.lib.js.common.IJsEditBoxEventCallback;
import org.cocos2dx.lib.js.common.IJsEditBoxNativeEventDelegate;
import org.cocos2dx.lib.js.launcher.AbsJsLauncher;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxEditBox implements Cocos2dxEditText.OnCocos2dxEditTextListener {
    private static IJsEditBoxNativeEventDelegate mDelegate;
    private Button mButton;
    private String mButtonTitle;
    private boolean mConfirmHold;
    private ViewGroup mEditBoxLayout;
    private Cocos2dxEditText mEditText;
    private IJsEditBoxEventCallback mEventCallback;
    private int mGameLauncherID;
    private SoftKeyboardStateHelper mSoftKeyboardStateHelper;

    public Cocos2dxEditBox(int r2, ViewGroup r3) {
        this.mButtonTitle = "";
        this.mConfirmHold = true;
        this.mGameLauncherID = r2;
        Cocos2dxHelperData r4 = Cocos2dxHelper.getCocos2dxHelperData(r2);
        r4.mEditBox = new WeakReference(this);
        ViewGroup r5 = (ViewGroup) r3.findViewById(R.id.editbox_layout);
        this.mEditBoxLayout = r5;
        r5.setVisibility(8);
        Cocos2dxEditText r6 = (Cocos2dxEditText) r3.findViewById(R.id.editbox_text);
        this.mEditText = r6;
        r6.init(this);
        Button r7 = (Button) r3.findViewById(R.id.editbox_done);
        this.mButton = r7;
        r7.setOnClickListener(new AnonymousClass1(this));
        SoftKeyboardStateHelper r8 = new SoftKeyboardStateHelper(r3);
        this.mSoftKeyboardStateHelper = r8;
        r8.setOnSoftKeyboardStateListener(new AnonymousClass2(this));
    }

    public Cocos2dxEditBox(int r1, ViewGroup r2, IJsEditBoxEventCallback r3) {
        this(r1, r2);
        this.mEventCallback = r3;
    }

    public static /* synthetic */ Cocos2dxEditText access$000(Cocos2dxEditBox r0) {
        return r0.mEditText;
    }

    public static /* synthetic */ void access$100(Cocos2dxEditBox r0, String r1) {
        r0.onKeyboardConfirm(r1);
    }

    public static /* synthetic */ boolean access$200(Cocos2dxEditBox r0) {
        return r0.mConfirmHold;
    }

    public static /* synthetic */ void access$300(Cocos2dxEditBox r0) {
        r0.hide();
    }

    public static /* synthetic */ void access$400(Cocos2dxEditBox r0, int r1) {
        r0.forceLayoutRootView(r1);
    }

    public static /* synthetic */ int access$500(Cocos2dxEditBox r0) {
        return r0.mGameLauncherID;
    }

    public static /* synthetic */ Cocos2dxEditBox access$600(int r0) {
        return getEditBox(r0);
    }

    public static /* synthetic */ void access$700(Cocos2dxEditBox r0, String r1, int r2, boolean r3, boolean r4, String r5, String r6) {
        r0.show(r1, r2, r3, r4, r5, r6);
    }

    private void closeKeyboard() {
        Activity r0 = Cocos2dxHelper.getActivity(this.mGameLauncherID);
        if (r0 != null) goto L5;
        return;
    L5:
        InputMethodManager r1 = (InputMethodManager) r0.getSystemService("input_method");
        if (r1 == null) goto L8;
        r1.hideSoftInputFromWindow(this.mEditText.getWindowToken(), 0);
    L8:
        onKeyboardComplete(this.mEditText.getText().toString());
    }

    public static void complete(int r0) {
        Cocos2dxEditBox r1 = getEditBox(r0);
        if (r1 == null) goto L6;
        r1.hide();
        return;
    }

    private void forceLayoutRootView(int r2) {
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) this.mEditBoxLayout.getLayoutParams();
        r0.bottomMargin = r2;
        this.mEditBoxLayout.setLayoutParams(r0);
        Cocos2dxUtils.reLayoutChildren(this.mEditBoxLayout.getRootView());
    }

    private static Cocos2dxEditBox getEditBox(int r3) {
        Cocos2dxHelperData r0 = Cocos2dxHelper.getCocos2dxHelperData(r3);
        if (r0 != null) goto L6;
        Log.w("Cocos2dxEditBox", "complete, Cocos2dxHelperData is null, gameLauncherID: " + r3);
        return null;
    L6:
        WeakReference<Cocos2dxEditBox> r4 = r0.mEditBox;
        if (r4 != null) goto L9;
        return null;
    L9:
        return r4.get();
    }

    private void hide() {
        this.mSoftKeyboardStateHelper.unsubcribe();
        this.mEditBoxLayout.setVisibility(8);
        this.mEditText.hide();
        closeKeyboard();
        Cocos2dxHelperData r0 = Cocos2dxHelper.getCocos2dxHelperData(this.mGameLauncherID);
        if (r0 == null) goto L5;
        r0.mStopHandleTouchAndKeyEvents = false;
    L5:
        ICocos2dxLauncher r1 = Cocos2dxHelper.getLauncher(this.mGameLauncherID);
        if (r1 != null) goto L8;
        return;
    L8:
        if ((r1 instanceof AbsJsLauncher) == false) goto L13;
        View r2 = r1.getSurfaceView();
        if (r2 == null) goto L15;
        r2.requestFocus();
    L15:
        ICocos2dxLauncherCallback r3 = r1.getCocos2dxLauncherCallback();
        if (r3 == null) goto L20;
        r3.onReceiveMessage("hideVirtualButton", null, 0);
        return;
    L20:
        return;
    L13:
        if ((r1 instanceof Cocos2dxARLauncher) == false) goto L15;
        Log.w("Cocos2dxEditBox", "editbox hide, requestFocus not implements");
        goto L15
    }

    public static void hideNativeJNI(final int r1) {
        IJsEditBoxNativeEventDelegate r0 = mDelegate;
        if (r0 == null) goto L6;
        r0.hideEditBox(r1);
        return;
    L6:
        Cocos2dxHelper.runOnUiThread(new AnonymousClass7(r1));
    }

    public static native void nativeOnKeyboardComplete(int r0, String r1);

    public static native void nativeOnKeyboardConfirm(int r0, String r1);

    public static native void nativeOnKeyboardInput(int r0, String r1);

    private void onKeyboardComplete(String r4) {
        IJsEditBoxEventCallback r0 = this.mEventCallback;
        if (r0 == null) goto L6;
        r0.onKeyboardComplete(this.mGameLauncherID, r4);
        return;
    L6:
        ICocos2dxLauncher r1 = Cocos2dxHelper.getLauncher(this.mGameLauncherID);
        Cocos2dxHelperData r2 = Cocos2dxHelper.getCocos2dxHelperData(this.mGameLauncherID);
        if (r2 == null) goto L10;
        r2.mStopHandleTouchAndKeyEvents = false;
    L10:
        if ((r1 instanceof AbsJsLauncher) == false) goto L14;
        View r3 = r1.getSurfaceView();
        if (r3 == null) goto L14;
        r3.requestFocus();
    L14:
        final StringBuilder r5 = new StringBuilder(r4);
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass4(this, r5));
    }

    private void onKeyboardConfirm(String r3) {
        IJsEditBoxEventCallback r0 = this.mEventCallback;
        if (r0 == null) goto L6;
        r0.onKeyboardConfirm(this.mGameLauncherID, r3);
        return;
    L6:
        final StringBuilder r1 = new StringBuilder(r3);
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass5(this, r1));
    }

    private void onKeyboardInput(String r3) {
        IJsEditBoxEventCallback r0 = this.mEventCallback;
        if (r0 == null) goto L6;
        r0.onKeyboardInput(this.mGameLauncherID, r3);
        return;
    L6:
        final StringBuilder r1 = new StringBuilder(r3);
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass3(this, r1));
    }

    private void openKeyboard() {
        Activity r0 = Cocos2dxHelper.getActivity(this.mGameLauncherID);
        if (r0 != null) goto L5;
        return;
    L5:
        InputMethodManager r1 = (InputMethodManager) r0.getSystemService("input_method");
        if (r1 == null) goto L9;
        r1.showSoftInput(this.mEditText, 1);
        return;
    }

    private void setConfirmType(String r3) {
        Activity r0 = Cocos2dxHelper.getActivity(this.mGameLauncherID);
        if (r0 != null) goto L6;
        return;
    L6:
        if (r3.contentEquals("done") == false) goto L10;
        this.mEditText.setImeOptions(268435462);
        Resources r4 = r0.getResources();
        int r1 = R.string.done;
    L8:
        this.mButtonTitle = r4.getString(r1);
    L22:
        this.mButton.setText(this.mButtonTitle);
        return;
    L10:
        if (r3.contentEquals("next") == false) goto L13;
        this.mEditText.setImeOptions(268435461);
        r4 = r0.getResources();
        r1 = R.string.next;
        goto L8
    L13:
        if (r3.contentEquals("search") == false) goto L16;
        this.mEditText.setImeOptions(268435459);
        r4 = r0.getResources();
        r1 = R.string.search;
        goto L8
    L16:
        if (r3.contentEquals("go") == false) goto L19;
        this.mEditText.setImeOptions(268435458);
        r4 = r0.getResources();
        r1 = R.string.go;
        goto L8
    L19:
        if (r3.contentEquals("send") == false) goto L21;
        this.mEditText.setImeOptions(268435460);
        r4 = r0.getResources();
        r1 = R.string.send;
        goto L8
    L21:
        Log.e("Cocos2dxEditBox", "unknown confirm type " + r3);
        goto L22
    }

    public static void setDelegate(IJsEditBoxNativeEventDelegate r0) {
        mDelegate = r0;
    }

    private void show(String r8, int r9, boolean r10, boolean r11, String r12, String r13) {
        this.mSoftKeyboardStateHelper.subscribe();
        this.mConfirmHold = r11;
        setConfirmType(r12);
        this.mEditText.show(r8, r9, r10, r11, r13);
        Cocos2dxHelperData r14 = Cocos2dxHelper.getCocos2dxHelperData(this.mGameLauncherID);
        if (r14 == null) goto L5;
        r14.mStopHandleTouchAndKeyEvents = true;
    L5:
        openKeyboard();
        this.mEditBoxLayout.setVisibility(0);
        if (Cocos2dxHelper.isOrientationLandscape(this.mGameLauncherID) == false) goto L13;
        Activity r15 = Cocos2dxHelper.getActivity(this.mGameLauncherID);
        if (r15 != null) goto L10;
        return;
    L10:
        if (Cocos2dxUtils.checkDeviceHasNavigationBar(r15) == false) goto L15;
        FrameLayout.LayoutParams r16 = (FrameLayout.LayoutParams) this.mEditBoxLayout.getLayoutParams();
        r16.rightMargin = Cocos2dxUtils.getVirtualBarHeight(r15, true);
        Log.i("Cocos2dxEditBox", "navigation bar height: " + r16.rightMargin);
        this.mEditBoxLayout.setLayoutParams(r16);
        Cocos2dxUtils.reLayoutChildren(this.mEditBoxLayout.getRootView());
        return;
    L15:
        return;
    }

    public static void showNativeJNI(final int r9, final String r10, final int r11, final boolean r12, final boolean r13, final String r14, final String r15) {
        IJsEditBoxNativeEventDelegate r0 = mDelegate;
        if (r0 == null) goto L6;
        r0.showEditBox(r9, r10, r11, r12, r13, r14, r15);
        return;
    L6:
        Cocos2dxHelper.runOnUiThread(new AnonymousClass6(r9, r10, r11, r12, r13, r14, r15));
    }

    @Override // org.cocos2dx.lib.js.Cocos2dxEditText.OnCocos2dxEditTextListener
    public void afterTextChanged(String r1) {
        onKeyboardInput(r1);
    }

    @Override // org.cocos2dx.lib.js.Cocos2dxEditText.OnCocos2dxEditTextListener
    public void onHideKeyboard() {
        hide();
    }

    public void setEventCallback(IJsEditBoxEventCallback r1) {
        this.mEventCallback = r1;
    }
}
