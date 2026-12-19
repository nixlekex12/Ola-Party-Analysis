package org.cocos2dx.lib.lua.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import okio.Segment;
import org.cocos2dx.lib.Cocos2dxUtils;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.SoftKeyboardStateHelper;
import org.cocos2dx.lib.common.Utils;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.lua.Cocos2dxTextInputWrapper;
import org.cocos2dx.lib.lua.Cocos2dxTypefaces;
import org.cocos2dx.lib.lua.LuaLauncherEvnContext;
import org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback;
import org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate;

/* JADX INFO: loaded from: classes12.dex */
public class LuaEditBox extends EditText implements ILuaEditBoxHelperDelegate, Cocos2dxTextInputWrapper.EventCallback, SoftKeyboardStateHelper.OnSoftKeyboardStateListener {
    public static String TAG = "LuaEditBox";
    private Boolean changedTextProgrammatically;
    private int curIndex;
    public volatile int endAction;
    private boolean isHorizontalScreen;
    private final int kEditBoxInputFlagInitialCapsAllCharacters;
    private final int kEditBoxInputFlagInitialCapsSentence;
    private final int kEditBoxInputFlagInitialCapsWord;
    private final int kEditBoxInputFlagLowercaseAllCharacters;
    private final int kEditBoxInputFlagPassword;
    private final int kEditBoxInputFlagSensitive;
    private final int kEditBoxInputModeAny;
    private final int kEditBoxInputModeDecimal;
    private final int kEditBoxInputModeEmailAddr;
    private final int kEditBoxInputModeNumeric;
    private final int kEditBoxInputModePhoneNumber;
    private final int kEditBoxInputModeSingleLine;
    private final int kEditBoxInputModeUrl;
    private final int kKeyboardReturnTypeDefault;
    private final int kKeyboardReturnTypeDone;
    private final int kKeyboardReturnTypeGo;
    private final int kKeyboardReturnTypeNext;
    private final int kKeyboardReturnTypeSearch;
    private final int kKeyboardReturnTypeSend;
    private final TextView.OnEditorActionListener mEditorActionListener;
    private LuaLauncherEvnContext mEnvContext;
    private ILuaEditBoxEventCallback mEventCallback;
    private boolean mFitKeyBoardHeight;
    private int mInputFlagConstraints;
    private int mInputModeConstraints;
    private Cocos2dxTextInputWrapper mInputWrapper;
    public boolean mIsResponseInput;
    private int mLastBottomMargin;
    private int mMaxLength;
    private final SoftKeyboardStateHelper mSoftKeyboardStateHelper;
    private int mSystemUiVisibility;
    private final TextWatcher mTextWatcher;
    private final SparseArray<Cocos2dxEditBoxData> sEditBoxDataMap;
    private boolean sIsSoftInputShow;

    /* JADX INFO: renamed from: org.cocos2dx.lib.lua.widget.LuaEditBox$1, reason: invalid class name */
    public class AnonymousClass1 implements TextWatcher {
        public final /* synthetic */ LuaEditBox this$0;

        public AnonymousClass1(LuaEditBox r1) {
            this.this$0 = r1;
        }

        public static /* synthetic */ void a(AnonymousClass1 r0, Editable r1) {
            r0.lambda$afterTextChanged$0(r1);
        }

        private /* synthetic */ void lambda$afterTextChanged$0(Editable r4) {
            if (this.this$0.getChangedTextProgrammatically().booleanValue() == true) goto L10;
            int r0 = this.this$0.getLayoutParams().height;
            if (r0 > 0) goto L8;
            LuaEditBox r1 = this.this$0;
            r1.measure(View.MeasureSpec.makeMeasureSpec(r1.getLayoutParams().width, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            r0 = this.this$0.getMeasuredHeight();
        L8:
            if (LuaEditBox.access$000(this.this$0) == null) goto L10;
            LuaEditBox.access$000(this.this$0).editBoxEditingChanged(LuaEditBox.access$100(this.this$0), r4.toString(), r0);
        L10:
            this.this$0.setChangedTextProgrammatically(Boolean.FALSE);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(final Editable r3) {
            this.this$0.post(new g(this, r3));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    static {
    }

    public LuaEditBox(Context r8) {
        super(r8);
        Boolean r9 = Boolean.FALSE;
        this.changedTextProgrammatically = r9;
        this.kEditBoxInputModeAny = 0;
        this.kEditBoxInputModeEmailAddr = 1;
        this.kEditBoxInputModeNumeric = 2;
        this.kEditBoxInputModePhoneNumber = 3;
        this.kEditBoxInputModeUrl = 4;
        this.kEditBoxInputModeDecimal = 5;
        this.kEditBoxInputModeSingleLine = 6;
        this.kEditBoxInputFlagPassword = 0;
        this.kEditBoxInputFlagSensitive = 1;
        this.kEditBoxInputFlagInitialCapsWord = 2;
        this.kEditBoxInputFlagInitialCapsSentence = 3;
        this.kEditBoxInputFlagInitialCapsAllCharacters = 4;
        this.kEditBoxInputFlagLowercaseAllCharacters = 5;
        this.kKeyboardReturnTypeDefault = 0;
        this.kKeyboardReturnTypeDone = 1;
        this.kKeyboardReturnTypeSend = 2;
        this.kKeyboardReturnTypeSearch = 3;
        this.kKeyboardReturnTypeGo = 4;
        this.kKeyboardReturnTypeNext = 5;
        this.endAction = 0;
        this.mIsResponseInput = false;
        this.sIsSoftInputShow = false;
        this.curIndex = -1;
        this.mSystemUiVisibility = 0;
        this.sEditBoxDataMap = new SparseArray();
        this.mTextWatcher = new AnonymousClass1(this);
        this.mEditorActionListener = new e(this);
        this.mLastBottomMargin = -1;
        this.mFitKeyBoardHeight = false;
        setFocusable(true);
        setFocusableInTouchMode(true);
        setHintTextColor(-7829368);
        setVisibility(8);
        setBackgroundColor(0);
        setTextColor(-1);
        setSingleLine();
        setPadding(0, 0, 0, 0);
        bringToFront();
        setClickable(true);
        setTag(r9);
        setVisibility(8);
        setOnClickListener(new f(this));
        setLineSpacing(0.0f, 1.0f);
        setIncludeFontPadding(false);
        if (Build.VERSION.SDK_INT < 28) goto L5;
        a.a(this, false);
    L5:
        this.mInputWrapper = new Cocos2dxTextInputWrapper(this);
        this.mSoftKeyboardStateHelper = new SoftKeyboardStateHelper(this);
    }

    public static /* synthetic */ void a(LuaEditBox r0, View r1) {
        r0.lambda$new$1(r1);
    }

    public static /* synthetic */ ILuaEditBoxEventCallback access$000(LuaEditBox r0) {
        return r0.mEventCallback;
    }

    public static /* synthetic */ int access$100(LuaEditBox r0) {
        return r0.curIndex;
    }

    public static /* synthetic */ boolean b(LuaEditBox r0, TextView r1, int r2, KeyEvent r3) {
        return r0.lambda$new$0(r1, r2, r3);
    }

    public static /* synthetic */ void c(LuaEditBox r0, Typeface r1) {
        r0.lambda$setTypefaceOnMainThread$4(r1);
    }

    private void close() {
        clearFocus();
        Log.i(TAG, "closeKeyboard");
        setVisibility(8);
        removeTextChangedListener(this.mTextWatcher);
        setOnEditorActionListener(null);
    }

    public static /* synthetic */ void d(LuaEditBox r0, String r1) {
        r0.lambda$setFont$3(r1);
    }

    public static /* synthetic */ void e(LuaEditBox r0, View r1, boolean r2) {
        r0.lambda$openKeyBoard$2(r1, r2);
    }

    private void forceLayoutRootView(int r3) {
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) getLayoutParams();
        if (r3 <= 0) goto L7;
        int r1 = r0.bottomMargin;
        if (r3 <= r1) goto L7;
        this.mLastBottomMargin = r1;
        r0.bottomMargin = r3 + r1;
    L10:
        setLayoutParams(r0);
        Cocos2dxUtils.reLayoutChildren(getRootView());
        return;
    L7:
        int r4 = this.mLastBottomMargin;
        if (r4 == (-1)) goto L10;
        r0.bottomMargin = r4;
        this.mLastBottomMargin = -1;
        goto L10
    }

    private Cocos2dxEditBoxData getEditBoxData(int r3) {
        Cocos2dxEditBoxData r0 = this.sEditBoxDataMap.get(r3);
        if (r0 != null) goto L6;
        Cocos2dxEditBoxData r1 = new Cocos2dxEditBoxData();
        this.sEditBoxDataMap.put(r3, r1);
        return r1;
    L6:
        return r0;
    }

    private boolean hasSoftInputResize() {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L13;
        Window r1 = ((Activity) r0).getWindow();
        if (r1 == null) goto L14;
        WindowManager.LayoutParams r2 = r1.getAttributes();
        if (r2 != null) goto L9;
        return true;
    L9:
        if ((r2.softInputMode & 16) != 0) goto L16;
        return false;
    L16:
        return true;
    L14:
        return true;
    L13:
        return true;
    }

    private boolean isLauncherWorkNormal() {
        LuaLauncherEvnContext r0 = this.mEnvContext;
        if (r0 != null) goto L5;
        Log.e(TAG, "env context is null");
        return false;
    L5:
        return r0.isLauncherCanWorkNormal();
    }

    private /* synthetic */ boolean lambda$new$0(TextView r2, int r3, KeyEvent r4) {
        if (r3 != 5) goto L7;
        this.endAction = 1;
        closeKeyboard(true, this.endAction);
        return true;
    L7:
        if (r3 != 6) goto L9;
    L13:
        this.endAction = 3;
        closeKeyboard(true, this.endAction);
        return false;
    L9:
        if (r3 == 4) goto L13;
        if (r3 == 3) goto L13;
        if (r3 == 2) goto L13;
        return false;
    }

    private /* synthetic */ void lambda$new$1(View r1) {
        this.mIsResponseInput = true;
    }

    private /* synthetic */ void lambda$openKeyBoard$2(View r1, boolean r2) {
        if (r2 == false) goto L7;
        this.endAction = 0;
        ILuaEditBoxEventCallback r3 = this.mEventCallback;
        if (r3 == null) goto L8;
        r3.editBoxEditingDidBegin(this.curIndex);
        return;
    L8:
        return;
    }

    private /* synthetic */ void lambda$setFont$3(String r3) {
        Typeface r4 = Cocos2dxTypefaces.get(getContext(), r3);     // Catch: Exception -> L4
    L5:
        setTypefaceOnMainThread(r4);
        return;
    L4:
        Log.e("LuaEditBox", "error to create ttf type face: " + r3);
        r4 = Typeface.create(r3, 0);
        goto L5
    }

    private /* synthetic */ void lambda$setTypefaceOnMainThread$4(Typeface r1) {
        setTypeface(r1);
    }

    private void saveSystemUiVisibility() {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L6;
        this.mSystemUiVisibility = ((Activity) r0).getWindow().getDecorView().getSystemUiVisibility();
        return;
    }

    private void setBottomMargin(int r2) {
        ILuaEditBoxEventCallback r0 = this.mEventCallback;
        if (r0 == null) goto L6;
        r0.setBottomMargin(r2);
        return;
    }

    private void setInputMode(int r3) {
        if (isLauncherWorkNormal() == false) goto L17;
        setTextHorizontalAlignment(0);
        setTextVerticalAlignment(1);
        switch(r3) {
            case 0: goto L13;
            case 1: goto L12;
            case 2: goto L11;
            case 3: goto L10;
            case 4: goto L9;
            case 5: goto L8;
            case 6: goto L7;
            default: goto L15;
        };
    L7:
        this.mInputModeConstraints = 1;
        goto L15
    L8:
        int r4 = 12290;
    L14:
        this.mInputModeConstraints = r4;
        goto L15
    L9:
        r4 = 17;
        goto L14
    L10:
        r4 = 3;
        goto L14
    L11:
        r4 = 4098;
        goto L14
    L12:
        r4 = 33;
        goto L14
    L13:
        setTextVerticalAlignment(0);
        r4 = 131073;
    L15:
        setInputType(this.mInputModeConstraints | this.mInputFlagConstraints);
        return;
    }

    private void setTypefaceOnMainThread(final Typeface r2) {
        if (YYRtExecutor.isInMainThread() == false) goto L5;
        setTypeface(r2);
        return;
    L5:
        YYRtExecutor.postToMain(new d(this, r2));
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void closeIMEKeyboard() {
        this.mInputWrapper.close();
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void closeKeyboard(boolean r2) {
        closeKeyboard(r2, -1);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void closeKeyboard(boolean r4, int r5) {
        if (isLauncherWorkNormal() == false) goto L12;
        Utils.hideSoftInput(this);
        if (r5 <= (-1)) goto L7;
        this.endAction = r5;
    L7:
        ILuaEditBoxEventCallback r6 = this.mEventCallback;
        if (r6 == null) goto L10;
        r6.keyboardHeightChanged(this.curIndex, 0);
        this.mEventCallback.editBoxEditingDidEnd(this.curIndex, getText().toString(), this.endAction);
        this.endAction = 0;
    L10:
        close();
        return;
    }

    @Override // org.cocos2dx.lib.lua.Cocos2dxTextInputWrapper.EventCallback
    public Context getAndroidContext() {
        return getContext();
    }

    public Boolean getChangedTextProgrammatically() {
        return this.changedTextProgrammatically;
    }

    @Override // org.cocos2dx.lib.lua.Cocos2dxTextInputWrapper.EventCallback
    public LuaEditBox getCocos2dxEditText() {
        return this;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mSoftKeyboardStateHelper.setOnSoftKeyboardStateListener(this);
        this.mSoftKeyboardStateHelper.subscribe();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mSoftKeyboardStateHelper.setOnSoftKeyboardStateListener(null);
        this.mSoftKeyboardStateHelper.unsubcribe();
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r2, KeyEvent r3) {
        if (r2 != 4) goto L5;
        return true;
    L5:
        return super.onKeyDown(r2, r3);
    }

    @Override // org.cocos2dx.lib.SoftKeyboardStateHelper.OnSoftKeyboardStateListener
    public void onSoftKeyboardClosed() {
        if (isLauncherWorkNormal() == true) goto L5;
        return;
    L5:
        if (this.mFitKeyBoardHeight == false) goto L12;
        forceLayoutRootView(0);
        ILuaEditBoxEventCallback r1 = this.mEventCallback;
        if (r1 == null) goto L9;
        r1.keyboardHeightChanged(this.curIndex, 0);
        this.mEventCallback.editBoxEditingDidEnd(this.curIndex, getText().toString(), this.endAction);
        this.endAction = 0;
    L9:
        restoreSystemUiVisibility();
        return;
    }

    @Override // org.cocos2dx.lib.SoftKeyboardStateHelper.OnSoftKeyboardStateListener
    public void onSoftKeyboardHeightChanged(int r1) {
    }

    @Override // org.cocos2dx.lib.SoftKeyboardStateHelper.OnSoftKeyboardStateListener
    public void onSoftKeyboardOpened(int r3) {
        if (isLauncherWorkNormal() == true) goto L5;
        return;
    L5:
        if (this.mFitKeyBoardHeight == false) goto L11;
        forceLayoutRootView(r3);
        ILuaEditBoxEventCallback r0 = this.mEventCallback;
        if (r0 == null) goto L12;
        r0.keyboardHeightChanged(this.curIndex, r3);
        return;
    L12:
        return;
    }

    public void open() {
        setVisibility(0);
        requestFocus();
        Log.i(TAG, "openKeyboardOnUiThread5");
        setSelection(length());
        bringToFront();
        setTranslationZ(999.0f);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void openIMEKeyboard() {
        this.mInputWrapper.open();
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void openKeyBoard(int r11, int r12, int r13, int r14, int r15, float r16, int r17, int r18, int r19, int r20, String r21, int r22) {
        if (isLauncherWorkNormal() == false) goto L66;
        Object r2 = getParent();
        if ((r2 instanceof View) == false) goto L67;
        View r3 = (View) r2;
        View r4 = r3.getRootView();
        if (this.curIndex == r11) goto L9;
        boolean r5 = true;
    L10:
        this.curIndex = r11;
        int r7 = r4.getHeight() - r3.getHeight();
        int r8 = Utils.getNavHeight(getContext());
        if (r8 <= 0) goto L15;
        if (r7 != r8) goto L14;
        setBottomMargin(r7);
        goto L15
    L14:
        setBottomMargin(0);
    L15:
        Rect r9 = new Rect();
        r4.getWindowVisibleDisplayFrame(r9);
        int r10 = r4.getHeight() - r9.bottom;
        int r23 = r4.getHeight() / 5;
        boolean r24 = Utils.isSoftInputActive(getContext());
        if (r10 > r23) goto L18;
        r3.scrollTo(0, 0);
        if (r24 == true) goto L31;
    L36:
        setOnFocusChangeListener(new c(this));
        addTextChangedListener(this.mTextWatcher);
        setOnEditorActionListener(this.mEditorActionListener);
        saveSystemUiVisibility();
        Cocos2dxEditBoxData r6 = this.sEditBoxDataMap.get(r11);
        if (r5 == false) goto L60;
        if (r6 == null) goto L60;
        if (r6.index != this.curIndex) goto L60;
        int r25 = r6.returnType;
        if (r25 == (-1000)) goto L44;
        setReturnType(r25);
    L44:
        int r26 = r6.inputMode;
        if (r26 == (-1000)) goto L47;
        setInputMode(r26);
    L47:
        CharSequence r27 = r6.placeText;
        if (r27 == null) goto L50;
        setHint(r27);
    L50:
        float r28 = r6.fontSize;
        if (r28 == (-1000.0f)) goto L53;
        setTextSize(0, r28);
    L53:
        int r29 = r6.alignment;
        if (r29 == (-1000)) goto L57;
        setTextHorizontalAlignment(r29);
    L57:
        if (r6.minHeight != (-1000)) goto L59;
        r6.minHeight = r15;
    L59:
        setMinHeight(r6.minHeight);
        setTextColor(r6.fontColor);
        setHintTextColor(r6.placeTextColor);
    L60:
        setText(r21);
        setMaxLength(r22);
        FrameLayout.LayoutParams r30 = (FrameLayout.LayoutParams) getLayoutParams();
        r30.leftMargin = r12;
        r30.bottomMargin = r13;
        r30.width = r14;
        r30.height = -2;
        r30.gravity = 83;
        setLayoutParams(r30);
        setPadding(r17, r19, r18, r20);
        open();
        this.mIsResponseInput = true;
        setClickable(true);
        Utils.showSoftInput(this);
        if (this.mEventCallback != null) goto L63;
        return;
    L63:
        if (hasSoftInputResize() == true) goto L69;
        this.mEventCallback.keyboardAdjustPan(r11);
        return;
    L69:
        return;
    L31:
        if (this.sIsSoftInputShow == false) goto L36;
        this.sIsSoftInputShow = false;
        Utils.hideSoftInput(this);
        ILuaEditBoxEventCallback r31 = this.mEventCallback;
        if (r31 == null) goto L35;
        r31.keyboardHeightChanged(this.curIndex, 0);
        this.mEventCallback.editBoxEditingDidEnd(this.curIndex, getText().toString(), this.endAction);
    L35:
        this.endAction = 0;
        restoreSystemUiVisibility();
        this.mIsResponseInput = false;
        close();
        goto L36
    L18:
        if (this.mIsResponseInput == false) goto L36;
        int[] r32 = {0, r3};
        getLocationOnScreen(r32);
        int r33 = (r4.getHeight() - r32[1]) - getHeight();
        int r34 = r10 - r33;
        if (r34 <= 0) goto L23;
        r3.scrollTo(0, r34);
    L23:
        if (this.sIsSoftInputShow == true) goto L27;
        setVisibility(0);
        requestFocus();
        Log.i(TAG, "openKeyboardOnUiThread5");
        setSelection(length());
        bringToFront();
        this.endAction = 0;
        ILuaEditBoxEventCallback r35 = this.mEventCallback;
        if (r35 == null) goto L27;
        r35.editBoxEditingDidBegin(this.curIndex);
    L27:
        this.sIsSoftInputShow = true;
        goto L36
    L9:
        r5 = false;
        goto L10
    L67:
        return;
    }

    @Override // org.cocos2dx.lib.lua.Cocos2dxTextInputWrapper.EventCallback
    public void requestViewFocus() {
        Object r0 = getParent();
        if ((r0 instanceof View) == false) goto L6;
        ((View) r0).requestFocus();
        return;
    }

    @Override // org.cocos2dx.lib.lua.Cocos2dxTextInputWrapper.EventCallback
    public void restoreSystemUiVisibility() {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == true) goto L5;
        return;
    L5:
        if (this.mSystemUiVisibility == 0) goto L9;
        ((Activity) r0).getWindow().getDecorView().setSystemUiVisibility(this.mSystemUiVisibility);
        this.mSystemUiVisibility = 0;
        return;
    }

    public void setChangedTextProgrammatically(Boolean r1) {
        this.changedTextProgrammatically = r1;
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setEditBoxViewRect(int r1, int r2, int r3, int r4) {
    }

    public void setEnvContext(LuaLauncherEvnContext r1) {
        this.mEnvContext = r1;
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setEventCallback(ILuaEditBoxEventCallback r1) {
        this.mEventCallback = r1;
    }

    public void setFitKeyBoardHeight(boolean r1) {
        if (r1 == true) goto L4;
    L6:
        boolean r2 = false;
    L7:
        this.mFitKeyBoardHeight = r2;
        return;
    L4:
        if (hasSoftInputResize() == false) goto L6;
        r2 = true;
        goto L7
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setFont(int r2, final String r3, float r4) {
        Cocos2dxEditBoxData r0 = getEditBoxData(r2);
        r0.index = r2;
        r0.fontName = r3;
        r0.fontSize = r4;
        if (isLauncherWorkNormal() == true) goto L5;
        return;
    L5:
        if (r3.isEmpty() == false) goto L7;
        Typeface r5 = Typeface.DEFAULT;
    L13:
        if (r4 < 0.0f) goto L15;
        setTextSize(0, r4);
    L15:
        setTypefaceOnMainThread(r5);
        return;
    L7:
        if (r3.endsWith(".ttf") == false) goto L10;
        YYRtExecutor.postToWorkThread(new b(this, r3));
        return;
    L10:
        r5 = Typeface.create(r3, 0);
        goto L13
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setFontColor(int r2, int r3, int r4, int r5, int r6) {
        Cocos2dxEditBoxData r0 = getEditBoxData(r2);
        r0.index = r2;
        int r7 = Color.argb(r6, r3, r4, r5);
        r0.fontColor = r7;
        if (isLauncherWorkNormal() == false) goto L6;
        setTextColor(r7);
        return;
    }

    public void setHorizontalScreen(boolean r1) {
        this.isHorizontalScreen = r1;
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setInputFlag(int r3) {
        if (isLauncherWorkNormal() == false) goto L25;
        if (r3 != 0) goto L6;
        this.mInputFlagConstraints = 129;
        setTypeface(Typeface.DEFAULT);
        setTransformationMethod(new PasswordTransformationMethod());
    L23:
        setInputType(this.mInputFlagConstraints | this.mInputModeConstraints);
        return;
    L6:
        if (r3 != 1) goto L8;
        int r4 = 524288;
    L21:
        this.mInputFlagConstraints = r4;
        goto L23
    L8:
        if (r3 != 2) goto L10;
        r4 = Segment.SIZE;
        goto L21
    L10:
        if (r3 != 3) goto L12;
        r4 = 16384;
        goto L21
    L12:
        if (r3 != 4) goto L14;
        r4 = 4096;
        goto L21
    L14:
        if (r3 != 5) goto L23;
        this.mInputFlagConstraints = 1;
        goto L23
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setInputMode(int r1, int r2) {
        getEditBoxData(r1).inputMode = r2;
        if (isLauncherWorkNormal() == false) goto L6;
        setInputMode(r2);
        return;
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setMaxLength(int r3) {
        if (isLauncherWorkNormal() == false) goto L8;
        if (r3 > 0) goto L6;
        return;
    L6:
        this.mMaxLength = r3;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.mMaxLength)});
        return;
    }

    @Override // android.widget.TextView, org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setMaxLines(int r2) {
        if (isLauncherWorkNormal() == false) goto L6;
        super.setMaxLines(r2);
        return;
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setPlaceHolderText(int r2, String r3) {
        CharSequence r0 = getHint();
        if (r0 != null) goto L5;
    L7:
        getEditBoxData(r2).placeText = r3;
        if (isLauncherWorkNormal() == false) goto L11;
        setHint(r3);
        return;
    L11:
        return;
    L5:
        if (r0.toString().equals(r3) == false) goto L7;
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setPlaceHolderTextColor(int r1, int r2, int r3, int r4, int r5) {
        Cocos2dxEditBoxData r6 = getEditBoxData(r1);
        int r7 = Color.argb(r5, r2, r3, r4);
        r6.placeTextColor = r7;
        if (isLauncherWorkNormal() == false) goto L6;
        setHintTextColor(r7);
        return;
    }

    public void setReturnType(int r3) {
        if (r3 != 0) goto L5;
    L21:
        setImeOptions(268435457);
        return;
    L5:
        if (r3 != 1) goto L7;
        int r4 = 268435462;
    L20:
        setImeOptions(r4);
        return;
    L7:
        if (r3 != 2) goto L9;
        r4 = 268435460;
        goto L20
    L9:
        if (r3 != 3) goto L11;
        r4 = 268435459;
        goto L20
    L11:
        if (r3 != 4) goto L13;
        r4 = 268435458;
        goto L20
    L13:
        if (r3 != 5) goto L21;
        r4 = 268435461;
        goto L20
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setReturnType(int r1, int r2) {
        getEditBoxData(r1).returnType = r2;
        if (isLauncherWorkNormal() == false) goto L6;
        setReturnType(r2);
        return;
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setText(String r2) {
        setChangedTextProgrammatically(Boolean.TRUE);
        super.setText(r2);
        int r3 = getText().length();
        if (isLauncherWorkNormal() == false) goto L6;
        setSelection(r3);
        return;
    }

    public void setTextHorizontalAlignment(int r3) {
        int r0 = getGravity();
        if (r3 != 0) goto L5;
    L11:
        int r4 = (r0 & (-6)) | 3;
    L12:
        setGravity(r4);
        return;
    L5:
        if (r3 != 1) goto L7;
        r4 = ((r0 & (-6)) & (-4)) | 1;
        goto L12
    L7:
        if (r3 != 2) goto L11;
        r4 = (r0 & (-4)) | 5;
        goto L12
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setTextHorizontalAlignment(int r1, int r2) {
        getEditBoxData(r1).alignment = r2;
        if (isLauncherWorkNormal() == false) goto L6;
        setTextHorizontalAlignment(r2);
        return;
    }

    public void setTextVerticalAlignment(int r3) {
        int r0 = getGravity();
        if (r3 != 0) goto L5;
        int r4 = (r0 & (-81)) | 48;
    L12:
        setGravity(r4);
        return;
    L5:
        if (r3 != 1) goto L7;
    L10:
        r4 = ((r0 & (-49)) & (-81)) | 16;
        goto L12
    L7:
        if (r3 != 2) goto L10;
        r4 = (r0 & (-49)) | 80;
        goto L12
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate
    public void setVisible(boolean r2) {
        if (isLauncherWorkNormal() == false) goto L11;
        if (r2 == false) goto L6;
        int r0 = 0;
    L7:
        setVisibility(r0);
        if (r2 == true) goto L12;
        Utils.hideSoftInput(this);
        return;
    L12:
        return;
    L6:
        r0 = 8;
        goto L7
    }
}
